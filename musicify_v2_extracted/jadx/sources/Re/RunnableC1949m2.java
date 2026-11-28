package Re;

import J3.C1344j;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.m2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1949m2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f18000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f18001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f18002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f18003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I1 f18004e;

    public RunnableC1949m2(I1 i10, AtomicReference atomicReference, String str, String str2, boolean z10) {
        this.f18000a = atomicReference;
        this.f18001b = str;
        this.f18002c = str2;
        this.f18003d = z10;
        this.f18004e = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K2 k2D = C1344j.d(this.f18004e.f18141a);
        k4 k4VarB = k2D.B(false);
        k2D.t(new RunnableC1940k3(k2D, this.f18000a, this.f18001b, this.f18002c, k4VarB, this.f18003d));
    }
}
