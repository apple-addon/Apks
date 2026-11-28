package fk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s0 extends fk.d0<p020ai.y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f58351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58352b;

    @Override // fk.d0
    public final p020ai.y a() {
            r1 = this;
            int[] r0 = r1.f58351a
            int r1 = r1.f58352b
            int[] r1 = java.util.Arrays.copyOf(r0, r1)
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            ai.y r0 = new ai.y
            r0.<init>(r1)
            return r0
    }

    @Override // fk.d0
    public final void b(int r3) {
            r2 = this;
            int[] r0 = r2.f58351a
            int r1 = r0.length
            if (r1 >= r3) goto L16
            int r1 = r0.length
            int r1 = r1 * 2
            if (r3 >= r1) goto Lb
            r3 = r1
        Lb:
            int[] r3 = java.util.Arrays.copyOf(r0, r3)
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.l.f(r3, r0)
            r2.f58351a = r3
        L16:
            return
    }

    @Override // fk.d0
    public final int d() {
            r0 = this;
            int r0 = r0.f58352b
            return r0
    }
}
