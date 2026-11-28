package p024b0;

import H0.h;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.library3.librarypin.o;
import java.util.HashMap;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p308oi.l;
import p308oi.p;
import p311p0.p0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34428a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f34429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f34431d;

    public /* synthetic */ X(PlaylistEditFragment playlistEditFragment, l lVar, int i10, int i11) {
        this.f34430c = playlistEditFragment;
        this.f34431d = lVar;
        this.f34429b = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f34430c;
        int i10 = this.f34429b;
        InterfaceC2826f interfaceC2826f = this.f34431d;
        int i11 = this.f34428a;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
        ((Integer) obj2).getClass();
        switch (i11) {
            case 0:
                Z.b((p0) obj3, (h) interfaceC2826f, interfaceC6988n, o.m(i10 | 1));
                break;
            default:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj3;
                playlistEditFragment.v1((l) interfaceC2826f, i10, interfaceC6988n, o.m(1));
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ X(p0 p0Var, h hVar, int i10) {
        this.f34430c = p0Var;
        this.f34431d = hVar;
        this.f34429b = i10;
    }
}
