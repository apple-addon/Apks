package U;

import F.C1102j;
import W.C2641g;
import W.z0;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: U.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2416p implements InterfaceC2413m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L f21677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2411k f21678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2405e f21679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z0 f21680d;

    public C2416p(L l, C2411k c2411k, C2405e c2405e, z0 z0Var) {
        this.f21677a = l;
        this.f21678b = c2411k;
        this.f21679c = c2405e;
        this.f21680d = z0Var;
    }

    @Override // U.InterfaceC2413m
    public final W.N a() {
        return this.f21680d;
    }

    @Override // W.L
    public final int b(Object obj) {
        return this.f21680d.b(obj);
    }

    @Override // U.InterfaceC2413m
    public final F.A c() {
        F.A a10 = this.f21678b.f21670b;
        return a10 != null ? a10 : C1102j.f3638a;
    }

    @Override // W.L
    public final Object d(int i10) {
        C2641g c2641gB = this.f21678b.i().b(i10);
        return c2641gB.f24505c.getType().invoke(Integer.valueOf(i10 - c2641gB.f24503a));
    }

    @Override // U.InterfaceC2413m
    public final C2405e e() {
        return this.f21679c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2416p)) {
            return false;
        }
        return kotlin.jvm.internal.l.c(this.f21678b, ((C2416p) obj).f21678b);
    }

    @Override // W.L
    public final Object f(int i10) {
        Object objA = this.f21680d.a(i10);
        return objA == null ? this.f21678b.j(i10) : objA;
    }

    @Override // W.L
    public final int getItemCount() {
        return this.f21678b.i().f24646b;
    }

    @Override // W.L
    public final void h(int i10, Object obj, InterfaceC6988n interfaceC6988n, final int i11) {
        final int i12;
        final Object obj2;
        C6994q c6994qI = interfaceC6988n.i(-462424778);
        int i13 = (c6994qI.e(i10) ? 4 : 2) | i11 | (c6994qI.C(obj) ? 32 : 16) | (c6994qI.O(this) ? 256 : 128);
        if (c6994qI.s(i13 & 1, (i13 & BR.forceLyricsButtonEnabled) != 146)) {
            i12 = i10;
            obj2 = obj;
            E0.x.g(obj2, i12, this.f21677a.f21619r, H0.i.c(-824725566, true, new C2414n(i10, 0, this), c6994qI), c6994qI, ((i13 >> 3) & 14) | 3072 | ((i13 << 3) & 112));
        } else {
            i12 = i10;
            obj2 = obj;
            c6994qI.I();
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i12, obj2, i11) { // from class: U.o

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f21675b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ Object f21676c;

                @Override // p308oi.p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    int i14 = this.f21675b;
                    Object obj5 = this.f21676c;
                    this.f21674a.h(i14, obj5, (InterfaceC6988n) obj3, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public final int hashCode() {
        return this.f21678b.hashCode();
    }
}
