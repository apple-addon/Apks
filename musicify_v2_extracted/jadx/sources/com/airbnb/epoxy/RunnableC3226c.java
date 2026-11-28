package com.airbnb.epoxy;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.airbnb.epoxy.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3226c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3228e.a f37462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3234k f37464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f37465d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3228e f37466e;

    public RunnableC3226c(C3228e c3228e, C3228e.a aVar, int i10, C3234k c3234k, ArrayList arrayList) {
        this.f37466e = c3228e;
        this.f37462a = aVar;
        this.f37463b = i10;
        this.f37464c = c3234k;
        this.f37465d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.recyclerview.widget.m.d dVarA = androidx.recyclerview.widget.m.a(this.f37462a);
        ArrayList arrayList = this.f37465d;
        C3234k c3234k = this.f37464c;
        C3238o c3238o = new C3238o(arrayList, c3234k, dVarA);
        C3228e c3228e = this.f37466e;
        c3228e.getClass();
        W.f37438c.execute(new RunnableC3227d(c3228e, c3234k, this.f37463b, c3238o));
    }
}
