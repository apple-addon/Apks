package X;

import W.C2641g;
import W.y0;
import W.z0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F implements W.L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2677d f25162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C f25163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z0 f25164c;

    public F(C2677d c2677d, C c10, z0 z0Var) {
        this.f25162a = c2677d;
        this.f25163b = c10;
        this.f25164c = z0Var;
    }

    @Override // W.L
    public final int b(Object obj) {
        return this.f25164c.b(obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        return kotlin.jvm.internal.l.c(this.f25163b, ((F) obj).f25163b);
    }

    @Override // W.L
    public final Object f(int i10) {
        Object objA = this.f25164c.a(i10);
        return objA == null ? this.f25163b.j(i10) : objA;
    }

    @Override // W.L
    public final int getItemCount() {
        return this.f25163b.i().f24646b;
    }

    @Override // W.L
    public final void h(final int i10, Object obj, InterfaceC6988n interfaceC6988n, final int i11) {
        final int i12;
        final Object obj2;
        C6994q c6994qI = interfaceC6988n.i(-1201380429);
        int i13 = (c6994qI.e(i10) ? 4 : 2) | i11 | (c6994qI.C(obj) ? 32 : 16) | (c6994qI.O(this) ? 256 : 128);
        if (c6994qI.s(i13 & 1, (i13 & BR.forceLyricsButtonEnabled) != 146)) {
            i12 = i10;
            obj2 = obj;
            E0.x.g(obj2, i12, this.f25162a.f25225C, H0.i.c(1142237095, true, new p308oi.p() { // from class: X.D
                @Override // p308oi.p
                public final Object invoke(Object obj3, Object obj4) {
                    InterfaceC6988n interfaceC6988n2 = (InterfaceC6988n) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                        y0 y0Var = this.f25157a.f25163b.f25156c;
                        int i14 = i10;
                        C2641g c2641gB = y0Var.b(i14);
                        int i15 = i14 - c2641gB.f24503a;
                        ((C2691s) c2641gB.f24505c).f25335b.invoke(L.f25199a, Integer.valueOf(i15), interfaceC6988n2, 0);
                    } else {
                        interfaceC6988n2.I();
                    }
                    return Unit.f62964a;
                }
            }, c6994qI), c6994qI, ((i13 >> 3) & 14) | 3072 | ((i13 << 3) & 112));
        } else {
            i12 = i10;
            obj2 = obj;
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i12, obj2, i11) { // from class: X.E

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f25160b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Object f25161c;

                @Override // p308oi.p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    int i14 = this.f25160b;
                    Object obj5 = this.f25161c;
                    this.f25159a.h(i14, obj5, (InterfaceC6988n) obj3, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final int hashCode() {
        return this.f25163b.hashCode();
    }
}
