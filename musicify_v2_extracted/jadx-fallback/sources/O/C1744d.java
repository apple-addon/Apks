package O;

/* JADX INFO: renamed from: O.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1744d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13967a;

    public /* synthetic */ C1744d(int r1) {
            r0 = this;
            r0.f13967a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r3) {
            r2 = this;
            int r2 = r2.f13967a
            switch(r2) {
                case 0: goto Lf1;
                case 1: goto Le0;
                case 2: goto Ld5;
                case 3: goto Lc8;
                case 4: goto L71;
                case 5: goto L66;
                case 6: goto L57;
                case 7: goto L37;
                case 8: goto L2f;
                case 9: goto L16;
                default: goto L5;
            }
        L5:
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.l.e(r3, r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            K1.d r3 = new K1.d
            r3.<init>(r2)
            return r3
        L16:
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            java.lang.String r2 = "it"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.Throwable r2 = r3.getCause()
            if (r2 == 0) goto L2c
            java.lang.Class r2 = r2.getClass()
            java.lang.String r2 = r2.getSimpleName()
            goto L2e
        L2c:
            java.lang.String r2 = "unknown"
        L2e:
            return r2
        L2f:
            w1.L r3 = (p447w1.L) r3
            p447w1.H.f(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L37:
            j8.B r3 = (p200j8.B) r3
            java.lang.String r2 = "coordinate"
            kotlin.jvm.internal.l.g(r3, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            double r0 = r3.f60240a
            r2.append(r0)
            java.lang.String r0 = ","
            r2.append(r0)
            double r0 = r3.f60241b
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            return r2
        L57:
            V0.M r3 = (V0.M) r3
            java.lang.String r2 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r3, r2)
            r2 = 21
            r3.e(r2)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L66:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            java.lang.CharSequence r2 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao.a(r2)
            return r2
        L71:
            ab.f r3 = (p013ab.f) r3
            java.lang.String r2 = "section"
            kotlin.jvm.internal.l.g(r3, r2)
            boolean r2 = r3 instanceof ab.f.c
            if (r2 == 0) goto L7f
            java.lang.String r2 = "header"
            goto Lc1
        L7f:
            boolean r2 = r3 instanceof ab.f.d
            if (r2 == 0) goto L86
            java.lang.String r2 = "pending_requests"
            goto Lc1
        L86:
            boolean r2 = r3 instanceof ab.f.a
            if (r2 == 0) goto L9d
            ab.f$a r3 = (ab.f.a) r3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "content_"
            r2.<init>(r0)
            java.lang.String r3 = r3.f28952c
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            goto Lc1
        L9d:
            boolean r2 = r3 instanceof ab.f.e
            if (r2 == 0) goto Lb4
            ab.f$e r3 = (ab.f.e) r3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r0 = "people_"
            r2.<init>(r0)
            java.lang.String r3 = r3.f28959c
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            goto Lc1
        Lb4:
            boolean r2 = r3 instanceof ab.f.b
            if (r2 == 0) goto Lbb
            java.lang.String r2 = "find_more_friends"
            goto Lc1
        Lbb:
            boolean r2 = r3 instanceof p013ab.f.C0334f
            if (r2 == 0) goto Lc2
            java.lang.String r2 = "private_notice"
        Lc1:
            return r2
        Lc2:
            ai.n r2 = new ai.n
            r2.<init>()
            throw r2
        Lc8:
            w1.L r3 = (p447w1.L) r3
            java.lang.String r2 = "$this$semantics"
            kotlin.jvm.internal.l.g(r3, r2)
            p447w1.H.c(r3)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        Ld5:
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r2 = r3.intValue()
            kotlin.Unit r2 = com.apple.android.music.settings2.model.SettingsViewModel.v(r2)
            return r2
        Le0:
            gk.g r3 = (gk.g) r3
            java.lang.String r2 = "$this$Json"
            kotlin.jvm.internal.l.g(r3, r2)
            r2 = 1
            r3.f58912c = r2
            r3.f58913d = r2
            r3.f58914e = r2
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        Lf1:
            java.lang.Integer r3 = (java.lang.Integer) r3
            r3.getClass()
            r2 = 2143289344(0x7fc00000, float:NaN)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            return r2
    }
}
