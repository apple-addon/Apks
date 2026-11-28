package p506z0;

/* JADX INFO: renamed from: z0.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6954a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.util.ArrayList<java.lang.Object> f85996a;

    public final boolean a(p506z0.C6953a r6) {
            r5 = this;
            java.util.ArrayList<java.lang.Object> r5 = r5.f85996a
            r0 = 0
            if (r5 == 0) goto L28
            int r1 = r5.size()
            r2 = r0
        La:
            if (r2 >= r1) goto L28
            java.lang.Object r3 = r5.get(r2)
            boolean r4 = kotlin.jvm.internal.l.c(r3, r6)
            if (r4 != 0) goto L26
            boolean r4 = r3 instanceof p506z0.C6954a0
            if (r4 == 0) goto L23
            z0.a0 r3 = (p506z0.C6954a0) r3
            boolean r3 = r3.a(r6)
            if (r3 == 0) goto L23
            goto L26
        L23:
            int r2 = r2 + 1
            goto La
        L26:
            r5 = 1
            return r5
        L28:
            return r0
    }

    public final p506z0.C6954a0 b() {
            r5 = this;
            java.util.ArrayList<java.lang.Object> r0 = r5.f85996a
            r1 = 0
            if (r0 == 0) goto L1f
            int r2 = r0.size()
            int r2 = r2 + (-1)
        Lb:
            if (r2 < 0) goto L1f
            java.lang.Object r3 = r0.get(r2)
            boolean r4 = r3 instanceof p506z0.C6954a0
            if (r4 == 0) goto L1c
            r0 = r3
            z0.a0 r0 = (p506z0.C6954a0) r0
            r0.getClass()
            goto L20
        L1c:
            int r2 = r2 + (-1)
            goto Lb
        L1f:
            r3 = r1
        L20:
            boolean r0 = r3 instanceof p506z0.C6954a0
            if (r0 == 0) goto L27
            r1 = r3
            z0.a0 r1 = (p506z0.C6954a0) r1
        L27:
            if (r1 == 0) goto L2d
            z0.a0 r5 = r1.b()
        L2d:
            return r5
    }

    public final boolean c(p506z0.C6953a r6) {
            r5 = this;
            java.util.ArrayList<java.lang.Object> r0 = r5.f85996a
            r1 = 1
            if (r0 == 0) goto L3b
            int r2 = r0.size()
            int r2 = r2 - r1
        La:
            if (r2 < 0) goto L30
            java.lang.Object r3 = r0.get(r2)
            boolean r4 = r3 instanceof p506z0.C6953a
            if (r4 == 0) goto L1e
            boolean r3 = kotlin.jvm.internal.l.c(r3, r6)
            if (r3 == 0) goto L2d
            r0.remove(r2)
            goto L2d
        L1e:
            boolean r4 = r3 instanceof p506z0.C6954a0
            if (r4 == 0) goto L2d
            z0.a0 r3 = (p506z0.C6954a0) r3
            boolean r3 = r3.c(r6)
            if (r3 != 0) goto L2d
            r0.remove(r2)
        L2d:
            int r2 = r2 + (-1)
            goto La
        L30:
            boolean r6 = r0.isEmpty()
            if (r6 == 0) goto L3b
            r6 = 0
            r5.f85996a = r6
            r5 = 0
            return r5
        L3b:
            return r1
    }
}
