package p577c6;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p523Z5.C8218e;
import p523Z5.C8231r;
import p523Z5.C8233t;
import p523Z5.EnumC8219f;
import p688i6.C19106k;
import p708j6.AbstractC19315a;
import p708j6.C19321g;
import p939wk.C24758v;

/* JADX INFO: renamed from: c6.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C10138d implements InterfaceC10142h {

    /* JADX INFO: renamed from: a */
    public final Uri f37138a;

    /* JADX INFO: renamed from: b */
    public final C19106k f37139b;

    /* JADX INFO: renamed from: c6.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC10142h.a<Uri> {
        @Override // p577c6.InterfaceC10142h.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC10142h mo14673a(Object obj, C19106k c19106k) {
            Uri uri = (Uri) obj;
            if (C19981l.m26521c(uri.getScheme(), GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                return new C10138d(uri, c19106k);
            }
            return null;
        }
    }

    public C10138d(Uri uri, C19106k c19106k) {
        this.f37138a = uri;
        this.f37139b = c19106k;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    @Override // p577c6.InterfaceC10142h
    /* JADX INFO: renamed from: a */
    public final Object mo14672a(Continuation<? super AbstractC10141g> continuation) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        List<String> pathSegments;
        int size;
        Bundle bundle;
        C19106k c19106k = this.f37139b;
        ContentResolver contentResolver = c19106k.f61203a.getContentResolver();
        Uri uri = this.f37138a;
        if (C19981l.m26521c(uri.getAuthority(), "com.android.contacts") && C19981l.m26521c(uri.getLastPathSegment(), "display_photo")) {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor != null ? assetFileDescriptorOpenAssetFileDescriptor.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + uri + "'.").toString());
            }
        } else if (C19981l.m26521c(uri.getAuthority(), "media") && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && C19981l.m26521c(pathSegments.get(size - 3), MimeTypes.BASE_TYPE_AUDIO) && C19981l.m26521c(pathSegments.get(size - 2), Relationship.ALBUMS_RELATIONSHIP_KEY)) {
            C19321g c19321g = c19106k.f61206d;
            AbstractC19315a abstractC19315a = c19321g.f61796a;
            AbstractC19315a.a aVar = abstractC19315a instanceof AbstractC19315a.a ? (AbstractC19315a.a) abstractC19315a : null;
            if (aVar != null) {
                AbstractC19315a abstractC19315a2 = c19321g.f61797b;
                AbstractC19315a.a aVar2 = abstractC19315a2 instanceof AbstractC19315a.a ? (AbstractC19315a.a) abstractC19315a2 : null;
                if (aVar2 != null) {
                    bundle = new Bundle(1);
                    bundle.putParcelable("android.content.extra.SIZE", new Point(aVar.f61790a, aVar2.f61790a));
                } else {
                    bundle = null;
                }
            } else {
                bundle = null;
            }
            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
            inputStreamOpenInputStream = assetFileDescriptorOpenTypedAssetFile != null ? assetFileDescriptorOpenTypedAssetFile.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + uri + "'.").toString());
            }
        } else {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to open '" + uri + "'.").toString());
            }
        }
        return new C10147m(new C8233t(C24758v.m30835b(C24758v.m30839f(inputStreamOpenInputStream)), new C8231r(c19106k.f61203a), new C8218e()), contentResolver.getType(uri), EnumC8219f.DISK);
    }
}
