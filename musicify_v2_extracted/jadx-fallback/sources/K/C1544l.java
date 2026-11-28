package K;

/* JADX INFO: renamed from: K.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1544l implements K.Y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f9725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O1.c f9726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final S.T0 f9728d;

    public C1544l(android.content.Context r1, O1.c r2, long r3, S.T0 r5) {
            r0 = this;
            r0.<init>()
            r0.f9725a = r1
            r0.f9726b = r2
            r0.f9727c = r3
            r0.f9728d = r5
            return
    }

    @Override // K.Y0
    public final K.C1542k a() {
            r6 = this;
            K.k r0 = new K.k
            O1.c r2 = r6.f9726b
            long r3 = r6.f9727c
            android.content.Context r1 = r6.f9725a
            S.T0 r5 = r6.f9728d
            r0.<init>(r1, r2, r3, r5)
            return r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L3
            goto L48
        L3:
            if (r5 == 0) goto La
            java.lang.Class r0 = r5.getClass()
            goto Lb
        La:
            r0 = 0
        Lb:
            java.lang.Class<K.l> r1 = K.C1544l.class
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L14
            goto L46
        L14:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.foundation.AndroidEdgeEffectOverscrollFactory"
            kotlin.jvm.internal.l.e(r5, r0)
            K.l r5 = (K.C1544l) r5
            android.content.Context r0 = r4.f9725a
            android.content.Context r1 = r5.f9725a
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L26
            goto L46
        L26:
            O1.c r0 = r4.f9726b
            O1.c r1 = r5.f9726b
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L31
            goto L46
        L31:
            long r0 = r4.f9727c
            long r2 = r5.f9727c
            boolean r0 = V0.C2558y.c(r0, r2)
            if (r0 != 0) goto L3c
            goto L46
        L3c:
            S.T0 r4 = r4.f9728d
            S.T0 r5 = r5.f9728d
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L48
        L46:
            r4 = 0
            return r4
        L48:
            r4 = 1
            return r4
    }

    public final int hashCode() {
            r5 = this;
            android.content.Context r0 = r5.f9725a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            O1.c r2 = r5.f9726b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = V0.C2558y.f23312j
            long r3 = r5.f9727c
            int r0 = F9.h.b(r2, r1, r3)
            S.T0 r5 = r5.f9728d
            int r5 = r5.hashCode()
            int r5 = r5 + r0
            return r5
    }
}
