package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f54147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q3 f54148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r3 f54149c = new r3();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f54150d;

    public final void a(Object obj) {
        this.f54150d = true;
        q3 q3Var = this.f54148b;
        if (q3Var != null) {
            p3 p3Var = q3Var.f54163b;
            p3Var.getClass();
            if (obj == null) {
                obj = m3.f54141g;
            }
            if (m3.f54140f.d(p3Var, null, obj)) {
                m3.b(p3Var);
                this.f54147a = null;
                this.f54148b = null;
                this.f54149c = null;
            }
        }
    }

    public final void finalize() {
        r3 r3Var;
        q3 q3Var = this.f54148b;
        if (q3Var != null) {
            p3 p3Var = q3Var.f54163b;
            if (!p3Var.isDone()) {
                if (m3.f54140f.d(p3Var, null, new C4742a1(new o3("The completer object was garbage collected - this future would otherwise never complete. The tag was: ".concat(String.valueOf(this.f54147a)))))) {
                    m3.b(p3Var);
                }
            }
        }
        if (this.f54150d || (r3Var = this.f54149c) == null) {
            return;
        }
        r3Var.g(null);
    }
}
