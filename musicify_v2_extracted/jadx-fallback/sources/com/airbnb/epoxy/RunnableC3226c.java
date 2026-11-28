package com.airbnb.epoxy;

/* JADX INFO: renamed from: com.airbnb.epoxy.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3226c implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.C3228e.a f37462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.C3234k f37464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f37465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.epoxy.C3228e f37466e;

    public RunnableC3226c(com.airbnb.epoxy.C3228e r1, com.airbnb.epoxy.C3228e.a r2, int r3, com.airbnb.epoxy.C3234k r4, java.util.ArrayList r5) {
            r0 = this;
            r0.<init>()
            r0.f37466e = r1
            r0.f37462a = r2
            r0.f37463b = r3
            r0.f37464c = r4
            r0.f37465d = r5
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            com.airbnb.epoxy.e$a r0 = r5.f37462a
            androidx.recyclerview.widget.m$d r0 = androidx.recyclerview.widget.m.a(r0)
            com.airbnb.epoxy.o r1 = new com.airbnb.epoxy.o
            java.util.ArrayList r2 = r5.f37465d
            com.airbnb.epoxy.k r3 = r5.f37464c
            r1.<init>(r2, r3, r0)
            com.airbnb.epoxy.e r0 = r5.f37466e
            r0.getClass()
            com.airbnb.epoxy.W r2 = com.airbnb.epoxy.W.f37438c
            com.airbnb.epoxy.d r4 = new com.airbnb.epoxy.d
            int r5 = r5.f37463b
            r4.<init>(r0, r3, r5, r1)
            r2.execute(r4)
            return
    }
}
