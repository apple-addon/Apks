package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements p308oi.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f25332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.io.Serializable f25333c;

    public /* synthetic */ r(java.lang.Object r1, java.io.Serializable r2, int r3) {
            r0 = this;
            r0.f25331a = r3
            r0.f25332b = r1
            r0.f25333c = r2
            r0.<init>()
            return
    }

    @Override // p308oi.q
    public final java.lang.Object invoke(java.lang.Object r10, java.lang.Object r11, java.lang.Object r12) {
            r9 = this;
            int r0 = r9.f25331a
            switch(r0) {
                case 0: goto L43;
                default: goto L5;
            }
        L5:
            java.lang.Integer r10 = (java.lang.Integer) r10
            r10.intValue()
            java.util.List r11 = (java.util.List) r11
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r12 = (com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType) r12
            java.lang.String r0 = "entitiesInShelf"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "targetType"
            kotlin.jvm.internal.l.g(r12, r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "KEY_ITEM_TARGET_TYPE_ORDINAL"
            int r12 = r12.ordinal()
            r0.putInt(r1, r12)
            java.io.Serializable r12 = r9.f25333c
            com.apple.android.music.mediaapi.models.EditorialElement r12 = (com.apple.android.music.mediaapi.models.EditorialElement) r12
            java.lang.String r12 = r12.getKind()
            if (r12 == 0) goto L39
            int r12 = java.lang.Integer.parseInt(r12)
            java.lang.String r1 = "key_parent_fc_kind"
            r0.putInt(r1, r12)
        L39:
            java.lang.Object r9 = r9.f25332b
            oi.q r9 = (p308oi.q) r9
            r9.invoke(r10, r11, r0)
            kotlin.Unit r9 = kotlin.Unit.f62964a
            return r9
        L43:
            java.lang.Float r10 = (java.lang.Float) r10
            float r10 = r10.floatValue()
            java.lang.Float r11 = (java.lang.Float) r11
            float r11 = r11.floatValue()
            java.lang.Float r12 = (java.lang.Float) r12
            float r12 = r12.floatValue()
            java.lang.Object r0 = r9.f25332b
            X.d r0 = (X.C2677d) r0
            boolean r1 = Gj.f.l(r0, r10)
            X.B r2 = r0.n()
            O.D0 r2 = r2.a()
            O.D0 r3 = O.D0.Vertical
            r4 = 0
            r5 = 1
            if (r2 != r3) goto L6c
            goto L7a
        L6c:
            O1.n r2 = O1.n.Ltr
            java.io.Serializable r9 = r9.f25333c
            O1.n r9 = (O1.n) r9
            if (r9 != r2) goto L75
            goto L7a
        L75:
            if (r1 != 0) goto L79
            r1 = r5
            goto L7a
        L79:
            r1 = r4
        L7a:
            X.B r9 = r0.n()
            int r9 = r9.h()
            r2 = 0
            if (r9 != 0) goto L87
            r3 = r2
            goto L8d
        L87:
            float r3 = Gj.f.i(r0)
            float r9 = (float) r9
            float r3 = r3 / r9
        L8d:
            int r9 = (int) r3
            float r9 = (float) r9
            float r9 = r3 - r9
            O1.c r6 = r0.f25247q
            float r7 = java.lang.Math.abs(r10)
            float r8 = P.n.f15243a
            float r6 = r6.A1(r8)
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            r7 = 2
            if (r6 >= 0) goto La3
            goto Laa
        La3:
            int r10 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r10 <= 0) goto La9
            r4 = r5
            goto Laa
        La9:
            r4 = r7
        Laa:
            if (r4 != 0) goto Lef
            float r9 = java.lang.Math.abs(r9)
            r10 = 1056964608(0x3f000000, float:0.5)
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 <= 0) goto Lb9
            if (r1 == 0) goto Lf7
            goto Lf1
        Lb9:
            float r9 = java.lang.Math.abs(r3)
            O1.c r10 = r0.f25247q
            float r2 = X.X.f25267a
            float r10 = r10.A1(r2)
            int r2 = r0.p()
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r10 = java.lang.Math.min(r10, r2)
            int r0 = r0.p()
            float r0 = (float) r0
            float r10 = r10 / r0
            float r10 = java.lang.Math.abs(r10)
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 < 0) goto Le2
            if (r1 == 0) goto Lf1
            goto Lf7
        Le2:
            float r9 = java.lang.Math.abs(r11)
            float r10 = java.lang.Math.abs(r12)
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 >= 0) goto Lf1
            goto Lf7
        Lef:
            if (r4 != r5) goto Lf3
        Lf1:
            r11 = r12
            goto Lf7
        Lf3:
            if (r4 != r7) goto Lf6
            goto Lf7
        Lf6:
            r11 = r2
        Lf7:
            java.lang.Float r9 = java.lang.Float.valueOf(r11)
            return r9
    }
}
