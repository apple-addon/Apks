package Re;

import J3.C1344j;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: Re.j2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1934j2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f17905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f17907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ I1 f17908d;

    public RunnableC1934j2(I1 i10, AtomicReference atomicReference, String str, String str2) {
        this.f17905a = atomicReference;
        this.f17906b = str;
        this.f17907c = str2;
        this.f17908d = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K2 k2D = C1344j.d(this.f17908d.f18141a);
        k2D.t(new RunnableC1930i3(k2D, this.f17905a, this.f17906b, this.f17907c, k2D.B(false)));
    }
}
