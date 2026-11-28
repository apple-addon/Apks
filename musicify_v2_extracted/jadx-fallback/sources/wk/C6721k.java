package wk;

/* JADX INFO: renamed from: wk.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6721k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f82426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f82427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wk.z f82428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Long f82429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.lang.Long f82430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.Long f82431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.Long f82432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.util.Map<p445vi.d<?>, java.lang.Object> f82433h;

    public /* synthetic */ C6721k(boolean r10, boolean r11, wk.z r12, java.lang.Long r13, java.lang.Long r14, java.lang.Long r15, java.lang.Long r16) {
            r9 = this;
            bi.y r8 = p042bi.y.f36259a
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public C6721k(boolean r2, boolean r3, wk.z r4, java.lang.Long r5, java.lang.Long r6, java.lang.Long r7, java.lang.Long r8, java.util.Map<p445vi.d<?>, ? extends java.lang.Object> r9) {
            r1 = this;
            java.lang.String r0 = "extras"
            kotlin.jvm.internal.l.g(r9, r0)
            r1.<init>()
            r1.f82426a = r2
            r1.f82427b = r3
            r1.f82428c = r4
            r1.f82429d = r5
            r1.f82430e = r6
            r1.f82431f = r7
            r1.f82432g = r8
            java.util.Map r2 = p042bi.H.z(r9)
            r1.f82433h = r2
            return
    }

    public final java.lang.String toString() {
            r6 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            boolean r1 = r6.f82426a
            if (r1 == 0) goto Le
            java.lang.String r1 = "isRegularFile"
            r0.add(r1)
        Le:
            boolean r1 = r6.f82427b
            if (r1 == 0) goto L17
            java.lang.String r1 = "isDirectory"
            r0.add(r1)
        L17:
            java.lang.Long r1 = r6.f82429d
            if (r1 == 0) goto L2c
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "byteCount="
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.add(r1)
        L2c:
            java.lang.Long r1 = r6.f82430e
            if (r1 == 0) goto L41
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "createdAt="
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.add(r1)
        L41:
            java.lang.Long r1 = r6.f82431f
            if (r1 == 0) goto L56
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "lastModifiedAt="
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.add(r1)
        L56:
            java.lang.Long r1 = r6.f82432g
            if (r1 == 0) goto L6b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "lastAccessedAt="
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.add(r1)
        L6b:
            java.util.Map<vi.d<?>, java.lang.Object> r6 = r6.f82433h
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto L84
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "extras="
            r1.<init>(r2)
            r1.append(r6)
            java.lang.String r6 = r1.toString()
            r0.add(r6)
        L84:
            java.lang.String r3 = ")"
            r4 = 0
            java.lang.String r1 = ", "
            java.lang.String r2 = "FileMetadata("
            r5 = 56
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
