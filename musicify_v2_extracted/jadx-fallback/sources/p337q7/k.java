package p337q7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f69510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p337q7.l f69511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.p<java.lang.Integer, java.lang.Boolean, kotlin.Unit> f69512c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p308oi.l<java.lang.Integer, kotlin.Unit> f69513d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p308oi.l<java.lang.Integer, java.lang.Boolean> f69514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p308oi.p<java.lang.Integer, java.lang.Boolean, kotlin.Unit> f69515f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f69516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p308oi.l<? super java.lang.Integer, kotlin.Unit> f69517h;

    public k(boolean r2, p337q7.l r3, p308oi.p<? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> r4, p308oi.l<? super java.lang.Integer, kotlin.Unit> r5, p308oi.l<? super java.lang.Integer, java.lang.Boolean> r6, p308oi.p<? super java.lang.Integer, ? super java.lang.Boolean, kotlin.Unit> r7, int r8, p308oi.l<? super java.lang.Integer, kotlin.Unit> r9) {
            r1 = this;
            java.lang.String r0 = "selectAllMode"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "onSwipeToSelect"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "onDeleteTrackFromSession"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "isTrackSelectedForDeletion"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.String r0 = "onPositionSelectedForDeletion"
            kotlin.jvm.internal.l.g(r7, r0)
            java.lang.String r0 = "onHorizontalDraggedPosition"
            kotlin.jvm.internal.l.g(r9, r0)
            r1.<init>()
            r1.f69510a = r2
            r1.f69511b = r3
            r1.f69512c = r4
            r1.f69513d = r5
            r1.f69514e = r6
            r1.f69515f = r7
            r1.f69516g = r8
            r1.f69517h = r9
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p337q7.k
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            q7.k r5 = (p337q7.k) r5
            boolean r1 = r5.f69510a
            boolean r3 = r4.f69510a
            if (r3 == r1) goto L13
            return r2
        L13:
            q7.l r1 = r4.f69511b
            q7.l r3 = r5.f69511b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            oi.p<java.lang.Integer, java.lang.Boolean, kotlin.Unit> r1 = r4.f69512c
            oi.p<java.lang.Integer, java.lang.Boolean, kotlin.Unit> r3 = r5.f69512c
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L25
            return r2
        L25:
            oi.l<java.lang.Integer, kotlin.Unit> r1 = r4.f69513d
            oi.l<java.lang.Integer, kotlin.Unit> r3 = r5.f69513d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L30
            return r2
        L30:
            oi.l<java.lang.Integer, java.lang.Boolean> r1 = r4.f69514e
            oi.l<java.lang.Integer, java.lang.Boolean> r3 = r5.f69514e
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3b
            return r2
        L3b:
            oi.p<java.lang.Integer, java.lang.Boolean, kotlin.Unit> r1 = r4.f69515f
            oi.p<java.lang.Integer, java.lang.Boolean, kotlin.Unit> r3 = r5.f69515f
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L46
            return r2
        L46:
            int r1 = r4.f69516g
            int r3 = r5.f69516g
            if (r1 == r3) goto L4d
            return r2
        L4d:
            oi.l<? super java.lang.Integer, kotlin.Unit> r4 = r4.f69517h
            oi.l<? super java.lang.Integer, kotlin.Unit> r5 = r5.f69517h
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L58
            return r2
        L58:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            boolean r0 = r3.f69510a
            int r0 = java.lang.Boolean.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            q7.l r2 = r3.f69511b
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            oi.p<java.lang.Integer, java.lang.Boolean, kotlin.Unit> r0 = r3.f69512c
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            oi.l<java.lang.Integer, kotlin.Unit> r2 = r3.f69513d
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            oi.l<java.lang.Integer, java.lang.Boolean> r0 = r3.f69514e
            int r0 = r0.hashCode()
            int r0 = r0 + r2
            int r0 = r0 * r1
            oi.p<java.lang.Integer, java.lang.Boolean, kotlin.Unit> r2 = r3.f69515f
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            int r0 = r3.f69516g
            int r0 = I.W.a(r0, r2, r1)
            oi.l<? super java.lang.Integer, kotlin.Unit> r3 = r3.f69517h
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PlaylistEditMultiSelectActions(isSelectModeOn="
            r0.<init>(r1)
            boolean r1 = r2.f69510a
            r0.append(r1)
            java.lang.String r1 = ", selectAllMode="
            r0.append(r1)
            q7.l r1 = r2.f69511b
            r0.append(r1)
            java.lang.String r1 = ", onSwipeToSelect="
            r0.append(r1)
            oi.p<java.lang.Integer, java.lang.Boolean, kotlin.Unit> r1 = r2.f69512c
            r0.append(r1)
            java.lang.String r1 = ", onDeleteTrackFromSession="
            r0.append(r1)
            oi.l<java.lang.Integer, kotlin.Unit> r1 = r2.f69513d
            r0.append(r1)
            java.lang.String r1 = ", isTrackSelectedForDeletion="
            r0.append(r1)
            oi.l<java.lang.Integer, java.lang.Boolean> r1 = r2.f69514e
            r0.append(r1)
            java.lang.String r1 = ", onPositionSelectedForDeletion="
            r0.append(r1)
            oi.p<java.lang.Integer, java.lang.Boolean, kotlin.Unit> r1 = r2.f69515f
            r0.append(r1)
            java.lang.String r1 = ", dragActionVisibleForPosition="
            r0.append(r1)
            int r1 = r2.f69516g
            r0.append(r1)
            java.lang.String r1 = ", onHorizontalDraggedPosition="
            r0.append(r1)
            oi.l<? super java.lang.Integer, kotlin.Unit> r2 = r2.f69517h
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
