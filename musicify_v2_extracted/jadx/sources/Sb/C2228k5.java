package Sb;

import android.content.Context;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import java.util.Set;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.k5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2228k5 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20296d;

    public /* synthetic */ C2228k5(Object obj, Object obj2, Object obj3, int i10) {
        this.f20293a = i10;
        this.f20294b = obj;
        this.f20295c = obj2;
        this.f20296d = obj3;
    }

    @Override // p308oi.a
    public final Object invoke() {
        LibraryAttributes libraryAttributes;
        Object obj = this.f20295c;
        Object obj2 = this.f20296d;
        Object obj3 = this.f20294b;
        switch (this.f20293a) {
            case 0:
                Set<p398t8.d> set = C2214i5.f20215o;
                C2214i5 c2214i5 = (C2214i5) obj3;
                MediaEntity mediaEntityF = c2214i5.f();
                if (mediaEntityF == null) {
                    return Unit.f62964a;
                }
                Long persistentId = mediaEntityF.getPersistentId();
                long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                p398t8.b bVar = (p398t8.b) obj;
                p398t8.d dVar = (p398t8.d) obj2;
                if (bVar == null) {
                    if (C2214i5.f20215o.contains(dVar)) {
                        switch (C2214i5.a.f20229a[dVar.ordinal()]) {
                            case 7:
                                c2214i5.d(mediaEntityF);
                                break;
                            case 8:
                                c2214i5.m(-1.0f);
                                Attributes attributes = mediaEntityF.getAttributes();
                                if (attributes != null) {
                                    attributes.setDownloadProgress(Float.valueOf(-1.0f));
                                }
                                c2214i5.j();
                                break;
                            case 9:
                            case 10:
                                c2214i5.k();
                                break;
                        }
                    }
                } else if (jLongValue == bVar.f76163c) {
                    switch (C2214i5.a.f20229a[dVar.ordinal()]) {
                        case 1:
                            c2214i5.k();
                            break;
                        case 2:
                            MediaEntity mediaEntityF2 = c2214i5.f();
                            if (mediaEntityF2 != null && (libraryAttributes = mediaEntityF2.getLibraryAttributes()) != null) {
                                libraryAttributes.setDownloaded(true);
                            }
                            c2214i5.l(3, false);
                            break;
                        case 3:
                        case 4:
                            c2214i5.l(2, false);
                            break;
                        case 5:
                            c2214i5.l(2, false);
                            break;
                        case 6:
                            c2214i5.k();
                            break;
                    }
                }
                return Unit.f62964a;
            default:
                p220k7.e eVar = ((AlbumFragment) obj3).f38619H;
                if (eVar != null) {
                    eVar.e((Context) obj, (String) obj2, p220k7.c.BUTTON);
                    return Unit.f62964a;
                }
                kotlin.jvm.internal.l.m("classicalHelper");
                throw null;
        }
    }
}
