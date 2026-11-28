package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class V implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18681c;

    public /* synthetic */ V(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f18679a = r2
            r0.f18680b = r1
            r0.f18681c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r11.f18681c
            java.lang.Object r4 = r11.f18680b
            int r11 = r11.f18679a
            switch(r11) {
                case 0: goto L18b;
                case 1: goto Lb6;
                case 2: goto L29;
                default: goto Lc;
            }
        Lc:
            e0.g r12 = (p090e0.g) r12
            oi.a r4 = (p308oi.a) r4
            r4.invoke()
            O4.u r3 = (O4.C1810u) r3
            if (r3 == 0) goto L21
            java.lang.Object r11 = r3.invoke()
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r1 = r11.booleanValue()
        L21:
            if (r1 == 0) goto L26
            r12.close()
        L26:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L29:
            com.apple.android.music.common.y r12 = (com.apple.android.music.common.C3569y) r12
            com.apple.android.music.common.MainActivity r4 = (com.apple.android.music.common.MainActivity) r4
            if (r4 == 0) goto L34
            com.google.android.material.navigation.NavigationView r11 = r4.g1()
            goto L35
        L34:
            r11 = r0
        L35:
            if (r11 == 0) goto Lb3
            com.apple.android.music.common.fragment.MusicContentFragment r3 = (com.apple.android.music.common.fragment.MusicContentFragment) r3
            android.view.LayoutInflater r1 = r3.getLayoutInflater()
            q8.W2 r5 = androidx.databinding.g.f30585b
            r6 = 2131558919(0x7f0d0207, float:1.8743167E38)
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.g.d(r1, r6, r11, r2, r5)
            q8.j3 r1 = (p338q8.AbstractC5954j3) r1
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            r1.g0(r5)
            com.apple.android.music.common.MainActivityViewModel r3 = r3.r1()
            androidx.lifecycle.MutableLiveData r3 = r3.getLiveStatusBarHeight()
            r1.r0(r3)
            if (r12 == 0) goto L64
            com.apple.android.music.common.z r12 = r12.f42696a
            if (r12 == 0) goto L64
            java.lang.String r0 = r12.p()
        L64:
            r1.setTitle(r0)
            r1.o0(r2)
            com.apple.android.music.common.views.j0 r12 = new com.apple.android.music.common.views.j0
            android.content.Context r0 = r11.getContext()
            java.lang.String r3 = "getContext(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            r12.<init>(r0)
            r0 = 0
            r12.setProgress(r0)
            android.content.Context r0 = r11.getContext()
            r3 = 2131099915(0x7f06010b, float:1.7812197E38)
            int r0 = r0.getColor(r3)
            android.graphics.Paint r3 = r12.f64607a
            int r5 = r3.getColor()
            if (r0 == r5) goto L95
            r3.setColor(r0)
            r12.invalidateSelf()
        L95:
            r1.q0(r12)
            D1.g r12 = new D1.g
            r0 = 6
            r12.<init>(r4, r0)
            r1.p0(r12)
            rf.l r11 = r11.f54921j
            android.widget.LinearLayout r12 = r11.f75066b
            android.view.View r0 = r1.f30564d
            r12.addView(r0)
            com.google.android.material.internal.NavigationMenuView r11 = r11.f75064a
            int r12 = r11.getPaddingBottom()
            r11.setPadding(r2, r2, r2, r12)
        Lb3:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        Lb6:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            int r11 = com.apple.android.music.common.MainActivity.f40503n1
            boolean r11 = r12.booleanValue()
            if (r11 != 0) goto L18a
            Ea.a r11 = Ea.a.f3290a
            r11.getClass()
            android.content.Intent r4 = (android.content.Intent) r4
            com.apple.android.music.common.MainActivity r3 = (com.apple.android.music.common.MainActivity) r3
            java.lang.String r11 = "activity"
            kotlin.jvm.internal.l.g(r3, r11)
            java.lang.String r11 = "query"
            java.lang.String r11 = r4.getStringExtra(r11)
            if (r11 == 0) goto L18a
            boolean r12 = Gj.A.Q(r11)
            if (r12 == 0) goto Lde
            goto L18a
        Lde:
            Ea.a$a r8 = new Ea.a$a
            java.lang.ref.WeakReference r12 = new java.lang.ref.WeakReference
            r12.<init>(r3)
            r8.<init>(r12)
            android.os.Bundle r12 = r4.getExtras()
            Ea.b r3 = Ea.b.f3295a
            r3.getClass()
            Ea.b.f3300f = r2
            Ea.b.f3297c = r11
            int r11 = r11.length()
            if (r11 != 0) goto Lff
            java.lang.String r11 = "music"
            Ea.b.f3297c = r11
        Lff:
            if (r12 == 0) goto L16d
            Ea.b.l(r12)
            java.lang.String r11 = "android.intent.extra.focus"
            java.lang.String r11 = r12.getString(r11)
            if (r11 == 0) goto L16d
            java.lang.String r3 = "android.intent.extra.user_query"
            java.lang.String r3 = r12.getString(r3)
            Ea.b.f3298d = r3
            if (r3 == 0) goto L120
            java.lang.String r4 = "playlist"
            boolean r2 = Gj.A.F(r3, r4, r2)
            if (r2 != r1) goto L120
            java.lang.String r11 = "vnd.android.cursor.item/playlist"
        L120:
            Ea.b$c$a r1 = Ea.b.c.Companion
            r1.getClass()
            java.lang.String r11 = Ea.b.c.a.a(r11)
            java.lang.String r1 = "android.intent.extra.title"
            if (r11 != 0) goto L13a
            java.lang.String r2 = r12.getString(r1)
            if (r2 == 0) goto L16b
            java.lang.String r12 = r12.getString(r1)
            Ea.b.f3297c = r12
            goto L16b
        L13a:
            java.lang.String r2 = "android.intent.extra.artist"
            boolean r3 = r12.containsKey(r2)
            if (r3 == 0) goto L148
            java.lang.String r2 = r12.getString(r2)
            Ea.b.f3299e = r2
        L148:
            java.lang.String r2 = "PLAYLIST"
            boolean r2 = r11.equals(r2)
            if (r2 == 0) goto L16b
            java.lang.String r2 = r12.getString(r1)
            if (r2 == 0) goto L15b
            java.lang.String r12 = r12.getString(r1)
            goto L169
        L15b:
            java.lang.String r12 = Ea.b.f3297c
            if (r12 == 0) goto L168
            java.lang.String r1 = " playlist"
            java.lang.String r2 = ""
            java.lang.String r12 = Gj.w.B(r12, r1, r2)
            goto L169
        L168:
            r12 = r0
        L169:
            Ea.b.f3297c = r12
        L16b:
            r7 = r11
            goto L16e
        L16d:
            r7 = r0
        L16e:
            java.lang.String r9 = Ea.b.f3297c
            com.apple.android.music.AppleMusicApplication r11 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r6 = com.apple.android.music.AppleMusicApplication.a.a()
            Uj.d r11 = Ea.b.f3302h
            Ea.k r5 = new Ea.k
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            r12 = 3
            Nj.C1699g.c(r11, r0, r0, r5, r12)
            ia.a r11 = p182ia.a.f59741a
            r11.getClass()
            p182ia.a.c(r8)
        L18a:
            return r0
        L18b:
            m1.y0 r12 = (p252m1.y0) r12
            if (r12 == 0) goto L19a
            S.a0 r3 = (S.C2046a0) r3
            int r2 = r3.d(r12)
            int r11 = r3.a(r12)
            goto L19b
        L19a:
            r11 = r2
        L19b:
            long r0 = F.C1100h.a(r2, r11)
            F.h r11 = new F.h
            r11.<init>(r0)
            S.W r4 = (S.W) r4
            r4.f18689g = r11
            r4.f18687e = r12
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
