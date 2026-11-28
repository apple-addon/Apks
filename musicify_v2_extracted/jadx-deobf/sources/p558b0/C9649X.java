package p558b0;

import ai.InterfaceC8529f;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.library3.librarypin.C13017o;
import java.util.HashMap;
import kotlin.Unit;
import p151H0.C1852h;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p807p0.C21353p0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: b0.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9649X implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34957a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f34958b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f34959c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC8529f f34960d;

    public /* synthetic */ C9649X(PlaylistEditFragment playlistEditFragment, InterfaceC21233l interfaceC21233l, int i10, int i11) {
        this.f34959c = playlistEditFragment;
        this.f34960d = interfaceC21233l;
        this.f34958b = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f34959c;
        int i10 = this.f34958b;
        InterfaceC8529f interfaceC8529f = this.f34960d;
        int i11 = this.f34957a;
        InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
        ((Integer) obj2).getClass();
        switch (i11) {
            case 0:
                C9655Z.m14010b((C21353p0) obj3, (C1852h) interfaceC8529f, interfaceC25604n, C13017o.m16738m(i10 | 1));
                break;
            default:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj3;
                playlistEditFragment.m15523v1((InterfaceC21233l) interfaceC8529f, i10, interfaceC25604n, C13017o.m16738m(1));
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C9649X(C21353p0 c21353p0, C1852h c1852h, int i10) {
        this.f34959c = c21353p0;
        this.f34960d = c1852h;
        this.f34958b = i10;
    }
}
