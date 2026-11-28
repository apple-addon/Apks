package Cf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2145b;

    public /* synthetic */ h(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2144a = r2
            r0.f2145b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            r0 = 0
            java.lang.Object r1 = r3.f2145b
            int r3 = r3.f2144a
            switch(r3) {
                case 0: goto L5a;
                case 1: goto L53;
                case 2: goto L4d;
                case 3: goto L47;
                default: goto L8;
            }
        L8:
            com.google.android.material.search.SearchView r1 = (com.google.android.material.search.SearchView) r1
            android.widget.EditText r3 = r1.f54972k
            r3.clearFocus()
            com.google.android.material.search.SearchBar r2 = r1.f54953V
            if (r2 == 0) goto L16
            r2.requestFocus()
        L16:
            boolean r1 = r1.f54964e0
            if (r1 == 0) goto L31
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            x2.W r1 = x2.E.j.c(r3)
            if (r1 == 0) goto L31
            x2.W$a r3 = r1.f82834a
            x2.v r1 = r3.f82836b
            x2.v$b r1 = r1.f82884a
            r1.a()
            android.view.WindowInsetsController r3 = r3.f82835a
            r3.hide(r0)
            goto L46
        L31:
            android.content.Context r1 = r3.getContext()
            java.lang.Class<android.view.inputmethod.InputMethodManager> r2 = android.view.inputmethod.InputMethodManager.class
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            if (r1 == 0) goto L46
            android.os.IBinder r3 = r3.getWindowToken()
            r1.hideSoftInputFromWindow(r3, r0)
        L46:
            return
        L47:
            com.google.android.material.carousel.CarouselLayoutManager r1 = (com.google.android.material.carousel.CarouselLayoutManager) r1
            r1.n1()
            return
        L4d:
            N4.a r1 = (N4.a) r1
            r1.n()
            return
        L53:
            r3 = 1
            Gf.g r1 = (Gf.g) r1
            r1.t(r3)
            return
        L5a:
            com.google.android.material.sidesheet.SideSheetBehavior$d r1 = (com.google.android.material.sidesheet.SideSheetBehavior.d) r1
            r1.f55023b = r0
            com.google.android.material.sidesheet.SideSheetBehavior r3 = r1.f55025d
            H2.d r0 = r3.f55015j
            if (r0 == 0) goto L70
            boolean r0 = r0.g()
            if (r0 == 0) goto L70
            int r3 = r1.f55022a
            r1.a(r3)
            goto L7a
        L70:
            int r0 = r3.f55014h
            r2 = 2
            if (r0 != r2) goto L7a
            int r0 = r1.f55022a
            r3.y(r0)
        L7a:
            return
    }
}
