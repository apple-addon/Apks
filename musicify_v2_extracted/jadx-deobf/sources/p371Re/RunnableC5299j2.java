package p371Re;

import java.util.concurrent.atomic.AtomicReference;
import p195J3.C2505j;

/* JADX INFO: renamed from: Re.j2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5299j2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AtomicReference f18137a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f18138b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f18139c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C5155I1 f18140d;

    public RunnableC5299j2(C5155I1 c5155i1, AtomicReference atomicReference, String str, String str2) {
        this.f18137a = atomicReference;
        this.f18138b = str;
        this.f18139c = str2;
        this.f18140d = c5155i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5166K2 c5166k2M3998d = C2505j.m3998d(this.f18140d.f18376a);
        c5166k2M3998d.m7494t(new RunnableC5294i3(c5166k2M3998d, this.f18137a, this.f18138b, this.f18139c, c5166k2M3998d.m7489B(false)));
    }
}
