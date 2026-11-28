package p172i0;

import C4.f;
import H0.h;
import K.O0;
import K.Q0;
import K.R0;
import Nj.H;
import Pj.k;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p090e0.g;
import p150gi.i;
import p252m1.A;
import p506z0.C0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f59393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Q0 f59394b = new Q0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0 f59395c = f.h(null);

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f59396a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Pj.c f59397b = k.a(0, 7, null);

        public a(h hVar) {
            this.f59396a = hVar;
        }

        @Override // p090e0.g
        public final void close() {
            this.f59397b.e(Unit.f62964a);
        }
    }

    public c(h hVar) {
        this.f59393a = hVar;
    }

    @Override // p172i0.i
    public final Object a(h hVar, i iVar) {
        d dVar = new d(this, new a(hVar), null);
        O0 o10 = O0.Default;
        Q0 q2 = this.f59394b;
        q2.getClass();
        Object objE = H.e(new R0(o10, q2, dVar, null), iVar);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b(p308oi.a<? extends A> aVar, InterfaceC6988n interfaceC6988n, int i10) {
        p308oi.a<? extends A> aVar2;
        C6994q c6994qI = interfaceC6988n.i(723898654);
        int i11 = (c6994qI.O(this) ? 32 : 16) | i10;
        if (c6994qI.s(i11 & 1, (i11 & 19) != 18)) {
            a aVar3 = (a) this.f59395c.getValue();
            if (aVar3 == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p172i0.a(this, aVar, i10, 0);
                    return;
                }
                return;
            }
            aVar2 = aVar;
            this.f59393a.k(aVar3, aVar3.f59396a, aVar2, c6994qI, Integer.valueOf(BR.showDescription));
        } else {
            aVar2 = aVar;
            c6994qI.I();
        }
        S0 s0A1 = c6994qI.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new b(i10, 0, this, aVar2);
        }
    }
}
