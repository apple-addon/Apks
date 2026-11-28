package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f34352d;

    public /* synthetic */ Q1(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f34349a = r4
            r0.f34350b = r1
            r0.f34351c = r2
            r0.f34352d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            int r0 = r7.f34349a
            switch(r0) {
                case 0: goto L3f;
                case 1: goto L18;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r7.f34352d
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r0 = (com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl) r0
            o5.a r8 = (p295o5.a) r8
            java.lang.Object r1 = r7.f34350b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r7 = r7.f34351c
            androidx.room.z r7 = (androidx.room.z) r7
            java.util.List r7 = com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.m(r1, r7, r0, r8)
            return r7
        L18:
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r0 = r7.f34350b
            com.apple.android.music.common.views.EmojiKeyboard r0 = (com.apple.android.music.common.views.EmojiKeyboard) r0
            com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r0 = r0.d1()
            kotlin.jvm.internal.l.d(r8)
            r0.updateEmojiKeySelected(r8)
            java.lang.Object r8 = r7.f34351c
            q8.u3 r8 = (p338q8.AbstractC6140u3) r8
            android.view.View r8 = r8.f30564d
            java.lang.String r0 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.l.e(r8, r0)
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            java.lang.Object r7 = r7.f34352d
            com.apple.android.music.player.viewmodel.EmojiBar r7 = (com.apple.android.music.player.viewmodel.EmojiBar) r7
            r8.removeView(r7)
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
        L3f:
            b0.h1 r8 = (p024b0.C3009h1) r8
            java.lang.Object r0 = r7.f34351c
            z1.c$d r0 = (p507z1.C7015c.d) r0
            T r1 = r0.f86357a
            r2 = r1
            z1.o r2 = (p507z1.AbstractC7027o) r2
            z1.S r2 = r2.b()
            r3 = 0
            if (r2 == 0) goto L54
            z1.L r2 = r2.f86319a
            goto L55
        L54:
            r2 = r3
        L55:
            java.lang.Object r4 = r7.f34352d
            b0.W0 r4 = (p024b0.W0) r4
            z0.A0 r4 = r4.f34426b
            int r5 = r4.p()
            r6 = 1
            r5 = r5 & r6
            if (r5 == 0) goto L64
            goto L65
        L64:
            r6 = 0
        L65:
            if (r6 == 0) goto L73
            r5 = r1
            z1.o r5 = (p507z1.AbstractC7027o) r5
            z1.S r5 = r5.b()
            if (r5 == 0) goto L73
            z1.L r5 = r5.f86320b
            goto L74
        L73:
            r5 = r3
        L74:
            java.lang.Object r7 = r7.f34350b
            b0.T1 r7 = (p024b0.T1) r7
            r7.getClass()
            if (r2 == 0) goto L81
            z1.L r5 = r2.c(r5)
        L81:
            int r7 = r4.p()
            r7 = r7 & 2
            if (r7 == 0) goto L95
            r7 = r1
            z1.o r7 = (p507z1.AbstractC7027o) r7
            z1.S r7 = r7.b()
            if (r7 == 0) goto L95
            z1.L r7 = r7.f86321c
            goto L96
        L95:
            r7 = r3
        L96:
            if (r5 == 0) goto L9c
            z1.L r7 = r5.c(r7)
        L9c:
            int r2 = r4.p()
            r2 = r2 & 4
            if (r2 == 0) goto Lae
            z1.o r1 = (p507z1.AbstractC7027o) r1
            z1.S r1 = r1.b()
            if (r1 == 0) goto Lae
            z1.L r3 = r1.f86322d
        Lae:
            if (r7 == 0) goto Lb4
            z1.L r3 = r7.c(r3)
        Lb4:
            r8.getClass()
            kotlin.jvm.internal.B r7 = new kotlin.jvm.internal.B
            r7.<init>()
            b0.g1 r1 = new b0.g1
            r2 = 0
            r1.<init>(r7, r0, r3, r2)
            z1.c r7 = r8.f34525a
            z1.c r7 = r7.c(r1)
            r8.f34526b = r7
            kotlin.Unit r7 = kotlin.Unit.f62964a
            return r7
    }
}
