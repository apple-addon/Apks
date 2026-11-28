package com.apple.android.music.ui.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0007\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/ui/fragment/WebViewFragment;", "LYb/f;", "<init>", "()V", "", "jsInjectedPadding", "", "prevBottomPaddingDp", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewFragment extends Yb.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f50643a = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends android.webkit.WebViewClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f50645b;

        public a(p506z0.InterfaceC7000t0 r1, java.lang.String r2) {
                r0 = this;
                r0.f50644a = r2
                r0.f50645b = r1
                r0.<init>()
                return
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(android.webkit.WebView r2, java.lang.String r3) {
                r1 = this;
                super.onPageFinished(r2, r3)
                r3 = 0
                if (r2 == 0) goto L13
                int r0 = com.apple.android.music.ui.fragment.WebViewFragment.f50643a
                z0.t0 r0 = r1.f50645b
                java.lang.Object r0 = r0.getValue()
                java.lang.String r0 = (java.lang.String) r0
                r2.evaluateJavascript(r0, r3)
            L13:
                java.lang.String r1 = r1.f50644a
                if (r1 == 0) goto L1c
                if (r2 == 0) goto L1c
                r2.evaluateJavascript(r1, r3)
            L1c:
                return
        }
    }

    public WebViewFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Yb.f
    @android.annotation.SuppressLint({"SetJavaScriptEnabled"})
    public final void PageContent(p506z0.InterfaceC6988n r14, int r15) {
            r13 = this;
            r0 = 27036647(0x19c8be7, float:5.75061E-38)
            r14.P(r0)
            android.os.Bundle r0 = r13.requireArguments()
            java.lang.String r1 = "webpage_url"
            java.lang.String r6 = r0.getString(r1)
            android.os.Bundle r0 = r13.requireArguments()
            java.lang.String r1 = "webpage_title"
            java.lang.String r1 = r0.getString(r1)
            android.os.Bundle r0 = r13.requireArguments()
            java.lang.String r2 = "webpage_javascript"
            java.lang.String r7 = r0.getString(r2)
            O0.i$a r0 = O0.i.a.f14365a
            Sb.v r2 = Sb.C2298v.f20504a
            r8 = 1
            r3 = 0
            if (r1 != 0) goto L2e
            r4 = r8
            goto L2f
        L2e:
            r4 = r3
        L2f:
            r2.getClass()
            r9 = 48
            S.T0 r2 = Sb.C2298v.g(r4, r14, r9, r3)
            O0.i r0 = S.O0.e(r0, r2)
            S.e$l r2 = S.C2057e.f18733c
            O0.e$a r4 = O0.c.a.f14350m
            S.z r2 = S.C2099x.a(r2, r4, r14, r3)
            long r3 = r14.m()
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r14.q()
            O0.i r0 = O0.h.c(r0, r14)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r11 = r14.k()
            if (r11 == 0) goto L180
            r14.G()
            boolean r11 = r14.g()
            if (r11 == 0) goto L6e
            r14.H(r10)
            goto L71
        L6e:
            r14.r()
        L71:
            o1.g$a$c r10 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r10, r14)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r2, r14)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r14, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r14, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r0, r2, r14)
            r0 = 1660279146(0x62f5d96a, float:2.2675593E21)
            r14.P(r0)
            if (r1 == 0) goto La0
            Ba.C r0 = Ba.C.f988a
            r5 = 2
            r2 = 0
            r4 = 384(0x180, float:5.38E-43)
            r3 = r14
            r0.d(r1, r2, r3, r4, r5)
        La0:
            r14.J()
            r0 = 0
            S.T0 r0 = Sb.C2298v.d(r0, r14, r9, r8)
            float r0 = r0.f18673e
            int r0 = p347qi.a.b(r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "document.body.style.paddingBottom = '"
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r2 = "px';"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            z0.t0 r1 = C4.f.j(r1, r14)
            r2 = 1660297034(0x62f61f4a, float:2.2700768E21)
            r14.P(r2)
            java.lang.Object r2 = r14.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto Ldb
            com.apple.android.music.ui.fragment.WebViewFragment$a r2 = new com.apple.android.music.ui.fragment.WebViewFragment$a
            r2.<init>(r1, r7)
            r14.t(r2)
        Ldb:
            com.apple.android.music.ui.fragment.WebViewFragment$a r2 = (com.apple.android.music.ui.fragment.WebViewFragment.a) r2
            r4 = 1660312864(0x62f65d20, float:2.2723047E21)
            java.lang.Object r4 = A.b.c(r14, r4)
            if (r4 != r3) goto Lf0
            z0.A0 r4 = new z0.A0
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r4.<init>(r7)
            r14.t(r4)
        Lf0:
            z0.r0 r4 = (p506z0.InterfaceC6996r0) r4
            r14.J()
            r7 = 1065353216(0x3f800000, float:1.0)
            double r9 = (double) r7
            r11 = 0
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 <= 0) goto Lff
            goto L104
        Lff:
            java.lang.String r9 = "invalid weight; must be greater than zero"
            T.a.a(r9)
        L104:
            S.x0 r9 = new S.x0
            r9.<init>(r7, r8)
            r7 = 1660328315(0x62f6997b, float:2.2744792E21)
            r14.P(r7)
            boolean r7 = r14.O(r6)
            java.lang.Object r8 = r14.A()
            if (r7 != 0) goto L11b
            if (r8 != r3) goto L124
        L11b:
            O.b0 r8 = new O.b0
            r7 = 2
            r8.<init>(r2, r7, r6)
            r14.t(r8)
        L124:
            oi.l r8 = (p308oi.l) r8
            r6 = 1660389799(0x62f789a7, float:2.2831323E21)
            java.lang.Object r6 = A.b.c(r14, r6)
            if (r6 != r3) goto L138
            Fj.o r6 = new Fj.o
            r7 = 4
            r6.<init>(r7)
            r14.t(r6)
        L138:
            oi.l r6 = (p308oi.l) r6
            r14.J()
            r7 = 1660371525(0x62f74245, float:2.2805605E21)
            r14.P(r7)
            boolean r7 = r14.e(r0)
            boolean r10 = r14.O(r1)
            r7 = r7 | r10
            java.lang.Object r10 = r14.A()
            if (r7 != 0) goto L154
            if (r10 != r3) goto L15c
        L154:
            Yb.j r10 = new Yb.j
            r10.<init>(r0, r2, r4, r1)
            r14.t(r10)
        L15c:
            r4 = r10
            oi.l r4 = (p308oi.l) r4
            r14.J()
            r7 = 4
            r2 = 0
            r3 = r6
            r6 = 3072(0xc00, float:4.305E-42)
            r5 = r14
            r0 = r8
            r1 = r9
            R1.e.a(r0, r1, r2, r3, r4, r5, r6, r7)
            r14.u()
            Ba.C r0 = Ba.C.f988a
            r3 = 0
            r4 = 0
            r1 = 0
            r6 = 24576(0x6000, float:3.4438E-41)
            r7 = 15
            r0.a(r1, r2, r3, r4, r5, r6, r7)
            r14.J()
            return
        L180:
            Nj.K.g()
            r0 = 0
            throw r0
    }
}
