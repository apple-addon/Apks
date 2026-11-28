package p146ge;

import Re.Q1;
import com.google.android.gms.internal.cast.HandlerC4496s0;
import java.util.concurrent.atomic.AtomicReference;
import p038be.C3115d;
import p283ne.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class I extends AbstractBinderC5002k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f58739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HandlerC4496s0 f58740g;

    public I(J j10) {
        this.f58739f = new AtomicReference(j10);
        this.f58740g = new HandlerC4496s0(j10.f65952d);
    }

    @Override // p146ge.l
    public final void A0(C4994c c4994c) {
        J j10 = (J) this.f58739f.get();
        if (j10 == null) {
            return;
        }
        J.f58742y0.a("onApplicationStatusChanged", new Object[0]);
        this.f58740g.post(new G(this, j10, c4994c));
    }

    @Override // p146ge.l
    public final void D3(long j10) {
        J j11 = (J) this.f58739f.get();
        if (j11 == null) {
            return;
        }
        j11.J(0, j10);
    }

    @Override // p146ge.l
    public final void I0() {
        J.f58742y0.a("Deprecated callback: \"onStatusreceived\"", new Object[0]);
    }

    @Override // p146ge.l
    public final void N1(int i10) {
        if (((J) this.f58739f.get()) == null) {
            return;
        }
        synchronized (J.f58741A0) {
        }
    }

    @Override // p146ge.l
    public final void Q1(C3115d c3115d, String str, String str2, boolean z10) {
        J j10 = (J) this.f58739f.get();
        if (j10 == null) {
            return;
        }
        j10.f58744f0 = c3115d;
        j10.f58759u0 = c3115d.f35977a;
        j10.f58760v0 = str2;
        j10.f58751m0 = str;
        synchronized (J.f58743z0) {
        }
    }

    @Override // p146ge.l
    public final void T(String str, byte[] bArr) {
        if (((J) this.f58739f.get()) == null) {
            return;
        }
        C4993b c4993b = J.f58742y0;
        J.f58742y0.a("IGNORING: Receive (type=binary, ns=%s) <%d bytes>", str, Integer.valueOf(bArr.length));
    }

    @Override // p146ge.l
    public final void l3(int i10, long j10) {
        J j11 = (J) this.f58739f.get();
        if (j11 == null) {
            return;
        }
        j11.J(i10, j10);
    }

    @Override // p146ge.l
    public final void m(int i10) {
        if (((J) this.f58739f.get()) == null) {
            return;
        }
        synchronized (J.f58743z0) {
        }
    }

    @Override // p146ge.l
    public final void m0(int i10) {
        J j10 = null;
        J j11 = (J) this.f58739f.getAndSet(null);
        if (j11 != null) {
            j11.f58757s0 = -1;
            j11.f58758t0 = -1;
            j11.f58744f0 = null;
            j11.f58751m0 = null;
            j11.f58755q0 = 0.0d;
            j11.I();
            j11.f58752n0 = false;
            j11.f58756r0 = null;
            j10 = j11;
        }
        if (j10 == null) {
            return;
        }
        J.f58742y0.a("ICastDeviceControllerListener.onDisconnected: %d", Integer.valueOf(i10));
        if (i10 != 0) {
            int i11 = j10.f65949a0.get();
            Q q2 = j10.f65955g;
            q2.sendMessage(q2.obtainMessage(6, i11, 2));
        }
    }

    @Override // p146ge.l
    public final void m2(String str, String str2) {
        J j10 = (J) this.f58739f.get();
        if (j10 == null) {
            return;
        }
        J.f58742y0.a("Receive (type=text, ns=%s) %s", str, str2);
        this.f58740g.post(new H(this, j10, str, str2));
    }

    @Override // p146ge.l
    public final void q(int i10) {
        J j10 = (J) this.f58739f.get();
        if (j10 == null) {
            return;
        }
        j10.f58759u0 = null;
        j10.f58760v0 = null;
        synchronized (J.f58741A0) {
        }
        if (j10.f58746h0 != null) {
            this.f58740g.post(new F(this, j10, i10));
        }
    }

    @Override // p146ge.l
    public final void t0(C4997f c4997f) {
        J j10 = (J) this.f58739f.get();
        if (j10 == null) {
            return;
        }
        J.f58742y0.a("onDeviceStatusChanged", new Object[0]);
        this.f58740g.post(new Q1(this, j10, c4997f));
    }

    @Override // p146ge.l
    public final void z1(int i10) {
        if (((J) this.f58739f.get()) == null) {
            return;
        }
        synchronized (J.f58741A0) {
        }
    }

    @Override // p146ge.l
    public final void C0(int i10) {
    }

    @Override // p146ge.l
    public final void p(int i10) {
    }
}
