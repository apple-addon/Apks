package Rh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object[] f18297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.Object[] f18298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18299c;

    public a() {
            r1 = this;
            r1.<init>()
            r0 = 5
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1.f18297a = r0
            r1.f18298b = r0
            return
    }

    public final void a(T r4) {
            r3 = this;
            int r0 = r3.f18299c
            r1 = 4
            if (r0 != r1) goto Lf
            r0 = 5
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Object[] r2 = r3.f18298b
            r2[r1] = r0
            r3.f18298b = r0
            r0 = 0
        Lf:
            java.lang.Object[] r1 = r3.f18298b
            r1[r0] = r4
            int r0 = r0 + 1
            r3.f18299c = r0
            return
    }
}
