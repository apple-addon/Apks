package p132g0;

/* JADX INFO: renamed from: g0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4984b implements p172i0.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f58392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.l<p132g0.v, p132g0.v> f58393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.a<p252m1.A> f58394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K.Q0 f58395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final M0.t f58396e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final M0.s f58397f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Y9.i f58398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public android.view.ActionMode f58399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public J4.g4 f58400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.lang.Runnable f58401j;

    /* JADX INFO: renamed from: g0.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p132g0.v {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p132g0.C4984b.C0689b f58402a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Sa.C2143q f58403b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final K.C1567x f58404c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.view.View f58405d;

        public a(p132g0.C4984b.C0689b r1, Sa.C2143q r2, K.C1567x r3, android.view.View r4) {
                r0 = this;
                r0.<init>()
                r0.f58402a = r1
                r0.f58403b = r2
                r0.f58404c = r3
                r0.f58405d = r4
                return
        }

        @Override // p132g0.v
        public final U0.d a() {
                r0 = this;
                K.x r0 = r0.f58404c
                java.lang.Object r0 = r0.invoke()
                U0.d r0 = (U0.d) r0
                return r0
        }

        @Override // p132g0.v
        public final boolean b(android.view.Menu r1) {
                r0 = this;
                r0.d(r1)
                int r0 = r1.size()
                if (r0 <= 0) goto Lb
                r0 = 1
                return r0
            Lb:
                r0 = 0
                return r0
        }

        @Override // p132g0.v
        public final boolean c(android.view.Menu r1) {
                r0 = this;
                boolean r0 = r0.d(r1)
                return r0
        }

        public final boolean d(android.view.Menu r17) {
                r16 = this;
                r0 = r16
                r1 = r17
                Sa.q r2 = r0.f58403b
                java.lang.Object r2 = r2.invoke()
                e0.c r2 = (p090e0.c) r2
                r3 = 0
                boolean r3 = kotlin.jvm.internal.l.c(r2, r3)
                r4 = 0
                if (r3 == 0) goto L15
                return r4
            L15:
                r1.clear()
                java.lang.Object r2 = r2.f57066a
                r3 = r2
                java.util.Collection r3 = (java.util.Collection) r3
                int r3 = r3.size()
                r5 = 1
                r6 = r4
                r7 = r5
                r8 = r7
            L25:
                if (r6 >= r3) goto Lc9
                java.lang.Object r9 = r2.get(r6)
                e0.b r9 = (p090e0.b) r9
                boolean r10 = r9 instanceof p090e0.d
                r11 = 2
                if (r10 == 0) goto L4d
                int r10 = r7 + 1
                r12 = r9
                e0.d r12 = (p090e0.d) r12
                java.lang.String r12 = r12.f57067b
                android.view.MenuItem r7 = r1.add(r8, r7, r7, r12)
                r7.setShowAsAction(r11)
                g0.a r11 = new g0.a
                e0.d r9 = (p090e0.d) r9
                r11.<init>(r9, r0)
                r7.setOnMenuItemClickListener(r11)
            L4a:
                r7 = r10
                goto Lc4
            L4d:
                boolean r10 = r9 instanceof p090e0.h
                if (r10 == 0) goto Lbe
                int r10 = r7 + 1
                android.view.View r12 = r0.f58405d
                android.content.Context r12 = r12.getContext()
                e0.h r9 = (p090e0.h) r9
                android.view.textclassifier.TextClassification r13 = r9.f57076b
                int r9 = r9.f57077c
                r14 = 16908353(0x1020041, float:2.387741E-38)
                if (r9 >= 0) goto L7f
                java.lang.CharSequence r9 = r13.getLabel()
                android.view.MenuItem r7 = r1.add(r14, r14, r7, r9)
                r7.setShowAsAction(r11)
                android.graphics.drawable.Drawable r9 = r13.getIcon()
                r7.setIcon(r9)
                g0.C r9 = new g0.C
                r9.<init>(r12, r13)
                r7.setOnMenuItemClickListener(r9)
                goto L4a
            L7f:
                if (r9 != 0) goto L83
                r15 = r5
                goto L84
            L83:
                r15 = r4
            L84:
                java.util.List r13 = r13.getActions()
                java.lang.Object r9 = r13.get(r9)
                android.app.RemoteAction r9 = (android.app.RemoteAction) r9
                if (r15 == 0) goto L92
                r13 = r14
                goto L93
            L92:
                r13 = r4
            L93:
                java.lang.CharSequence r4 = r9.getTitle()
                android.view.MenuItem r4 = r1.add(r14, r13, r7, r4)
                if (r15 == 0) goto L9e
                goto L9f
            L9e:
                r11 = 0
            L9f:
                r4.setShowAsAction(r11)
                if (r15 != 0) goto Laa
                boolean r7 = r9.shouldShowIcon()
                if (r7 == 0) goto Lb5
            Laa:
                android.graphics.drawable.Icon r7 = r9.getIcon()
                android.graphics.drawable.Drawable r7 = r7.loadDrawable(r12)
                r4.setIcon(r7)
            Lb5:
                g0.D r7 = new g0.D
                r7.<init>(r9)
                r4.setOnMenuItemClickListener(r7)
                goto L4a
            Lbe:
                boolean r4 = r9 instanceof p090e0.f
                if (r4 == 0) goto Lc4
                int r8 = r8 + 1
            Lc4:
                int r6 = r6 + 1
                r4 = 0
                goto L25
            Lc9:
                return r5
        }

        @Override // p132g0.v
        public final void onDestroyActionMode() {
                r0 = this;
                g0.b$b r0 = r0.f58402a
                r0.close()
                return
        }
    }

    /* JADX INFO: renamed from: g0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0689b implements p090e0.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Pj.c f58406a;

        public C0689b() {
                r3 = this;
                r3.<init>()
                r0 = 7
                r1 = 0
                r2 = 0
                Pj.c r0 = Pj.k.a(r1, r0, r2)
                r3.f58406a = r0
                return
        }

        @Override // p090e0.g
        public final void close() {
                r1 = this;
                Pj.c r1 = r1.f58406a
                kotlin.Unit r0 = kotlin.Unit.f62964a
                r1.e(r0)
                return
        }
    }

    public C4984b(android.view.View r1, p308oi.l<? super p132g0.v, ? extends p132g0.v> r2, p308oi.a<? extends p252m1.A> r3) {
            r0 = this;
            r0.<init>()
            r0.f58392a = r1
            r0.f58393b = r2
            r0.f58394c = r3
            K.Q0 r1 = new K.Q0
            r1.<init>()
            r0.f58395d = r1
            M0.t r1 = new M0.t
            bi.d r2 = new bi.d
            r3 = 5
            r2.<init>(r0, r3)
            r1.<init>(r2)
            r0.f58396e = r1
            M0.s r1 = new M0.s
            r2 = 11
            r1.<init>(r0, r2)
            r0.f58397f = r1
            Y9.i r1 = new Y9.i
            r2 = 9
            r1.<init>(r0, r2)
            r0.f58398g = r1
            return
    }

    @Override // p172i0.i
    public final java.lang.Object a(p172i0.h r4, p150gi.i r5) {
            r3 = this;
            g0.c r0 = new g0.c
            r1 = 0
            r0.<init>(r3, r4, r1)
            K.O0 r4 = K.O0.Default
            K.Q0 r3 = r3.f58395d
            r3.getClass()
            K.R0 r2 = new K.R0
            r2.<init>(r4, r3, r0, r1)
            java.lang.Object r3 = Nj.H.e(r2, r5)
            fi.a r4 = p129fi.a.COROUTINE_SUSPENDED
            if (r3 != r4) goto L1b
            return r3
        L1b:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
