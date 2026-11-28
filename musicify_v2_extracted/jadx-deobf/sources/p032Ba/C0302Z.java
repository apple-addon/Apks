package p032Ba;

import ai.C8537n;
import androidx.fragment.app.ActivityC9033t;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.C11931r;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p073D7.C0808n;
import p073D7.InterfaceC0798d;
import p095E7.C1003A;
import p095E7.C1010g;
import p095E7.C1029z;
import p792o7.C21062E;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p927w7.C24358g;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Ba.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0302Z implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1048a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1049b;

    public /* synthetic */ C0302Z(int i10, int i11, Object obj) {
        this.f1048a = i11;
        this.f1049b = obj;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f1049b;
        switch (this.f1048a) {
            case 0:
                ((Integer) obj2).getClass();
                ((C0322j0) obj3).m547b((InterfaceC25604n) obj, C13017o.m16738m(7));
                return Unit.f64582a;
            case 1:
                C0808n identity = (C0808n) obj;
                InterfaceC0798d action = (InterfaceC0798d) obj2;
                int i10 = AlbumPageFragment.f40849k;
                C19981l.m26525g(identity, "identity");
                C19981l.m26525g(action, "action");
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj3;
                albumPageFragment.getClass();
                Objects.toString(action);
                MediaEntity itemById = albumPageFragment.m15607y1().getItemById(identity.f2713a);
                if (itemById != null) {
                    C1010g.f3225a.getClass();
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    Object c1029z = (mediaLibraryM15114d0 == null || !((C10503a) mediaLibraryM15114d0).isReady()) ? C1003A.f3204a : new C1029z(action);
                    if (c1029z instanceof C1029z) {
                        if (C19981l.m26521c(((C1029z) c1029z).f3264a, InterfaceC0798d.d.f2686a)) {
                            C21062E c21062eM15608z1 = albumPageFragment.m15608z1();
                            boolean z10 = albumPageFragment.m15607y1().getLaunchMode() == 1;
                            c21062eM15608z1.getClass();
                            c21062eM15608z1.m16092v0(itemById.toCollectionItemView(null, false), z10);
                        } else {
                            albumPageFragment.m15608z1().m27831K0(itemById, albumPageFragment.getArguments());
                        }
                    } else {
                        if (!C19981l.m26521c(c1029z, C1003A.f3204a)) {
                            throw new C8537n();
                        }
                        ActivityC9033t activity = albumPageFragment.getActivity();
                        if (activity != null) {
                            C11931r.m16059u0(activity);
                        }
                    }
                }
                return Unit.f64582a;
            default:
                ((Integer) obj2).getClass();
                C24358g.m30549a((InterfaceC21222a) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C0302Z(AlbumPageFragment albumPageFragment) {
        this.f1048a = 1;
        this.f1049b = albumPageFragment;
    }
}
