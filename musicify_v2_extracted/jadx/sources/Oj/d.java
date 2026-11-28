package Oj;

import Aa.m;
import J4.RunnableC1478w;
import Nj.C1709l;
import Nj.C1727u0;
import Nj.D0;
import Nj.InterfaceC1688a0;
import Nj.Y;
import Uj.q;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f15191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f15192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f15193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f15194e;

    public d(Handler handler, String str, boolean z10) {
        this.f15191b = handler;
        this.f15192c = str;
        this.f15193d = z10;
        this.f15194e = z10 ? this : new d(handler, str, true);
    }

    public final void A0(p108ei.e eVar, Runnable runnable) {
        C1727u0.e(eVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        Xj.c cVar = Y.f13596a;
        Xj.b.f26480b.c0(eVar, runnable);
    }

    @Override // Nj.C
    public final void c0(p108ei.e eVar, Runnable runnable) {
        if (this.f15191b.post(runnable)) {
            return;
        }
        A0(eVar, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.f15191b == this.f15191b && dVar.f15193d == this.f15193d;
    }

    @Override // Oj.e, Nj.P
    public final InterfaceC1688a0 h(long j10, final Runnable runnable, p108ei.e eVar) {
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f15191b.postDelayed(runnable, j10)) {
            return new InterfaceC1688a0() { // from class: Oj.c
                @Override // Nj.InterfaceC1688a0
                public final void dispose() {
                    this.f15189a.f15191b.removeCallbacks(runnable);
                }
            };
        }
        A0(eVar, runnable);
        return D0.f13562a;
    }

    public final int hashCode() {
        return (this.f15193d ? 1231 : 1237) ^ System.identityHashCode(this.f15191b);
    }

    @Override // Nj.P
    public final void n(long j10, C1709l c1709l) {
        RunnableC1478w runnableC1478w = new RunnableC1478w(c1709l, 4, this);
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f15191b.postDelayed(runnableC1478w, j10)) {
            c1709l.u(new m(this, 1, runnableC1478w));
        } else {
            A0(c1709l.f13641e, runnableC1478w);
        }
    }

    @Override // Nj.C
    public final boolean o0(p108ei.e eVar) {
        return (this.f15193d && l.c(Looper.myLooper(), this.f15191b.getLooper())) ? false : true;
    }

    @Override // Oj.e, Nj.C
    public final String toString() {
        e eVarZ0;
        String string;
        Xj.c cVar = Y.f13596a;
        e eVar = q.f22955a;
        if (this == eVar) {
            string = "Dispatchers.Main";
        } else {
            try {
                eVarZ0 = eVar.z0();
            } catch (UnsupportedOperationException unused) {
                eVarZ0 = null;
            }
            string = this == eVarZ0 ? "Dispatchers.Main.immediate" : null;
        }
        if (string == null) {
            string = this.f15192c;
            if (string == null) {
                string = this.f15191b.toString();
            }
            if (this.f15193d) {
                return A.c.d(string, ".immediate");
            }
        }
        return string;
    }

    @Override // Oj.e
    public final e z0() {
        return this.f15194e;
    }

    public d(Handler handler) {
        this(handler, null, false);
    }
}
