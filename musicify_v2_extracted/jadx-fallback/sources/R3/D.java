package R3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f16504b;

    public /* synthetic */ D(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f16503a = r2
            r0.f16504b = r1
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            r0 = 1
            java.lang.Object r1 = r3.f16504b
            int r3 = r3.f16503a
            switch(r3) {
                case 0: goto L7d;
                case 1: goto L49;
                case 2: goto L43;
                default: goto L8;
            }
        L8:
            com.google.android.material.search.SearchView r1 = (com.google.android.material.search.SearchView) r1
            android.widget.EditText r3 = r1.f54972k
            boolean r2 = r3.requestFocus()
            if (r2 == 0) goto L17
            r2 = 8
            r3.sendAccessibilityEvent(r2)
        L17:
            boolean r1 = r1.f54964e0
            if (r1 == 0) goto L33
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            x2.W r1 = x2.E.j.c(r3)
            if (r1 == 0) goto L33
            x2.W$a r3 = r1.f82834a
            x2.v r0 = r3.f82836b
            x2.v$b r0 = r0.f82884a
            r0.b()
            r0 = 0
            android.view.WindowInsetsController r3 = r3.f82835a
            r3.show(r0)
            goto L42
        L33:
            android.content.Context r1 = r3.getContext()
            java.lang.Class<android.view.inputmethod.InputMethodManager> r2 = android.view.inputmethod.InputMethodManager.class
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            r1.showSoftInput(r3, r0)
        L42:
            return
        L43:
            e.m r1 = (p089e.m) r1
            p089e.m.a(r1)
            return
        L49:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r2 = "release() isReleased: "
            r3.<init>(r2)
            androidx.media3.exoplayer.drm.b$d r1 = (androidx.media3.exoplayer.drm.b.d) r1
            boolean r2 = r1.f31906c
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            C3.C1005x.b(r3)
            boolean r3 = r1.f31906c
            if (r3 == 0) goto L63
            goto L7c
        L63:
            androidx.media3.exoplayer.drm.f r3 = r1.f31905b
            if (r3 == 0) goto L73
            java.lang.String r3 = "release() releasing session..."
            C3.C1005x.b(r3)
            androidx.media3.exoplayer.drm.f r3 = r1.f31905b
            androidx.media3.exoplayer.drm.j$a r2 = r1.f31904a
            r3.d(r2)
        L73:
            androidx.media3.exoplayer.drm.b r3 = r1.f31907d
            java.util.Set<androidx.media3.exoplayer.drm.b$d> r3 = r3.f31892n
            r3.remove(r1)
            r1.f31906c = r0
        L7c:
            return
        L7d:
            R3.F r1 = (R3.F) r1
            boolean r3 = r1.f16548t0
            if (r3 != 0) goto L8b
            R3.u$a r3 = r1.f16513U
            r3.getClass()
            r3.c(r1)
        L8b:
            return
    }
}
