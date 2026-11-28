package K;

/* JADX INFO: renamed from: K.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1543k0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f9722c;

    public /* synthetic */ C1543k0(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f9720a = r2
            r0.f9721b = r1
            r0.f9722c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r11 = this;
            r0 = 3
            java.lang.Object r1 = r11.f9722c
            java.lang.Object r2 = r11.f9721b
            int r11 = r11.f9720a
            switch(r11) {
                case 0: goto L9d;
                case 1: goto L1f;
                default: goto La;
            }
        La:
            android.widget.TextView r2 = (android.widget.TextView) r2
            float r11 = r2.getTextSize()
            android.content.Context r1 = (android.content.Context) r1
            float r11 = com.apple.android.music.utils.f1.c(r11, r1)
            int r11 = p347qi.a.b(r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            return r11
        L1f:
            int r11 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.f43438f
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r11 = r1.getValue()
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a r11 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a) r11
            r3 = r2
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment r3 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment) r3
            r3.getClass()
            int[] r1 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.d.f43443a
            int r11 = r11.ordinal()
            r11 = r1[r11]
            r1 = 1
            if (r11 == r1) goto L56
            r0 = 2
            if (r11 != r0) goto L50
            O4.w r4 = E1.M.g(r3)
            android.os.Bundle r6 = r3.getArguments()
            r7 = 0
            r8 = 0
            r5 = 2131362767(0x7f0a03cf, float:1.8345324E38)
            r9 = 12
            M9.p.p(r4, r5, r6, r7, r8, r9)
            goto L9a
        L50:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
        L56:
            android.os.Bundle r11 = r3.getArguments()
            r2 = 0
            if (r11 == 0) goto L65
            java.lang.String r4 = "key_intent_invitee_emailid"
            java.lang.String r11 = r11.getString(r4)
            r4 = r11
            goto L66
        L65:
            r4 = r2
        L66:
            if (r4 != 0) goto L69
            goto L9a
        L69:
            android.os.Bundle r11 = r3.getArguments()
            r5 = 0
            if (r11 == 0) goto L79
            java.lang.String r6 = "key_intent_has_asktobuy_enabled"
            boolean r11 = r11.getBoolean(r6)
            if (r11 != r1) goto L79
            r5 = r1
        L79:
            android.os.Bundle r11 = r3.getArguments()
            if (r11 == 0) goto L85
            java.lang.String r1 = com.apple.android.music.utils.G.f51106c
            java.lang.String r2 = r11.getString(r1)
        L85:
            r6 = r2
            I.s0 r7 = new I.s0
            r7.<init>(r3, r0)
            I.t0 r8 = new I.t0
            r8.<init>(r3, r0)
            I.x0 r9 = new I.x0
            r9.<init>(r3, r0)
            r10 = 12
            p033b9.d0.x1(r3, r4, r5, r6, r7, r8, r9, r10)
        L9a:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L9d:
            z0.T r11 = p252m1.C5479x0.f65013a
            K.l0 r1 = (K.C1545l0) r1
            java.lang.Object r11 = p291o1.C5567i.a(r1, r11)
            kotlin.jvm.internal.F r2 = (kotlin.jvm.internal.F) r2
            r2.f62969a = r11
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
