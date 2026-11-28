package com.google.android.gms.internal.cast;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4361b0 implements p060ce.InterfaceC3211k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.cast.C4377d0 f53085a;

    public /* synthetic */ C4361b0(com.google.android.gms.internal.cast.C4377d0 r1) {
            r0 = this;
            r0.<init>()
            java.util.Objects.requireNonNull(r1)
            r0.f53085a = r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final /* synthetic */ void onSessionEnded(p060ce.AbstractC3209i r3, int r4) {
            r2 = this;
            ce.e r3 = (p060ce.C3205e) r3
            ge.b r3 = com.google.android.gms.internal.cast.C4377d0.f53100j
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            ge.b r4 = com.google.android.gms.internal.cast.C4377d0.f53100j
            java.lang.String r0 = "onSessionEnded with error = %d"
            r4.a(r0, r3)
            com.google.android.gms.internal.cast.d0 r2 = r2.f53085a
            int r3 = r2.f53105e
            r0 = 0
            if (r3 != 0) goto L22
            java.lang.Object[] r3 = new java.lang.Object[r0]
            java.lang.String r0 = "No need to notify transferred if the transfer type is unknown"
            r4.a(r0, r3)
            goto L5a
        L22:
            be.q r1 = r2.f53109i
            if (r1 != 0) goto L2e
            java.lang.Object[] r3 = new java.lang.Object[r0]
            java.lang.String r0 = "No need to notify with null sessionState"
            r4.a(r0, r3)
            goto L5a
        L2e:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            be.q r0 = r2.f53109i
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r0}
            java.lang.String r0 = "notify transferred with type = %d, sessionState = %s"
            r4.a(r0, r3)
            java.util.HashSet r3 = new java.util.HashSet
            java.util.Set r4 = r2.f53102b
            r3.<init>(r4)
            java.util.Iterator r3 = r3.iterator()
        L48:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L5a
            java.lang.Object r4 = r3.next()
            ce.m r4 = (p060ce.AbstractC3213m) r4
            int r0 = r2.f53105e
            r4.onTransferred(r0, r1)
            goto L48
        L5a:
            int r3 = r2.f53105e
            r4 = 2
            if (r3 != r4) goto L60
            return
        L60:
            r2.b()
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionEnding(p060ce.AbstractC3209i r1) {
            r0 = this;
            ce.e r1 = (p060ce.C3205e) r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionResumeFailed(p060ce.AbstractC3209i r1, int r2) {
            r0 = this;
            ce.e r1 = (p060ce.C3205e) r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionResumed(p060ce.AbstractC3209i r1, boolean r2) {
            r0 = this;
            ce.e r1 = (p060ce.C3205e) r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionResuming(p060ce.AbstractC3209i r1, java.lang.String r2) {
            r0 = this;
            ce.e r1 = (p060ce.C3205e) r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionStartFailed(p060ce.AbstractC3209i r1, int r2) {
            r0 = this;
            ce.e r1 = (p060ce.C3205e) r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final void onSessionStarted(p060ce.AbstractC3209i r4, java.lang.String r5) {
            r3 = this;
            ce.e r4 = (p060ce.C3205e) r4
            com.google.android.gms.internal.cast.d0 r3 = r3.f53085a
            int r4 = r3.f53105e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            ge.b r5 = com.google.android.gms.internal.cast.C4377d0.f53100j
            java.lang.String r0 = "onSessionStarted with transferType = %d"
            r5.a(r0, r4)
            boolean r4 = r3.f53106f
            r0 = 0
            if (r4 == 0) goto L22
            ce.c r4 = r3.f53101a
            boolean r4 = r4.f37242Q
            if (r4 == 0) goto L22
            r4 = 1
            goto L23
        L22:
            r4 = r0
        L23:
            if (r4 == 0) goto L60
            int r4 = r3.f53105e
            r1 = 2
            if (r4 != r1) goto L60
            be.q r4 = r3.f53109i
            if (r4 != 0) goto L36
            java.lang.Object[] r4 = new java.lang.Object[r0]
            java.lang.String r0 = "skip restoring session state due to null SessionState"
            r5.a(r0, r4)
            goto L60
        L36:
            de.h r4 = r3.d()
            if (r4 != 0) goto L44
            java.lang.Object[] r4 = new java.lang.Object[r0]
            java.lang.String r0 = "skip restoring session state due to null RemoteMediaClient"
            r5.a(r0, r4)
            goto L60
        L44:
            java.lang.Object[] r1 = new java.lang.Object[r0]
            java.lang.String r2 = "resume SessionState to current session"
            r5.a(r2, r1)
            be.q r5 = r3.f53109i
            if (r5 != 0) goto L50
            goto L60
        L50:
            be.j r5 = r5.f36077a
            if (r5 == 0) goto L60
            java.lang.Object[] r0 = new java.lang.Object[r0]
            ge.b r1 = p082de.C4929h.f56831x
            java.lang.String r2 = "resume SessionState"
            r1.a(r2, r0)
            r4.q(r5)
        L60:
            r3.b()
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionStarting(p060ce.AbstractC3209i r1) {
            r0 = this;
            ce.e r1 = (p060ce.C3205e) r1
            return
    }

    @Override // p060ce.InterfaceC3211k
    public final /* bridge */ /* synthetic */ void onSessionSuspended(p060ce.AbstractC3209i r1, int r2) {
            r0 = this;
            ce.e r1 = (p060ce.C3205e) r1
            return
    }
}
