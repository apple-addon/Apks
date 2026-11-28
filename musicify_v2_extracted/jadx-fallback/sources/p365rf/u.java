package p365rf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.text.TextPaint f75119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rf.u.a f75120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f75121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f75122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f75123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.ref.WeakReference<rf.u.b> f75124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p480xf.d f75125g;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p426uj.AbstractC6315g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p365rf.u f75126a;

        public a(p365rf.u r1) {
                r0 = this;
                r0.<init>()
                r0.f75126a = r1
                return
        }

        @Override // p426uj.AbstractC6315g
        public final void a(int r1) {
                r0 = this;
                r1 = 1
                rf.u r0 = r0.f75126a
                r0.f75123e = r1
                java.lang.ref.WeakReference<rf.u$b> r0 = r0.f75124f
                java.lang.Object r0 = r0.get()
                rf.u$b r0 = (rf.u.b) r0
                if (r0 == 0) goto L12
                r0.a()
            L12:
                return
        }

        @Override // p426uj.AbstractC6315g
        public final void b(android.graphics.Typeface r1, boolean r2) {
                r0 = this;
                if (r2 == 0) goto L3
                goto L15
            L3:
                r1 = 1
                rf.u r0 = r0.f75126a
                r0.f75123e = r1
                java.lang.ref.WeakReference<rf.u$b> r0 = r0.f75124f
                java.lang.Object r0 = r0.get()
                rf.u$b r0 = (rf.u.b) r0
                if (r0 == 0) goto L15
                r0.a()
            L15:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] r1);
    }

    public u(rf.u.b r3) {
            r2 = this;
            r2.<init>()
            android.text.TextPaint r0 = new android.text.TextPaint
            r1 = 1
            r0.<init>(r1)
            r2.f75119a = r0
            rf.u$a r0 = new rf.u$a
            r0.<init>(r2)
            r2.f75120b = r0
            r2.f75123e = r1
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r1 = 0
            r0.<init>(r1)
            r2.f75124f = r0
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r3)
            r2.f75124f = r0
            return
    }

    public final void a(java.lang.String r5) {
            r4 = this;
            r0 = 0
            android.text.TextPaint r1 = r4.f75119a
            r2 = 0
            if (r5 != 0) goto L8
            r3 = r2
            goto L10
        L8:
            int r3 = r5.length()
            float r3 = r1.measureText(r5, r0, r3)
        L10:
            r4.f75121c = r3
            if (r5 != 0) goto L15
            goto L1f
        L15:
            android.graphics.Paint$FontMetrics r5 = r1.getFontMetrics()
            float r5 = r5.ascent
            float r2 = java.lang.Math.abs(r5)
        L1f:
            r4.f75122d = r2
            r4.f75123e = r0
            return
    }

    public final void b(p480xf.d r4, android.content.Context r5) {
            r3 = this;
            xf.d r0 = r3.f75125g
            if (r0 == r4) goto L39
            r3.f75125g = r4
            if (r4 == 0) goto L25
            android.text.TextPaint r0 = r3.f75119a
            rf.u$a r1 = r3.f75120b
            r4.f(r5, r0, r1)
            java.lang.ref.WeakReference<rf.u$b> r2 = r3.f75124f
            java.lang.Object r2 = r2.get()
            rf.u$b r2 = (rf.u.b) r2
            if (r2 == 0) goto L1f
            int[] r2 = r2.getState()
            r0.drawableState = r2
        L1f:
            r4.e(r5, r0, r1)
            r4 = 1
            r3.f75123e = r4
        L25:
            java.lang.ref.WeakReference<rf.u$b> r3 = r3.f75124f
            java.lang.Object r3 = r3.get()
            rf.u$b r3 = (rf.u.b) r3
            if (r3 == 0) goto L39
            r3.a()
            int[] r4 = r3.getState()
            r3.onStateChange(r4)
        L39:
            return
    }
}
