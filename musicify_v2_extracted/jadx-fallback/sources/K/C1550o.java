package K;

/* JADX INFO: renamed from: K.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1550o implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9750a;

    public /* synthetic */ C1550o(int r1) {
            r0 = this;
            r0.f9750a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            r0 = 1
            r1 = 0
            int r8 = r8.f9750a
            switch(r8) {
                case 0: goto Lbc;
                case 1: goto Lbb;
                case 2: goto Lb6;
                case 3: goto L9a;
                case 4: goto L8d;
                case 5: goto L7c;
                case 6: goto L75;
                default: goto L7;
            }
        L7:
            java.lang.String r8 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>"
            kotlin.jvm.internal.l.e(r9, r8)
            java.util.List r9 = (java.util.List) r9
            V0.e0 r2 = new V0.e0
            java.lang.Object r8 = r9.get(r1)
            int r1 = V0.C2558y.f23312j
            L0.u r1 = p507z1.H.f86247a
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            kotlin.jvm.internal.l.c(r8, r1)
            r3 = 0
            if (r8 == 0) goto L40
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r4 = kotlin.jvm.internal.l.c(r8, r4)
            if (r4 == 0) goto L30
            long r4 = V0.C2558y.f23311i
            V0.y r8 = new V0.y
            r8.<init>(r4)
            goto L41
        L30:
            java.lang.Integer r8 = (java.lang.Integer) r8
            int r8 = r8.intValue()
            long r4 = F3.m.c(r8)
            V0.y r8 = new V0.y
            r8.<init>(r4)
            goto L41
        L40:
            r8 = r3
        L41:
            kotlin.jvm.internal.l.d(r8)
            java.lang.Object r0 = r9.get(r0)
            z1.I r4 = p507z1.H.f86270z
            kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L58
            oi.l<java.lang.Object, java.lang.Object> r1 = r4.f86275b
            java.lang.Object r0 = r1.invoke(r0)
            U0.c r0 = (U0.c) r0
            goto L59
        L58:
            r0 = r3
        L59:
            kotlin.jvm.internal.l.d(r0)
            r1 = 2
            java.lang.Object r9 = r9.get(r1)
            if (r9 == 0) goto L66
            r3 = r9
            java.lang.Float r3 = (java.lang.Float) r3
        L66:
            kotlin.jvm.internal.l.d(r3)
            float r7 = r3.floatValue()
            long r5 = r0.f21743a
            long r3 = r8.f23313a
            r2.<init>(r3, r5, r7)
            return r2
        L75:
            o5.a r9 = (p295o5.a) r9
            java.util.List r8 = com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl.e(r9)
            return r8
        L7c:
            w1.L r9 = (p447w1.L) r9
            java.lang.String r8 = "$this$semantics"
            kotlin.jvm.internal.l.g(r9, r8)
            vi.l<java.lang.Object>[] r8 = p447w1.H.f80111a
            w1.K<kotlin.Unit> r8 = p447w1.D.f80073h
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r9.d(r8, r0)
            return r0
        L8d:
            s3.a r9 = (p374s3.a) r9
            java.lang.String r8 = "$this$initializer"
            kotlin.jvm.internal.l.g(r9, r8)
            androidx.navigation.fragment.FragmentNavigator$ClearEntryStateViewModel r8 = new androidx.navigation.fragment.FragmentNavigator$ClearEntryStateViewModel
            r8.<init>()
            return r8
        L9a:
            java.util.List r9 = (java.util.List) r9
            V.Z r8 = new V.Z
            java.lang.Object r1 = r9.get(r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            java.lang.Object r9 = r9.get(r0)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r8.<init>(r1, r9)
            return r8
        Lb6:
            S.w1 r9 = (S.w1) r9
            S.b r8 = r9.f18869c
            return r8
        Lbb:
            return r9
        Lbc:
            android.content.Context r9 = (android.content.Context) r9
            android.view.TextureView r8 = new android.view.TextureView
            r8.<init>(r9)
            return r8
    }
}
