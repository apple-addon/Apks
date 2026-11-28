package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17471n3 {

    /* JADX INFO: renamed from: a */
    public Object f55592a;

    /* JADX INFO: renamed from: b */
    public C17486q3 f55593b;

    /* JADX INFO: renamed from: c */
    public C17491r3 f55594c = new C17491r3();

    /* JADX INFO: renamed from: d */
    public boolean f55595d;

    /* JADX INFO: renamed from: a */
    public final void m22122a(Object obj) {
        this.f55595d = true;
        C17486q3 c17486q3 = this.f55593b;
        if (c17486q3 != null) {
            C17481p3 c17481p3 = c17486q3.f55608b;
            c17481p3.getClass();
            if (obj == null) {
                obj = C17466m3.f55586g;
            }
            if (C17466m3.f55585f.mo22030d(c17481p3, null, obj)) {
                C17466m3.m22116b(c17481p3);
                this.f55592a = null;
                this.f55593b = null;
                this.f55594c = null;
            }
        }
    }

    public final void finalize() {
        C17491r3 c17491r3;
        C17486q3 c17486q3 = this.f55593b;
        if (c17486q3 != null) {
            C17481p3 c17481p3 = c17486q3.f55608b;
            if (!c17481p3.isDone()) {
                if (C17466m3.f55585f.mo22030d(c17481p3, null, new C17404a1(new C17476o3("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.f55592a)))))) {
                    C17466m3.m22116b(c17481p3);
                }
            }
        }
        if (this.f55595d || (c17491r3 = this.f55594c) == null) {
            return;
        }
        c17491r3.m22152g(null);
    }
}
