package p024b0;

import E1.B;
import E1.L;
import Nj.K;
import O0.h;
import O0.i;
import O1.c;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Set;
import kotlin.Unit;
import p221k8.M0;
import p252m1.A;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p311p0.p0;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: renamed from: b0.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3020l0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34588a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f34589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f34590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f34591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f34592e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f34593f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f34594g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f34595h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f34596j;

    public /* synthetic */ C3020l0(String str, boolean z10, Set set, l lVar, MediaEntity[] mediaEntityArr, a aVar, a aVar2, int i10) {
        this.f34592e = str;
        this.f34589b = z10;
        this.f34593f = set;
        this.f34590c = lVar;
        this.f34594g = mediaEntityArr;
        this.f34595h = aVar;
        this.f34596j = aVar2;
        this.f34591d = i10;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00dd  */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        boolean z10;
        switch (this.f34588a) {
            case 0:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (interfaceC6988n.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    U0 u9 = (U0) this.f34593f;
                    C3052w0 c3052w0 = new C3052w0(u9, this.f34590c, (L) this.f34594g, (B) this.f34595h, (c) this.f34596j, this.f34591d);
                    i.a aVar = i.a.f14365a;
                    int iHashCode = Long.hashCode(interfaceC6988n.m());
                    J0 j0Q = interfaceC6988n.q();
                    i iVarC = h.c(aVar, interfaceC6988n);
                    InterfaceC5563g.f66765I.getClass();
                    E.a aVar2 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n.k() == null) {
                        K.g();
                        throw null;
                    }
                    interfaceC6988n.G();
                    if (interfaceC6988n.g()) {
                        interfaceC6988n.H(aVar2);
                    } else {
                        interfaceC6988n.r();
                    }
                    H1.c(c3052w0, InterfaceC5563g.a.f66771f, interfaceC6988n);
                    H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n);
                    H1.a(interfaceC6988n, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                    H1.b(interfaceC6988n, InterfaceC5563g.a.f66773h);
                    H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n);
                    interfaceC6988n.u();
                    G0 g0A = u9.a();
                    G0 g10 = G0.None;
                    boolean z11 = this.f34589b;
                    if (g0A != g10 && u9.c() != null) {
                        A aC = u9.c();
                        kotlin.jvm.internal.l.d(aC);
                        z10 = aC.b() && z11;
                    }
                    p0 p0Var = (p0) this.f34592e;
                    B0.c(p0Var, z10, interfaceC6988n, 0);
                    if (u9.a() == G0.Cursor && z11) {
                        interfaceC6988n.P(-714666198);
                        B0.d(p0Var, interfaceC6988n, 0);
                    } else {
                        interfaceC6988n.P(-747377894);
                    }
                    interfaceC6988n.J();
                } else {
                    interfaceC6988n.I();
                }
                return Unit.f62964a;
            default:
                ((Integer) obj2).intValue();
                M0.a((String) this.f34592e, this.f34589b, (Set) this.f34593f, this.f34590c, (MediaEntity[]) this.f34594g, (a) this.f34595h, (a) this.f34596j, (InterfaceC6988n) obj, o.m(this.f34591d | 1));
                return Unit.f62964a;
        }
    }

    public /* synthetic */ C3020l0(p0 p0Var, U0 u9, boolean z10, l lVar, L l, B b10, c cVar, int i10) {
        this.f34592e = p0Var;
        this.f34593f = u9;
        this.f34589b = z10;
        this.f34590c = lVar;
        this.f34594g = l;
        this.f34595h = b10;
        this.f34596j = cVar;
        this.f34591d = i10;
    }
}
