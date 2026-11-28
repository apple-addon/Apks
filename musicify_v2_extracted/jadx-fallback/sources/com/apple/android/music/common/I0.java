package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I0 extends androidx.recyclerview.widget.RecyclerView.s implements androidx.recyclerview.widget.RecyclerView.p {
    public static android.graphics.Rect l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f40475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.common.I0.b f40478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f40479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final android.graphics.Rect f40480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.view.View f40481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.view.View f40482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f40483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f40484j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.apple.android.music.common.I0.a f40485k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.I0 f40486a;

        public a(com.apple.android.music.common.I0 r1) {
                r0 = this;
                r0.<init>()
                r0.f40486a = r1
                return
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
                r0 = this;
                com.apple.android.music.common.I0 r0 = r0.f40486a
                r0.f()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void onTitleViewScrolled(int r1, float r2);
    }

    public I0(android.view.View r3, int r4, int r5, com.apple.android.music.common.I0.b r6) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f40484j = r0
            com.apple.android.music.common.I0$a r0 = new com.apple.android.music.common.I0$a
            r0.<init>(r2)
            r2.f40485k = r0
            r2.f40475a = r3
            android.graphics.Rect r1 = com.apple.android.music.common.I0.l
            if (r1 != 0) goto L23
            if (r3 == 0) goto L23
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            com.apple.android.music.common.I0.l = r1
            android.view.ViewTreeObserver r3 = r3.getViewTreeObserver()
            r3.addOnGlobalLayoutListener(r0)
        L23:
            r2.f40476b = r4
            r2.f40477c = r5
            r2.f40478d = r6
            r3 = 2
            int[] r3 = new int[r3]
            r2.f40479e = r3
            android.graphics.Rect r3 = new android.graphics.Rect
            r3.<init>()
            r2.f40480f = r3
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void b(android.view.View r2) {
            r1 = this;
            android.view.View r0 = r1.f40482h
            if (r2 != r0) goto Lc
            r2 = 0
            r1.f40481g = r2
            r1.f40482h = r2
            r2 = 1
            r1.f40483i = r2
        Lc:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(androidx.recyclerview.widget.RecyclerView r1, int r2, int r3) {
            r0 = this;
            android.view.View r1 = r0.f40481g
            if (r1 == 0) goto L8
            r0.e(r2, r3)
            return
        L8:
            boolean r1 = r0.f40483i
            if (r1 == 0) goto L12
            r0.e(r2, r3)
            r1 = 0
            r0.f40483i = r1
        L12:
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void d(android.view.View r3) {
            r2 = this;
            int r0 = r3.getId()
            int r1 = r2.f40476b
            if (r0 != r1) goto L1a
            r0 = 0
            r2.f40483i = r0
            int r0 = r2.f40477c
            android.view.View r0 = r3.findViewById(r0)
            r2.f40481g = r0
            if (r0 == 0) goto L1a
            r2.f40482h = r3
            r2.f()
        L1a:
            return
    }

    public final void e(int r5, int r6) {
            r4 = this;
            android.view.View r0 = r4.f40481g
            r1 = 1
            r2 = 0
            int[] r3 = r4.f40479e
            if (r0 == 0) goto Lc
            r0.getLocationOnScreen(r3)
            goto L16
        Lc:
            r0 = r3[r2]
            int r0 = r0 - r5
            r3[r2] = r0
            r5 = r3[r1]
            int r5 = r5 - r6
            r3[r1] = r5
        L16:
            android.view.View r5 = r4.f40481g
            if (r5 == 0) goto L1e
            int r2 = r5.getHeight()
        L1e:
            r5 = r3[r1]
            float r5 = (float) r5
            android.view.View r6 = r4.f40481g
            r0 = 0
            if (r6 == 0) goto L2b
            float r6 = r6.getTranslationY()
            goto L2c
        L2b:
            r6 = r0
        L2c:
            float r5 = r5 - r6
            int r5 = (int) r5
            int r6 = r5 + r2
            android.view.View r1 = r4.f40481g
            if (r1 == 0) goto L38
            r1.getContext()
            goto L47
        L38:
            android.view.View r1 = r4.f40475a
            if (r1 == 0) goto L40
            r1.getContext()
            goto L47
        L40:
            android.view.View r1 = r4.f40482h
            if (r1 == 0) goto L47
            r1.getContext()
        L47:
            android.graphics.Rect r1 = com.apple.android.music.common.I0.l
            int r1 = r1.bottom
            if (r5 >= r1) goto L59
            int r6 = r6 - r1
            if (r6 > 0) goto L53
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L59
        L53:
            int r5 = r2 - r6
            float r5 = (float) r5
            float r6 = (float) r2
            float r0 = r5 / r6
        L59:
            r4.f40484j = r0
            com.apple.android.music.common.I0$b r5 = r4.f40478d
            int r4 = r4.f40477c
            r5.onTitleViewScrolled(r4, r0)
            return
    }

    public final void f() {
            r2 = this;
            android.view.View r0 = r2.f40475a
            if (r0 == 0) goto L25
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.getGlobalVisibleRect(r1)
            android.graphics.Rect r0 = com.apple.android.music.common.I0.l
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L25
            android.graphics.Rect r0 = com.apple.android.music.common.I0.l
            r0.set(r1)
            boolean r0 = r2.f40483i
            if (r0 != 0) goto L25
            android.view.View r0 = r2.f40481g
            if (r0 == 0) goto L25
            r0 = 0
            r2.e(r0, r0)
        L25:
            return
    }
}
