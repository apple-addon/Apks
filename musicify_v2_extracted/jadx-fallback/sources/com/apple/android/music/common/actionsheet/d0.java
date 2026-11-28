package com.apple.android.music.common.actionsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/common/actionsheet/d0;", "Lcom/apple/android/music/common/actionsheet/ActionSheetDialogFragment;", "<init>", "()V", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d0 extends com.apple.android.music.common.actionsheet.ActionSheetDialogFragment {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f40932L = 0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final androidx.lifecycle.d0 f40933H;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.common.actionsheet.d0.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.common.actionsheet.d0.a[] $VALUES = null;
        public static final com.apple.android.music.common.actionsheet.d0.a END_OF_CONTAINER = null;
        public static final com.apple.android.music.common.actionsheet.d0.a END_OF_ITEM = null;
        public static final com.apple.android.music.common.actionsheet.d0.a MIN_15 = null;
        public static final com.apple.android.music.common.actionsheet.d0.a MIN_30 = null;
        public static final com.apple.android.music.common.actionsheet.d0.a MIN_45 = null;
        public static final com.apple.android.music.common.actionsheet.d0.a MIN_60 = null;
        public static final com.apple.android.music.common.actionsheet.d0.a TIMER_OFF = null;
        private final long DURATION_MS_15MIN;
        private final long DURATION_MS_30MIN;
        private final long DURATION_MS_45MIN;
        private final long DURATION_MS_60MIN;
        private final android.content.Context context;

        /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0495a extends com.apple.android.music.common.actionsheet.d0.a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String p(com.apple.android.music.mediaapi.models.MediaEntity r2) {
                    r1 = this;
                    if (r2 == 0) goto Lb
                    int r1 = r2.getContentType()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    goto Lc
                Lb:
                    r1 = 0
                Lc:
                    if (r1 != 0) goto Lf
                    goto L19
                Lf:
                    int r2 = r1.intValue()
                    r0 = 4
                    if (r2 != r0) goto L19
                    java.lang.String r1 = "EndOfPlaylist"
                    return r1
                L19:
                    if (r1 != 0) goto L1c
                    goto L26
                L1c:
                    int r1 = r1.intValue()
                    r2 = 3
                    if (r1 != r2) goto L26
                    java.lang.String r1 = "EndOfAlbum"
                    return r1
                L26:
                    java.lang.String r1 = "EndOfContainer"
                    return r1
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String q(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    if (r1 == 0) goto La
                    java.lang.String r0 = r1.getTitle()
                    if (r0 != 0) goto L9
                    goto La
                L9:
                    return r0
                La:
                    java.lang.String r0 = ""
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String r(com.apple.android.music.mediaapi.models.MediaEntity r5) {
                    r4 = this;
                    if (r5 == 0) goto Lb
                    int r0 = r5.getContentType()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    goto Lc
                Lb:
                    r0 = 0
                Lc:
                    java.lang.String r1 = "getString(...)"
                    if (r0 != 0) goto L11
                    goto L27
                L11:
                    int r2 = r0.intValue()
                    r3 = 4
                    if (r2 != r3) goto L27
                    android.content.Context r4 = r4.a()
                    r5 = 2132019754(0x7f140a2a, float:1.9677852E38)
                    java.lang.String r4 = r4.getString(r5)
                    kotlin.jvm.internal.l.f(r4, r1)
                    return r4
                L27:
                    if (r0 != 0) goto L2a
                    goto L40
                L2a:
                    int r0 = r0.intValue()
                    r2 = 3
                    if (r0 != r2) goto L40
                    android.content.Context r4 = r4.a()
                    r5 = 2132019751(0x7f140a27, float:1.9677846E38)
                    java.lang.String r4 = r4.getString(r5)
                    kotlin.jvm.internal.l.f(r4, r1)
                    return r4
                L40:
                    if (r5 == 0) goto L45
                    r5.getContentType()
                L45:
                    android.content.Context r4 = r4.a()
                    r5 = 2132019756(0x7f140a2c, float:1.9677856E38)
                    java.lang.String r4 = r4.getString(r5)
                    kotlin.jvm.internal.l.f(r4, r1)
                    return r4
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(com.apple.android.music.mediaapi.models.MediaEntity r6, com.apple.android.music.mediaapi.models.MediaEntity r7) {
                    r5 = this;
                    if (r6 == 0) goto L5
                    r6.getTitle()
                L5:
                    if (r6 == 0) goto La
                    r6.getContentType()
                La:
                    java.util.Objects.toString(r6)
                    r0 = 0
                    if (r7 == 0) goto L19
                    int r1 = r7.getContentType()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    goto L1a
                L19:
                    r1 = r0
                L1a:
                    r2 = 4
                    r3 = 3
                    if (r1 != 0) goto L1f
                    goto L25
                L1f:
                    int r4 = r1.intValue()
                    if (r4 == r2) goto L61
                L25:
                    if (r1 != 0) goto L28
                    goto L2f
                L28:
                    int r1 = r1.intValue()
                    if (r1 != r3) goto L2f
                    goto L61
                L2f:
                    if (r7 == 0) goto L34
                    r7.getContentType()
                L34:
                    com.apple.android.music.playback.SleepTimer$Companion r7 = com.apple.android.music.playback.SleepTimer.Companion
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
                    com.apple.android.music.playback.SleepTimer r0 = r7.getInstance(r0)
                    r0.setTimerEndofEntity(r6)
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
                    com.apple.android.music.playback.SleepTimer r7 = r7.getInstance(r0)
                    r7.setCurrentlySelectedOption(r5)
                    lh.b r7 = p248lh.b.b()
                    com.apple.android.music.events.SnackBarEvent r0 = new com.apple.android.music.events.SnackBarEvent
                    W7.d$c r1 = W7.d.c.SLEEPTIMER_CONTAINER_SET
                    java.lang.String r5 = r5.q(r6)
                    r0.<init>(r1, r5)
                    r7.f(r0)
                    return
                L61:
                    if (r7 == 0) goto L66
                    r7.getTitle()
                L66:
                    if (r7 == 0) goto L6e
                    java.lang.String r1 = r7.getTitle()
                    if (r1 != 0) goto L8c
                L6e:
                    if (r7 == 0) goto L8b
                    int r1 = r7.getContentType()
                    if (r1 != r3) goto L8b
                    boolean r1 = r6 instanceof com.apple.android.music.mediaapi.models.Song
                    if (r1 == 0) goto L7d
                    com.apple.android.music.mediaapi.models.Song r6 = (com.apple.android.music.mediaapi.models.Song) r6
                    goto L7e
                L7d:
                    r6 = r0
                L7e:
                    if (r6 == 0) goto L8b
                    com.apple.android.music.mediaapi.models.internals.Attributes r6 = r6.getAttributes()
                    if (r6 == 0) goto L8b
                    java.lang.String r1 = r6.getAlbumName()
                    goto L8c
                L8b:
                    r1 = r0
                L8c:
                    com.apple.android.music.playback.SleepTimer$Companion r6 = com.apple.android.music.playback.SleepTimer.Companion
                    com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.f37873Q
                    com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.a.c()
                    com.apple.android.music.playback.SleepTimer r4 = r6.getInstance(r4)
                    r4.setTimerEndofEntity(r7)
                    com.apple.android.music.AppleMusicApplication r4 = com.apple.android.music.AppleMusicApplication.a.c()
                    com.apple.android.music.playback.SleepTimer r6 = r6.getInstance(r4)
                    r6.setCurrentlySelectedOption(r5)
                    if (r1 != 0) goto Lde
                    lh.b r5 = p248lh.b.b()
                    com.apple.android.music.events.SnackBarEvent r6 = new com.apple.android.music.events.SnackBarEvent
                    if (r7 == 0) goto Lb8
                    int r0 = r7.getContentType()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                Lb8:
                    if (r0 != 0) goto Lbb
                    goto Lc4
                Lbb:
                    int r1 = r0.intValue()
                    if (r1 != r2) goto Lc4
                    W7.d$c r7 = W7.d.c.SLEEPTIMER_END_OF_PLAYLIST
                    goto Ld7
                Lc4:
                    if (r0 != 0) goto Lc7
                    goto Ld0
                Lc7:
                    int r0 = r0.intValue()
                    if (r0 != r3) goto Ld0
                    W7.d$c r7 = W7.d.c.SLEEPTIMER_END_OF_ALBUM
                    goto Ld7
                Ld0:
                    if (r7 == 0) goto Ld5
                    r7.getContentType()
                Ld5:
                    W7.d$c r7 = W7.d.c.SLEEPTIMER_END_OF_SONG
                Ld7:
                    r6.<init>(r7)
                    r5.f(r6)
                    return
                Lde:
                    lh.b r5 = p248lh.b.b()
                    com.apple.android.music.events.SnackBarEvent r6 = new com.apple.android.music.events.SnackBarEvent
                    W7.d$c r7 = W7.d.c.SLEEPTIMER_CONTAINER_SET
                    r6.<init>(r7, r1)
                    r5.f(r6)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends com.apple.android.music.common.actionsheet.d0.a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String p(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    java.lang.String r0 = "EndOfSong"
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String q(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    if (r1 == 0) goto La
                    java.lang.String r0 = r1.getTitle()
                    if (r0 != 0) goto L9
                    goto La
                L9:
                    return r0
                La:
                    java.lang.String r0 = ""
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String r(com.apple.android.music.mediaapi.models.MediaEntity r8) {
                    r7 = this;
                    r0 = 0
                    if (r8 == 0) goto Lc
                    int r1 = r8.getContentType()
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                    goto Ld
                Lc:
                    r1 = r0
                Ld:
                    r2 = 2132019756(0x7f140a2c, float:1.9677856E38)
                    java.lang.String r3 = "getString(...)"
                    if (r1 != 0) goto L15
                    goto L28
                L15:
                    int r4 = r1.intValue()
                    r5 = 1
                    if (r4 != r5) goto L28
                    android.content.Context r7 = r7.a()
                    java.lang.String r7 = r7.getString(r2)
                    kotlin.jvm.internal.l.f(r7, r3)
                    return r7
                L28:
                    r4 = 2132019753(0x7f140a29, float:1.967785E38)
                    if (r1 != 0) goto L2e
                    goto L42
                L2e:
                    int r5 = r1.intValue()
                    r6 = 27
                    if (r5 != r6) goto L42
                    android.content.Context r7 = r7.a()
                    java.lang.String r7 = r7.getString(r4)
                    kotlin.jvm.internal.l.f(r7, r3)
                    return r7
                L42:
                    if (r1 != 0) goto L45
                    goto L5c
                L45:
                    int r5 = r1.intValue()
                    r6 = 33
                    if (r5 != r6) goto L5c
                    android.content.Context r7 = r7.a()
                    r8 = 2132019755(0x7f140a2b, float:1.9677854E38)
                    java.lang.String r7 = r7.getString(r8)
                    kotlin.jvm.internal.l.f(r7, r3)
                    return r7
                L5c:
                    if (r1 != 0) goto L60
                    goto Ld3
                L60:
                    int r1 = r1.intValue()
                    r5 = 9
                    if (r1 != r5) goto Ld3
                    boolean r1 = r8 instanceof com.apple.android.music.mediaapi.models.RadioStation
                    if (r1 == 0) goto L70
                    r1 = r8
                    com.apple.android.music.mediaapi.models.RadioStation r1 = (com.apple.android.music.mediaapi.models.RadioStation) r1
                    goto L71
                L70:
                    r1 = r0
                L71:
                    if (r1 == 0) goto L77
                    com.apple.android.music.mediaapi.models.internals.Attributes r0 = r1.getAttributes()
                L77:
                    if (r0 == 0) goto Lc2
                    java.lang.String r1 = r0.getStreamingRadioSubType()
                    if (r1 == 0) goto L97
                    java.lang.String r1 = "EPISODE"
                    java.lang.String r5 = r0.getStreamingRadioSubType()
                    boolean r1 = r1.equals(r5)
                    if (r1 == 0) goto L97
                    android.content.Context r7 = r7.a()
                    java.lang.String r7 = r7.getString(r4)
                    kotlin.jvm.internal.l.f(r7, r3)
                    return r7
                L97:
                    java.lang.Integer r0 = r0.getTrackNumber()
                    if (r0 != 0) goto L9e
                    goto La5
                L9e:
                    int r0 = r0.intValue()
                    r1 = -1
                    if (r0 == r1) goto Lb1
                La5:
                    android.content.Context r7 = r7.a()
                    java.lang.String r7 = r7.getString(r4)
                    kotlin.jvm.internal.l.f(r7, r3)
                    return r7
                Lb1:
                    if (r8 == 0) goto Lb6
                    r8.getContentType()
                Lb6:
                    android.content.Context r7 = r7.a()
                    java.lang.String r7 = r7.getString(r2)
                    kotlin.jvm.internal.l.f(r7, r3)
                    return r7
                Lc2:
                    if (r8 == 0) goto Lc7
                    r8.getContentType()
                Lc7:
                    android.content.Context r7 = r7.a()
                    java.lang.String r7 = r7.getString(r2)
                    kotlin.jvm.internal.l.f(r7, r3)
                    return r7
                Ld3:
                    if (r8 == 0) goto Ld8
                    r8.getContentType()
                Ld8:
                    android.content.Context r7 = r7.a()
                    java.lang.String r7 = r7.getString(r2)
                    kotlin.jvm.internal.l.f(r7, r3)
                    return r7
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(com.apple.android.music.mediaapi.models.MediaEntity r7, com.apple.android.music.mediaapi.models.MediaEntity r8) {
                    r6 = this;
                    if (r7 == 0) goto L5
                    r7.getTitle()
                L5:
                    if (r7 == 0) goto La
                    r7.getContentType()
                La:
                    java.util.Objects.toString(r7)
                    r8 = 0
                    if (r7 == 0) goto L19
                    int r0 = r7.getContentType()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    goto L1a
                L19:
                    r0 = r8
                L1a:
                    r1 = 27
                    r2 = 33
                    r3 = 1
                    if (r0 != 0) goto L22
                    goto L28
                L22:
                    int r4 = r0.intValue()
                    if (r4 == r3) goto L81
                L28:
                    if (r0 != 0) goto L2b
                    goto L31
                L2b:
                    int r4 = r0.intValue()
                    if (r4 == r2) goto L81
                L31:
                    if (r0 != 0) goto L34
                    goto L3b
                L34:
                    int r4 = r0.intValue()
                    if (r4 != r1) goto L3b
                    goto L81
                L3b:
                    if (r0 != 0) goto L3e
                    goto L4f
                L3e:
                    int r0 = r0.intValue()
                    r4 = 9
                    if (r0 != r4) goto L4f
                    java.lang.String r0 = "EPISODE"
                    boolean r0 = r0.equals(r8)
                    if (r0 == 0) goto L54
                    goto L81
                L4f:
                    if (r7 == 0) goto L54
                    r7.getContentType()
                L54:
                    com.apple.android.music.playback.SleepTimer$Companion r8 = com.apple.android.music.playback.SleepTimer.Companion
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
                    com.apple.android.music.playback.SleepTimer r0 = r8.getInstance(r0)
                    r0.setTimerEndofEntity(r7)
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.a.c()
                    com.apple.android.music.playback.SleepTimer r8 = r8.getInstance(r0)
                    r8.setCurrentlySelectedOption(r6)
                    lh.b r8 = p248lh.b.b()
                    com.apple.android.music.events.SnackBarEvent r0 = new com.apple.android.music.events.SnackBarEvent
                    W7.d$c r1 = W7.d.c.SLEEPTIMER_CONTAINER_SET
                    java.lang.String r6 = r6.q(r7)
                    r0.<init>(r1, r6)
                    r8.f(r0)
                    return
                L81:
                    if (r7 == 0) goto L86
                    r7.getTitle()
                L86:
                    if (r7 == 0) goto L8d
                    java.lang.String r0 = r7.getTitle()
                    goto L8e
                L8d:
                    r0 = r8
                L8e:
                    com.apple.android.music.playback.SleepTimer$Companion r4 = com.apple.android.music.playback.SleepTimer.Companion
                    com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.f37873Q
                    com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.a.c()
                    com.apple.android.music.playback.SleepTimer r5 = r4.getInstance(r5)
                    r5.setTimerEndofEntity(r7)
                    com.apple.android.music.AppleMusicApplication r5 = com.apple.android.music.AppleMusicApplication.a.c()
                    com.apple.android.music.playback.SleepTimer r4 = r4.getInstance(r5)
                    r4.setCurrentlySelectedOption(r6)
                    if (r0 != 0) goto Lb9
                    lh.b r6 = p248lh.b.b()
                    com.apple.android.music.events.SnackBarEvent r7 = new com.apple.android.music.events.SnackBarEvent
                    W7.d$c r8 = W7.d.c.SLEEPTIMER_CONTAINER_SET
                    r7.<init>(r8, r0)
                    r6.f(r7)
                    goto Lf5
                Lb9:
                    lh.b r6 = p248lh.b.b()
                    if (r7 == 0) goto Lc7
                    int r8 = r7.getContentType()
                    java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
                Lc7:
                    if (r8 != 0) goto Lca
                    goto Ld3
                Lca:
                    int r4 = r8.intValue()
                    if (r4 != r2) goto Ld3
                    W7.d$c r7 = W7.d.c.SLEEPTIMER_END_OF_SHOW
                    goto Lf2
                Ld3:
                    if (r8 != 0) goto Ld6
                    goto Ldf
                Ld6:
                    int r2 = r8.intValue()
                    if (r2 != r3) goto Ldf
                    W7.d$c r7 = W7.d.c.SLEEPTIMER_END_OF_SONG
                    goto Lf2
                Ldf:
                    if (r8 != 0) goto Le2
                    goto Leb
                Le2:
                    int r8 = r8.intValue()
                    if (r8 != r1) goto Leb
                    W7.d$c r7 = W7.d.c.SLEEPTIMER_END_OF_EPISODE
                    goto Lf2
                Leb:
                    if (r7 == 0) goto Lf0
                    r7.getContentType()
                Lf0:
                    W7.d$c r7 = W7.d.c.SLEEPTIMER_END_OF_SONG
                Lf2:
                    r6.f(r7)
                Lf5:
                    lh.b r6 = p248lh.b.b()
                    com.apple.android.music.events.SnackBarEvent r7 = new com.apple.android.music.events.SnackBarEvent
                    W7.d$c r8 = W7.d.c.SLEEPTIMER_CONTAINER_SET
                    r7.<init>(r8, r0)
                    r6.f(r7)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends com.apple.android.music.common.actionsheet.d0.a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String p(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    java.lang.String r0 = "15min"
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String q(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                    r0 = 2132019762(0x7f140a32, float:1.9677868E38)
                    java.lang.String r1 = "getString(...)"
                    java.lang.String r0 = J3.r.e(r0, r1)
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String r(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                    r0 = 2132019747(0x7f140a23, float:1.9677838E38)
                    java.lang.String r1 = "getString(...)"
                    java.lang.String r0 = J3.r.e(r0, r1)
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
                    r0 = this;
                    long r1 = r0.e()
                    com.apple.android.music.common.actionsheet.d0.a.t(r0, r1)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class d extends com.apple.android.music.common.actionsheet.d0.a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String p(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    java.lang.String r0 = "30min"
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String q(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                    r0 = 2132019764(0x7f140a34, float:1.9677872E38)
                    java.lang.String r1 = "getString(...)"
                    java.lang.String r0 = J3.r.e(r0, r1)
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String r(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                    r0 = 2132019748(0x7f140a24, float:1.967784E38)
                    java.lang.String r1 = "getString(...)"
                    java.lang.String r0 = J3.r.e(r0, r1)
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
                    r0 = this;
                    long r1 = r0.g()
                    com.apple.android.music.common.actionsheet.d0.a.t(r0, r1)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class e extends com.apple.android.music.common.actionsheet.d0.a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String p(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    java.lang.String r0 = "45min"
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String q(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                    r0 = 2132019765(0x7f140a35, float:1.9677874E38)
                    java.lang.String r1 = "getString(...)"
                    java.lang.String r0 = J3.r.e(r0, r1)
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String r(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                    r0 = 2132019749(0x7f140a25, float:1.9677842E38)
                    java.lang.String r1 = "getString(...)"
                    java.lang.String r0 = J3.r.e(r0, r1)
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
                    r0 = this;
                    long r1 = r0.n()
                    com.apple.android.music.common.actionsheet.d0.a.t(r0, r1)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class f extends com.apple.android.music.common.actionsheet.d0.a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String p(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    java.lang.String r0 = "1hour"
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String q(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                    r0 = 2132019763(0x7f140a33, float:1.967787E38)
                    java.lang.String r1 = "getString(...)"
                    java.lang.String r0 = J3.r.e(r0, r1)
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String r(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                    r0 = 2132019750(0x7f140a26, float:1.9677844E38)
                    java.lang.String r1 = "getString(...)"
                    java.lang.String r0 = J3.r.e(r0, r1)
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
                    r0 = this;
                    long r1 = r0.o()
                    com.apple.android.music.common.actionsheet.d0.a.t(r0, r1)
                    return
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class g extends com.apple.android.music.common.actionsheet.d0.a {
            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String p(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    java.lang.String r0 = "TurnOff"
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String q(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    java.lang.String r0 = ""
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final java.lang.String r(com.apple.android.music.mediaapi.models.MediaEntity r1) {
                    r0 = this;
                    com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
                    r0 = 2132019758(0x7f140a2e, float:1.967786E38)
                    java.lang.String r1 = "getString(...)"
                    java.lang.String r0 = J3.r.e(r0, r1)
                    return r0
            }

            @Override // com.apple.android.music.common.actionsheet.d0.a
            public final void s(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity r2) {
                    r0 = this;
                    com.apple.android.music.playback.SleepTimer$Companion r1 = com.apple.android.music.playback.SleepTimer.Companion
                    com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
                    com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.a.c()
                    com.apple.android.music.playback.SleepTimer r2 = r1.getInstance(r2)
                    r2.cleanup()
                    com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.a.c()
                    com.apple.android.music.playback.SleepTimer r1 = r1.getInstance(r2)
                    r1.setCurrentlySelectedOption(r0)
                    return
            }
        }

        static {
                r0 = 6
                r1 = 5
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                com.apple.android.music.common.actionsheet.d0$a$g r7 = new com.apple.android.music.common.actionsheet.d0$a$g
                java.lang.String r8 = "TIMER_OFF"
                r7.<init>(r8, r6)
                com.apple.android.music.common.actionsheet.d0.a.TIMER_OFF = r7
                com.apple.android.music.common.actionsheet.d0$a$c r8 = new com.apple.android.music.common.actionsheet.d0$a$c
                java.lang.String r9 = "MIN_15"
                r8.<init>(r9, r5)
                com.apple.android.music.common.actionsheet.d0.a.MIN_15 = r8
                com.apple.android.music.common.actionsheet.d0$a$d r9 = new com.apple.android.music.common.actionsheet.d0$a$d
                java.lang.String r10 = "MIN_30"
                r9.<init>(r10, r4)
                com.apple.android.music.common.actionsheet.d0.a.MIN_30 = r9
                com.apple.android.music.common.actionsheet.d0$a$e r10 = new com.apple.android.music.common.actionsheet.d0$a$e
                java.lang.String r11 = "MIN_45"
                r10.<init>(r11, r3)
                com.apple.android.music.common.actionsheet.d0.a.MIN_45 = r10
                com.apple.android.music.common.actionsheet.d0$a$f r11 = new com.apple.android.music.common.actionsheet.d0$a$f
                java.lang.String r12 = "MIN_60"
                r11.<init>(r12, r2)
                com.apple.android.music.common.actionsheet.d0.a.MIN_60 = r11
                com.apple.android.music.common.actionsheet.d0$a$b r12 = new com.apple.android.music.common.actionsheet.d0$a$b
                java.lang.String r13 = "END_OF_ITEM"
                r12.<init>(r13, r1)
                com.apple.android.music.common.actionsheet.d0.a.END_OF_ITEM = r12
                com.apple.android.music.common.actionsheet.d0$a$a r13 = new com.apple.android.music.common.actionsheet.d0$a$a
                java.lang.String r14 = "END_OF_CONTAINER"
                r13.<init>(r14, r0)
                com.apple.android.music.common.actionsheet.d0.a.END_OF_CONTAINER = r13
                r14 = 7
                com.apple.android.music.common.actionsheet.d0$a[] r14 = new com.apple.android.music.common.actionsheet.d0.a[r14]
                r14[r6] = r7
                r14[r5] = r8
                r14[r4] = r9
                r14[r3] = r10
                r14[r2] = r11
                r14[r1] = r12
                r14[r0] = r13
                com.apple.android.music.common.actionsheet.d0.a.$VALUES = r14
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r14)
                com.apple.android.music.common.actionsheet.d0.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public a(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                r1 = 900000(0xdbba0, double:4.44659E-318)
                r0.DURATION_MS_15MIN = r1
                r1 = 1800000(0x1b7740, double:8.89318E-318)
                r0.DURATION_MS_30MIN = r1
                r1 = 2700000(0x2932e0, double:1.333977E-317)
                r0.DURATION_MS_45MIN = r1
                r1 = 3600000(0x36ee80, double:1.7786363E-317)
                r0.DURATION_MS_60MIN = r1
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
                r0.context = r1
                return
        }

        public static void t(com.apple.android.music.common.actionsheet.d0.a r2, long r3) {
                com.apple.android.music.playback.SleepTimer$Companion r0 = com.apple.android.music.playback.SleepTimer.Companion
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
                com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.a.c()
                com.apple.android.music.playback.SleepTimer r1 = r0.getInstance(r1)
                r1.setTimer(r3)
                com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.a.c()
                com.apple.android.music.playback.SleepTimer r3 = r0.getInstance(r3)
                r3.setCurrentlySelectedOption(r2)
                lh.b r3 = p248lh.b.b()
                com.apple.android.music.events.SnackBarEvent r4 = new com.apple.android.music.events.SnackBarEvent
                r0 = 0
                java.lang.String r2 = r2.q(r0)
                r4.<init>(r2)
                r3.f(r4)
                return
        }

        public static com.apple.android.music.common.actionsheet.d0.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.common.actionsheet.d0$a> r0 = com.apple.android.music.common.actionsheet.d0.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.common.actionsheet.d0$a r1 = (com.apple.android.music.common.actionsheet.d0.a) r1
                return r1
        }

        public static com.apple.android.music.common.actionsheet.d0.a[] values() {
                com.apple.android.music.common.actionsheet.d0$a[] r0 = com.apple.android.music.common.actionsheet.d0.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.common.actionsheet.d0$a[] r0 = (com.apple.android.music.common.actionsheet.d0.a[]) r0
                return r0
        }

        public final android.content.Context a() {
                r0 = this;
                android.content.Context r0 = r0.context
                return r0
        }

        public final long e() {
                r2 = this;
                long r0 = r2.DURATION_MS_15MIN
                return r0
        }

        public final long g() {
                r2 = this;
                long r0 = r2.DURATION_MS_30MIN
                return r0
        }

        public final long n() {
                r2 = this;
                long r0 = r2.DURATION_MS_45MIN
                return r0
        }

        public final long o() {
                r2 = this;
                long r0 = r2.DURATION_MS_60MIN
                return r0
        }

        public abstract java.lang.String p(com.apple.android.music.mediaapi.models.MediaEntity r1);

        public abstract java.lang.String q(com.apple.android.music.mediaapi.models.MediaEntity r1);

        public abstract java.lang.String r(com.apple.android.music.mediaapi.models.MediaEntity r1);

        public abstract void s(com.apple.android.music.mediaapi.models.MediaEntity r1, com.apple.android.music.mediaapi.models.MediaEntity r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.d0 f40934a;

        public b(com.apple.android.music.common.actionsheet.d0 r1) {
                r0 = this;
                r0.f40934a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.d0 r0 = r0.f40934a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.d0.b f40935a;

        public c(com.apple.android.music.common.actionsheet.d0.b r1) {
                r0 = this;
                r0.f40935a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.common.actionsheet.d0$b r0 = r0.f40935a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40936a;

        public d(p020ai.k r1) {
                r0 = this;
                r0.f40936a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f40936a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40937a;

        public e(p020ai.k r1) {
                r0 = this;
                r0.f40937a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f40937a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.d0 f40938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f40939b;

        public f(com.apple.android.music.common.actionsheet.d0 r1, p020ai.k r2) {
                r0 = this;
                r0.f40938a = r1
                r0.f40939b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f40939b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.common.actionsheet.d0 r2 = r2.f40938a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public d0() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.common.actionsheet.d0$b r0 = new com.apple.android.music.common.actionsheet.d0$b
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.common.actionsheet.d0$c r2 = new com.apple.android.music.common.actionsheet.d0$c
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.actionsheet.SleepTimerViewModel> r2 = com.apple.android.music.common.actionsheet.SleepTimerViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.common.actionsheet.d0$d r2 = new com.apple.android.music.common.actionsheet.d0$d
            r2.<init>(r0)
            com.apple.android.music.common.actionsheet.d0$e r3 = new com.apple.android.music.common.actionsheet.d0$e
            r3.<init>(r0)
            com.apple.android.music.common.actionsheet.d0$f r4 = new com.apple.android.music.common.actionsheet.d0$f
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f40933H = r0
            return
    }

    @Override // com.apple.android.music.common.actionsheet.ActionSheetDialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r7 = "inflater"
            kotlin.jvm.internal.l.g(r5, r7)
            q8.W2 r7 = androidx.databinding.g.f30585b
            r0 = 2131560248(0x7f0d0738, float:1.8745863E38)
            r1 = 1
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.g.d(r5, r0, r6, r1, r7)
            java.lang.String r6 = "inflate(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            android.view.View r5 = r5.f30564d
            r6 = 2131361940(0x7f0a0094, float:1.8343647E38)
            android.view.View r6 = r5.findViewById(r6)
            java.lang.String r7 = "findViewById(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            com.airbnb.epoxy.EpoxyRecyclerView r6 = (com.airbnb.epoxy.EpoxyRecyclerView) r6
            androidx.lifecycle.d0 r7 = r4.f40933H
            java.lang.Object r0 = r7.getValue()
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r0 = (com.apple.android.music.common.actionsheet.SleepTimerViewModel) r0
            android.os.Bundle r1 = r4.getArguments()
            r0.parseArguments(r1)
            java.lang.Object r0 = r7.getValue()
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r0 = (com.apple.android.music.common.actionsheet.SleepTimerViewModel) r0
            com.apple.android.music.viewmodel.SingleLiveEventObservable r0 = r0.getEventsLiveData()
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.actionsheet.b0 r2 = new com.apple.android.music.common.actionsheet.b0
            r3 = 0
            r2.<init>(r4, r3)
            r0.observe(r1, r2)
            com.apple.android.music.common.actionsheet.d0$a[] r0 = com.apple.android.music.common.actionsheet.d0.a.values()
            com.apple.android.music.common.actionsheet.SleepTimerEpoxyController r1 = new com.apple.android.music.common.actionsheet.SleepTimerEpoxyController
            java.lang.Object r7 = r7.getValue()
            com.apple.android.music.common.actionsheet.SleepTimerViewModel r7 = (com.apple.android.music.common.actionsheet.SleepTimerViewModel) r7
            androidx.fragment.app.t r2 = r4.requireActivity()
            java.lang.String r3 = "requireActivity(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            r1.<init>(r7, r2)
            r6.setController(r1)
            r1.setData(r0)
            com.apple.android.music.playback.SleepTimer$Companion r6 = com.apple.android.music.playback.SleepTimer.Companion
            com.apple.android.music.viewmodel.SingleLiveEventObservable r6 = r6.getOnFinishLiveData()
            androidx.lifecycle.C r4 = r4.getViewLifecycleOwner()
            com.apple.android.music.common.actionsheet.c0 r7 = new com.apple.android.music.common.actionsheet.c0
            r7.<init>(r1, r0)
            r6.observe(r4, r7)
            return r5
    }
}
