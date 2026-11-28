package Xe;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends android.util.Property<android.widget.ImageView, android.graphics.Matrix> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.Matrix f26363a;

    public f() {
            r2 = this;
            java.lang.Class<android.graphics.Matrix> r0 = android.graphics.Matrix.class
            java.lang.String r1 = "imageMatrixProperty"
            r2.<init>(r0, r1)
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            r2.f26363a = r0
            return
    }

    @Override // android.util.Property
    public final android.graphics.Matrix get(android.widget.ImageView r1) {
            r0 = this;
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            android.graphics.Matrix r0 = r0.f26363a
            android.graphics.Matrix r1 = r1.getImageMatrix()
            r0.set(r1)
            return r0
    }

    @Override // android.util.Property
    public final void set(android.widget.ImageView r1, android.graphics.Matrix r2) {
            r0 = this;
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            android.graphics.Matrix r2 = (android.graphics.Matrix) r2
            r1.setImageMatrix(r2)
            return
    }
}
