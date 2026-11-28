package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class H implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f2213b;

    public /* synthetic */ H(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f2212a = r2
            r0.f2213b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            r0 = 1
            java.lang.Object r1 = r10.f2213b
            int r10 = r10.f2212a
            switch(r10) {
                case 0: goto Lea;
                case 1: goto Lc3;
                case 2: goto Lb2;
                case 3: goto La9;
                case 4: goto L80;
                case 5: goto L76;
                case 6: goto L5f;
                default: goto L8;
            }
        L8:
            r2 = r11
            X0.e r2 = (X0.e) r2
            java.lang.String r10 = "$this$Canvas"
            kotlin.jvm.internal.l.g(r2, r10)
            long r10 = V0.C2558y.f23307e
            V0.y r0 = new V0.y
            r0.<init>(r10)
            long r10 = V0.C2558y.f23310h
            V0.y r3 = new V0.y
            r3.<init>(r10)
            V0.y[] r10 = new V0.C2558y[]{r0, r3}
            java.util.List r10 = p042bi.o.t(r10)
            r3 = 0
            r11 = 0
            r0 = 14
            V0.Z r3 = V0.AbstractC2555v.a.e(r11, r0, r3, r10)
            z0.q0 r1 = (p506z0.InterfaceC6995q0) r1
            float r10 = r1.a()
            r11 = 2
            float r11 = (float) r11
            float r10 = r10 / r11
            float r0 = r1.a()
            float r0 = r0 / r11
            int r10 = java.lang.Float.floatToRawIntBits(r10)
            long r10 = (long) r10
            int r0 = java.lang.Float.floatToRawIntBits(r0)
            long r0 = (long) r0
            r4 = 32
            long r10 = r10 << r4
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            long r5 = r10 | r0
            X0.i r7 = X0.i.f25382a
            r4 = 0
            r8 = 21
            r9 = 42
            X0.e.M1(r2, r3, r4, r5, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L5f:
            android.net.Uri r11 = (android.net.Uri) r11
            java.lang.String r10 = "uri"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.android.music.social.fragments.SocialEditProfileFragment r1 = (com.apple.android.music.social.fragments.SocialEditProfileFragment) r1
            com.apple.android.music.social.viewmodel.SocialProfileEditViewModel r10 = r1.g1()
            androidx.lifecycle.MutableLiveData r10 = r10.getPickedImageUri()
            r10.setValue(r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L76:
            java.lang.Integer r11 = (java.lang.Integer) r11
            androidx.recyclerview.widget.RecyclerView r1 = (androidx.recyclerview.widget.RecyclerView) r1
            r1.S()
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L80:
            java.lang.String r11 = (java.lang.String) r11
            com.apple.android.music.common.ReactionsFragment r1 = (com.apple.android.music.common.ReactionsFragment) r1
            com.apple.android.music.common.actionsheet.ReactionsViewModel r10 = r1.d1()
            java.util.List r10 = r10.getMostRecentReactions(r0, r11)
            r1.e1(r10)
            q8.i5 r10 = r1.f40628a
            if (r10 == 0) goto La2
            com.apple.android.music.player.viewmodel.EmojiBar r10 = r10.f72584X
            r10.setSelectedEmoji(r11)
            com.apple.android.music.common.actionsheet.ReactionsViewModel r10 = r1.d1()
            r10.updateReaction(r11)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        La2:
            java.lang.String r10 = "binding"
            kotlin.jvm.internal.l.m(r10)
            r10 = 0
            throw r10
        La9:
            com.apple.android.music.common.BaseViewModel r1 = (com.apple.android.music.common.BaseViewModel) r1
            w6.c r11 = (p452w6.c) r11
            kotlin.Unit r10 = com.apple.android.music.common.BaseViewModel.a(r1, r11)
            return r10
        Lb2:
            E1.p r11 = (E1.C1057p) r11
            b0.U0 r1 = (p024b0.U0) r1
            b0.Q0 r10 = r1.f34406r
            int r11 = r11.f3146a
            boolean r10 = r10.b(r11)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            return r10
        Lc3:
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r10 = r11.intValue()
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r11 = r1.get(r10)
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            java.lang.String r11 = r11.getId()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r10)
            java.lang.String r10 = "-"
            r0.append(r10)
            r0.append(r11)
            java.lang.String r10 = r0.toString()
            return r10
        Lea:
            Ck.l r11 = (Ck.InterfaceC1027l) r11
            java.lang.String r10 = "it"
            kotlin.jvm.internal.l.g(r11, r10)
            int r10 = r11.getIndex()
            Ck.l r1 = (Ck.InterfaceC1027l) r1
            int r11 = r1.getIndex()
            if (r10 == r11) goto Lfe
            goto Lff
        Lfe:
            r0 = 0
        Lff:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r0)
            return r10
    }
}
