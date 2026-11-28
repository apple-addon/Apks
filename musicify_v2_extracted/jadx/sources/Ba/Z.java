package Ba;

import androidx.fragment.app.ActivityC2871t;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Objects;
import kotlin.Unit;
import p453w7.C6570g;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Z implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1067b;

    public /* synthetic */ Z(int i10, int i11, Object obj) {
        this.f1066a = i11;
        this.f1067b = obj;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f1067b;
        switch (this.f1066a) {
            case 0:
                ((Integer) obj2).getClass();
                ((j0) obj3).b((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(7));
                return Unit.f62964a;
            case 1:
                D7.n identity = (D7.n) obj;
                D7.d action = (D7.d) obj2;
                int i10 = AlbumPageFragment.f39671k;
                kotlin.jvm.internal.l.g(identity, "identity");
                kotlin.jvm.internal.l.g(action, "action");
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj3;
                albumPageFragment.getClass();
                Objects.toString(action);
                MediaEntity itemById = albumPageFragment.y1().getItemById(identity.f2711a);
                if (itemById != null) {
                    E7.g.f3220a.getClass();
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    Object zVar = (mediaLibraryD0 == null || !((com.apple.android.medialibrary.library.a) mediaLibraryD0).isReady()) ? E7.A.f3199a : new E7.z(action);
                    if (zVar instanceof E7.z) {
                        if (kotlin.jvm.internal.l.c(((E7.z) zVar).f3259a, D7.d.C0028d.f2684a)) {
                            p297o7.E eZ1 = albumPageFragment.z1();
                            boolean z10 = albumPageFragment.y1().getLaunchMode() == 1;
                            eZ1.getClass();
                            eZ1.v0(itemById.toCollectionItemView(null, false), z10);
                        } else {
                            albumPageFragment.z1().K0(itemById, albumPageFragment.getArguments());
                        }
                    } else {
                        if (!kotlin.jvm.internal.l.c(zVar, E7.A.f3199a)) {
                            throw new p020ai.n();
                        }
                        ActivityC2871t activity = albumPageFragment.getActivity();
                        if (activity != null) {
                            com.apple.android.music.common.r.u0(activity);
                        }
                    }
                }
                return Unit.f62964a;
            default:
                ((Integer) obj2).getClass();
                C6570g.a((p308oi.a) obj3, (InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
        }
    }

    public /* synthetic */ Z(AlbumPageFragment albumPageFragment) {
        this.f1066a = 1;
        this.f1067b = albumPageFragment;
    }
}
