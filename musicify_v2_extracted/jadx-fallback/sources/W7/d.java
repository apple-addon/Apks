package W7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final android.content.Context f24797a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.HashSet f24798b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final W7.d.a f24799c = null;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.google.android.material.snackbar.Snackbar.a {
        @Override // com.google.android.material.snackbar.Snackbar.a, com.google.android.material.snackbar.BaseTransientBottomBar.e
        public final /* bridge */ /* synthetic */ void a(com.google.android.material.snackbar.BaseTransientBottomBar r1, int r2) {
                r0 = this;
                com.google.android.material.snackbar.Snackbar r1 = (com.google.android.material.snackbar.Snackbar) r1
                r0.c(r1, r2)
                return
        }

        @Override // com.google.android.material.snackbar.Snackbar.a
        public final void c(com.google.android.material.snackbar.Snackbar r1, int r2) {
                r0 = this;
                r0 = 3
                if (r2 == r0) goto L8
                java.util.HashSet r0 = W7.d.f24798b
                r0.remove(r1)
            L8:
                java.util.HashSet r0 = W7.d.f24798b
                r0.size()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24800a = null;

        static {
                W7.d$c[] r0 = W7.d.c.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                W7.d.b.f24800a = r0
                W7.d$c r1 = W7.d.c.ADD_TO_LIBRARY     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = W7.d.b.f24800a     // Catch: java.lang.NoSuchFieldError -> L1d
                W7.d$c r1 = W7.d.c.FAVORITE     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = W7.d.b.f24800a     // Catch: java.lang.NoSuchFieldError -> L28
                W7.d$c r1 = W7.d.c.UNDO_FAVORITE     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = W7.d.b.f24800a     // Catch: java.lang.NoSuchFieldError -> L33
                W7.d$c r1 = W7.d.c.SUGGEST_LESS     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = W7.d.b.f24800a     // Catch: java.lang.NoSuchFieldError -> L3e
                W7.d$c r1 = W7.d.c.PLAY_NEXT     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = W7.d.b.f24800a     // Catch: java.lang.NoSuchFieldError -> L49
                W7.d$c r1 = W7.d.c.ADDED_TO_QUEUE     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum c extends java.lang.Enum<W7.d.c> {
        private static final /* synthetic */ W7.d.c[] $VALUES = null;
        public static final W7.d.c ADDED_TO_QUEUE = null;
        public static final W7.d.c ADD_TO_LIBRARY = null;
        public static final W7.d.c ADD_TO_PLAYLIST = null;
        public static final W7.d.c ADD_TO_PLAYLIST_SONGS = null;
        public static final W7.d.c CHROMECAST_CANT_PLAY_GENERAL = null;
        public static final W7.d.c CHROMECAST_CANT_PLAY_LIVE_RADIO = null;
        public static final W7.d.c CHROMECAST_CANT_PLAY_MUSIC_VIDEOS = null;
        public static final W7.d.c CHROMECAST_ON_CANT_PLAY_GENERAL = null;
        public static final W7.d.c CHROMECAST_ON_CANT_PLAY_LIVE_RADIO = null;
        public static final W7.d.c CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS = null;
        public static final W7.d.c FAVORITE = null;
        public static final W7.d.c PLAY_NEXT = null;
        public static final W7.d.c PROFILE_BLOCK = null;
        public static final W7.d.c PROFILE_FOLLOW = null;
        public static final W7.d.c PROFILE_FOLLOW_REQUESTCANCEL = null;
        public static final W7.d.c PROFILE_FOLLOW_REQUESTED = null;
        public static final W7.d.c PROFILE_REMOVE = null;
        public static final W7.d.c PROFILE_UNBLOCK = null;
        public static final W7.d.c PROFILE_UNFOLLOW = null;
        public static final W7.d.c REPEAT_UNAVAILABLE = null;
        public static final W7.d.c SHUFFLE_UNAVAILABLE = null;
        public static final W7.d.c SLEEPTIMER_CONTAINER_SET = null;
        public static final W7.d.c SLEEPTIMER_ENDED = null;
        public static final W7.d.c SLEEPTIMER_END_OF_ALBUM = null;
        public static final W7.d.c SLEEPTIMER_END_OF_EPISODE = null;
        public static final W7.d.c SLEEPTIMER_END_OF_PLAYLIST = null;
        public static final W7.d.c SLEEPTIMER_END_OF_SHOW = null;
        public static final W7.d.c SLEEPTIMER_END_OF_SONG = null;
        public static final W7.d.c SLEEPTIMER_SET = null;
        public static final W7.d.c SUGGEST_LESS = null;
        public static final W7.d.c UNDO_FAVORITE = null;
        private int icon;
        private int string;

        static {
                W7.d$c r1 = new W7.d$c
                r0 = 2132020100(0x7f140b84, float:1.9678554E38)
                r2 = 2131231954(0x7f0804d2, float:1.8080004E38)
                java.lang.String r3 = "PLAY_NEXT"
                r4 = 0
                r1.<init>(r4, r0, r3, r2)
                W7.d.c.PLAY_NEXT = r1
                W7.d$c r2 = new W7.d$c
                java.lang.String r0 = "ADDED_TO_QUEUE"
                r3 = 1
                r4 = 2132019768(0x7f140a38, float:1.967788E38)
                r5 = 2131231944(0x7f0804c8, float:1.8079983E38)
                r2.<init>(r3, r4, r0, r5)
                W7.d.c.ADDED_TO_QUEUE = r2
                W7.d$c r3 = new W7.d$c
                r0 = 2132019788(0x7f140a4c, float:1.967792E38)
                r4 = 2131232813(0x7f08082d, float:1.8081746E38)
                java.lang.String r6 = "FAVORITE"
                r7 = 2
                r3.<init>(r7, r0, r6, r4)
                W7.d.c.FAVORITE = r3
                W7.d$c r4 = new W7.d$c
                r0 = 2132019819(0x7f140a6b, float:1.9677984E38)
                r6 = 2131232815(0x7f08082f, float:1.808175E38)
                java.lang.String r7 = "UNDO_FAVORITE"
                r8 = 3
                r4.<init>(r8, r0, r7, r6)
                W7.d.c.UNDO_FAVORITE = r4
                W7.d$c r0 = new W7.d$c
                r6 = 2132019818(0x7f140a6a, float:1.9677982E38)
                r7 = 2131231507(0x7f080313, float:1.8079097E38)
                java.lang.String r8 = "SUGGEST_LESS"
                r9 = 4
                r0.<init>(r9, r6, r8, r7)
                W7.d.c.SUGGEST_LESS = r0
                W7.d$c r6 = new W7.d$c
                java.lang.String r7 = "ADD_TO_LIBRARY"
                r8 = 5
                r9 = 2132019776(0x7f140a40, float:1.9677896E38)
                r10 = 2131231496(0x7f080308, float:1.8079075E38)
                r6.<init>(r8, r9, r7, r10)
                W7.d.c.ADD_TO_LIBRARY = r6
                W7.d$c r7 = new W7.d$c
                r8 = 6
                r9 = 2132019783(0x7f140a47, float:1.967791E38)
                java.lang.String r11 = "ADD_TO_PLAYLIST"
                r7.<init>(r8, r9, r11, r5)
                W7.d.c.ADD_TO_PLAYLIST = r7
                W7.d$c r8 = new W7.d$c
                r9 = 7
                r11 = 2131886126(0x7f12002e, float:1.9406822E38)
                java.lang.String r12 = "ADD_TO_PLAYLIST_SONGS"
                r8.<init>(r9, r11, r12, r5)
                W7.d.c.ADD_TO_PLAYLIST_SONGS = r8
                W7.d$c r9 = new W7.d$c
                r5 = 8
                r11 = 2132019812(0x7f140a64, float:1.967797E38)
                java.lang.String r12 = "PROFILE_FOLLOW"
                r9.<init>(r5, r11, r12, r10)
                W7.d.c.PROFILE_FOLLOW = r9
                W7.d$c r5 = new W7.d$c
                r11 = 9
                r12 = 2132019817(0x7f140a69, float:1.967798E38)
                java.lang.String r13 = "PROFILE_UNFOLLOW"
                r5.<init>(r11, r12, r13, r10)
                W7.d.c.PROFILE_UNFOLLOW = r5
                W7.d$c r11 = new W7.d$c
                r12 = 10
                r13 = 2132019813(0x7f140a65, float:1.9677971E38)
                java.lang.String r14 = "PROFILE_FOLLOW_REQUESTED"
                r11.<init>(r12, r13, r14, r10)
                W7.d.c.PROFILE_FOLLOW_REQUESTED = r11
                W7.d$c r12 = new W7.d$c
                r13 = 11
                r14 = 2132019814(0x7f140a66, float:1.9677974E38)
                java.lang.String r15 = "PROFILE_FOLLOW_REQUESTCANCEL"
                r12.<init>(r13, r14, r15, r10)
                W7.d.c.PROFILE_FOLLOW_REQUESTCANCEL = r12
                W7.d$c r13 = new W7.d$c
                r14 = 12
                r15 = 2132019811(0x7f140a63, float:1.9677967E38)
                r16 = r0
                java.lang.String r0 = "PROFILE_BLOCK"
                r13.<init>(r14, r15, r0, r10)
                W7.d.c.PROFILE_BLOCK = r13
                W7.d$c r14 = new W7.d$c
                r0 = 13
                r15 = 2132019815(0x7f140a67, float:1.9677976E38)
                r17 = r1
                java.lang.String r1 = "PROFILE_REMOVE"
                r14.<init>(r0, r15, r1, r10)
                W7.d.c.PROFILE_REMOVE = r14
                W7.d$c r15 = new W7.d$c
                r0 = 14
                r1 = 2132019816(0x7f140a68, float:1.9677978E38)
                r18 = r2
                java.lang.String r2 = "PROFILE_UNBLOCK"
                r15.<init>(r0, r1, r2, r10)
                W7.d.c.PROFILE_UNBLOCK = r15
                W7.d$c r0 = new W7.d$c
                java.lang.String r1 = "CHROMECAST_CANT_PLAY_GENERAL"
                r2 = 15
                r10 = 2132017907(0x7f1402f3, float:1.9674106E38)
                r20 = r3
                r3 = 2131232251(0x7f0805fb, float:1.8080606E38)
                r0.<init>(r2, r10, r1, r3)
                W7.d.c.CHROMECAST_CANT_PLAY_GENERAL = r0
                W7.d$c r1 = new W7.d$c
                java.lang.String r2 = "CHROMECAST_ON_CANT_PLAY_GENERAL"
                r3 = 16
                r22 = r0
                r0 = 2131232252(0x7f0805fc, float:1.8080608E38)
                r1.<init>(r3, r10, r2, r0)
                W7.d.c.CHROMECAST_ON_CANT_PLAY_GENERAL = r1
                W7.d$c r2 = new W7.d$c
                java.lang.String r3 = "CHROMECAST_CANT_PLAY_MUSIC_VIDEOS"
                r10 = 17
                r0 = 2132017909(0x7f1402f5, float:1.967411E38)
                r24 = r1
                r1 = 2131232251(0x7f0805fb, float:1.8080606E38)
                r2.<init>(r10, r0, r3, r1)
                W7.d.c.CHROMECAST_CANT_PLAY_MUSIC_VIDEOS = r2
                W7.d$c r3 = new W7.d$c
                java.lang.String r10 = "CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS"
                r1 = 18
                r25 = r2
                r2 = 2131232252(0x7f0805fc, float:1.8080608E38)
                r3.<init>(r1, r0, r10, r2)
                W7.d.c.CHROMECAST_ON_CANT_PLAY_MUSIC_VIDEOS = r3
                W7.d$c r0 = new W7.d$c
                java.lang.String r1 = "CHROMECAST_CANT_PLAY_LIVE_RADIO"
                r10 = 19
                r2 = 2132017908(0x7f1402f4, float:1.9674108E38)
                r26 = r3
                r3 = 2131232251(0x7f0805fb, float:1.8080606E38)
                r0.<init>(r10, r2, r1, r3)
                W7.d.c.CHROMECAST_CANT_PLAY_LIVE_RADIO = r0
                W7.d$c r1 = new W7.d$c
                java.lang.String r3 = "CHROMECAST_ON_CANT_PLAY_LIVE_RADIO"
                r10 = 20
                r21 = r0
                r0 = 2131232252(0x7f0805fc, float:1.8080608E38)
                r1.<init>(r10, r2, r3, r0)
                W7.d.c.CHROMECAST_ON_CANT_PLAY_LIVE_RADIO = r1
                W7.d$c r0 = new W7.d$c
                r2 = 21
                r3 = 2132019761(0x7f140a31, float:1.9677866E38)
                java.lang.String r10 = "SLEEPTIMER_SET"
                r23 = r1
                r1 = 2131231496(0x7f080308, float:1.8079075E38)
                r0.<init>(r2, r3, r10, r1)
                W7.d.c.SLEEPTIMER_SET = r0
                W7.d$c r2 = new W7.d$c
                r3 = 22
                r10 = 2132019755(0x7f140a2b, float:1.9677854E38)
                r19 = r0
                java.lang.String r0 = "SLEEPTIMER_END_OF_SHOW"
                r2.<init>(r3, r10, r0, r1)
                W7.d.c.SLEEPTIMER_END_OF_SHOW = r2
                W7.d$c r0 = new W7.d$c
                r3 = 23
                r10 = 2132019756(0x7f140a2c, float:1.9677856E38)
                r27 = r2
                java.lang.String r2 = "SLEEPTIMER_END_OF_SONG"
                r0.<init>(r3, r10, r2, r1)
                W7.d.c.SLEEPTIMER_END_OF_SONG = r0
                W7.d$c r2 = new W7.d$c
                r3 = 24
                r10 = 2132019751(0x7f140a27, float:1.9677846E38)
                r28 = r0
                java.lang.String r0 = "SLEEPTIMER_END_OF_ALBUM"
                r2.<init>(r3, r10, r0, r1)
                W7.d.c.SLEEPTIMER_END_OF_ALBUM = r2
                W7.d$c r0 = new W7.d$c
                r3 = 25
                r10 = 2132019754(0x7f140a2a, float:1.9677852E38)
                r29 = r2
                java.lang.String r2 = "SLEEPTIMER_END_OF_PLAYLIST"
                r0.<init>(r3, r10, r2, r1)
                W7.d.c.SLEEPTIMER_END_OF_PLAYLIST = r0
                W7.d$c r2 = new W7.d$c
                r3 = 26
                r10 = 2132019753(0x7f140a29, float:1.967785E38)
                r30 = r0
                java.lang.String r0 = "SLEEPTIMER_END_OF_EPISODE"
                r2.<init>(r3, r10, r0, r1)
                W7.d.c.SLEEPTIMER_END_OF_EPISODE = r2
                W7.d$c r0 = new W7.d$c
                r3 = 27
                r10 = 2132019752(0x7f140a28, float:1.9677848E38)
                r31 = r2
                java.lang.String r2 = "SLEEPTIMER_CONTAINER_SET"
                r0.<init>(r3, r10, r2, r1)
                W7.d.c.SLEEPTIMER_CONTAINER_SET = r0
                W7.d$c r2 = new W7.d$c
                r3 = 28
                r10 = 2132019757(0x7f140a2d, float:1.9677858E38)
                r32 = r0
                java.lang.String r0 = "SLEEPTIMER_ENDED"
                r2.<init>(r3, r10, r0, r1)
                W7.d.c.SLEEPTIMER_ENDED = r2
                W7.d$c r0 = new W7.d$c
                r1 = 2132019730(0x7f140a12, float:1.9677803E38)
                r3 = 2131232627(0x7f080773, float:1.8081369E38)
                java.lang.String r10 = "SHUFFLE_UNAVAILABLE"
                r33 = r2
                r2 = 29
                r0.<init>(r2, r1, r10, r3)
                W7.d.c.SHUFFLE_UNAVAILABLE = r0
                W7.d$c r1 = new W7.d$c
                r2 = 2132019337(0x7f140889, float:1.9677006E38)
                r3 = 2131232625(0x7f080771, float:1.8081365E38)
                java.lang.String r10 = "REPEAT_UNAVAILABLE"
                r34 = r0
                r0 = 30
                r1.<init>(r0, r2, r10, r3)
                W7.d.c.REPEAT_UNAVAILABLE = r1
                r10 = r5
                r5 = r16
                r2 = r18
                r3 = r20
                r20 = r21
                r16 = r22
                r21 = r23
                r18 = r25
                r23 = r27
                r25 = r29
                r27 = r31
                r29 = r33
                r31 = r1
                r1 = r17
                r22 = r19
                r17 = r24
                r19 = r26
                r24 = r28
                r26 = r30
                r28 = r32
                r30 = r34
                W7.d$c[] r0 = new W7.d.c[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31}
                W7.d.c.$VALUES = r0
                return
        }

        public c(int r1, int r2, java.lang.String r3, int r4) {
                r0 = this;
                r0.<init>(r3, r1)
                r0.string = r2
                r0.icon = r4
                return
        }

        public static /* bridge */ /* synthetic */ int a(W7.d.c r0) {
                int r0 = r0.icon
                return r0
        }

        public static /* bridge */ /* synthetic */ int e(W7.d.c r0) {
                int r0 = r0.string
                return r0
        }

        public static W7.d.c valueOf(java.lang.String r1) {
                java.lang.Class<W7.d$c> r0 = W7.d.c.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                W7.d$c r1 = (W7.d.c) r1
                return r1
        }

        public static W7.d.c[] values() {
                W7.d$c[] r0 = W7.d.c.$VALUES
                java.lang.Object r0 = r0.clone()
                W7.d$c[] r0 = (W7.d.c[]) r0
                return r0
        }

        public final java.lang.String g(int r2, java.lang.String r3) {
                r1 = this;
                if (r3 == 0) goto L46
                W7.d$c r0 = W7.d.c.ADD_TO_PLAYLIST_SONGS     // Catch: java.lang.Exception -> L66
                if (r1 != r0) goto L46
                r1 = 1
                if (r2 != r1) goto L1b
                android.content.Context r1 = W7.d.f24797a     // Catch: java.lang.Exception -> L66
                android.content.res.Resources r1 = r1.getResources()     // Catch: java.lang.Exception -> L66
                java.lang.Object[] r2 = new java.lang.Object[]{r3}     // Catch: java.lang.Exception -> L66
                r3 = 2132019784(0x7f140a48, float:1.9677913E38)
                java.lang.String r1 = r1.getString(r3, r2)     // Catch: java.lang.Exception -> L66
                return r1
            L1b:
                r1 = 2
                if (r2 != r1) goto L30
                android.content.Context r1 = W7.d.f24797a     // Catch: java.lang.Exception -> L66
                android.content.res.Resources r1 = r1.getResources()     // Catch: java.lang.Exception -> L66
                java.lang.Object[] r2 = new java.lang.Object[]{r3}     // Catch: java.lang.Exception -> L66
                r3 = 2132019785(0x7f140a49, float:1.9677915E38)
                java.lang.String r1 = r1.getString(r3, r2)     // Catch: java.lang.Exception -> L66
                return r1
            L30:
                android.content.Context r1 = W7.d.f24797a     // Catch: java.lang.Exception -> L66
                android.content.res.Resources r1 = r1.getResources()     // Catch: java.lang.Exception -> L66
                java.lang.Integer r0 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Exception -> L66
                java.lang.Object[] r3 = new java.lang.Object[]{r0, r3}     // Catch: java.lang.Exception -> L66
                r0 = 2131886126(0x7f12002e, float:1.9406822E38)
                java.lang.String r1 = r1.getQuantityString(r0, r2, r3)     // Catch: java.lang.Exception -> L66
                return r1
            L46:
                if (r3 == 0) goto L59
                android.content.Context r2 = W7.d.f24797a     // Catch: java.lang.Exception -> L66
                android.content.res.Resources r2 = r2.getResources()     // Catch: java.lang.Exception -> L66
                int r1 = r1.string     // Catch: java.lang.Exception -> L66
                java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch: java.lang.Exception -> L66
                java.lang.String r1 = r2.getString(r1, r3)     // Catch: java.lang.Exception -> L66
                return r1
            L59:
                android.content.Context r2 = W7.d.f24797a     // Catch: java.lang.Exception -> L66
                android.content.res.Resources r2 = r2.getResources()     // Catch: java.lang.Exception -> L66
                int r1 = r1.string     // Catch: java.lang.Exception -> L66
                java.lang.String r1 = r2.getString(r1)     // Catch: java.lang.Exception -> L66
                return r1
            L66:
                r1 = 0
                return r1
        }
    }

    static {
            com.apple.android.music.AppleMusicApplication r0 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r0 = com.apple.android.music.AppleMusicApplication.a.a()
            W7.d.f24797a = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            W7.d.f24798b = r0
            W7.d$a r0 = new W7.d$a
            r0.<init>()
            W7.d.f24799c = r0
            return
    }

    public static void a() {
            java.util.HashSet r0 = W7.d.f24798b
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L9
            return
        L9:
            java.util.Iterator r1 = r0.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1e
            java.lang.Object r2 = r1.next()
            com.google.android.material.snackbar.Snackbar r2 = (com.google.android.material.snackbar.Snackbar) r2
            r3 = 3
            r2.c(r3)
            goto Ld
        L1e:
            r0.clear()
            return
    }

    public static int b(W7.d.c r9, int r10) {
            int[] r0 = W7.d.b.f24800a
            int r9 = r9.ordinal()
            r9 = r0[r9]
            r0 = 33
            r1 = 30
            r2 = 27
            r3 = 26
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            switch(r9) {
                case 1: goto L58;
                case 2: goto L54;
                case 3: goto L50;
                case 4: goto L4c;
                case 5: goto L48;
                case 6: goto L1a;
                default: goto L18;
            }
        L18:
            r9 = 0
            return r9
        L1a:
            if (r10 == r8) goto L44
            if (r10 == r7) goto L40
            if (r10 == r6) goto L3c
            if (r10 == r5) goto L38
            if (r10 == r4) goto L3c
            if (r10 == r3) goto L34
            if (r10 == r2) goto L34
            if (r10 == r1) goto L30
            if (r10 == r0) goto L34
            r9 = 2132019768(0x7f140a38, float:1.967788E38)
            return r9
        L30:
            r9 = 2132019769(0x7f140a39, float:1.9677882E38)
            return r9
        L34:
            r9 = 2132019773(0x7f140a3d, float:1.967789E38)
            return r9
        L38:
            r9 = 2132019771(0x7f140a3b, float:1.9677886E38)
            return r9
        L3c:
            r9 = 2132019767(0x7f140a37, float:1.9677878E38)
            return r9
        L40:
            r9 = 2132019770(0x7f140a3a, float:1.9677884E38)
            return r9
        L44:
            r9 = 2132019772(0x7f140a3c, float:1.9677888E38)
            return r9
        L48:
            r9 = 2132019790(0x7f140a4e, float:1.9677925E38)
            return r9
        L4c:
            r9 = 2132019818(0x7f140a6a, float:1.9677982E38)
            return r9
        L50:
            r9 = 2132019819(0x7f140a6b, float:1.9677984E38)
            return r9
        L54:
            r9 = 2132019788(0x7f140a4c, float:1.967792E38)
            return r9
        L58:
            if (r10 == r8) goto L86
            if (r10 == r7) goto L82
            if (r10 == r6) goto L7e
            if (r10 == r5) goto L7a
            if (r10 == r4) goto L7e
            if (r10 == r3) goto L76
            if (r10 == r2) goto L72
            if (r10 == r1) goto L6e
            if (r10 == r0) goto L76
            r9 = 2132019776(0x7f140a40, float:1.9677896E38)
            return r9
        L6e:
            r9 = 2132019777(0x7f140a41, float:1.9677898E38)
            return r9
        L72:
            r9 = 2132019781(0x7f140a45, float:1.9677907E38)
            return r9
        L76:
            r9 = 2132019782(0x7f140a46, float:1.9677909E38)
            return r9
        L7a:
            r9 = 2132019779(0x7f140a43, float:1.9677903E38)
            return r9
        L7e:
            r9 = 2132019775(0x7f140a3f, float:1.9677894E38)
            return r9
        L82:
            r9 = 2132019778(0x7f140a42, float:1.96779E38)
            return r9
        L86:
            r9 = 2132019780(0x7f140a44, float:1.9677905E38)
            return r9
    }

    public static com.google.android.material.snackbar.Snackbar c(android.view.View r11, java.lang.CharSequence r12, int r13) {
            r0 = 2131364037(0x7f0a08c5, float:1.83479E38)
            android.view.View r0 = r11.findViewById(r0)
            android.content.Context r1 = r11.getContext()
            boolean r1 = r1 instanceof com.apple.android.music.common.MainActivity
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L4b
            android.content.Context r1 = r11.getContext()
            M9.p r5 = M9.p.f12358a
            boolean r5 = r1 instanceof androidx.fragment.app.ActivityC2871t
            M9.p r6 = M9.p.f12358a
            if (r5 == 0) goto L28
            androidx.fragment.app.t r1 = (androidx.fragment.app.ActivityC2871t) r1
            r6.getClass()
            androidx.fragment.app.o r1 = M9.p.i(r1)
            goto L45
        L28:
            boolean r5 = r1 instanceof android.view.ContextThemeWrapper
            if (r5 == 0) goto L44
            android.view.ContextThemeWrapper r1 = (android.view.ContextThemeWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            boolean r5 = r1 instanceof androidx.fragment.app.ActivityC2871t
            if (r5 == 0) goto L39
            androidx.fragment.app.t r1 = (androidx.fragment.app.ActivityC2871t) r1
            goto L3a
        L39:
            r1 = r4
        L3a:
            if (r1 == 0) goto L44
            r6.getClass()
            androidx.fragment.app.o r1 = M9.p.i(r1)
            goto L45
        L44:
            r1 = r4
        L45:
            boolean r1 = r1 instanceof com.apple.android.music.common.fragment.MusicContentFragment
            if (r1 == 0) goto L4b
            r1 = r3
            goto L4c
        L4b:
            r1 = r2
        L4c:
            int[] r5 = com.google.android.material.snackbar.Snackbar.f55069E
            r5 = r11
            r6 = r4
        L50:
            boolean r7 = r5 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            if (r7 == 0) goto L57
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            goto L79
        L57:
            boolean r7 = r5 instanceof android.widget.FrameLayout
            if (r7 == 0) goto L6a
            int r6 = r5.getId()
            r7 = 16908290(0x1020002, float:2.3877235E-38)
            if (r6 != r7) goto L67
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            goto L79
        L67:
            r6 = r5
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
        L6a:
            android.view.ViewParent r5 = r5.getParent()
            boolean r7 = r5 instanceof android.view.View
            if (r7 == 0) goto L75
            android.view.View r5 = (android.view.View) r5
            goto L76
        L75:
            r5 = r4
        L76:
            if (r5 != 0) goto L50
            r5 = r6
        L79:
            if (r5 == 0) goto L13f
            android.content.Context r6 = r5.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r6)
            int[] r8 = com.google.android.material.snackbar.Snackbar.f55069E
            android.content.res.TypedArray r8 = r6.obtainStyledAttributes(r8)
            r9 = -1
            int r10 = r8.getResourceId(r2, r9)
            int r3 = r8.getResourceId(r3, r9)
            r8.recycle()
            if (r10 == r9) goto L9d
            if (r3 == r9) goto L9d
            r3 = 2131559529(0x7f0d0469, float:1.8744405E38)
            goto La0
        L9d:
            r3 = 2131558899(0x7f0d01f3, float:1.8743127E38)
        La0:
            android.view.View r3 = r7.inflate(r3, r5, r2)
            com.google.android.material.snackbar.SnackbarContentLayout r3 = (com.google.android.material.snackbar.SnackbarContentLayout) r3
            com.google.android.material.snackbar.Snackbar r7 = new com.google.android.material.snackbar.Snackbar
            r7.<init>(r6, r5, r3, r3)
            com.google.android.material.snackbar.BaseTransientBottomBar$g r3 = r7.f55039i
            android.view.View r5 = r3.getChildAt(r2)
            com.google.android.material.snackbar.SnackbarContentLayout r5 = (com.google.android.material.snackbar.SnackbarContentLayout) r5
            android.widget.TextView r5 = r5.getMessageView()
            r5.setText(r12)
            r7.f55041k = r13
            r7.h(r0)
            android.view.View r12 = r3.getChildAt(r2)
            com.google.android.material.snackbar.SnackbarContentLayout r12 = (com.google.android.material.snackbar.SnackbarContentLayout) r12
            android.widget.TextView r12 = r12.getMessageView()
            r12.setTextColor(r9)
            W7.d$a r12 = W7.d.f24799c
            r7.a(r12)
            if (r0 != 0) goto Le7
            if (r1 == 0) goto Le7
            r11.toString()
            android.content.Context r12 = r11.getContext()
            java.util.Objects.toString(r12)
            java.lang.Throwable r12 = new java.lang.Throwable
            r12.<init>()
            r12.fillInStackTrace()
        Le7:
            r12 = 1148846080(0x447a0000, float:1000.0)
            r3.setZ(r12)
            r12 = 2131364354(0x7f0a0a02, float:1.8348543E38)
            android.view.View r12 = r3.findViewById(r12)
            android.widget.TextView r12 = (android.widget.TextView) r12
            if (r12 == 0) goto Lfc
            r13 = 12
            com.apple.android.music.utils.i1.q(r12, r4, r4, r2, r13)
        Lfc:
            android.view.View r12 = r7.d()
            if (r12 == 0) goto L139
            com.google.android.material.bottomsheet.BottomSheetBehavior r13 = com.google.android.material.bottomsheet.BottomSheetBehavior.D(r12)     // Catch: java.lang.Exception -> L139
            int r13 = r13.f54409n0     // Catch: java.lang.Exception -> L139
            r0 = 3
            if (r13 == r0) goto L133
            r0 = 4
            if (r13 == r0) goto L10f
            goto L139
        L10f:
            android.view.ViewParent r12 = r12.getParent()     // Catch: java.lang.Exception -> L139
            android.view.View r12 = (android.view.View) r12     // Catch: java.lang.Exception -> L139
            float r12 = r12.getAlpha()     // Catch: java.lang.Exception -> L139
            r13 = 0
            int r12 = (r12 > r13 ? 1 : (r12 == r13 ? 0 : -1))
            if (r12 != 0) goto L139
            android.content.Context r11 = r11.getContext()     // Catch: java.lang.Exception -> L139
            boolean r11 = com.apple.android.music.utils.f1.j(r11)     // Catch: java.lang.Exception -> L139
            if (r11 == 0) goto L12c
            r7.h(r4)     // Catch: java.lang.Exception -> L139
            goto L139
        L12c:
            r11 = 2131362148(0x7f0a0164, float:1.8344068E38)
            r7.g(r11)     // Catch: java.lang.Exception -> L139
            goto L139
        L133:
            r11 = 2131363874(0x7f0a0822, float:1.834757E38)
            r7.g(r11)     // Catch: java.lang.Exception -> L139
        L139:
            java.util.HashSet r11 = W7.d.f24798b
            r11.add(r7)
            return r7
        L13f:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "No suitable parent found from the given view. Please provide a valid view."
            r11.<init>(r12)
            throw r11
    }

    public static void d(com.google.android.material.snackbar.Snackbar r3, int r4) {
            r0 = 2131364354(0x7f0a0a02, float:1.8348543E38)
            com.google.android.material.snackbar.BaseTransientBottomBar$g r3 = r3.f55039i
            android.view.View r3 = r3.findViewById(r0)
            android.widget.TextView r3 = (android.widget.TextView) r3
            android.content.Context r0 = W7.d.f24797a
            android.graphics.drawable.Drawable r4 = r0.getDrawable(r4)
            android.graphics.PorterDuff$Mode r1 = android.graphics.PorterDuff.Mode.SRC_ATOP
            com.apple.android.music.utils.i r2 = com.apple.android.music.utils.C4153i.f51285a
            java.lang.String r2 = "icon"
            kotlin.jvm.internal.l.g(r4, r2)
            java.lang.String r2 = "mode"
            kotlin.jvm.internal.l.g(r1, r2)
            r4.mutate()
            r2 = -1
            r4.setColorFilter(r2, r1)
            r1 = 0
            r3.setCompoundDrawablesRelativeWithIntrinsicBounds(r4, r1, r1, r1)
            android.content.res.Resources r4 = r0.getResources()
            r0 = 2131165414(0x7f0700e6, float:1.7945044E38)
            int r4 = r4.getDimensionPixelOffset(r0)
            r3.setCompoundDrawablePadding(r4)
            r4 = 16
            r3.setGravity(r4)
            r4 = 0
            r0 = 12
            com.apple.android.music.utils.i1.q(r3, r1, r1, r4, r0)
            return
    }

    public static void e(android.view.View r2, int r3, W7.d.c r4, android.view.View.OnClickListener r5) {
            if (r2 == 0) goto L2d
            int r3 = b(r4, r3)
            android.content.Context r0 = W7.d.f24797a
            java.lang.String r0 = r0.getString(r3)
            r1 = -1
            com.google.android.material.snackbar.Snackbar r2 = c(r2, r0, r1)
            int r4 = W7.d.c.a(r4)
            d(r2, r4)
            com.google.android.material.snackbar.BaseTransientBottomBar$g r4 = r2.f55039i
            r4.setOnClickListener(r5)
            r2.l()
            com.apple.android.music.AppleMusicApplication r2 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r2 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.res.Resources r2 = r2.getResources()
            r2.getResourceEntryName(r3)
        L2d:
            return
    }

    public static void f(android.view.View r2, W7.d.c r3, android.view.View.OnClickListener r4) {
            if (r2 == 0) goto L3f
            int r0 = W7.d.c.e(r3)
            android.content.res.Resources r1 = r2.getResources()
            java.lang.CharSequence r0 = r1.getText(r0)
            r1 = 0
            com.google.android.material.snackbar.Snackbar r2 = c(r2, r0, r1)
            r0 = 2132019161(0x7f1407d9, float:1.967665E38)
            r2.k(r0, r4)
            com.apple.android.music.utils.F r4 = com.apple.android.music.utils.F.f51085a
            android.content.Context r4 = com.apple.android.music.U.a()
            r0 = 2131099777(0x7f060081, float:1.7811917E38)
            int r4 = r4.getColor(r0)
            com.google.android.material.snackbar.BaseTransientBottomBar$g r0 = r2.f55039i
            android.view.View r0 = r0.getChildAt(r1)
            com.google.android.material.snackbar.SnackbarContentLayout r0 = (com.google.android.material.snackbar.SnackbarContentLayout) r0
            android.widget.Button r0 = r0.getActionView()
            r0.setTextColor(r4)
            int r3 = W7.d.c.a(r3)
            d(r2, r3)
            r2.l()
        L3f:
            return
    }

    public static void g(android.view.View r0, java.lang.String r1, W7.d.c r2, com.google.android.material.snackbar.Snackbar.a r3, int r4) {
            com.google.android.material.snackbar.Snackbar r0 = c(r0, r1, r4)
            if (r3 == 0) goto L9
            r0.a(r3)
        L9:
            int r1 = W7.d.c.a(r2)
            d(r0, r1)
            r0.l()
            return
    }
}
