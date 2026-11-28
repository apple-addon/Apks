package O4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f14748b;

    public /* synthetic */ z(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f14747a = r2
            r0.f14748b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r8 = this;
            r0 = 1
            r1 = 0
            java.lang.Object r2 = r8.f14748b
            int r8 = r8.f14747a
            switch(r8) {
                case 0: goto Le1;
                case 1: goto Ld5;
                case 2: goto Lc4;
                case 3: goto Lb8;
                case 4: goto Laa;
                case 5: goto La1;
                case 6: goto L6a;
                case 7: goto L5d;
                case 8: goto L53;
                default: goto L9;
            }
        L9:
            z1.t r2 = (p507z1.C7031t) r2
            java.util.ArrayList r8 = r2.f86409e
            boolean r2 = r8.isEmpty()
            if (r2 == 0) goto L14
            goto L42
        L14:
            r1 = 0
            java.lang.Object r1 = r8.get(r1)
            r2 = r1
            z1.v r2 = (p507z1.C7033v) r2
            H1.d r2 = r2.f86417a
            float r2 = r2.c()
            int r3 = p042bi.o.s(r8)
            if (r0 > r3) goto L42
            r4 = r0
        L29:
            java.lang.Object r5 = r8.get(r4)
            r6 = r5
            z1.v r6 = (p507z1.C7033v) r6
            H1.d r6 = r6.f86417a
            float r6 = r6.c()
            int r7 = java.lang.Float.compare(r2, r6)
            if (r7 >= 0) goto L3e
            r1 = r5
            r2 = r6
        L3e:
            if (r4 == r3) goto L42
            int r4 = r4 + r0
            goto L29
        L42:
            z1.v r1 = (p507z1.C7033v) r1
            if (r1 == 0) goto L4d
            H1.d r8 = r1.f86417a
            float r8 = r8.c()
            goto L4e
        L4d:
            r8 = 0
        L4e:
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            return r8
        L53:
            int r8 = p453w7.i0.f80492a
            oi.a r2 = (p308oi.a) r2
            r2.invoke()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L5d:
            z0.T r8 = p446w0.C3.f78021a
            w0.x1 r2 = (p446w0.C6527x1) r2
            java.lang.Object r8 = p291o1.C5567i.a(r2, r8)
            w0.A3 r8 = (p446w0.A3) r8
            v0.b r8 = p446w0.B3.f77995a
            return r8
        L6a:
            com.apple.android.music.mediaapi.models.Error r2 = (com.apple.android.music.mediaapi.models.Error) r2
            if (r2 == 0) goto L73
            java.lang.Integer r8 = r2.getStatus()
            goto L74
        L73:
            r8 = r1
        L74:
            if (r2 == 0) goto L7b
            java.lang.String r0 = r2.getCode()
            goto L7c
        L7b:
            r0 = r1
        L7c:
            if (r2 == 0) goto L82
            java.lang.String r1 = r2.getDetail()
        L82:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "createProfile(): rejected status="
            r2.<init>(r3)
            r2.append(r8)
            java.lang.String r8 = " code="
            r2.append(r8)
            r2.append(r0)
            java.lang.String r8 = " detail="
            r2.append(r8)
            r2.append(r1)
            java.lang.String r8 = r2.toString()
            return r8
        La1:
            xh.Q r2 = (p482xh.Q) r2
            java.lang.Object r8 = r2.b()
            com.apple.android.music.ui.modal.u0 r8 = (com.apple.android.music.ui.modal.EnumC4126u0) r8
            return r8
        Laa:
            int r8 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            com.apple.android.music.collection2.fragment.AlbumPageFragment r2 = (com.apple.android.music.collection2.fragment.AlbumPageFragment) r2
            com.apple.android.music.collection2.viewmodel.AlbumViewModel r8 = r2.y1()
            r8.consumeAutoPlay()
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Lb8:
            O1.k r2 = (O1.k) r2
            long r0 = r2.c()
            O1.j r8 = new O1.j
            r8.<init>(r0)
            return r8
        Lc4:
            I.c r2 = (I.C1231c) r2
            java.lang.Object r8 = r2.d()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            return r8
        Ld5:
            oi.l r2 = (p308oi.l) r2
            if (r2 == 0) goto Lde
            Sb.P1 r8 = Sb.P1.Start
            r2.invoke(r8)
        Lde:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        Le1:
            O4.E r2 = (O4.E) r2
            java.lang.String r8 = r2.f14607a
            if (r8 == 0) goto L11b
            android.net.Uri r0 = android.net.Uri.parse(r8)
            java.lang.String r2 = "parse(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.String r0 = r0.getFragment()
            if (r0 != 0) goto Lf7
            goto L11b
        Lf7:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            android.net.Uri r8 = android.net.Uri.parse(r8)
            kotlin.jvm.internal.l.f(r8, r2)
            java.lang.String r8 = r8.getFragment()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            kotlin.jvm.internal.l.d(r8)
            O4.E.a(r8, r0, r1)
            java.lang.String r8 = r1.toString()
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r8)
        L11b:
            return r1
    }
}
