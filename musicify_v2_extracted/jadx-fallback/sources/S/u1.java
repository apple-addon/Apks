package S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f18859c;

    public /* synthetic */ u1(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f18857a = r2
            r0.f18858b = r1
            r0.f18859c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r13) {
            r12 = this;
            int r0 = r12.f18857a
            switch(r0) {
                case 0: goto L7d;
                case 1: goto L65;
                case 2: goto L56;
                case 3: goto L2e;
                default: goto L5;
            }
        L5:
            mh.g r13 = (p268mh.C5510g) r13
            java.lang.String r0 = "area"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.Object r0 = r12.f18858b
            mh.k r0 = (p268mh.C5514k) r0
            r0.getClass()
            java.lang.Object r12 = r12.f18859c
            mh.u r12 = (p268mh.C5523u) r12
            if (r12 == 0) goto L28
            z0.z0 r13 = r13.f65556c
            float r13 = r13.a()
            float r12 = r12.f65603M
            int r12 = (r13 > r12 ? 1 : (r13 == r12 ? 0 : -1))
            if (r12 >= 0) goto L26
            goto L28
        L26:
            r12 = 0
            goto L29
        L28:
            r12 = 1
        L29:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r12)
            return r12
        L2e:
            java.lang.String r13 = (java.lang.String) r13
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r13, r0)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SUBMIT
            r9 = 0
            r10 = 0
            java.lang.Object r13 = r12.f18858b
            r1 = r13
            N8.q r1 = (N8.q) r1
            java.lang.String r4 = "Search"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r11 = 1008(0x3f0, float:1.413E-42)
            com.apple.android.music.metrics.c.h(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r13 = 0
            java.lang.Object r12 = r12.f18859c
            T0.o r12 = (T0.InterfaceC2347o) r12
            r12.x(r13)
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L56:
            o5.a r13 = (p295o5.a) r13
            java.lang.Object r0 = r12.f18858b
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r0 = (com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl) r0
            java.lang.Object r12 = r12.f18859c
            java.util.List r12 = (java.util.List) r12
            kotlin.Unit r12 = com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.h(r0, r12, r13)
            return r12
        L65:
            com.apple.android.music.model.Link r13 = (com.apple.android.music.model.Link) r13
            java.lang.String r0 = "selectedGenre"
            kotlin.jvm.internal.l.g(r13, r0)
            java.lang.Object r0 = r12.f18858b
            oi.l r0 = (p308oi.l) r0
            r0.invoke(r13)
            java.lang.Object r12 = r12.f18859c
            oi.a r12 = (p308oi.a) r12
            r12.invoke()
            kotlin.Unit r12 = kotlin.Unit.f62964a
            return r12
        L7d:
            z0.S r13 = (p506z0.S) r13
            java.lang.Object r13 = r12.f18858b
            S.w1 r13 = (S.w1) r13
            java.lang.Object r12 = r12.f18859c
            android.view.View r12 = (android.view.View) r12
            r13.a(r12)
            S.v1 r0 = new S.v1
            r0.<init>(r13, r12)
            return r0
    }
}
