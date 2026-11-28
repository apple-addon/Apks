package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f38830d;

    public /* synthetic */ O0(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f38827a = r4
            r0.f38828b = r1
            r0.f38829c = r2
            r0.f38830d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            r0 = 0
            java.lang.Object r1 = r10.f38830d
            java.lang.Object r2 = r10.f38829c
            java.lang.Object r3 = r10.f38828b
            int r10 = r10.f38827a
            switch(r10) {
                case 0: goto L38;
                default: goto Lc;
            }
        Lc:
            U.E r11 = (U.E) r11
            java.lang.String r10 = "$this$LazyRow"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.android.music.replayinapp.r$c r3 = (com.apple.android.music.replayinapp.r.c) r3
            java.util.List<wa.B0> r10 = r3.f48547a
            int r4 = r10.size()
            com.apple.android.music.replayinapp.p$d r5 = new com.apple.android.music.replayinapp.p$d
            r5.<init>(r10)
            com.apple.android.music.replayinapp.p$e r6 = new com.apple.android.music.replayinapp.p$e
            wa.B0 r2 = (p456wa.B0) r2
            oi.l r1 = (p308oi.l) r1
            r6.<init>(r10, r2, r1, r3)
            H0.h r10 = new H0.h
            r1 = 2039820996(0x799532c4, float:9.683524E34)
            r2 = 1
            r10.<init>(r1, r6, r2)
            r11.b(r4, r0, r5, r10)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
        L38:
            com.apple.android.music.mediaapi.models.MediaEntity r11 = (com.apple.android.music.mediaapi.models.MediaEntity) r11
            java.util.HashMap<java.lang.String, java.lang.String> r10 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.f38861e
            java.lang.String r10 = "entity"
            kotlin.jvm.internal.l.g(r11, r10)
            r10 = 0
            T0.o r3 = (T0.InterfaceC2347o) r3
            r3.x(r10)
            com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel r2 = (com.apple.android.music.collection.mediaapi.viewmodel.AudioPreviewViewModel) r2
            z0.t0 r10 = r2.getItemPreviewed()
            java.lang.Object r10 = r10.getValue()
            com.apple.android.music.mediaapi.models.MediaEntity r10 = (com.apple.android.music.mediaapi.models.MediaEntity) r10
            r2.playPreviewForEntity(r11)
            if (r10 != r11) goto L5c
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PAUSE
        L5a:
            r4 = r10
            goto L5f
        L5c:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r10 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PREVIEW
            goto L5a
        L5f:
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.shelfItem
            java.lang.String r6 = r11.getId()
            r2 = r1
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment r2 = (com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment) r2
            r2.getClass()
            java.util.ArrayList r7 = com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.z1(r11, r3, r0)
            java.lang.String r5 = ""
            r8 = 0
            r9 = 360(0x168, float:5.04E-43)
            com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment.C1(r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.f62964a
            return r10
    }
}
