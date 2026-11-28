package p253m2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f implements p506z0.InterfaceC6968f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f65055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.io.Serializable f65056b;

    public f(int r1, int r2) {
            r0 = this;
            r0.<init>()
            int[] r1 = new int[]{r1, r2}
            r0.f65055a = r1
            r1 = 2
            float[] r1 = new float[r1]
            r1 = {x0012: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            r0.f65056b = r1
            return
    }

    public f(int r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            int[] r1 = new int[]{r1, r2, r3}
            r0.f65055a = r1
            r1 = 3
            float[] r1 = new float[r1]
            r1 = {x0012: FILL_ARRAY_DATA , data: [0, 1056964608, 1065353216} // fill-array
            r0.f65056b = r1
            return
    }

    public f(H0.b r2) {
            r1 = this;
            r1.<init>()
            r1.f65055a = r2
            H0.a r2 = new H0.a
            r0 = 0
            r2.<init>(r0)
            r1.f65056b = r2
            return
    }

    public f(java.util.ArrayList r5, java.util.ArrayList r6) {
            r4 = this;
            r4.<init>()
            int r0 = r5.size()
            int[] r1 = new int[r0]
            r4.f65055a = r1
            float[] r1 = new float[r0]
            r4.f65056b = r1
            r1 = 0
        L10:
            if (r1 >= r0) goto L35
            java.lang.Object r2 = r4.f65055a
            int[] r2 = (int[]) r2
            java.lang.Object r3 = r5.get(r1)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r2[r1] = r3
            java.io.Serializable r2 = r4.f65056b
            float[] r2 = (float[]) r2
            java.lang.Object r3 = r6.get(r1)
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            r2[r1] = r3
            int r1 = r1 + 1
            goto L10
        L35:
            return
    }

    @Override // p506z0.InterfaceC6968f
    public void cancel() {
            r2 = this;
            java.io.Serializable r0 = r2.f65056b
            H0.a r0 = (H0.a) r0
            r1 = 1
            boolean r0 = r0.compareAndSet(r1, r1)
            if (r0 != 0) goto L12
            java.lang.Object r2 = r2.f65055a
            H0.b r2 = (H0.b) r2
            r2.invoke()
        L12:
            return
    }
}
