package p028b4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements p028b4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f35056f;

    public d(int r1, int r2, int r3, int r4, int r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.f35051a = r1
            r0.f35052b = r2
            r0.f35053c = r3
            r0.f35054d = r4
            r0.f35055e = r5
            r0.f35056f = r6
            return
    }

    public final int a() {
            r2 = this;
            r0 = 1935960438(0x73646976, float:1.809666E31)
            int r2 = r2.f35051a
            if (r2 == r0) goto L2c
            r0 = 1935963489(0x73647561, float:1.8100348E31)
            if (r2 == r0) goto L2a
            r0 = 1937012852(0x73747874, float:1.936895E31)
            if (r2 == r0) goto L28
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Found unsupported streamType fourCC: "
            r0.<init>(r1)
            java.lang.String r2 = java.lang.Integer.toHexString(r2)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            C3.C1005x.g(r2)
            r2 = -1
            return r2
        L28:
            r2 = 3
            return r2
        L2a:
            r2 = 1
            return r2
        L2c:
            r2 = 2
            return r2
    }

    @Override // p028b4.a
    public final int getType() {
            r0 = this;
            r0 = 1752331379(0x68727473, float:4.5798432E24)
            return r0
    }
}
