package kotlin.jvm.internal;

/* JADX INFO: renamed from: kotlin.jvm.internal.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C5257a implements kotlin.jvm.internal.InterfaceC5265i, java.io.Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f62973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Class f62974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.String f62975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.String f62976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f62977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f62978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f62979g;

    public C5257a(int r1, java.lang.Object r2, java.lang.Class r3, java.lang.String r4, java.lang.String r5, int r6) {
            r0 = this;
            r0.<init>()
            r0.f62973a = r2
            r0.f62974b = r3
            r0.f62975c = r4
            r0.f62976d = r5
            r2 = 0
            r0.f62977e = r2
            r0.f62978f = r1
            int r1 = r6 >> 1
            r0.f62979g = r1
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L44
        L3:
            boolean r0 = r3 instanceof kotlin.jvm.internal.C5257a
            if (r0 != 0) goto L8
            goto L46
        L8:
            kotlin.jvm.internal.a r3 = (kotlin.jvm.internal.C5257a) r3
            boolean r0 = r3.f62977e
            boolean r1 = r2.f62977e
            if (r1 != r0) goto L46
            int r0 = r2.f62978f
            int r1 = r3.f62978f
            if (r0 != r1) goto L46
            int r0 = r2.f62979g
            int r1 = r3.f62979g
            if (r0 != r1) goto L46
            java.lang.Object r0 = r2.f62973a
            java.lang.Object r1 = r3.f62973a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L46
            java.lang.Class r0 = r2.f62974b
            java.lang.Class r1 = r3.f62974b
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L46
            java.lang.String r0 = r2.f62975c
            java.lang.String r1 = r3.f62975c
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L46
            java.lang.String r2 = r2.f62976d
            java.lang.String r3 = r3.f62976d
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L46
        L44:
            r2 = 1
            return r2
        L46:
            r2 = 0
            return r2
    }

    @Override // kotlin.jvm.internal.InterfaceC5265i
    public final int getArity() {
            r0 = this;
            int r0 = r0.f62978f
            return r0
    }

    public final int hashCode() {
            r3 = this;
            java.lang.Object r0 = r3.f62973a
            if (r0 == 0) goto L9
            int r0 = r0.hashCode()
            goto La
        L9:
            r0 = 0
        La:
            r1 = 31
            int r0 = r0 * r1
            java.lang.Class r2 = r3.f62974b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            java.lang.String r0 = r3.f62975c
            int r0 = J3.C.a(r2, r1, r0)
            java.lang.String r2 = r3.f62976d
            int r0 = J3.C.a(r0, r1, r2)
            boolean r2 = r3.f62977e
            if (r2 == 0) goto L28
            r2 = 1231(0x4cf, float:1.725E-42)
            goto L2a
        L28:
            r2 = 1237(0x4d5, float:1.733E-42)
        L2a:
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r2 = r3.f62978f
            int r0 = r0 + r2
            int r0 = r0 * r1
            int r3 = r3.f62979g
            int r0 = r0 + r3
            return r0
    }

    public final java.lang.String toString() {
            r1 = this;
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.String r1 = r0.i(r1)
            return r1
    }
}
