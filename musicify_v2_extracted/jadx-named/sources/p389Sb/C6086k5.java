package p389Sb;

import android.content.Context;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p730k7.C19687e;
import p730k7.EnumC19685c;
import p803oi.InterfaceC21222a;
import p881t8.C23301b;
import p881t8.EnumC23303d;

/* JADX INFO: renamed from: Sb.k5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6086k5 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20554a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20555b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20556c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f20557d;

    public /* synthetic */ C6086k5(Object obj, Object obj2, Object obj3, int i10) {
        this.f20554a = i10;
        this.f20555b = obj;
        this.f20556c = obj2;
        this.f20557d = obj3;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        LibraryAttributes libraryAttributes;
        Object obj = this.f20556c;
        Object obj2 = this.f20557d;
        Object obj3 = this.f20555b;
        switch (this.f20554a) {
            case 0:
                Set<EnumC23303d> set = C6072i5.f20474o;
                C6072i5 c6072i5 = (C6072i5) obj3;
                MediaEntity mediaEntityM8415f = c6072i5.m8415f();
                if (mediaEntityM8415f == null) {
                    return Unit.f64582a;
                }
                Long persistentId = mediaEntityM8415f.getPersistentId();
                long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                C23301b c23301b = (C23301b) obj;
                EnumC23303d enumC23303d = (EnumC23303d) obj2;
                if (c23301b == null) {
                    if (C6072i5.f20474o.contains(enumC23303d)) {
                        switch (C6072i5.a.f20489a[enumC23303d.ordinal()]) {
                            case 7:
                                c6072i5.m8414d(mediaEntityM8415f);
                                break;
                            case 8:
                                c6072i5.m8422m(-1.0f);
                                Attributes attributes = mediaEntityM8415f.getAttributes();
                                if (attributes != null) {
                                    attributes.setDownloadProgress(Float.valueOf(-1.0f));
                                }
                                c6072i5.m8419j();
                                break;
                            case 9:
                            case 10:
                                c6072i5.m8420k();
                                break;
                        }
                    }
                } else if (jLongValue == c23301b.f77908c) {
                    switch (C6072i5.a.f20489a[enumC23303d.ordinal()]) {
                        case 1:
                            c6072i5.m8420k();
                            break;
                        case 2:
                            MediaEntity mediaEntityM8415f2 = c6072i5.m8415f();
                            if (mediaEntityM8415f2 != null && (libraryAttributes = mediaEntityM8415f2.getLibraryAttributes()) != null) {
                                libraryAttributes.setDownloaded(true);
                            }
                            c6072i5.m8421l(3, false);
                            break;
                        case 3:
                        case 4:
                            c6072i5.m8421l(2, false);
                            break;
                        case 5:
                            c6072i5.m8421l(2, false);
                            break;
                        case 6:
                            c6072i5.m8420k();
                            break;
                    }
                }
                return Unit.f64582a;
            default:
                C19687e c19687e = ((AlbumFragment) obj3).f39788H;
                if (c19687e != null) {
                    c19687e.mo26272e((Context) obj, (String) obj2, EnumC19685c.BUTTON);
                    return Unit.f64582a;
                }
                C19981l.m26531m("classicalHelper");
                throw null;
        }
    }
}
