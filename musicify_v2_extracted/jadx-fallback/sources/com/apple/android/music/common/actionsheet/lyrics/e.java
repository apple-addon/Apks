package com.apple.android.music.common.actionsheet.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$SharePlatformViewController$performLyricsShare$1", f = "ShareLyricsActionSheetFragment.kt", l = {1243}, m = "invokeSuspend")
public final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.apple.android.music.ttml.j f41069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoNative f41071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.e f41072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ java.util.SortedSet<java.lang.Integer> f41073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.model.CollectionItemView f41074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment f41075h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr f41076j;

    public e(com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoNative r1, com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.e r2, java.util.SortedSet<java.lang.Integer> r3, com.apple.android.music.model.CollectionItemView r4, com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r5, com.apple.android.music.ttml.javanative.model.SongInfo.SongInfoPtr r6, kotlin.coroutines.Continuation<? super com.apple.android.music.common.actionsheet.lyrics.e> r7) {
            r0 = this;
            r0.f41071d = r1
            r0.f41072e = r2
            r0.f41073f = r3
            r0.f41074g = r4
            r0.f41075h = r5
            r0.f41076j = r6
            r1 = 2
            r0.<init>(r1, r7)
            return
    }

    @Override // p150gi.a
    public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r9, kotlin.coroutines.Continuation<?> r10) {
            r8 = this;
            com.apple.android.music.common.actionsheet.lyrics.e r0 = new com.apple.android.music.common.actionsheet.lyrics.e
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r5 = r8.f41075h
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r6 = r8.f41076j
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r1 = r8.f41071d
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$e r2 = r8.f41072e
            java.util.SortedSet<java.lang.Integer> r3 = r8.f41073f
            com.apple.android.music.model.CollectionItemView r4 = r8.f41074g
            r7 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
            r0 = this;
            Nj.G r1 = (Nj.G) r1
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
            com.apple.android.music.common.actionsheet.lyrics.e r0 = (com.apple.android.music.common.actionsheet.lyrics.e) r0
            kotlin.Unit r1 = kotlin.Unit.f62964a
            java.lang.Object r0 = r0.invokeSuspend(r1)
            return r0
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
            r22 = this;
            r0 = r22
            fi.a r2 = p129fi.a.COROUTINE_SUSPENDED
            int r3 = r0.f41070c
            java.lang.String r4 = ""
            java.util.SortedSet<java.lang.Integer> r5 = r0.f41073f
            com.apple.android.music.model.CollectionItemView r6 = r0.f41074g
            r7 = 1
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment$e r8 = r0.f41072e
            if (r3 == 0) goto L28
            if (r3 != r7) goto L20
            int r7 = r0.f41068a
            com.apple.android.music.ttml.j r2 = r0.f41069b
            p020ai.r.b(r23)
            r1 = r23
            r21 = r4
            goto L161
        L20:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L28:
            p020ai.r.b(r23)
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoNative r3 = r0.f41071d
            com.apple.android.music.ttml.javanative.model.LyricsSectionVector r9 = r3.getSections()
            com.apple.android.music.ttml.j r10 = new com.apple.android.music.ttml.j
            r10.<init>(r9)
            r0.f41069b = r10
            r0.f41068a = r7
            r0.f41070c = r7
            r8.getClass()
            lb.b r9 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r9 = r9.d()
            com.apple.android.music.storeapi.model.BagConfig r9 = r9.lastBagConfig()
            if (r9 == 0) goto L53
            java.lang.String r9 = r9.getLyricsShareSignaturePrefix()
            if (r9 != 0) goto L54
        L53:
            r9 = r4
        L54:
            java.lang.Object r11 = r5.first()
            java.lang.String r12 = "first(...)"
            kotlin.jvm.internal.l.f(r11, r12)
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r11 = r10.a(r11)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r11 = r11.get()
            int r11 = r11.getBegin()
            float r11 = (float) r11
            r12 = 1148846080(0x447a0000, float:1000.0)
            float r11 = r11 / r12
            java.lang.Object r13 = r5.last()
            java.lang.String r14 = "last(...)"
            kotlin.jvm.internal.l.f(r13, r14)
            java.lang.Number r13 = (java.lang.Number) r13
            int r13 = r13.intValue()
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r13 = r10.a(r13)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r13 = r13.get()
            int r13 = r13.getEnd()
            float r13 = (float) r13
            float r13 = r13 / r12
            java.lang.String r12 = r3.getLanguage()
            if (r12 != 0) goto L9a
            java.lang.String r12 = com.apple.android.music.playback.util.LocaleUtil.getSystemLyricsLanguage()
        L9a:
            lb.b r14 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r14 = r14.d()
            java.lang.String r14 = r14.countryCodeOrDefault()
            r20 = r2
            long r1 = r3.getAdamId()
            java.lang.Float r15 = new java.lang.Float
            r15.<init>(r11)
            java.lang.Object[] r15 = new java.lang.Object[]{r15}
            java.lang.Object[] r15 = java.util.Arrays.copyOf(r15, r7)
            java.lang.String r7 = "%1$.3f"
            java.lang.String r15 = java.lang.String.format(r7, r15)
            r16 = r3
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r13)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r21 = r4
            r4 = 1
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r4)
            java.lang.String r3 = java.lang.String.format(r7, r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r23 = r10
            java.lang.String r10 = "lyrics"
            r4.<init>(r10)
            r4.append(r14)
            r4.append(r1)
            r4.append(r15)
            java.lang.String r1 = J3.B.a(r4, r3, r12)
            java.lang.String r2 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
            r16.getAdamId()
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r11)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r4 = 1
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r4)
            java.lang.String.format(r7, r2)
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r13)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.Object[] r2 = java.util.Arrays.copyOf(r2, r4)
            java.lang.String.format(r7, r2)
            java.lang.String r1 = p516zb.j.a(r1)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r9)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r2 = "utf-8"
            java.lang.String r19 = java.net.URLEncoder.encode(r1, r2)
            long r1 = r16.getAdamId()
            java.lang.Long r15 = new java.lang.Long
            r15.<init>(r1)
            java.lang.Float r1 = new java.lang.Float
            r1.<init>(r11)
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r13)
            r16 = r1
            r17 = r2
            r18 = r12
            java.lang.Object[] r1 = new java.lang.Object[]{r14, r15, r16, r17, r18, r19}
            r2 = 6
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r2 = "https://music.apple.com/%1$s/lyrics/%2$d?ts=%3$.3f&te=%4$.3f&l=%5$s&tk=%6$s"
            java.lang.String r1 = java.lang.String.format(r2, r1)
            java.lang.String r1 = com.apple.android.music.utils.f1.a(r1, r6)
            kotlin.jvm.internal.l.d(r1)
            r2 = r20
            if (r1 != r2) goto L15e
            return r2
        L15e:
            r2 = r23
            r7 = r4
        L161:
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r3 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
            java.lang.String r3 = r6.getId()
            com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment r4 = r0.f41075h
            if (r3 == 0) goto L25b
            int r9 = r3.hashCode()
            java.lang.String r10 = "Messages_Share"
            switch(r9) {
                case -506195697: goto L1fe;
                case -462094004: goto L1c2;
                case -438078420: goto L1b8;
                case 1934780818: goto L178;
                default: goto L176;
            }
        L176:
            goto L25b
        L178:
            java.lang.String r9 = "whatsapp"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L182
            goto L25b
        L182:
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "android.intent.action.SEND"
            r2.<init>(r3)
            java.lang.String r3 = "android.intent.extra.TEXT"
            r2.putExtra(r3, r1)
            java.lang.String r1 = "text/plain"
            r2.setType(r1)
            java.lang.String r1 = "com.whatsapp"
            r2.setPackage(r1)
            com.apple.android.music.common.activity.BaseActivity r1 = r8.K()
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            android.content.ComponentName r1 = r2.resolveActivity(r1)
            if (r1 == 0) goto L1b4
            com.apple.android.music.common.activity.BaseActivity r1 = r8.K()
            com.apple.android.music.metrics.b.M(r1)
            com.apple.android.music.common.activity.BaseActivity r1 = r8.K()
            r1.startActivity(r2)
        L1b4:
            r1 = r7
        L1b5:
            r13 = r10
            goto L2dd
        L1b8:
            java.lang.String r9 = "default.sms"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L1cc
            goto L25b
        L1c2:
            java.lang.String r9 = "messages"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L1cc
            goto L25b
        L1cc:
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r3 = "android.intent.action.VIEW"
            r2.<init>(r3)
            java.lang.String r3 = "smsto:"
            android.net.Uri r3 = android.net.Uri.parse(r3)
            r2.setData(r3)
            java.lang.String r3 = "sms_body"
            r2.putExtra(r3, r1)
            com.apple.android.music.common.activity.BaseActivity r1 = r8.K()
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            android.content.ComponentName r1 = r2.resolveActivity(r1)
            if (r1 == 0) goto L1b4
            com.apple.android.music.common.activity.BaseActivity r1 = r8.K()
            com.apple.android.music.metrics.b.M(r1)
            com.apple.android.music.common.activity.BaseActivity r1 = r8.K()
            r1.startActivity(r2)
            goto L1b4
        L1fe:
            java.lang.String r9 = "copyLink"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L207
            goto L25b
        L207:
            com.apple.android.music.common.activity.BaseActivity r2 = r8.K()
            com.apple.android.music.metrics.b.M(r2)
            com.apple.android.music.common.activity.BaseActivity r2 = r8.K()
            java.lang.String r3 = "access$getContext(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            com.apple.android.music.utils.i r3 = com.apple.android.music.utils.C4153i.f51285a
            java.lang.String r3 = "clipboard"
            java.lang.Object r2 = r2.getSystemService(r3)
            java.lang.String r3 = "null cannot be cast to non-null type android.content.ClipboardManager"
            kotlin.jvm.internal.l.e(r2, r3)
            android.content.ClipboardManager r2 = (android.content.ClipboardManager) r2
            java.lang.String r3 = "COPY_URL"
            android.content.ClipData r1 = android.content.ClipData.newPlainText(r3, r1)
            r2.setPrimaryClip(r1)
            androidx.fragment.app.t r1 = r4.getActivity()
            boolean r2 = r1 instanceof com.apple.android.music.common.activity.BaseActivity
            r10 = 0
            if (r2 == 0) goto L23b
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            goto L23c
        L23b:
            r1 = r10
        L23c:
            if (r1 == 0) goto L1b4
            android.view.View r1 = r1.y0()
            android.content.Context r2 = W7.d.f24797a
            if (r1 == 0) goto L1b4
            android.content.res.Resources r2 = r1.getResources()
            r3 = 2132019630(0x7f1409ae, float:1.96776E38)
            java.lang.CharSequence r2 = r2.getText(r3)
            r3 = 0
            com.google.android.material.snackbar.Snackbar r1 = W7.d.c(r1, r2, r3)
            r1.l()
            goto L1b4
        L25b:
            java.util.ArrayList r3 = new java.util.ArrayList
            r7 = 10
            int r7 = p042bi.p.A(r5, r7)
            r3.<init>(r7)
            java.util.Iterator r5 = r5.iterator()
        L26a:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L294
            java.lang.Object r7 = r5.next()
            java.lang.Integer r7 = (java.lang.Integer) r7
            kotlin.jvm.internal.l.d(r7)
            int r7 = r7.intValue()
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLinePtr r7 = r2.a(r7)
            com.apple.android.music.ttml.javanative.model.LyricsLine$LyricsLineNative r7 = r7.get()
            kotlin.jvm.internal.l.d(r7)
            java.lang.String r7 = com.apple.android.music.common.actionsheet.lyrics.a.a(r7)
            if (r7 != 0) goto L290
            r7 = r21
        L290:
            r3.add(r7)
            goto L26a
        L294:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r5 = com.apple.android.music.common.actionsheet.S.f40853j
            com.apple.android.music.model.CollectionItemView r7 = r8.f40991T
            r2.putSerializable(r5, r7)
            java.lang.String r5 = com.apple.android.music.common.actionsheet.S.f40854k
            r2.putSerializable(r5, r6)
            java.lang.String r5 = com.apple.android.music.common.actionsheet.S.l
            r6 = 0
            java.lang.String[] r7 = new java.lang.String[r6]
            java.lang.Object[] r3 = r3.toArray(r7)
            java.lang.String[] r3 = (java.lang.String[]) r3
            r2.putStringArray(r5, r3)
            java.lang.String r3 = com.apple.android.music.common.actionsheet.S.f40855x
            r2.putString(r3, r1)
            com.apple.android.music.common.actionsheet.S r1 = new com.apple.android.music.common.actionsheet.S
            r1.<init>()
            r1.setArguments(r2)
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r2 = r1.f40863h
            androidx.lifecycle.C r3 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.actionsheet.lyrics.d r5 = new com.apple.android.music.common.actionsheet.lyrics.d
            r6 = 0
            r5.<init>(r4, r6)
            r2.observe(r3, r5)
            androidx.fragment.app.G r2 = r4.getParentFragmentManager()
            java.lang.String r3 = "ShareProgressDialog"
            r1.show(r2, r3)
            java.lang.String r10 = "Social_Share"
            r1 = r6
            goto L1b5
        L2dd:
            if (r13 == 0) goto L2f6
            java.lang.String r2 = com.apple.android.music.common.actionsheet.lyrics.ShareLyricsActionSheetFragment.f40971b0
            com.apple.android.music.playback.reporting.PlayActivityEventsReporter r5 = com.apple.android.music.playback.reporting.PlayActivityEventsReporter.getInstance()
            com.apple.android.music.ttml.i r6 = new com.apple.android.music.ttml.i
            com.apple.android.music.ttml.javanative.model.SongInfo$SongInfoPtr r0 = r0.f41076j
            r6.<init>(r0)
            r7 = 0
            r9 = 0
            r11 = 15
            r12 = 1
            r5.addLyricsPlayEvent(r6, r7, r9, r11, r12, r13)
        L2f6:
            if (r1 == 0) goto L2fb
            com.apple.android.music.utils.ExtensionsKt.w(r4)
        L2fb:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
