package Yb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26941a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f26942b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26945e;

    public /* synthetic */ j(int r2, com.apple.android.music.ui.fragment.WebViewFragment.a r3, p506z0.InterfaceC6996r0 r4, p506z0.InterfaceC7000t0 r5) {
            r1 = this;
            r0 = 0
            r1.f26941a = r0
            r1.<init>()
            r1.f26942b = r2
            r1.f26943c = r3
            r1.f26944d = r4
            r1.f26945e = r5
            return
    }

    public /* synthetic */ j(O0.i r2, int r3, java.util.List r4, com.apple.android.music.radio3.RadioScheduleFragment r5) {
            r1 = this;
            r0 = 1
            r1.f26941a = r0
            r1.<init>()
            r1.f26943c = r2
            r1.f26942b = r3
            r1.f26944d = r4
            r1.f26945e = r5
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r15) {
            r14 = this;
            java.lang.Object r0 = r14.f26943c
            java.lang.Object r1 = r14.f26944d
            r2 = 0
            r3 = 1
            java.lang.Object r4 = r14.f26945e
            int r5 = r14.f26941a
            switch(r5) {
                case 0: goto L4f;
                default: goto Ld;
            }
        Ld:
            r6 = r15
            U.E r6 = (U.E) r6
            int r15 = com.apple.android.music.radio3.RadioScheduleFragment.f48281d
            java.lang.String r15 = "$this$LazyColumn"
            kotlin.jvm.internal.l.g(r6, r15)
            com.apple.android.music.radio3.RadioScheduleFragment$c r15 = new com.apple.android.music.radio3.RadioScheduleFragment$c
            com.apple.android.music.radio3.RadioScheduleFragment r4 = (com.apple.android.music.radio3.RadioScheduleFragment) r4
            r15.<init>(r4)
            H0.h r5 = new H0.h
            r7 = 2084732565(0x7c427e95, float:4.039492E36)
            r5.<init>(r7, r15, r3)
            r15 = 3
            U.E.f(r6, r2, r5, r15)
            H0.h r5 = p300oa.a.f67112b
            U.E.f(r6, r2, r5, r15)
            oa.j r11 = new oa.j
            r11.<init>(r4)
            b0.P r12 = new b0.P
            r12.<init>(r4, r3)
            r9 = r1
            java.util.List r9 = (java.util.List) r9
            r10 = 0
            r7 = r0
            O0.i r7 = (O0.i) r7
            int r8 = r14.f26942b
            r13 = 18
            Sb.G3.a(r6, r7, r8, r9, r10, r11, r12, r13)
            H0.h r14 = p300oa.a.f67113c
            U.E.f(r6, r2, r14, r15)
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
        L4f:
            android.webkit.WebView r15 = (android.webkit.WebView) r15
            int r3 = com.apple.android.music.ui.fragment.WebViewFragment.f50643a
            java.lang.String r3 = "webView"
            kotlin.jvm.internal.l.g(r15, r3)
            z0.r0 r1 = (p506z0.InterfaceC6996r0) r1
            int r3 = r1.p()
            int r14 = r14.f26942b
            if (r14 == r3) goto L75
            com.apple.android.music.ui.fragment.WebViewFragment$a r0 = (com.apple.android.music.ui.fragment.WebViewFragment.a) r0
            r15.setWebViewClient(r0)
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            java.lang.Object r0 = r4.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r15.evaluateJavascript(r0, r2)
            r1.f(r14)
        L75:
            kotlin.Unit r14 = kotlin.Unit.f62964a
            return r14
    }
}
