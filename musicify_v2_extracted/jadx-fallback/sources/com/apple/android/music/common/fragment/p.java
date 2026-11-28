package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class p extends androidx.recyclerview.widget.RecyclerView.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f41584a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.lang.Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.recyclerview.widget.RecyclerView f41585a;

        public a(androidx.recyclerview.widget.RecyclerView r1, androidx.recyclerview.widget.RecyclerView r2) {
                r0 = this;
                r0.<init>()
                r0.f41585a = r2
                return
        }

        @Override // java.lang.Runnable
        public final void run() {
                r14 = this;
                androidx.recyclerview.widget.RecyclerView r14 = r14.f41585a
                int r0 = r14.getChildCount()
                r1 = 0
                r2 = r1
            L8:
                if (r2 >= r0) goto L63
                android.view.View r3 = r14.getChildAt(r2)
                java.util.Objects.toString(r3)
                boolean r4 = r3 instanceof com.google.android.material.internal.NavigationMenuItemView
                r5 = 0
                r6 = 10
                if (r4 == 0) goto L36
                com.google.android.material.internal.NavigationMenuItemView r3 = (com.google.android.material.internal.NavigationMenuItemView) r3
                r4 = 2131362545(0x7f0a02f1, float:1.8344874E38)
                android.view.View r3 = r3.findViewById(r4)
                android.widget.TextView r3 = (android.widget.TextView) r3
                Ba.q r4 = p036bc.x.f35864a
                java.lang.Boolean r7 = java.lang.Boolean.FALSE
                java.lang.Object r4 = r4.invoke(r7)
                bc.g r4 = (p036bc.g) r4
                g8.a r4 = r4.l
                kotlin.jvm.internal.l.d(r3)
                com.apple.android.music.utils.i1.q(r3, r5, r4, r1, r6)
                goto L60
            L36:
                boolean r4 = r3 instanceof android.widget.TextView
                if (r4 == 0) goto L60
                g8.a r7 = new g8.a
                android.widget.TextView r3 = (android.widget.TextView) r3
                float r4 = r3.getTextSize()
                android.content.Context r8 = r3.getContext()
                float r4 = com.apple.android.music.utils.f1.c(r4, r8)
                r8 = 4294967296(0x100000000, double:2.121995791E-314)
                long r8 = O1.q.p(r8, r4)
                r10 = 2131296287(0x7f09001f, float:1.8210486E38)
                r12 = 0
                r11 = 28
                r7.<init>(r8, r10, r11, r12)
                com.apple.android.music.utils.i1.q(r3, r5, r7, r1, r6)
            L60:
                int r2 = r2 + 1
                goto L8
            L63:
                return
        }
    }

    public p(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            r0.f41584a = r1
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @android.annotation.SuppressLint({"RestrictedApi"})
    public final void a() {
            r1 = this;
            com.apple.android.music.common.fragment.p$a r0 = new com.apple.android.music.common.fragment.p$a
            androidx.recyclerview.widget.RecyclerView r1 = r1.f41584a
            r0.<init>(r1, r1)
            p468x2.ViewTreeObserverOnPreDrawListenerC6775t.a(r1, r0)
            return
    }
}
