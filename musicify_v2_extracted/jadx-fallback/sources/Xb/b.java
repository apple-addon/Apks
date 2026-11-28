package Xb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26205d;

    public /* synthetic */ b(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f26202a = r4
            r0.f26203b = r1
            r0.f26204c = r2
            r0.f26205d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            int r0 = r5.f26202a
            switch(r0) {
                case 0: goto L51;
                case 1: goto L3e;
                default: goto L5;
            }
        L5:
            V0.M r6 = (V0.M) r6
            java.lang.String r0 = "$this$graphicsLayer"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Object r0 = r5.f26203b
            oi.a r0 = (p308oi.a) r0
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r6.r(r0)
            java.lang.Object r0 = r5.f26204c
            oi.a r0 = (p308oi.a) r0
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r6.F(r0)
            java.lang.Object r5 = r5.f26205d
            z0.t0 r5 = (p506z0.InterfaceC7000t0) r5
            java.lang.Object r5 = r5.getValue()
            V0.b0 r5 = (V0.b0) r5
            r6.L(r5)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
        L3e:
            java.lang.Object r0 = r5.f26205d
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r0 = (com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl) r0
            o5.a r6 = (p295o5.a) r6
            java.lang.Object r1 = r5.f26203b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r5 = r5.f26204c
            androidx.room.z r5 = (androidx.room.z) r5
            java.util.List r5 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.e(r1, r5, r0, r6)
            return r5
        L51:
            z1.Q r6 = (p507z1.Q) r6
            java.lang.String r0 = "textResult"
            kotlin.jvm.internal.l.g(r6, r0)
            boolean r0 = r6.d()
            java.lang.Object r1 = r5.f26203b
            java.lang.String r1 = (java.lang.String) r1
            if (r0 != 0) goto L63
            goto Lab
        L63:
            z1.s r6 = r6.f86314b
            int r0 = r6.f86402f
            r2 = 1
            int r0 = r0 - r2
            int r6 = r6.c(r0, r2)
            java.lang.Object r0 = r5.f26204c
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            java.lang.Object r5 = r5.f26205d
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = Gj.B.q0(r6, r5)
            java.lang.String r3 = Gj.B.q0(r6, r1)
            boolean r4 = r5.equals(r3)
            if (r4 == 0) goto L91
            int r6 = r6 - r0
            int r5 = java.lang.Integer.max(r2, r6)
            java.lang.String r5 = Gj.B.q0(r5, r1)
            goto La5
        L91:
            int r5 = r5.length()
            int r3 = r3.length()
            int r5 = r5 - r3
            int r0 = r0 - r5
            int r6 = r6 - r0
            int r6 = r6 - r2
            int r5 = java.lang.Integer.max(r2, r6)
            java.lang.String r5 = Gj.B.q0(r5, r1)
        La5:
            java.lang.String r6 = "…"
            java.lang.String r1 = r5.concat(r6)
        Lab:
            return r1
    }
}
