package Rc;

/* JADX INFO: renamed from: Rc.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1882b implements Ic.l, com.google.android.gms.internal.measurement.L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f17101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f17102b;

    public C1882b(java.lang.Object r1) {
            r0 = this;
            r0.<init>()
            r0.f17101a = r1
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r0.f17102b = r1
            return
    }

    public /* synthetic */ C1882b(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f17101a = r1
            r0.f17102b = r2
            r0.<init>()
            return
    }

    @Override // com.google.android.gms.internal.measurement.L
    public com.google.android.gms.internal.measurement.C4646m2 a(com.google.android.gms.internal.measurement.InterfaceC4671q r2) {
            r1 = this;
            java.lang.Object r0 = r1.f17102b
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r1.f17101a
            com.google.android.gms.internal.measurement.m2 r1 = (com.google.android.gms.internal.measurement.C4646m2) r1
            r1.e(r0, r2)
            return r1
    }

    @Override // Ic.l
    public Ic.c b(Ic.i r1) {
            r0 = this;
            Ic.c r0 = Ic.c.TRANSFORMED
            return r0
    }

    @Override // Ic.d
    public boolean c(java.lang.Object r3, java.io.File r4, Ic.i r5) {
            r2 = this;
            Kc.v r3 = (Kc.v) r3
            Rc.e r0 = new Rc.e
            java.lang.Object r3 = r3.get()
            android.graphics.drawable.BitmapDrawable r3 = (android.graphics.drawable.BitmapDrawable) r3
            android.graphics.Bitmap r3 = r3.getBitmap()
            java.lang.Object r1 = r2.f17101a
            Lc.b r1 = (Lc.b) r1
            r0.<init>(r1, r3)
            java.lang.Object r2 = r2.f17102b
            Rc.c r2 = (Rc.C1883c) r2
            boolean r2 = r2.c(r0, r4, r5)
            return r2
    }
}
