package p212k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p212k.h f61656a;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends P0.o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p212k.k f61657b;

        public a(p212k.k r2) {
                r1 = this;
                r0 = 11
                r1.<init>(r0)
                r1.f61657b = r2
                return
        }

        @Override // p468x2.S
        public final void b() {
                r2 = this;
                k.k r2 = r2.f61657b
                k.h r2 = r2.f61656a
                androidx.appcompat.widget.ActionBarContextView r0 = r2.f61587X
                r1 = 1065353216(0x3f800000, float:1.0)
                r0.setAlpha(r1)
                x2.Q r0 = r2.f61590a0
                r1 = 0
                r0.d(r1)
                r2.f61590a0 = r1
                return
        }

        @Override // P0.o, p468x2.S
        public final void d() {
                r1 = this;
                k.k r1 = r1.f61657b
                k.h r1 = r1.f61656a
                androidx.appcompat.widget.ActionBarContextView r1 = r1.f61587X
                r0 = 0
                r1.setVisibility(r0)
                return
        }
    }

    public k(p212k.h r1) {
            r0 = this;
            r0.<init>()
            r0.f61656a = r1
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r5 = this;
            k.h r0 = r5.f61656a
            android.widget.PopupWindow r1 = r0.f61588Y
            androidx.appcompat.widget.ActionBarContextView r2 = r0.f61587X
            r3 = 55
            r4 = 0
            r1.showAtLocation(r2, r3, r4, r4)
            x2.Q r1 = r0.f61590a0
            if (r1 == 0) goto L13
            r1.b()
        L13:
            boolean r1 = r0.f61592c0
            if (r1 == 0) goto L23
            android.view.ViewGroup r1 = r0.f61593d0
            if (r1 == 0) goto L23
            boolean r1 = r1.isLaidOut()
            if (r1 == 0) goto L23
            r1 = 1
            goto L24
        L23:
            r1 = r4
        L24:
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 == 0) goto L42
            androidx.appcompat.widget.ActionBarContextView r1 = r0.f61587X
            r3 = 0
            r1.setAlpha(r3)
            androidx.appcompat.widget.ActionBarContextView r1 = r0.f61587X
            x2.Q r1 = p468x2.E.b(r1)
            r1.a(r2)
            r0.f61590a0 = r1
            k.k$a r0 = new k.k$a
            r0.<init>(r5)
            r1.d(r0)
            return
        L42:
            androidx.appcompat.widget.ActionBarContextView r5 = r0.f61587X
            r5.setAlpha(r2)
            androidx.appcompat.widget.ActionBarContextView r5 = r0.f61587X
            r5.setVisibility(r4)
            return
    }
}
