package p170I;

import p740l0.C20001C0;

/* JADX INFO: renamed from: I.l1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2127l1 implements InterfaceC2149t {

    /* JADX INFO: renamed from: a */
    public final Object f6861a;

    public C2127l1(C20001C0 c20001c0) {
        this.f6861a = c20001c0;
    }

    @Override // p170I.InterfaceC2149t
    public InterfaceC2051F get(int i10) {
        return (C2057I) this.f6861a;
    }

    public C2127l1(float f10, float f11) {
        this.f6861a = new C2057I(f10, f11, 0.01f);
    }
}
