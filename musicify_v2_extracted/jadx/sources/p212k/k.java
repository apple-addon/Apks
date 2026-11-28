package p212k;

import P0.o;
import android.view.ViewGroup;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f61656a;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ k f61657b;

        public a(k kVar) {
            super(11);
            this.f61657b = kVar;
        }

        @Override // p468x2.S
        public final void b() {
            h hVar = this.f61657b.f61656a;
            hVar.f61587X.setAlpha(1.0f);
            hVar.f61590a0.d(null);
            hVar.f61590a0 = null;
        }

        @Override // P0.o, p468x2.S
        public final void d() {
            this.f61657b.f61656a.f61587X.setVisibility(0);
        }
    }

    public k(h hVar) {
        this.f61656a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        h hVar = this.f61656a;
        hVar.f61588Y.showAtLocation(hVar.f61587X, 55, 0, 0);
        Q q2 = hVar.f61590a0;
        if (q2 != null) {
            q2.b();
        }
        if (!(hVar.f61592c0 && (viewGroup = hVar.f61593d0) != null && viewGroup.isLaidOut())) {
            hVar.f61587X.setAlpha(1.0f);
            hVar.f61587X.setVisibility(0);
            return;
        }
        hVar.f61587X.setAlpha(0.0f);
        Q qB = E.b(hVar.f61587X);
        qB.a(1.0f);
        hVar.f61590a0 = qB;
        qB.d(new a(this));
    }
}
