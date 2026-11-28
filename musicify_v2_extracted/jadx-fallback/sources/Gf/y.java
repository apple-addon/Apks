package Gf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class y extends Gf.r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.widget.EditText f5495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Gf.x f5496g;

    public y(com.google.android.material.textfield.a r2, int r3) {
            r1 = this;
            r1.<init>(r2)
            r2 = 2131231786(0x7f08042a, float:1.8079663E38)
            r1.f5494e = r2
            Gf.x r2 = new Gf.x
            r0 = 0
            r2.<init>(r1, r0)
            r1.f5496g = r2
            if (r3 == 0) goto L14
            r1.f5494e = r3
        L14:
            return
    }

    @Override // Gf.r
    public final void b() {
            r0 = this;
            r0.q()
            return
    }

    @Override // Gf.r
    public final int c() {
            r0 = this;
            r0 = 2132019121(0x7f1407b1, float:1.9676568E38)
            return r0
    }

    @Override // Gf.r
    public final int d() {
            r0 = this;
            int r0 = r0.f5494e
            return r0
    }

    @Override // Gf.r
    public final android.view.View.OnClickListener f() {
            r0 = this;
            Gf.x r0 = r0.f5496g
            return r0
    }

    @Override // Gf.r
    public final boolean k() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // Gf.r
    public final boolean l() {
            r1 = this;
            android.widget.EditText r1 = r1.f5495f
            r0 = 1
            if (r1 == 0) goto Lf
            android.text.method.TransformationMethod r1 = r1.getTransformationMethod()
            boolean r1 = r1 instanceof android.text.method.PasswordTransformationMethod
            if (r1 == 0) goto Lf
            r1 = r0
            goto L10
        Lf:
            r1 = 0
        L10:
            r1 = r1 ^ r0
            return r1
    }

    @Override // Gf.r
    public final void m(android.widget.EditText r1) {
            r0 = this;
            r0.f5495f = r1
            r0.q()
            return
    }

    @Override // Gf.r
    public final void r() {
            r3 = this;
            android.widget.EditText r0 = r3.f5495f
            if (r0 == 0) goto L2d
            int r1 = r0.getInputType()
            r2 = 16
            if (r1 == r2) goto L24
            int r1 = r0.getInputType()
            r2 = 128(0x80, float:1.8E-43)
            if (r1 == r2) goto L24
            int r1 = r0.getInputType()
            r2 = 144(0x90, float:2.02E-43)
            if (r1 == r2) goto L24
            int r0 = r0.getInputType()
            r1 = 224(0xe0, float:3.14E-43)
            if (r0 != r1) goto L2d
        L24:
            android.widget.EditText r3 = r3.f5495f
            android.text.method.PasswordTransformationMethod r0 = android.text.method.PasswordTransformationMethod.getInstance()
            r3.setTransformationMethod(r0)
        L2d:
            return
    }

    @Override // Gf.r
    public final void s() {
            r1 = this;
            android.widget.EditText r1 = r1.f5495f
            if (r1 == 0) goto Lb
            android.text.method.PasswordTransformationMethod r0 = android.text.method.PasswordTransformationMethod.getInstance()
            r1.setTransformationMethod(r0)
        Lb:
            return
    }
}
