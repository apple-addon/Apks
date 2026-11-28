package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3227d implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.C3234k f37467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.C3238o f37469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.C3228e f37470d;

    public RunnableC3227d(com.airbnb.epoxy.C3228e r1, com.airbnb.epoxy.C3234k r2, int r3, com.airbnb.epoxy.C3238o r4) {
            r0 = this;
            r0.<init>()
            r0.f37470d = r1
            r0.f37467a = r2
            r0.f37468b = r3
            r0.f37469c = r4
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            com.airbnb.epoxy.k r0 = r4.f37467a
            int r1 = r4.f37468b
            com.airbnb.epoxy.e r2 = r4.f37470d
            boolean r0 = r2.b(r1, r0)
            com.airbnb.epoxy.o r4 = r4.f37469c
            if (r4 == 0) goto L42
            if (r0 == 0) goto L42
            com.airbnb.epoxy.s r0 = r2.f37475b
            r0.getClass()
            java.util.List<? extends com.airbnb.epoxy.w<?>> r1 = r4.f37510b
            int r1 = r1.size()
            r0.l = r1
            com.airbnb.epoxy.a0 r1 = r0.f37533i
            r2 = 1
            r1.f37461a = r2
            androidx.recyclerview.widget.b r3 = new androidx.recyclerview.widget.b
            r3.<init>(r0)
            r4.a(r3)
            r3 = 0
            r1.f37461a = r3
            java.util.ArrayList r0 = r0.f37536m
            int r1 = r0.size()
            int r1 = r1 - r2
        L34:
            if (r1 < 0) goto L42
            java.lang.Object r2 = r0.get(r1)
            com.airbnb.epoxy.c0 r2 = (com.airbnb.epoxy.c0) r2
            r2.a(r4)
            int r1 = r1 + (-1)
            goto L34
        L42:
            return
    }
}
