package p289o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList<p468x2.Q> f66301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f66302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.view.animation.BaseInterpolator f66303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public P0.o f66304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o.h.a f66306f;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends P0.o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f66307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f66308c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ p289o.h f66309d;

        public a(p289o.h r2) {
                r1 = this;
                r0 = 11
                r1.<init>(r0)
                r1.f66309d = r2
                r2 = 0
                r1.f66307b = r2
                r1.f66308c = r2
                return
        }

        @Override // p468x2.S
        public final void b() {
                r3 = this;
                int r0 = r3.f66308c
                int r0 = r0 + 1
                r3.f66308c = r0
                o.h r1 = r3.f66309d
                java.util.ArrayList<x2.Q> r2 = r1.f66301a
                int r2 = r2.size()
                if (r0 != r2) goto L1e
                P0.o r0 = r1.f66304d
                if (r0 == 0) goto L17
                r0.b()
            L17:
                r0 = 0
                r3.f66308c = r0
                r3.f66307b = r0
                r1.f66305e = r0
            L1e:
                return
        }

        @Override // P0.o, p468x2.S
        public final void d() {
                r1 = this;
                boolean r0 = r1.f66307b
                if (r0 == 0) goto L5
                goto L11
            L5:
                r0 = 1
                r1.f66307b = r0
                o.h r1 = r1.f66309d
                P0.o r1 = r1.f66304d
                if (r1 == 0) goto L11
                r1.d()
            L11:
                return
        }
    }

    public h() {
            r2 = this;
            r2.<init>()
            r0 = -1
            r2.f66302b = r0
            o.h$a r0 = new o.h$a
            r0.<init>(r2)
            r2.f66306f = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.f66301a = r0
            return
    }

    public final void a() {
            r2 = this;
            boolean r0 = r2.f66305e
            if (r0 != 0) goto L5
            return
        L5:
            java.util.ArrayList<x2.Q> r0 = r2.f66301a
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r0.next()
            x2.Q r1 = (p468x2.Q) r1
            r1.b()
            goto Lb
        L1b:
            r0 = 0
            r2.f66305e = r0
            return
    }

    public final void b() {
            r6 = this;
            boolean r0 = r6.f66305e
            if (r0 == 0) goto L5
            return
        L5:
            java.util.ArrayList<x2.Q> r0 = r6.f66301a
            java.util.Iterator r0 = r0.iterator()
        Lb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L52
            java.lang.Object r1 = r0.next()
            x2.Q r1 = (p468x2.Q) r1
            long r2 = r6.f66302b
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 < 0) goto L22
            r1.c(r2)
        L22:
            android.view.animation.BaseInterpolator r2 = r6.f66303c
            if (r2 == 0) goto L37
            java.lang.ref.WeakReference<android.view.View> r3 = r1.f82807a
            java.lang.Object r3 = r3.get()
            android.view.View r3 = (android.view.View) r3
            if (r3 == 0) goto L37
            android.view.ViewPropertyAnimator r3 = r3.animate()
            r3.setInterpolator(r2)
        L37:
            P0.o r2 = r6.f66304d
            if (r2 == 0) goto L40
            o.h$a r2 = r6.f66306f
            r1.d(r2)
        L40:
            java.lang.ref.WeakReference<android.view.View> r1 = r1.f82807a
            java.lang.Object r1 = r1.get()
            android.view.View r1 = (android.view.View) r1
            if (r1 == 0) goto Lb
            android.view.ViewPropertyAnimator r1 = r1.animate()
            r1.start()
            goto Lb
        L52:
            r0 = 1
            r6.f66305e = r0
            return
    }
}
