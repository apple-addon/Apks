package p371Re;

import java.util.concurrent.atomic.AtomicReference;
import p195J3.C2505j;

/* JADX INFO: renamed from: Re.m2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5317m2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f18234a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18235b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18236c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f18237d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C5155I1 f18238e;

    public RunnableC5317m2(C5155I1 c5155i1, AtomicReference atomicReference, String str, String str2, boolean z10) {
        this.f18234a = atomicReference;
        this.f18235b = str;
        this.f18236c = str2;
        this.f18237d = z10;
        this.f18238e = c5155i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5166K2 c5166k2M3998d = C2505j.m3998d(this.f18238e.f18376a);
        C5307k4 c5307k4M7489B = c5166k2M3998d.m7489B(false);
        c5166k2M3998d.m7494t(new RunnableC5306k3(c5166k2M3998d, this.f18234a, this.f18235b, this.f18236c, c5307k4M7489B, this.f18237d));
    }
}
