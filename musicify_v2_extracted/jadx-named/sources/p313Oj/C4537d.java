package p313Oj;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p010Aa.C0107m;
import p196J4.RunnableC2800w;
import p292Nj.C4047D0;
import p292Nj.C4087Y;
import p292Nj.C4111l;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4090a0;
import p436Uj.C6890q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Oj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4537d extends AbstractC4538e {

    /* JADX INFO: renamed from: b */
    public final Handler f15380b;

    /* JADX INFO: renamed from: c */
    public final String f15381c;

    /* JADX INFO: renamed from: d */
    public final boolean f15382d;

    /* JADX INFO: renamed from: e */
    public final C4537d f15383e;

    public C4537d(Handler handler, String str, boolean z10) {
        this.f15380b = handler;
        this.f15381c = str;
        this.f15382d = z10;
        this.f15383e = z10 ? this : new C4537d(handler, str, true);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m6851A0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        C4130u0.m6261e(interfaceC18310e, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        C7858c c7858c = C4087Y.f13770a;
        ExecutorC7857b.f26834b.mo6124c0(interfaceC18310e, runnable);
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: c0 */
    public final void mo6124c0(InterfaceC18310e interfaceC18310e, Runnable runnable) {
        if (this.f15380b.post(runnable)) {
            return;
        }
        m6851A0(interfaceC18310e, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4537d)) {
            return false;
        }
        C4537d c4537d = (C4537d) obj;
        return c4537d.f15380b == this.f15380b && c4537d.f15382d == this.f15382d;
    }

    @Override // p313Oj.AbstractC4538e, p292Nj.InterfaceC4070P
    /* JADX INFO: renamed from: h */
    public final InterfaceC4090a0 mo6167h(long j10, final Runnable runnable, InterfaceC18310e interfaceC18310e) {
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f15380b.postDelayed(runnable, j10)) {
            return new InterfaceC4090a0() { // from class: Oj.c
                @Override // p292Nj.InterfaceC4090a0
                public final void dispose() {
                    this.f15378a.f15380b.removeCallbacks(runnable);
                }
            };
        }
        m6851A0(interfaceC18310e, runnable);
        return C4047D0.f13736a;
    }

    public final int hashCode() {
        return (this.f15382d ? 1231 : 1237) ^ System.identityHashCode(this.f15380b);
    }

    @Override // p292Nj.InterfaceC4070P
    /* JADX INFO: renamed from: n */
    public final void mo6173n(long j10, C4111l c4111l) {
        RunnableC2800w runnableC2800w = new RunnableC2800w(c4111l, 4, this);
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f15380b.postDelayed(runnableC2800w, j10)) {
            c4111l.m6247u(new C0107m(this, 1, runnableC2800w));
        } else {
            m6851A0(c4111l.f13815e, runnableC2800w);
        }
    }

    @Override // p292Nj.AbstractC4044C
    /* JADX INFO: renamed from: o0 */
    public final boolean mo6126o0(InterfaceC18310e interfaceC18310e) {
        return (this.f15382d && C19981l.m26521c(Looper.myLooper(), this.f15380b.getLooper())) ? false : true;
    }

    @Override // p313Oj.AbstractC4538e, p292Nj.AbstractC4044C
    public final String toString() {
        AbstractC4538e abstractC4538eMo6852z0;
        String string;
        C7858c c7858c = C4087Y.f13770a;
        AbstractC4538e abstractC4538e = C6890q.f23247a;
        if (this == abstractC4538e) {
            string = "Dispatchers.Main";
        } else {
            try {
                abstractC4538eMo6852z0 = abstractC4538e.mo6852z0();
            } catch (UnsupportedOperationException unused) {
                abstractC4538eMo6852z0 = null;
            }
            string = this == abstractC4538eMo6852z0 ? "Dispatchers.Main.immediate" : null;
        }
        if (string == null) {
            string = this.f15381c;
            if (string == null) {
                string = this.f15380b.toString();
            }
            if (this.f15382d) {
                return C0002c.m10d(string, ".immediate");
            }
        }
        return string;
    }

    @Override // p313Oj.AbstractC4538e
    /* JADX INFO: renamed from: z0 */
    public final AbstractC4538e mo6852z0() {
        return this.f15383e;
    }

    public C4537d(Handler handler) {
        this(handler, null, false);
    }
}
