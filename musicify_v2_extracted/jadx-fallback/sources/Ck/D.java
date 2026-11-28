package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class D implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2204b;

    public /* synthetic */ D(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2203a = r2
            r0.f2204b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r6 = this;
            r0 = 0
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r6.f2204b
            int r6 = r6.f2203a
            switch(r6) {
                case 0: goto Le4;
                case 1: goto Lc6;
                case 2: goto Lbb;
                case 3: goto Lad;
                case 4: goto L88;
                case 5: goto L7e;
                case 6: goto L6e;
                case 7: goto L50;
                default: goto La;
            }
        La:
            x0.v r3 = (p466x0.C6752v) r3
            z0.C0 r6 = r3.l
            java.lang.Object r6 = r6.getValue()
            if (r6 != 0) goto L4f
            z0.z0 r6 = r3.f82718j
            float r6 = r6.a()
            boolean r0 = java.lang.Float.isNaN(r6)
            z0.C0 r4 = r3.f82715g
            if (r0 != 0) goto L4b
            java.lang.Object r0 = r4.getValue()
            x0.V r3 = r3.e()
            float r4 = r3.c(r0)
            int r5 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r5 != 0) goto L33
            goto L49
        L33:
            boolean r4 = java.lang.Float.isNaN(r4)
            if (r4 == 0) goto L3a
            goto L49
        L3a:
            if (r5 >= 0) goto L43
            java.lang.Object r6 = r3.a(r6, r1)
            if (r6 != 0) goto L4f
            goto L49
        L43:
            java.lang.Object r6 = r3.a(r6, r2)
            if (r6 != 0) goto L4f
        L49:
            r6 = r0
            goto L4f
        L4b:
            java.lang.Object r6 = r4.getValue()
        L4f:
            return r6
        L50:
            oi.a r3 = (p308oi.a) r3
            java.lang.Object r6 = r3.invoke()
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
            r0 = 0
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r1 >= 0) goto L62
            r6 = r0
        L62:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r1 <= 0) goto L69
            r6 = r0
        L69:
            java.lang.Float r6 = java.lang.Float.valueOf(r6)
            return r6
        L6e:
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r6 = r3.getValue()
            la.d r6 = (p242la.C5328d) r6
            Ck.e0 r6 = r6.f63906p
            r6.invoke()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        L7e:
            android.view.inputmethod.BaseInputConnection r6 = new android.view.inputmethod.BaseInputConnection
            l0.C0 r3 = (p233l0.C0) r3
            android.view.View r0 = r3.f63011a
            r6.<init>(r0, r2)
            return r6
        L88:
            fk.b0 r3 = (fk.C4958b0) r3
            fk.C<?> r6 = r3.f58298b
            if (r6 == 0) goto La8
            bk.c[] r6 = r6.typeParametersSerializers()
            if (r6 == 0) goto La8
            java.util.ArrayList r0 = new java.util.ArrayList
            int r3 = r6.length
            r0.<init>(r3)
            int r3 = r6.length
        L9b:
            if (r2 >= r3) goto La8
            r4 = r6[r2]
            dk.e r4 = r4.getDescriptor()
            r0.add(r4)
            int r2 = r2 + r1
            goto L9b
        La8:
            dk.e[] r6 = fk.C4956a0.b(r0)
            return r6
        Lad:
            int r6 = com.apple.android.music.settings2.fragment.DownloadedMusicFragment.f49362b
            com.apple.android.music.settings2.fragment.DownloadedMusicFragment r3 = (com.apple.android.music.settings2.fragment.DownloadedMusicFragment) r3
            com.apple.android.music.settings2.model.DownloadedMusicViewModel r6 = r3.s1()
            r6.setEditMode(r2)
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lbb:
            com.apple.android.music.library2.J r3 = (com.apple.android.music.library2.J) r3
            r3.Z0()
            r3.u()
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
        Lc6:
            L0.r r3 = (L0.r) r3
            k5.d r6 = r3.f11354c
            if (r6 == 0) goto Le3
            kotlin.Pair[] r1 = new kotlin.Pair[r2]
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            kotlin.Pair[] r1 = (kotlin.Pair[]) r1
            android.os.Bundle r1 = p352r2.c.a(r1)
            r6.b(r1)
            boolean r6 = r1.isEmpty()
            if (r6 == 0) goto Le2
            goto Le3
        Le2:
            r0 = r1
        Le3:
            return r0
        Le4:
            Ck.K r3 = (Ck.K) r3
            Ck.n<T> r6 = r3.f2218a
            Ck.m r6 = r6.n0()
            return r6
    }
}
