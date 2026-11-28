package R8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends java.lang.RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R8.a f16958a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Integer f16959b;

    public b(R8.a r3, java.lang.String r4, java.lang.Integer r5, java.lang.Exception r6, int r7) {
            r2 = this;
            r0 = r7 & 4
            r1 = 0
            if (r0 == 0) goto L6
            r5 = r1
        L6:
            r7 = r7 & 8
            if (r7 == 0) goto Lb
            r6 = r1
        Lb:
            java.lang.String r7 = "error"
            kotlin.jvm.internal.l.g(r3, r7)
            r2.<init>(r4, r6)
            r2.f16958a = r3
            r2.f16959b = r5
            return
    }

    @Override // java.lang.Throwable
    public final java.lang.String toString() {
            r2 = this;
            java.lang.String r0 = super.toString()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " code="
            r1.append(r0)
            java.lang.Integer r2 = r2.f16959b
            r1.append(r2)
            java.lang.String r2 = r1.toString()
            return r2
    }
}
