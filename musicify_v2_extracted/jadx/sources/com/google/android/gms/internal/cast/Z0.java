package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Z0 implements Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4354a1 f53044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile Y0 f53045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f53046c;

    public Z0() {
        C4371c2 c4371c2 = C4371c2.f53093b;
        this.f53044a = new C4354a1();
        this.f53045b = c4371c2;
    }

    @Override // com.google.android.gms.internal.cast.Y0
    public final Object a() {
        Y0 y10 = this.f53045b;
        B2 b10 = B2.f52871b;
        if (y10 != b10) {
            synchronized (this.f53044a) {
                try {
                    if (this.f53045b != b10) {
                        Object objA = this.f53045b.a();
                        this.f53046c = objA;
                        this.f53045b = b10;
                        return objA;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f53046c;
    }

    public final String toString() {
        Object objC = this.f53045b;
        if (objC == B2.f52871b) {
            String strValueOf = String.valueOf(this.f53046c);
            objC = F9.k.c(new StringBuilder(strValueOf.length() + 25), "<supplier that returned ", strValueOf, ">");
        }
        String strValueOf2 = String.valueOf(objC);
        return F9.k.c(new StringBuilder(strValueOf2.length() + 19), "Suppliers.memoize(", strValueOf2, ")");
    }
}
