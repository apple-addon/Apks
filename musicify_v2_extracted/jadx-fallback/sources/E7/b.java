package E7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3203a;

    public /* synthetic */ b(int r1) {
            r0 = this;
            r0.f3203a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r4 = r4.f3203a
            switch(r4) {
                case 0: goto L7d;
                case 1: goto L7a;
                case 2: goto L5f;
                case 3: goto L54;
                default: goto L5;
            }
        L5:
            gk.g r5 = (gk.g) r5
            java.lang.String r4 = "$this$Json"
            kotlin.jvm.internal.l.g(r5, r4)
            r4 = 1
            r5.f58912c = r4
            r0 = 0
            r5.f58911b = r0
            r5.f58913d = r4
            r5.f58914e = r0
            r5.f58916g = r4
            r5.f58910a = r4
            ik.e r4 = new ik.e
            r4.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.model.notifications.Payload> r1 = com.apple.android.music.model.notifications.Payload.class
            vi.d r2 = r0.b(r1)
            ik.b r3 = new ik.b
            r3.<init>(r2)
            vi.d r1 = r0.b(r1)
            com.apple.android.music.model.notifications.Payload$Companion r2 = com.apple.android.music.model.notifications.Payload.Companion
            bk.c r2 = r2.serializer()
            r3.c(r1, r2)
            java.lang.Class<com.apple.android.music.model.notifications.PUPayload> r1 = com.apple.android.music.model.notifications.PUPayload.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.model.notifications.PUPayload$Companion r1 = com.apple.android.music.model.notifications.PUPayload.Companion
            bk.c r1 = r1.serializer()
            r3.c(r0, r1)
            r3.a(r4)
            ik.c r4 = r4.a()
            r5.f58920k = r4
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L54:
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r4 = r5.intValue()
            java.lang.CharSequence r4 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao.c(r4)
            return r4
        L5f:
            X2.s$b r5 = (X2.s.b) r5
            boolean r4 = r5 instanceof p135g3.E
            if (r4 != 0) goto L74
            boolean r4 = r5 instanceof p135g3.r
            if (r4 != 0) goto L74
            boolean r4 = r5 instanceof Z2.I
            if (r4 != 0) goto L74
            boolean r4 = r5 instanceof Z2.C2756h
            if (r4 == 0) goto L72
            goto L74
        L72:
            r4 = 0
            goto L75
        L74:
            r4 = 1
        L75:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L7a:
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L7d:
            java.lang.String r5 = (java.lang.String) r5
            if (r5 == 0) goto L88
            i7.j r4 = p179i7.j.INSTANCE
            java.lang.String r4 = r4.q(r5)
            goto L89
        L88:
            r4 = 0
        L89:
            return r4
    }
}
