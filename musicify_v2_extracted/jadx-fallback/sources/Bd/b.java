package Bd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.io.Serializable f1239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.Object f1240d;

    public /* synthetic */ b() {
            r1 = this;
            r0 = 1
            r1.f1237a = r0
            r1.<init>()
            return
    }

    public b(int r2, java.lang.Class r3, java.lang.Object r4) {
            r1 = this;
            r0 = 0
            r1.f1237a = r0
            r1.<init>()
            r1.f1239c = r3
            r1.f1238b = r2
            r1.f1240d = r4
            return
    }

    public boolean equals(java.lang.Object r7) {
            r6 = this;
            int r0 = r6.f1237a
            switch(r0) {
                case 0: goto La;
                default: goto L5;
            }
        L5:
            boolean r6 = super.equals(r7)
            return r6
        La:
            r0 = 1
            if (r7 != r6) goto Le
            goto L40
        Le:
            java.io.Serializable r1 = r6.f1239c
            java.lang.Class r1 = (java.lang.Class) r1
            boolean r1 = Bd.g.k(r1, r7)
            r2 = 0
            if (r1 != 0) goto L1b
        L19:
            r0 = r2
            goto L40
        L1b:
            int r1 = java.lang.reflect.Array.getLength(r7)
            int r3 = r6.f1238b
            if (r1 == r3) goto L24
            goto L19
        L24:
            r1 = r2
        L25:
            if (r1 >= r3) goto L40
            java.lang.Object r4 = r6.f1240d
            java.lang.Object r4 = java.lang.reflect.Array.get(r4, r1)
            java.lang.Object r5 = java.lang.reflect.Array.get(r7, r1)
            if (r4 != r5) goto L34
            goto L3d
        L34:
            if (r4 == 0) goto L3d
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L3d
            goto L19
        L3d:
            int r1 = r1 + 1
            goto L25
        L40:
            return r0
    }
}
