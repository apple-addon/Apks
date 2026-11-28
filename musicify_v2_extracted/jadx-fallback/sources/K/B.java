package K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public V0.C2541g f9426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public V0.C2536b f9427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public X0.a f9428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public V0.C2545k f9429d;

    public B() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            return
    }

    public B(int r1) {
            r0 = this;
            r0.<init>()
            r1 = 0
            r0.f9426a = r1
            r0.f9427b = r1
            r0.f9428c = r1
            r0.f9429d = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L37
        L3:
            boolean r0 = r3 instanceof K.B
            if (r0 != 0) goto L8
            goto L35
        L8:
            K.B r3 = (K.B) r3
            V0.g r0 = r2.f9426a
            V0.g r1 = r3.f9426a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L15
            goto L35
        L15:
            V0.b r0 = r2.f9427b
            V0.b r1 = r3.f9427b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L20
            goto L35
        L20:
            X0.a r0 = r2.f9428c
            X0.a r1 = r3.f9428c
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L2b
            goto L35
        L2b:
            V0.k r2 = r2.f9429d
            V0.k r3 = r3.f9429d
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 != 0) goto L37
        L35:
            r2 = 0
            return r2
        L37:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            V0.g r0 = r3.f9426a
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            V0.b r2 = r3.f9427b
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            X0.a r2 = r3.f9428c
            if (r2 != 0) goto L20
            r2 = r1
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r0 = r0 + r2
            int r0 = r0 * 31
            V0.k r3 = r3.f9429d
            if (r3 != 0) goto L2c
            goto L30
        L2c:
            int r1 = r3.hashCode()
        L30:
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BorderCache(imageBitmap="
            r0.<init>(r1)
            V0.g r1 = r2.f9426a
            r0.append(r1)
            java.lang.String r1 = ", canvas="
            r0.append(r1)
            V0.b r1 = r2.f9427b
            r0.append(r1)
            java.lang.String r1 = ", canvasDrawScope="
            r0.append(r1)
            X0.a r1 = r2.f9428c
            r0.append(r1)
            java.lang.String r1 = ", borderPath="
            r0.append(r1)
            V0.k r2 = r2.f9429d
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
