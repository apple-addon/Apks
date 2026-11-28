package M9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements O4.C1812w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.fragment.app.ActivityC2871t f12325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S4.a f12326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.lang.ref.WeakReference<H2.c> f12327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.apple.android.music.common.views.C3547j0 f12328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.animation.ObjectAnimator f12329e;

    public d(androidx.fragment.app.ActivityC2871t r1, S4.a r2) {
            r0 = this;
            r0.<init>()
            r0.f12325a = r1
            r0.f12326b = r2
            H2.c r1 = r2.f19118b
            if (r1 == 0) goto L11
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r1)
            goto L12
        L11:
            r2 = 0
        L12:
            r0.f12327c = r2
            return
    }

    @Override // O4.C1812w.b
    public final void a(O4.C1812w r13, O4.G r14, android.os.Bundle r15) {
            r12 = this;
            r0 = 0
            r1 = 1
            java.lang.String r2 = "controller"
            kotlin.jvm.internal.l.g(r13, r2)
            java.lang.String r2 = "destination"
            kotlin.jvm.internal.l.g(r14, r2)
            boolean r2 = r14 instanceof O4.InterfaceC1800j
            if (r2 == 0) goto L11
            return
        L11:
            java.lang.ref.WeakReference<H2.c> r2 = r12.f12327c
            r3 = 0
            if (r2 == 0) goto L1d
            java.lang.Object r4 = r2.get()
            H2.c r4 = (H2.c) r4
            goto L1e
        L1d:
            r4 = r3
        L1e:
            if (r2 == 0) goto L26
            if (r4 != 0) goto L26
            r13.h(r12)
            return
        L26:
            androidx.fragment.app.t r13 = r12.f12325a
            java.lang.CharSequence r2 = r14.f14635d
            if (r2 != 0) goto L2f
            r15 = r3
            goto Ld1
        L2f:
            java.lang.String r5 = "\\{(.+?)\\}"
            java.util.regex.Pattern r5 = java.util.regex.Pattern.compile(r5)
            java.util.regex.Matcher r5 = r5.matcher(r2)
            java.lang.StringBuffer r6 = new java.lang.StringBuffer
            r6.<init>()
            if (r15 == 0) goto L45
            ci.c r7 = p218k5.b.e(r15)
            goto L47
        L45:
            bi.y r7 = p042bi.y.f36259a
        L47:
            boolean r8 = r5.find()
            if (r8 == 0) goto Lca
            java.lang.String r8 = r5.group(r1)
            if (r8 == 0) goto L9d
            boolean r9 = r7.containsKey(r8)
            if (r9 == 0) goto L9d
            java.lang.String r9 = ""
            r5.appendReplacement(r6, r9)
            java.util.Map r9 = r14.g()
            java.lang.Object r9 = r9.get(r8)
            O4.r r9 = (O4.r) r9
            if (r9 == 0) goto L6d
            O4.N<java.lang.Object> r9 = r9.f14716a
            goto L6e
        L6d:
            r9 = r3
        L6e:
            O4.N$a r10 = O4.N.f14673c
            boolean r11 = kotlin.jvm.internal.l.c(r9, r10)
            if (r11 == 0) goto L88
            kotlin.jvm.internal.l.d(r15)
            java.lang.Object r8 = r10.a(r8, r15)
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            java.lang.String r8 = r13.getString(r8)
            goto L96
        L88:
            kotlin.jvm.internal.l.d(r9)
            kotlin.jvm.internal.l.d(r15)
            java.lang.Object r8 = r9.a(r8, r15)
            java.lang.String r8 = java.lang.String.valueOf(r8)
        L96:
            kotlin.jvm.internal.l.d(r8)
            r6.append(r8)
            goto L47
        L9d:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Could not find \""
            r12.<init>(r13)
            r12.append(r8)
            java.lang.String r13 = "\" in "
            r12.append(r13)
            r12.append(r15)
            java.lang.String r13 = " to fill label \""
            r12.append(r13)
            r12.append(r2)
            r13 = 34
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r12 = r12.toString()
            r13.<init>(r12)
            throw r13
        Lca:
            r5.appendTail(r6)
            java.lang.String r15 = r6.toString()
        Ld1:
            if (r15 == 0) goto L126
            M9.a r2 = new M9.a
            r2.<init>(r13)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r5 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r2 = r2.b(r5)
            M9.b r5 = new M9.b
            r5.<init>(r13)
            M9.c r5 = new M9.c
            r5.<init>(r13)
            androidx.lifecycle.f0 r5 = r13.getViewModelStore()
            androidx.lifecycle.e0$c r6 = r13.getDefaultViewModelProviderFactory()
            s3.a r7 = r13.getDefaultViewModelCreationExtras()
            java.lang.String r8 = "factory"
            kotlin.jvm.internal.l.g(r6, r8)
            u3.d r8 = new u3.d
            r8.<init>(r5, r6, r7)
            java.lang.String r5 = r2.h()
            if (r5 == 0) goto L11e
            java.lang.String r6 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r5 = r6.concat(r5)
            androidx.lifecycle.b0 r2 = r8.a(r5, r2)
            com.apple.android.music.common.MainActivityViewModel r2 = (com.apple.android.music.common.MainActivityViewModel) r2
            androidx.lifecycle.MutableLiveData r2 = r2.getActionBarTitle()
            java.lang.String r15 = r15.toString()
            com.apple.android.music.utils.ExtensionsKt.x(r2, r15)
            goto L126
        L11e:
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r13 = "Local and anonymous classes can not be ViewModels"
            r12.<init>(r13)
            throw r12
        L126:
            S4.a r15 = r12.f12326b
            int r2 = O4.G.f14631f
            Fj.i r2 = O4.G.a.b(r14)
            java.util.Iterator r2 = r2.iterator()
        L132:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L166
            java.lang.Object r5 = r2.next()
            O4.G r5 = (O4.G) r5
            R4.o r6 = r5.f14633b
            int r6 = r6.f16919e
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.util.HashSet r7 = r15.f19117a
            boolean r6 = r7.contains(r6)
            if (r6 != r1) goto L132
            boolean r6 = r5 instanceof O4.H
            if (r6 == 0) goto L164
            R4.o r6 = r14.f14633b
            int r6 = r6.f16919e
            int r7 = O4.H.f14643h
            O4.H r5 = (O4.H) r5
            O4.G r5 = O4.H.a.a(r5)
            R4.o r5 = r5.f14633b
            int r5 = r5.f16919e
            if (r6 != r5) goto L132
        L164:
            r14 = r1
            goto L167
        L166:
            r14 = r0
        L167:
            if (r4 != 0) goto L16f
            if (r14 == 0) goto L16f
            r12.b(r3, r0)
            return
        L16f:
            if (r4 == 0) goto L175
            if (r14 == 0) goto L175
            r14 = r1
            goto L176
        L175:
            r14 = r0
        L176:
            com.apple.android.music.common.views.j0 r15 = r12.f12328d
            if (r15 == 0) goto L182
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r15, r13)
            goto L190
        L182:
            com.apple.android.music.common.views.j0 r15 = new com.apple.android.music.common.views.j0
            r15.<init>(r13)
            r12.f12328d = r15
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r15, r13)
        L190:
            java.lang.Object r13 = r2.component1()
            m.b r13 = (p250m.b) r13
            java.lang.Object r15 = r2.component2()
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r14 == 0) goto L1a6
            r2 = 2132019060(0x7f140774, float:1.9676444E38)
            goto L1a9
        L1a6:
            r2 = 2132019059(0x7f140773, float:1.9676442E38)
        L1a9:
            r12.b(r13, r2)
            if (r14 == 0) goto L1b0
            r14 = 0
            goto L1b2
        L1b0:
            r14 = 1065353216(0x3f800000, float:1.0)
        L1b2:
            if (r15 == 0) goto L1d5
            float r15 = r13.f64615i
            android.animation.ObjectAnimator r2 = r12.f12329e
            if (r2 == 0) goto L1bd
            r2.cancel()
        L1bd:
            java.lang.String r2 = "progress"
            r3 = 2
            float[] r3 = new float[r3]
            r3[r0] = r15
            r3[r1] = r14
            android.animation.ObjectAnimator r13 = android.animation.ObjectAnimator.ofFloat(r13, r2, r3)
            r12.f12329e = r13
            java.lang.String r12 = "null cannot be cast to non-null type android.animation.ObjectAnimator"
            kotlin.jvm.internal.l.e(r13, r12)
            r13.start()
            return
        L1d5:
            r13.setProgress(r14)
            return
    }

    public final void b(p250m.b r5, int r6) {
            r4 = this;
            androidx.fragment.app.t r4 = r4.f12325a
            boolean r0 = r4 instanceof p212k.d
            r1 = 0
            if (r0 == 0) goto La
            k.d r4 = (p212k.d) r4
            goto Lb
        La:
            r4 = r1
        Lb:
            if (r4 == 0) goto L12
            k.a r0 = r4.P()
            goto L13
        L12:
            r0 = r1
        L13:
            java.lang.String r2 = "Activity "
            if (r0 == 0) goto L5c
            if (r5 == 0) goto L1b
            r3 = 1
            goto L1c
        L1b:
            r3 = 0
        L1c:
            r0.m(r3)
            if (r4 == 0) goto L2f
            k.f r0 = r4.O()
            k.h r0 = (p212k.h) r0
            r0.getClass()
            k.h$b r1 = new k.h$b
            r1.<init>(r0)
        L2f:
            if (r1 == 0) goto L41
            k.h r4 = r1.f61620a
            r4.G()
            k.a r4 = r4.f61580L
            if (r4 == 0) goto L40
            r4.s(r5)
            r4.q(r6)
        L40:
            return
        L41:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r2)
            r5.append(r4)
            java.lang.String r4 = " does not have an DrawerToggleDelegate set"
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
        L5c:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r2)
            r5.append(r4)
            java.lang.String r4 = " does not have an ActionBar set via setSupportActionBar()"
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }
}
