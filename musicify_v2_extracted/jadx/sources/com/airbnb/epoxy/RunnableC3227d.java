package com.airbnb.epoxy;

import androidx.recyclerview.widget.C2958b;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.airbnb.epoxy.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3227d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3234k f37467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3238o f37469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3228e f37470d;

    public RunnableC3227d(C3228e c3228e, C3234k c3234k, int i10, C3238o c3238o) {
        this.f37470d = c3228e;
        this.f37467a = c3234k;
        this.f37468b = i10;
        this.f37469c = c3238o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3234k c3234k = this.f37467a;
        int i10 = this.f37468b;
        C3228e c3228e = this.f37470d;
        boolean zB = c3228e.b(i10, c3234k);
        C3238o c3238o = this.f37469c;
        if (c3238o == null || !zB) {
            return;
        }
        C3241s c3241s = c3228e.f37475b;
        c3241s.getClass();
        c3241s.l = c3238o.f37510b.size();
        a0 a0Var = c3241s.f37533i;
        a0Var.f37461a = true;
        c3238o.a(new C2958b(c3241s));
        a0Var.f37461a = false;
        ArrayList arrayList = c3241s.f37536m;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((c0) arrayList.get(size)).a(c3238o);
        }
    }
}
