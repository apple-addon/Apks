package p052c6;

import Z5.e;
import Z5.f;
import Z5.r;
import Z5.t;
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
import kotlin.jvm.internal.l;
import p178i6.k;
import p198j6.g;
import wk.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f36570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f36571b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements h.a<Uri> {
        @Override // c6.h.a
        public final h a(Object obj, k kVar) {
            Uri uri = (Uri) obj;
            if (l.c(uri.getScheme(), GetTracksResponseConstants.RESPONSE_KEY_CONTENT)) {
                return new d(uri, kVar);
            }
            return null;
        }
    }

    public d(Uri uri, k kVar) {
        this.f36570a = uri;
        this.f36571b = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b4  */
    @Override // p052c6.h
    public final Object a(Continuation<? super g> continuation) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        List<String> pathSegments;
        int size;
        Bundle bundle;
        k kVar = this.f36571b;
        ContentResolver contentResolver = kVar.f59636a.getContentResolver();
        Uri uri = this.f36570a;
        if (l.c(uri.getAuthority(), "com.android.contacts") && l.c(uri.getLastPathSegment(), "display_photo")) {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor != null ? assetFileDescriptorOpenAssetFileDescriptor.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + uri + "'.").toString());
            }
        } else if (l.c(uri.getAuthority(), "media") && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && l.c(pathSegments.get(size - 3), MimeTypes.BASE_TYPE_AUDIO) && l.c(pathSegments.get(size - 2), Relationship.ALBUMS_RELATIONSHIP_KEY)) {
            g gVar = kVar.f59639d;
            p198j6.a aVar = gVar.f60225a;
            p198j6.a.C0719a c0719a = aVar instanceof p198j6.a.C0719a ? (p198j6.a.C0719a) aVar : null;
            if (c0719a != null) {
                p198j6.a aVar2 = gVar.f60226b;
                p198j6.a.C0719a c0719a2 = aVar2 instanceof p198j6.a.C0719a ? (p198j6.a.C0719a) aVar2 : null;
                if (c0719a2 != null) {
                    bundle = new Bundle(1);
                    bundle.putParcelable("android.content.extra.SIZE", new Point(c0719a.f60219a, c0719a2.f60219a));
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
        return new m(new t(v.b(v.f(inputStreamOpenInputStream)), new r(kVar.f59636a), new e()), contentResolver.getType(uri), f.DISK);
    }
}
