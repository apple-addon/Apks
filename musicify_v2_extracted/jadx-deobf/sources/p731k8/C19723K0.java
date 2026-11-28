package p731k8;

import ai.InterfaceC8529f;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Set;
import kotlin.Unit;
import p151H0.C1852h;
import p282N8.InterfaceC3945q;
import p377S.InterfaceC5631t1;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p822q0.C21840z0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C19723K0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f63642a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f63643b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f63644c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f63645d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f63646e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC8529f f63647f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ Object f63648g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC8529f f63649h;

    public /* synthetic */ C19723K0(int i10, C1852h c1852h, C1852h c1852h2, C1852h c1852h3, C1852h c1852h4, InterfaceC5631t1 interfaceC5631t1, C1852h c1852h5, int i11) {
        this.f63643b = i10;
        this.f63644c = c1852h;
        this.f63645d = c1852h2;
        this.f63646e = c1852h3;
        this.f63647f = c1852h4;
        this.f63648g = interfaceC5631t1;
        this.f63649h = c1852h5;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f63642a) {
            case 0:
                ((Integer) obj2).intValue();
                C19729M0.m26283b((InterfaceC3945q) this.f63644c, (Set) this.f63645d, (MediaEntity[]) this.f63646e, (InterfaceC21233l) this.f63647f, (InterfaceC21222a) this.f63648g, (InterfaceC21222a) this.f63649h, (InterfaceC25604n) obj, C13017o.m16738m(this.f63643b | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(24577);
                C1852h c1852h = (C1852h) this.f63645d;
                C1852h c1852h2 = (C1852h) this.f63646e;
                C1852h c1852h3 = (C1852h) this.f63647f;
                InterfaceC5631t1 interfaceC5631t1 = (InterfaceC5631t1) this.f63648g;
                C1852h c1852h4 = (C1852h) this.f63649h;
                C21840z0.m28504c(this.f63643b, (C1852h) this.f63644c, c1852h, c1852h2, c1852h3, interfaceC5631t1, c1852h4, (InterfaceC25604n) obj, iM16738m);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C19723K0(InterfaceC3945q interfaceC3945q, Set set, MediaEntity[] mediaEntityArr, InterfaceC21233l interfaceC21233l, InterfaceC21222a interfaceC21222a, InterfaceC21222a interfaceC21222a2, int i10) {
        this.f63644c = interfaceC3945q;
        this.f63645d = set;
        this.f63646e = mediaEntityArr;
        this.f63647f = interfaceC21233l;
        this.f63648g = interfaceC21222a;
        this.f63649h = interfaceC21222a2;
        this.f63643b = i10;
    }
}
