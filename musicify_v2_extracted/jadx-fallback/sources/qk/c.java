package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final wk.C6719i f74497d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final wk.C6719i f74498e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final wk.C6719i f74499f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final wk.C6719i f74500g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final wk.C6719i f74501h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final wk.C6719i f74502i = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wk.C6719i f74503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wk.C6719i f74504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f74505c;

    static {
            wk.i r0 = wk.C6719i.f82416d
            java.lang.String r0 = ":"
            wk.i r0 = wk.C6719i.a.c(r0)
            qk.c.f74497d = r0
            java.lang.String r0 = ":status"
            wk.i r0 = wk.C6719i.a.c(r0)
            qk.c.f74498e = r0
            java.lang.String r0 = ":method"
            wk.i r0 = wk.C6719i.a.c(r0)
            qk.c.f74499f = r0
            java.lang.String r0 = ":path"
            wk.i r0 = wk.C6719i.a.c(r0)
            qk.c.f74500g = r0
            java.lang.String r0 = ":scheme"
            wk.i r0 = wk.C6719i.a.c(r0)
            qk.c.f74501h = r0
            java.lang.String r0 = ":authority"
            wk.i r0 = wk.C6719i.a.c(r0)
            qk.c.f74502i = r0
            return
    }

    public c(java.lang.String r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            wk.i r0 = wk.C6719i.f82416d
            wk.i r2 = wk.C6719i.a.c(r2)
            wk.i r3 = wk.C6719i.a.c(r3)
            r1.<init>(r2, r3)
            return
    }

    public c(wk.C6719i r2, java.lang.String r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            wk.i r0 = wk.C6719i.f82416d
            wk.i r3 = wk.C6719i.a.c(r3)
            r1.<init>(r2, r3)
            return
    }

    public c(wk.C6719i r2, wk.C6719i r3) {
            r1 = this;
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.f74503a = r2
            r1.f74504b = r3
            int r2 = r2.n()
            int r2 = r2 + 32
            int r3 = r3.n()
            int r3 = r3 + r2
            r1.f74505c = r3
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof qk.c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            qk.c r5 = (qk.c) r5
            wk.i r1 = r5.f74503a
            wk.i r3 = r4.f74503a
            boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            wk.i r4 = r4.f74504b
            wk.i r5 = r5.f74504b
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final int hashCode() {
            r1 = this;
            wk.i r0 = r1.f74503a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            wk.i r1 = r1.f74504b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            wk.i r1 = r2.f74503a
            java.lang.String r1 = r1.A()
            r0.append(r1)
            java.lang.String r1 = ": "
            r0.append(r1)
            wk.i r2 = r2.f74504b
            java.lang.String r2 = r2.A()
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
