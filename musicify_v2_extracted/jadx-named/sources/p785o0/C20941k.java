package p785o0;

import p116F7.C1320c;
import p419U0.C6543c;
import p558b0.InterfaceC9700m1;
import p757m1.InterfaceC20458A;
import p807p0.C21323a0;
import p807p0.InterfaceC21301E;
import p807p0.InterfaceC21321Z;

/* JADX INFO: renamed from: o0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20941k implements InterfaceC9700m1 {

    /* JADX INFO: renamed from: a */
    public long f68045a = 0;

    /* JADX INFO: renamed from: b */
    public long f68046b = 0;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C1320c f68047c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC21321Z f68048d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ long f68049e;

    public C20941k(C1320c c1320c, InterfaceC21321Z interfaceC21321Z, long j10) {
        this.f68047c = c1320c;
        this.f68048d = interfaceC21321Z;
        this.f68049e = j10;
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: a */
    public final void mo14030a() {
        long j10 = this.f68049e;
        InterfaceC21321Z interfaceC21321Z = this.f68048d;
        if (C21323a0.m28082a(interfaceC21321Z, j10)) {
            interfaceC21321Z.m28081i();
        }
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: c */
    public final void mo14032c(long j10, InterfaceC21301E interfaceC21301E) {
        InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f68047c.invoke();
        InterfaceC21321Z interfaceC21321Z = this.f68048d;
        if (interfaceC20458A != null) {
            if (!interfaceC20458A.mo26998b()) {
                return;
            }
            interfaceC21321Z.m28074b();
            this.f68045a = j10;
        }
        if (C21323a0.m28082a(interfaceC21321Z, this.f68049e)) {
            this.f68046b = 0L;
        }
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: e */
    public final void mo14034e(long j10) {
        InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f68047c.invoke();
        if (interfaceC20458A == null || !interfaceC20458A.mo26998b()) {
            return;
        }
        InterfaceC21321Z interfaceC21321Z = this.f68048d;
        if (C21323a0.m28082a(interfaceC21321Z, this.f68049e)) {
            long jM8816f = C6543c.m8816f(this.f68046b, j10);
            this.f68046b = jM8816f;
            long jM8816f2 = C6543c.m8816f(this.f68045a, jM8816f);
            if (interfaceC21321Z.m28080h()) {
                this.f68045a = jM8816f2;
                this.f68046b = 0L;
            }
        }
    }

    @Override // p558b0.InterfaceC9700m1
    public final void onCancel() {
        long j10 = this.f68049e;
        InterfaceC21321Z interfaceC21321Z = this.f68048d;
        if (C21323a0.m28082a(interfaceC21321Z, j10)) {
            interfaceC21321Z.m28081i();
        }
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: b */
    public final void mo14031b() {
    }

    @Override // p558b0.InterfaceC9700m1
    /* JADX INFO: renamed from: d */
    public final void mo14033d() {
    }
}
