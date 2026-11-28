package Re;

import p146ge.C4992a;
import p146ge.C4994c;

/* JADX INFO: renamed from: Re.o2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1959o2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18036a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18038c;

    public /* synthetic */ RunnableC1959o2(p038be.P p8, C4994c c4994c) {
        this.f18037b = p8;
        this.f18038c = c4994c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        switch (this.f18036a) {
            case 0:
                ((I1) this.f18038c).x((Boolean) this.f18037b, true);
                break;
            default:
                p038be.Q q2 = ((p038be.P) this.f18037b).f35929f;
                q2.getClass();
                String str = ((C4994c) this.f18038c).f58773a;
                if (C4992a.d(str, q2.f35948v)) {
                    z10 = false;
                } else {
                    q2.f35948v = str;
                    z10 = true;
                }
                p038be.Q.f35930H.a("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z10), Boolean.valueOf(q2.f35941o));
                p060ce.W w = q2.f35936E;
                if (w != null && (z10 || q2.f35941o)) {
                    w.onApplicationStatusChanged();
                }
                q2.f35941o = false;
                break;
        }
    }

    public RunnableC1959o2(I1 i10, Boolean bool) {
        this.f18037b = bool;
        this.f18038c = i10;
    }
}
