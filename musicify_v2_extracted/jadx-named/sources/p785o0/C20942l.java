package p785o0;

import p116F7.C1320c;
import p757m1.InterfaceC20458A;
import p807p0.C21323a0;
import p807p0.InterfaceC21301E;
import p807p0.InterfaceC21321Z;
import p807p0.InterfaceC21354q;

/* JADX INFO: renamed from: o0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20942l implements InterfaceC21354q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C1320c f68050a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21321Z f68051b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f68052c;

    public C20942l(C1320c c1320c, InterfaceC21321Z interfaceC21321Z, long j10) {
        this.f68050a = c1320c;
        this.f68051b = interfaceC21321Z;
        this.f68052c = j10;
    }

    @Override // p807p0.InterfaceC21354q
    /* JADX INFO: renamed from: a */
    public final void mo26985a() {
        this.f68051b.m28081i();
    }

    @Override // p807p0.InterfaceC21354q
    /* JADX INFO: renamed from: b */
    public final boolean mo26986b(long j10) {
        InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f68050a.invoke();
        if (interfaceC20458A == null) {
            return true;
        }
        if (!interfaceC20458A.mo26998b()) {
            return false;
        }
        InterfaceC21321Z interfaceC21321Z = this.f68051b;
        if (!C21323a0.m28082a(interfaceC21321Z, this.f68052c)) {
            return false;
        }
        interfaceC21321Z.m28080h();
        return true;
    }

    @Override // p807p0.InterfaceC21354q
    /* JADX INFO: renamed from: c */
    public final boolean mo26987c(long j10, InterfaceC21301E interfaceC21301E, int i10) {
        InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f68050a.invoke();
        if (interfaceC20458A == null || !interfaceC20458A.mo26998b()) {
            return false;
        }
        InterfaceC21321Z interfaceC21321Z = this.f68051b;
        interfaceC21321Z.m28074b();
        return C21323a0.m28082a(interfaceC21321Z, this.f68052c);
    }

    @Override // p807p0.InterfaceC21354q
    /* JADX INFO: renamed from: d */
    public final boolean mo26988d(long j10, InterfaceC21301E interfaceC21301E) {
        InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f68050a.invoke();
        if (interfaceC20458A == null) {
            return true;
        }
        if (!interfaceC20458A.mo26998b()) {
            return false;
        }
        InterfaceC21321Z interfaceC21321Z = this.f68051b;
        if (!C21323a0.m28082a(interfaceC21321Z, this.f68052c)) {
            return false;
        }
        interfaceC21321Z.m28080h();
        return true;
    }

    @Override // p807p0.InterfaceC21354q
    /* JADX INFO: renamed from: e */
    public final boolean mo26989e(long j10) {
        InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f68050a.invoke();
        if (interfaceC20458A == null || !interfaceC20458A.mo26998b()) {
            return false;
        }
        InterfaceC21321Z interfaceC21321Z = this.f68051b;
        interfaceC21321Z.m28080h();
        return C21323a0.m28082a(interfaceC21321Z, this.f68052c);
    }
}
