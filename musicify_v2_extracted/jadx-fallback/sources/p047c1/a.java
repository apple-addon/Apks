package p047c1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.res.XmlResourceParser f36365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ji.d f36367c;

    public a(android.content.res.XmlResourceParser r2) {
            r1 = this;
            r1.<init>()
            r1.f36365a = r2
            r2 = 0
            r1.f36366b = r2
            Ji.d r2 = new Ji.d
            r2.<init>()
            r0 = 64
            float[] r0 = new float[r0]
            r2.f9410a = r0
            r1.f36367c = r2
            return
    }

    public final float a(android.content.res.TypedArray r2, java.lang.String r3, int r4, float r5) {
            r1 = this;
            android.content.res.XmlResourceParser r0 = r1.f36365a
            boolean r3 = p253m2.i.d(r0, r3)
            if (r3 != 0) goto L9
            goto Ld
        L9:
            float r5 = r2.getFloat(r4, r5)
        Ld:
            int r2 = r2.getChangingConfigurations()
            r1.b(r2)
            return r5
    }

    public final void b(int r2) {
            r1 = this;
            int r0 = r1.f36366b
            r2 = r2 | r0
            r1.f36366b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1d
        L3:
            boolean r0 = r3 instanceof p047c1.a
            if (r0 != 0) goto L8
            goto L1b
        L8:
            c1.a r3 = (p047c1.a) r3
            android.content.res.XmlResourceParser r0 = r3.f36365a
            android.content.res.XmlResourceParser r1 = r2.f36365a
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            if (r0 != 0) goto L15
            goto L1b
        L15:
            int r2 = r2.f36366b
            int r3 = r3.f36366b
            if (r2 == r3) goto L1d
        L1b:
            r2 = 0
            return r2
        L1d:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r1 = this;
            android.content.res.XmlResourceParser r0 = r1.f36365a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r1.f36366b
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AndroidVectorParser(xmlParser="
            r0.<init>(r1)
            android.content.res.XmlResourceParser r1 = r2.f36365a
            r0.append(r1)
            java.lang.String r1 = ", config="
            r0.append(r1)
            int r2 = r2.f36366b
            r1 = 41
            java.lang.String r2 = J3.C1366x.d(r0, r2, r1)
            return r2
    }
}
