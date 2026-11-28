package com.apple.android.music.common.actionsheet;

/* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3413e extends com.apple.android.music.common.r {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final /* synthetic */ int f40940g0 = 0;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final com.apple.android.music.common.actionsheet.ActionSheetDialogFragment f40941T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final java.util.ArrayList f40942U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.common.actionsheet.A> f40943V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f40944W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public final com.apple.android.music.model.CollectionItemView f40945X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final com.apple.android.music.common.actionsheet.J f40946Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Z6.f f40947Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel f40948a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final com.apple.android.music.player.viewmodel.PlayerLyricsViewModel f40949b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final com.apple.android.music.common.ActivityViewModel f40950c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final N8.q f40951d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final p220k7.e f40952e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Ah.a f40953f0;

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f40954a = null;

        static {
                com.apple.android.music.common.actionsheet.A[] r0 = com.apple.android.music.common.actionsheet.A.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.common.actionsheet.C3413e.a.f40954a = r0
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.ADD_TO_LIBRARY     // Catch: java.lang.NoSuchFieldError -> L12
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12
            L12:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L1d
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.ADD_TO_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L1d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d
            L1d:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L28
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.CREATE_STATION     // Catch: java.lang.NoSuchFieldError -> L28
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L28
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L28
            L28:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L33
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.DELETE_FROM_LIBRARY     // Catch: java.lang.NoSuchFieldError -> L33
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33
            L33:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L3e
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.REMOVE     // Catch: java.lang.NoSuchFieldError -> L3e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3e
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3e
            L3e:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L49
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.REMOVE_DOWNLOAD     // Catch: java.lang.NoSuchFieldError -> L49
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L49
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L49
            L49:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L54
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.REMOVE_FROM_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L54
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L54
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L54
            L54:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L60
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.DOWNLOAD     // Catch: java.lang.NoSuchFieldError -> L60
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L60
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L60
            L60:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L6c
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.ADD_TO_QUEUE     // Catch: java.lang.NoSuchFieldError -> L6c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6c
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6c
            L6c:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L78
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.PLAY_NEXT     // Catch: java.lang.NoSuchFieldError -> L78
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L84
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.REPORT_CONCERN_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L84
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L84
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L84
            L84:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L90
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.REPORT_CONCERN_PROFILE     // Catch: java.lang.NoSuchFieldError -> L90
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L90
                r2 = 12
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L90
            L90:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L9c
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.REPORT_CONCERN_LYRICS     // Catch: java.lang.NoSuchFieldError -> L9c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L9c
                r2 = 13
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L9c
            L9c:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> La8
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.REPORT_CONCERN_CREDITS     // Catch: java.lang.NoSuchFieldError -> La8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> La8
                r2 = 14
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> La8
            La8:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> Lb4
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.REPORT_CONCERN_CREDIT_ARTISTS     // Catch: java.lang.NoSuchFieldError -> Lb4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lb4
                r2 = 15
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lb4
            Lb4:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> Lc0
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_ACTIVITY     // Catch: java.lang.NoSuchFieldError -> Lc0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lc0
                r2 = 16
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lc0
            Lc0:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> Lcc
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_ALBUM     // Catch: java.lang.NoSuchFieldError -> Lcc
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lcc
                r2 = 17
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lcc
            Lcc:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> Ld8
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_ARTIST     // Catch: java.lang.NoSuchFieldError -> Ld8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Ld8
                r2 = 18
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Ld8
            Ld8:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> Le4
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_CURATOR     // Catch: java.lang.NoSuchFieldError -> Le4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Le4
                r2 = 19
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Le4
            Le4:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> Lf0
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_EDITOR     // Catch: java.lang.NoSuchFieldError -> Lf0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lf0
                r2 = 20
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lf0
            Lf0:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> Lfc
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> Lfc
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> Lfc
                r2 = 21
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> Lfc
            Lfc:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L108
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_SONG     // Catch: java.lang.NoSuchFieldError -> L108
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L108
                r2 = 22
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L108
            L108:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L114
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_VIDEO     // Catch: java.lang.NoSuchFieldError -> L114
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L114
                r2 = 23
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L114
            L114:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L120
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_MOVIE     // Catch: java.lang.NoSuchFieldError -> L120
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L120
                r2 = 24
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L120
            L120:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L12c
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_EPISODE     // Catch: java.lang.NoSuchFieldError -> L12c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L12c
                r2 = 25
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L12c
            L12c:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L138
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_SEASON     // Catch: java.lang.NoSuchFieldError -> L138
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L138
                r2 = 26
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L138
            L138:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L144
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_SHOW     // Catch: java.lang.NoSuchFieldError -> L144
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L144
                r2 = 27
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L144
            L144:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L150
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_PROFILE     // Catch: java.lang.NoSuchFieldError -> L150
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L150
                r2 = 28
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L150
            L150:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L15c
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_RECORDL_LABEL     // Catch: java.lang.NoSuchFieldError -> L15c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15c
                r2 = 29
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15c
            L15c:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L168
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_STATION     // Catch: java.lang.NoSuchFieldError -> L168
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L168
                r2 = 30
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L168
            L168:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L174
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.LIVE_STATION_VIEW_SCHEDULE     // Catch: java.lang.NoSuchFieldError -> L174
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L174
                r2 = 31
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L174
            L174:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L180
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.OPEN_IN_CLASSICAL_ROOM     // Catch: java.lang.NoSuchFieldError -> L180
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L180
                r2 = 32
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L180
            L180:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L18c
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.LOAD_AND_SHARE_LYRICS     // Catch: java.lang.NoSuchFieldError -> L18c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L18c
                r2 = 33
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L18c
            L18c:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L198
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_LYRICS     // Catch: java.lang.NoSuchFieldError -> L198
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L198
                r2 = 34
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L198
            L198:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L1a4
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHOW_ORIGINAL     // Catch: java.lang.NoSuchFieldError -> L1a4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1a4
                r2 = 35
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1a4
            L1a4:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L1b0
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHOW_PRONUNCIATION     // Catch: java.lang.NoSuchFieldError -> L1b0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1b0
                r2 = 36
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1b0
            L1b0:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L1bc
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.HIDE_ORIGINAL     // Catch: java.lang.NoSuchFieldError -> L1bc
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1bc
                r2 = 37
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1bc
            L1bc:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L1c8
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.HIDE_PRONUNCIATION     // Catch: java.lang.NoSuchFieldError -> L1c8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1c8
                r2 = 38
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1c8
            L1c8:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L1d4
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHOW_TRANSLATION     // Catch: java.lang.NoSuchFieldError -> L1d4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1d4
                r2 = 39
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1d4
            L1d4:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L1e0
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.HIDE_TRANSLATION     // Catch: java.lang.NoSuchFieldError -> L1e0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1e0
                r2 = 40
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1e0
            L1e0:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L1ec
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.BLOCK     // Catch: java.lang.NoSuchFieldError -> L1ec
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1ec
                r2 = 41
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1ec
            L1ec:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L1f8
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.UNBLOCK     // Catch: java.lang.NoSuchFieldError -> L1f8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L1f8
                r2 = 42
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L1f8
            L1f8:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L204
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.UNFOLLOW_PROFILE     // Catch: java.lang.NoSuchFieldError -> L204
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L204
                r2 = 43
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L204
            L204:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L210
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.FOLLOW_PROFILE     // Catch: java.lang.NoSuchFieldError -> L210
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L210
                r2 = 44
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L210
            L210:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L21c
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.REMOVE_USER     // Catch: java.lang.NoSuchFieldError -> L21c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L21c
                r2 = 45
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L21c
            L21c:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L228
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.CANCEL_FOLLOW_REQUEST     // Catch: java.lang.NoSuchFieldError -> L228
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L228
                r2 = 46
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L228
            L228:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L234
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.EDIT_PROFILE     // Catch: java.lang.NoSuchFieldError -> L234
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L234
                r2 = 47
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L234
            L234:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L240
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.HIDE_CONTENT     // Catch: java.lang.NoSuchFieldError -> L240
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L240
                r2 = 48
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L240
            L240:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L24c
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHOW_CONTENT     // Catch: java.lang.NoSuchFieldError -> L24c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L24c
                r2 = 49
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L24c
            L24c:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L258
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.EDIT_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L258
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L258
                r2 = 50
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L258
            L258:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L264
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SORT_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L264
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L264
                r2 = 51
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L264
            L264:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L270
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SLEEP_TIMER     // Catch: java.lang.NoSuchFieldError -> L270
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L270
                r2 = 52
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L270
            L270:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L27c
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.FAVORITE_ITEM     // Catch: java.lang.NoSuchFieldError -> L27c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L27c
                r2 = 53
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L27c
            L27c:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L288
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SUGGEST_LESS     // Catch: java.lang.NoSuchFieldError -> L288
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L288
                r2 = 54
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L288
            L288:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L294
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.UNDO_SUGGEST_LESS     // Catch: java.lang.NoSuchFieldError -> L294
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L294
                r2 = 55
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L294
            L294:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L2a0
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.UNDO_FAVORITE_ITEM     // Catch: java.lang.NoSuchFieldError -> L2a0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2a0
                r2 = 56
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2a0
            L2a0:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L2ac
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.VIEW_SONG_CREDITS     // Catch: java.lang.NoSuchFieldError -> L2ac
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2ac
                r2 = 57
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2ac
            L2ac:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L2b8
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHOW_ARTIST     // Catch: java.lang.NoSuchFieldError -> L2b8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b8
                r2 = 58
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b8
            L2b8:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L2c4
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.MANAGE_COLLABORATION     // Catch: java.lang.NoSuchFieldError -> L2c4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2c4
                r2 = 59
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2c4
            L2c4:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L2d0
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.START_COLLABORATION     // Catch: java.lang.NoSuchFieldError -> L2d0
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2d0
                r2 = 60
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2d0
            L2d0:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L2dc
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.QUERY_CONTEXT_REPORT_A_CONCERN     // Catch: java.lang.NoSuchFieldError -> L2dc
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2dc
                r2 = 61
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2dc
            L2dc:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L2e8
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.EDIT_CATEGORIES     // Catch: java.lang.NoSuchFieldError -> L2e8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2e8
                r2 = 62
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2e8
            L2e8:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L2f4
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.EDIT_PINS     // Catch: java.lang.NoSuchFieldError -> L2f4
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2f4
                r2 = 63
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2f4
            L2f4:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L300
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.PIN_ALBUM     // Catch: java.lang.NoSuchFieldError -> L300
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L300
                r2 = 64
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L300
            L300:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L30c
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.PIN_ARTIST     // Catch: java.lang.NoSuchFieldError -> L30c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L30c
                r2 = 65
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L30c
            L30c:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L318
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.PIN_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L318
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L318
                r2 = 66
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L318
            L318:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L324
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.PIN_SONG     // Catch: java.lang.NoSuchFieldError -> L324
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L324
                r2 = 67
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L324
            L324:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L330
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.PIN_VIDEO     // Catch: java.lang.NoSuchFieldError -> L330
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L330
                r2 = 68
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L330
            L330:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L33c
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.UNPIN_ALBUM     // Catch: java.lang.NoSuchFieldError -> L33c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L33c
                r2 = 69
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L33c
            L33c:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L348
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.UNPIN_ARTIST     // Catch: java.lang.NoSuchFieldError -> L348
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L348
                r2 = 70
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L348
            L348:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L354
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.UNPIN_PLAYLIST     // Catch: java.lang.NoSuchFieldError -> L354
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L354
                r2 = 71
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L354
            L354:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L360
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.UNPIN_SONG     // Catch: java.lang.NoSuchFieldError -> L360
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L360
                r2 = 72
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L360
            L360:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L36c
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.UNPIN_VIDEO     // Catch: java.lang.NoSuchFieldError -> L36c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L36c
                r2 = 73
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L36c
            L36c:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L378
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.SHARE_CONCERT     // Catch: java.lang.NoSuchFieldError -> L378
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L378
                r2 = 74
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L378
            L378:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L384
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.GET_TICKETS_CONCERT     // Catch: java.lang.NoSuchFieldError -> L384
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L384
                r2 = 75
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L384
            L384:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L390
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.ADD_TO_CALENDAR_CONCERT     // Catch: java.lang.NoSuchFieldError -> L390
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L390
                r2 = 76
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L390
            L390:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L39c
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.PLAY_ARTIST_STATION_CONCERT     // Catch: java.lang.NoSuchFieldError -> L39c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L39c
                r2 = 77
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L39c
            L39c:
                int[] r0 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a     // Catch: java.lang.NoSuchFieldError -> L3a8
                com.apple.android.music.common.actionsheet.A r1 = com.apple.android.music.common.actionsheet.A.GO_TO_ARTIST_CONCERT     // Catch: java.lang.NoSuchFieldError -> L3a8
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3a8
                r2 = 78
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3a8
            L3a8:
                return
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.actionsheet.e$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.model.BaseContentItem f40955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f40956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.activity.BaseActivity f40957c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.common.actionsheet.J f40958d;

        public b(com.apple.android.music.common.actionsheet.J r1, com.apple.android.music.common.activity.BaseActivity r2, com.apple.android.music.model.BaseContentItem r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r0.f40955a = r3
                r0.f40956b = r4
                r0.f40957c = r2
                r0.f40958d = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r3) {
                r2 = this;
                com.apple.android.music.model.BaseContentItem r3 = r2.f40955a
                r0 = 0
                r3.setInLibrary(r0)
                boolean r0 = r2.f40956b
                com.apple.android.music.common.activity.BaseActivity r1 = r2.f40957c
                if (r0 == 0) goto L10
                com.apple.android.music.metrics.b.N(r1, r3)
                goto L13
            L10:
                com.apple.android.music.metrics.b.H(r1, r3)
            L13:
                com.apple.android.music.common.actionsheet.J r2 = r2.f40958d
                com.apple.android.music.common.actionsheet.C3427s.d(r3, r2)
                return
        }
    }

    public C3413e(android.content.Context r23, com.apple.android.music.model.CollectionItemView r24) {
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.common.actionsheet.A r3 = com.apple.android.music.common.actionsheet.A.ADD_TO_LIBRARY
            com.apple.android.music.common.actionsheet.A r4 = com.apple.android.music.common.actionsheet.A.DELETE_FROM_LIBRARY
            com.apple.android.music.common.actionsheet.A r5 = com.apple.android.music.common.actionsheet.A.REMOVE
            com.apple.android.music.common.actionsheet.A r6 = com.apple.android.music.common.actionsheet.A.DOWNLOAD
            com.apple.android.music.common.actionsheet.A r7 = com.apple.android.music.common.actionsheet.A.UNDO_FAVORITE_ITEM
            com.apple.android.music.common.actionsheet.A r8 = com.apple.android.music.common.actionsheet.A.FAVORITE_ITEM
            com.apple.android.music.common.actionsheet.A r9 = com.apple.android.music.common.actionsheet.A.SUGGEST_LESS
            com.apple.android.music.common.actionsheet.A r10 = com.apple.android.music.common.actionsheet.A.UNDO_SUGGEST_LESS
            com.apple.android.music.common.actionsheet.A r11 = com.apple.android.music.common.actionsheet.A.ADD_TO_PLAYLIST
            com.apple.android.music.common.actionsheet.A r12 = com.apple.android.music.common.actionsheet.A.PIN_ARTIST
            com.apple.android.music.common.actionsheet.A r13 = com.apple.android.music.common.actionsheet.A.PIN_PLAYLIST
            com.apple.android.music.common.actionsheet.A r14 = com.apple.android.music.common.actionsheet.A.PIN_ALBUM
            com.apple.android.music.common.actionsheet.A r15 = com.apple.android.music.common.actionsheet.A.PIN_SONG
            com.apple.android.music.common.actionsheet.A r16 = com.apple.android.music.common.actionsheet.A.PIN_VIDEO
            com.apple.android.music.common.actionsheet.A r17 = com.apple.android.music.common.actionsheet.A.UNPIN_ARTIST
            com.apple.android.music.common.actionsheet.A r18 = com.apple.android.music.common.actionsheet.A.UNPIN_PLAYLIST
            com.apple.android.music.common.actionsheet.A r19 = com.apple.android.music.common.actionsheet.A.UNPIN_ALBUM
            com.apple.android.music.common.actionsheet.A r20 = com.apple.android.music.common.actionsheet.A.UNPIN_SONG
            com.apple.android.music.common.actionsheet.A r21 = com.apple.android.music.common.actionsheet.A.UNPIN_VIDEO
            com.apple.android.music.common.actionsheet.A[] r3 = new com.apple.android.music.common.actionsheet.A[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21}
            java.util.List r3 = java.util.Arrays.asList(r3)
            r0.f40943V = r3
            Ah.a r3 = new Ah.a
            r3.<init>()
            r0.f40953f0 = r3
            r0.f40941T = r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 0
            r3.<init>(r4)
            r0.f40942U = r3
            r3 = r24
            r0.f40944W = r3
            r0.f40945X = r2
            r0.f40946Y = r2
            r0.f40947Z = r2
            r2 = r1
            k.d r2 = (p212k.d) r2
            java.lang.String r3 = "owner"
            kotlin.jvm.internal.l.g(r2, r3)
            androidx.lifecycle.f0 r3 = r2.getViewModelStore()
            androidx.lifecycle.e0$c r4 = r2.getDefaultViewModelProviderFactory()
            s3.a r2 = r2.getDefaultViewModelCreationExtras()
            java.lang.String r5 = "factory"
            kotlin.jvm.internal.l.g(r4, r5)
            java.lang.String r5 = "defaultCreationExtras"
            kotlin.jvm.internal.l.g(r2, r5)
            u3.d r5 = new u3.d
            r5.<init>(r3, r4, r2)
            java.lang.Class<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel> r2 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.class
            vi.d r2 = p287ni.a.k(r2)
            java.lang.String r3 = r2.h()
            if (r3 == 0) goto Lc2
            java.lang.String r4 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r3 = r4.concat(r3)
            androidx.lifecycle.b0 r2 = r5.a(r3, r2)
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r2 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r2
            r0.f40949b0 = r2
            boolean r2 = r1 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r2 == 0) goto La5
            com.apple.android.music.common.activity.TopNavigationActivity r1 = (com.apple.android.music.common.activity.TopNavigationActivity) r1
            com.apple.android.music.common.BaseActivityFragment r1 = r1.Y0()
            if (r1 == 0) goto L9d
            goto La2
        L9d:
            N8.b r1 = new N8.b
            r1.<init>()
        La2:
            r0.f40951d0 = r1
            goto Lb5
        La5:
            boolean r2 = r1 instanceof N8.q
            if (r2 == 0) goto Lae
            N8.q r1 = (N8.q) r1
            r0.f40951d0 = r1
            goto Lb5
        Lae:
            N8.b r1 = new N8.b
            r1.<init>()
            r0.f40951d0 = r1
        Lb5:
            N8.d r1 = new N8.d
            r1.<init>()
            k7.e r1 = new k7.e
            r1.<init>()
            r0.f40952e0 = r1
            return
        Lc2:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Local and anonymous classes can not be ViewModels"
            r0.<init>(r1)
            throw r0
    }

    public C3413e(com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r23, java.util.ArrayList r24, com.apple.android.music.model.CollectionItemView r25, com.apple.android.music.model.CollectionItemView r26, Z6.f r27, F9.a r28, boolean r29, com.apple.android.music.common.actionsheet.J r30) {
            r22 = this;
            r0 = r22
            android.content.Context r1 = r23.getContext()
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.common.actionsheet.A r3 = com.apple.android.music.common.actionsheet.A.ADD_TO_LIBRARY
            com.apple.android.music.common.actionsheet.A r4 = com.apple.android.music.common.actionsheet.A.DELETE_FROM_LIBRARY
            com.apple.android.music.common.actionsheet.A r5 = com.apple.android.music.common.actionsheet.A.REMOVE
            com.apple.android.music.common.actionsheet.A r6 = com.apple.android.music.common.actionsheet.A.DOWNLOAD
            com.apple.android.music.common.actionsheet.A r7 = com.apple.android.music.common.actionsheet.A.UNDO_FAVORITE_ITEM
            com.apple.android.music.common.actionsheet.A r8 = com.apple.android.music.common.actionsheet.A.FAVORITE_ITEM
            com.apple.android.music.common.actionsheet.A r9 = com.apple.android.music.common.actionsheet.A.SUGGEST_LESS
            com.apple.android.music.common.actionsheet.A r10 = com.apple.android.music.common.actionsheet.A.UNDO_SUGGEST_LESS
            com.apple.android.music.common.actionsheet.A r11 = com.apple.android.music.common.actionsheet.A.ADD_TO_PLAYLIST
            com.apple.android.music.common.actionsheet.A r12 = com.apple.android.music.common.actionsheet.A.PIN_ARTIST
            com.apple.android.music.common.actionsheet.A r13 = com.apple.android.music.common.actionsheet.A.PIN_PLAYLIST
            com.apple.android.music.common.actionsheet.A r14 = com.apple.android.music.common.actionsheet.A.PIN_ALBUM
            com.apple.android.music.common.actionsheet.A r15 = com.apple.android.music.common.actionsheet.A.PIN_SONG
            com.apple.android.music.common.actionsheet.A r16 = com.apple.android.music.common.actionsheet.A.PIN_VIDEO
            com.apple.android.music.common.actionsheet.A r17 = com.apple.android.music.common.actionsheet.A.UNPIN_ARTIST
            com.apple.android.music.common.actionsheet.A r18 = com.apple.android.music.common.actionsheet.A.UNPIN_PLAYLIST
            com.apple.android.music.common.actionsheet.A r19 = com.apple.android.music.common.actionsheet.A.UNPIN_ALBUM
            com.apple.android.music.common.actionsheet.A r20 = com.apple.android.music.common.actionsheet.A.UNPIN_SONG
            com.apple.android.music.common.actionsheet.A r21 = com.apple.android.music.common.actionsheet.A.UNPIN_VIDEO
            com.apple.android.music.common.actionsheet.A[] r1 = new com.apple.android.music.common.actionsheet.A[]{r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.f40943V = r1
            Ah.a r1 = new Ah.a
            r1.<init>()
            r0.f40953f0 = r1
            r2 = r23
            r0.f40941T = r2
            r3 = r24
            r0.f40942U = r3
            r3 = r25
            r0.f40944W = r3
            r3 = r26
            r0.f40945X = r3
            r3 = r30
            r0.f40946Y = r3
            r3 = r27
            r0.f40947Z = r3
            r3 = r28
            r0.f41704x = r3
            r3 = r29
            r0.f41691H = r3
            android.content.Context r3 = r2.getContext()
            k.d r3 = (p212k.d) r3
            java.lang.String r4 = "owner"
            kotlin.jvm.internal.l.g(r3, r4)
            androidx.lifecycle.f0 r5 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r6 = r3.getDefaultViewModelProviderFactory()
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            java.lang.String r7 = "factory"
            u3.d r3 = C3.C0993k.c(r6, r7, r5, r6, r3)
            java.lang.Class<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel> r5 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.class
            vi.d r5 = p287ni.a.k(r5)
            java.lang.String r6 = r5.h()
            java.lang.String r8 = "Local and anonymous classes can not be ViewModels"
            if (r6 == 0) goto L16c
            java.lang.String r9 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r6 = r9.concat(r6)
            androidx.lifecycle.b0 r3 = r3.a(r6, r5)
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r3 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r3
            r0.f40949b0 = r3
            android.content.Context r3 = r2.getContext()
            k.d r3 = (p212k.d) r3
            kotlin.jvm.internal.l.g(r3, r4)
            androidx.lifecycle.f0 r5 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r6 = r3.getDefaultViewModelProviderFactory()
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            u3.d r3 = C3.C0993k.c(r6, r7, r5, r6, r3)
            java.lang.Class<com.apple.android.music.common.ActivityViewModel> r5 = com.apple.android.music.common.ActivityViewModel.class
            vi.d r5 = p287ni.a.k(r5)
            java.lang.String r6 = r5.h()
            if (r6 == 0) goto L166
            java.lang.String r6 = r9.concat(r6)
            androidx.lifecycle.b0 r3 = r3.a(r6, r5)
            com.apple.android.music.common.ActivityViewModel r3 = (com.apple.android.music.common.ActivityViewModel) r3
            r0.f40950c0 = r3
            android.content.Context r3 = r2.getContext()
            k.d r3 = (p212k.d) r3
            kotlin.jvm.internal.l.g(r3, r4)
            androidx.lifecycle.f0 r4 = r3.getViewModelStore()
            androidx.lifecycle.e0$c r5 = r3.getDefaultViewModelProviderFactory()
            s3.a r3 = r3.getDefaultViewModelCreationExtras()
            u3.d r3 = C3.C0993k.c(r5, r7, r4, r5, r3)
            java.lang.Class<com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel> r4 = com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel.class
            vi.d r4 = p287ni.a.k(r4)
            java.lang.String r5 = r4.h()
            if (r5 == 0) goto L160
            java.lang.String r5 = r9.concat(r5)
            androidx.lifecycle.b0 r3 = r3.a(r5, r4)
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r3 = (com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel) r3
            r0.f40948a0 = r3
            android.content.Context r3 = r2.getContext()
            boolean r3 = r3 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r3 == 0) goto L119
            android.content.Context r3 = r2.getContext()
            com.apple.android.music.common.activity.TopNavigationActivity r3 = (com.apple.android.music.common.activity.TopNavigationActivity) r3
            com.apple.android.music.common.BaseActivityFragment r3 = r3.Y0()
            if (r3 == 0) goto L111
            goto L116
        L111:
            N8.b r3 = new N8.b
            r3.<init>()
        L116:
            r0.f40951d0 = r3
            goto L131
        L119:
            android.content.Context r3 = r2.getContext()
            boolean r3 = r3 instanceof N8.q
            if (r3 == 0) goto L12a
            android.content.Context r3 = r2.getContext()
            N8.q r3 = (N8.q) r3
            r0.f40951d0 = r3
            goto L131
        L12a:
            N8.b r3 = new N8.b
            r3.<init>()
            r0.f40951d0 = r3
        L131:
            N8.d r3 = new N8.d
            r3.<init>()
            k7.e r3 = new k7.e
            r3.<init>()
            r0.f40952e0 = r3
            android.content.Context r0 = r2.getContext()
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            if (r0 == 0) goto L15f
            android.content.Context r0 = r2.getContext()
            com.apple.android.music.common.activity.TopNavigationActivity r0 = (com.apple.android.music.common.activity.TopNavigationActivity) r0
            com.apple.android.music.common.BaseActivityFragment r0 = r0.Y0()
            if (r0 == 0) goto L15f
            androidx.lifecycle.u r2 = r0.getLifecycle()
            com.apple.android.music.common.f r3 = new com.apple.android.music.common.f
            androidx.lifecycle.u$b r4 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            r3.<init>(r0, r4, r1)
            r2.a(r3)
        L15f:
            return
        L160:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r8)
            throw r0
        L166:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r8)
            throw r0
        L16c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r8)
            throw r0
    }

    public static void C0(com.apple.android.music.common.actionsheet.J r6, com.apple.android.music.common.activity.BaseActivity r7, com.apple.android.music.model.BaseContentItem r8, boolean r9) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 3
            r0.<init>(r1)
            r1 = 2132018213(0x7f140425, float:1.9674726E38)
            java.lang.String r1 = r7.getString(r1)
            com.apple.android.music.commerce.fragments.b$e r2 = com.apple.android.music.commerce.fragments.C3368b.e.VERTICAL
            com.apple.android.music.commerce.fragments.b$d r3 = new com.apple.android.music.commerce.fragments.b$d
            r4 = 2132018233(0x7f140439, float:1.9674767E38)
            java.lang.String r4 = r7.getString(r4)
            com.apple.android.music.common.actionsheet.e$b r5 = new com.apple.android.music.common.actionsheet.e$b
            r5.<init>(r6, r7, r8, r9)
            r3.<init>(r4, r5)
            r0.add(r3)
            com.apple.android.music.commerce.fragments.b$d r6 = new com.apple.android.music.commerce.fragments.b$d
            r8 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r8 = r7.getString(r8)
            r9 = 0
            r6.<init>(r8, r9)
            com.apple.android.music.commerce.fragments.b$c r6 = I6.P.d(r0, r6)
            r6.f40224b = r1
            r6.f40225c = r0
            r8 = 1
            r6.f40226d = r8
            if (r2 == 0) goto L3f
            r6.f40228f = r2
        L3f:
            r7.l0(r6)
            return
    }

    public static void w0(com.apple.android.music.common.actionsheet.C3413e r2, com.apple.android.medialibrary.library.MediaLibrary.b r3) {
            r2.getClass()
            p202ja.Y.q(r3)
            com.apple.android.medialibrary.library.MediaLibrary r2 = com.apple.android.medialibrary.library.a.d0()
            if (r2 != 0) goto Ld
            goto L2b
        Ld:
            com.apple.android.medialibrary.library.a r2 = (com.apple.android.medialibrary.library.a) r2
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r0 = r2.f37779h
            com.apple.android.medialibrary.library.MediaLibrary$MediaLibraryState r1 = com.apple.android.medialibrary.library.MediaLibrary.MediaLibraryState.INITIALIZED
            if (r0 != r1) goto L2b
            zh.m r2 = r2.I(r3)
            H.a r3 = new H.a
            r0 = 6
            r3.<init>(r0)
            com.apple.android.music.common.D0 r0 = new com.apple.android.music.common.D0
            r0.<init>()
            com.apple.android.music.common.D0$a r0 = r0.a()
            r2.j(r3, r0)
        L2b:
            return
    }

    public static java.util.HashMap<java.lang.String, java.lang.Object> x0(int r2) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            N8.c$c r1 = N8.c.Companion
            r1.getClass()
            java.lang.String r2 = N8.c.C0128c.a(r2)
            java.lang.String r1 = "kind"
            r0.put(r1, r2)
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r1 = "actionDetails"
            r2.put(r1, r0)
            return r2
    }

    public static java.util.ArrayList y0(com.apple.android.music.model.CollectionItemView r3) {
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.String r1 = "id"
            java.lang.String r2 = r3.getId()
            r0.put(r1, r2)
            r1 = 0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r2 = "locationPosition"
            r0.put(r2, r1)
            java.lang.String r1 = "locationType"
            java.lang.String r2 = "Shelf"
            r0.put(r1, r2)
            java.lang.String r1 = "name"
            java.lang.String r2 = r3.getTitle()
            r0.put(r1, r2)
            int r3 = r3.getContentType()
            N8.c$c r1 = N8.c.Companion
            r1.getClass()
            java.lang.String r3 = N8.c.C0128c.a(r3)
            java.lang.String r1 = "kind"
            r0.put(r1, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r3.add(r0)
            return r3
    }

    public final void A0(android.view.View r10, com.apple.android.music.model.CollectionItemView r11, java.lang.Boolean r12) {
            r9 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "intent_destination_id"
            r2 = 2131364164(0x7f0a0944, float:1.8348157E38)
            r0.putInt(r1, r2)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r0)
            int r2 = r11.getContentType()
            java.lang.String r3 = "songId"
            java.lang.String r4 = "connect_post_id"
            r5 = 1
            java.lang.String r6 = "concern_type"
            if (r2 == r5) goto L9f
            r9 = 4
            if (r2 == r9) goto L8d
            r9 = 6
            if (r2 == r9) goto L65
            r9 = 37
            if (r2 == r9) goto L53
            r9 = 55
            if (r2 != r9) goto L3b
            l8.a r9 = p240l8.a.CONCERN_TYPE_QUERY_CONTEXT
            java.lang.String r9 = r9.toString()
            r0.putString(r6, r9)
            java.lang.String r9 = "intent_key_report_a_concern_item"
            r0.putSerializable(r9, r11)
            goto L16d
        L3b:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r12 = "Source item content type not recognized: "
            r10.<init>(r12)
            int r11 = r11.getContentType()
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L53:
            l8.a r9 = p240l8.a.CONCERN_TYPE_PROFILE
            java.lang.String r9 = r9.toString()
            r0.putString(r6, r9)
            java.lang.String r9 = r11.getId()
            r0.putString(r4, r9)
            goto L16d
        L65:
            boolean r9 = r12.booleanValue()
            if (r9 == 0) goto L16d
            l8.a r9 = p240l8.a.CONCERN_TYPE_CREDIT_ARTIST
            java.lang.String r9 = r9.toString()
            r0.putString(r6, r9)
            boolean r9 = r11 instanceof com.apple.android.music.model.ArtistCollectionItem
            if (r9 == 0) goto L82
            r9 = r11
            com.apple.android.music.model.ArtistCollectionItem r9 = (com.apple.android.music.model.ArtistCollectionItem) r9
            java.lang.String r9 = r9.getCreditSongId()
            r0.putString(r3, r9)
        L82:
            java.lang.String r9 = "artistId"
            java.lang.String r11 = r11.getId()
            r0.putString(r9, r11)
            goto L16d
        L8d:
            l8.a r9 = p240l8.a.CONCERN_TYPE_SHARED_PLAYLIST
            java.lang.String r9 = r9.toString()
            r0.putString(r6, r9)
            java.lang.String r9 = r11.getId()
            r0.putString(r4, r9)
            goto L16d
        L9f:
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto Lb7
            l8.a r9 = p240l8.a.CONCERN_TYPE_CREDITS
            java.lang.String r9 = r9.toString()
            r0.putString(r6, r9)
            java.lang.String r9 = r11.getId()
            r0.putString(r3, r9)
            goto L16d
        Lb7:
            l8.a r12 = p240l8.a.CONCERN_TYPE_LYRICS
            java.lang.String r12 = r12.toString()
            r0.putString(r6, r12)
            java.lang.String r12 = r11.getId()
            r0.putString(r4, r12)
            com.apple.android.music.common.activity.BaseActivity r9 = r9.K()
            boolean r12 = r9 instanceof com.apple.android.music.common.activity.TopNavigationActivity
            java.lang.String r2 = "Local and anonymous classes can not be ViewModels"
            java.lang.String r3 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r4 = "factory"
            java.lang.String r5 = "owner"
            if (r12 == 0) goto L120
            r12 = r9
            com.apple.android.music.common.activity.TopNavigationActivity r12 = (com.apple.android.music.common.activity.TopNavigationActivity) r12
            com.apple.android.music.common.BaseActivityFragment r12 = r12.Z0()
            boolean r6 = r12 instanceof com.apple.android.music.lyrics.StaticLyricsFragment
            if (r6 == 0) goto L120
            kotlin.jvm.internal.l.g(r12, r5)
            androidx.lifecycle.f0 r6 = r12.getViewModelStore()
            androidx.lifecycle.e0$c r7 = r12.getDefaultViewModelProviderFactory()
            s3.a r12 = r12.getDefaultViewModelCreationExtras()
            java.lang.String r8 = "store"
            kotlin.jvm.internal.l.g(r6, r8)
            kotlin.jvm.internal.l.g(r7, r4)
            java.lang.String r8 = "defaultCreationExtras"
            u3.d r12 = B3.b.b(r12, r8, r6, r7, r12)
            java.lang.Class<com.apple.android.music.lyrics.StaticLyricsViewModel> r6 = com.apple.android.music.lyrics.StaticLyricsViewModel.class
            vi.d r6 = p287ni.a.k(r6)
            java.lang.String r7 = r6.h()
            if (r7 == 0) goto L11a
            java.lang.String r7 = r3.concat(r7)
            androidx.lifecycle.b0 r12 = r12.a(r7, r6)
            com.apple.android.music.lyrics.StaticLyricsViewModel r12 = (com.apple.android.music.lyrics.StaticLyricsViewModel) r12
            java.lang.String r12 = r12.getLyricsId()
            goto L121
        L11a:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            throw r9
        L120:
            r12 = 0
        L121:
            if (r12 != 0) goto L157
            kotlin.jvm.internal.l.g(r9, r5)
            androidx.lifecycle.f0 r12 = r9.getViewModelStore()
            androidx.lifecycle.e0$c r5 = r9.getDefaultViewModelProviderFactory()
            s3.a r9 = r9.getDefaultViewModelCreationExtras()
            u3.d r9 = C3.C0993k.c(r5, r4, r12, r5, r9)
            java.lang.Class<com.apple.android.music.player.viewmodel.PlayerLyricsViewModel> r12 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.class
            vi.d r12 = p287ni.a.k(r12)
            java.lang.String r4 = r12.h()
            if (r4 == 0) goto L151
            java.lang.String r2 = r3.concat(r4)
            androidx.lifecycle.b0 r9 = r9.a(r2, r12)
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r9 = (com.apple.android.music.player.viewmodel.PlayerLyricsViewModel) r9
            java.lang.String r12 = r9.getCurrentLyricsId()
            goto L157
        L151:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            throw r9
        L157:
            if (r12 == 0) goto L15f
            java.lang.String r9 = "lyricsVersion"
            r0.putString(r9, r12)
            goto L16d
        L15f:
            r11.getTitle()
            r11.getId()
            java.lang.Throwable r9 = new java.lang.Throwable
            r9.<init>()
            r9.fillInStackTrace()
        L16d:
            r9 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r9 = r0.getInt(r1, r9)
            M9.p.o(r10, r9, r0)
            return
    }

    public final void B0(android.os.Bundle r12) {
            r11 = this;
            gc.d r0 = p144gc.d.d()
            com.apple.android.music.common.activity.BaseActivity r1 = r11.K()
            r0.getClass()
            boolean r0 = p144gc.d.f(r1)
            if (r0 == 0) goto L69
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel r0 = r11.f40949b0
            com.apple.android.music.player.viewmodel.PlayerLyricsViewModel$d r1 = com.apple.android.music.player.viewmodel.PlayerLyricsViewModel.d.LAUNCHING
            r0.notifyShareLyricsLifetime(r1)
            com.apple.android.music.model.CollectionItemView r0 = r11.f40944W
            boolean r1 = r0 instanceof com.apple.android.music.model.BaseCollectionItemView
            if (r1 == 0) goto L37
            r1 = r0
            com.apple.android.music.model.BaseCollectionItemView r1 = (com.apple.android.music.model.BaseCollectionItemView) r1
            com.apple.android.music.model.CollectionItemView r1 = r1.clone()
            boolean r2 = r1 instanceof com.apple.android.music.model.BaseContentItem
            if (r2 == 0) goto L37
            r2 = r1
            com.apple.android.music.model.BaseContentItem r2 = (com.apple.android.music.model.BaseContentItem) r2
            r3 = 0
            r2.artwork = r3
            java.lang.String r2 = r0.getImageUrl()
            r1.setImageUrl(r2)
            goto L38
        L37:
            r1 = r0
        L38:
            com.apple.android.music.common.activity.BaseActivity r2 = r11.K()
            r3 = -1
            r11.k0(r2, r1, r3, r12)
            boolean r12 = r2 instanceof com.apple.android.music.common.activity.PlayerActivity
            if (r12 == 0) goto L68
            com.apple.android.music.common.activity.PlayerActivity r2 = (com.apple.android.music.common.activity.PlayerActivity) r2
            N8.e r12 = r2.d1()
            if (r12 == 0) goto L68
            java.lang.String r12 = "sourceItem"
            kotlin.jvm.internal.l.g(r0, r12)
            com.apple.android.music.common.activity.BaseActivity r2 = r11.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r3 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SHARE
            r12 = 0
            java.util.ArrayList r7 = r11.L(r12, r1)
            r6 = 0
            r8 = 0
            java.lang.String r5 = "ShareLyrics"
            r9 = 0
            java.lang.String r10 = "contextualAction"
            com.apple.android.music.metrics.b.u(r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L68:
            return
        L69:
            com.apple.android.music.common.activity.BaseActivity r11 = r11.K()
            com.apple.android.music.commerce.fragments.b$c r12 = new com.apple.android.music.commerce.fragments.b$c
            r12.<init>()
            r0 = 2132019085(0x7f14078d, float:1.9676495E38)
            java.lang.String r0 = r11.getString(r0)
            r12.f40223a = r0
            r0 = 2132019084(0x7f14078c, float:1.9676493E38)
            java.lang.String r0 = r11.getString(r0)
            r12.f40224b = r0
            r11.l0(r12)
            return
    }

    @Override // com.apple.android.music.common.r
    public final M9.s.a D(int r7, android.view.View r8, com.apple.android.music.common.activity.BaseActivity r9, com.apple.android.music.model.CollectionItemView r10) {
            r6 = this;
            r4 = 0
            r0 = r6
            r2 = r7
            r5 = r8
            r1 = r9
            r3 = r10
            M9.s$a r6 = r0.G(r1, r2, r3, r4, r5)
            int r7 = r3.getContentType()
            r8 = 37
            if (r7 != r8) goto L26
            android.os.Bundle r7 = r6.f12367a
            java.lang.String r8 = "key_profile_id"
            java.lang.String r9 = r3.getId()
            r7.putString(r8, r9)
            java.lang.String r8 = "titleOfPage"
            java.lang.String r9 = r3.getTitle()
            r7.putString(r8, r9)
        L26:
            return r6
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void b(android.view.View r7, com.apple.android.music.model.CollectionItemView r8) {
            r6 = this;
            int r0 = r8.getContentType()
            r1 = 1
            r2 = 14
            r3 = 2
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r4 = r6.f40941T
            if (r0 == r1) goto L3b
            if (r0 == r3) goto L3b
            r1 = 3
            if (r0 == r1) goto L22
            r1 = 4
            if (r0 == r1) goto L22
            r1 = 5
            if (r0 == r1) goto L22
            if (r0 == r2) goto L3b
            r1 = 42
            if (r0 == r1) goto L3b
            r0 = 0
            r6.c0(r8, r7, r0)
            goto L67
        L22:
            F9.a r7 = r6.f41704x
            com.apple.android.music.common.activity.BaseActivity r6 = r6.K()
            com.apple.android.music.player.L0.q(r7, r6, r8)
            androidx.fragment.app.t r6 = r4.getActivity()
            if (r6 == 0) goto L67
            androidx.fragment.app.t r6 = r4.getActivity()
            com.apple.android.music.common.activity.BaseActivity r6 = (com.apple.android.music.common.activity.BaseActivity) r6
            r6.O0()
            goto L67
        L3b:
            r7 = 0
            com.apple.android.music.model.CollectionItemView r0 = r6.f40944W
            Z6.f r1 = r6.f40947Z
            if (r1 == 0) goto L4c
            com.apple.android.music.common.activity.BaseActivity r5 = r6.K()
            android.util.Pair[] r7 = new android.util.Pair[r7]
            com.apple.android.music.player.L0.w(r1, r0, r5, r7)
            goto L55
        L4c:
            com.apple.android.music.common.activity.BaseActivity r1 = r6.K()
            android.util.Pair[] r7 = new android.util.Pair[r7]
            com.apple.android.music.player.L0.u(r0, r1, r7)
        L55:
            int r7 = r8.getContentType()
            if (r7 == r3) goto L61
            int r7 = r8.getContentType()
            if (r7 != r2) goto L67
        L61:
            r6.K()
            com.apple.android.music.common.r.h0(r8)
        L67:
            if (r4 == 0) goto L6c
            com.apple.android.music.utils.ExtensionsKt.w(r4)
        L6c:
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final boolean s(int r1, android.view.View r2, com.apple.android.music.model.CollectionItemView r3) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void x(android.view.View r5, com.apple.android.music.model.CollectionItemView r6) {
            r4 = this;
            com.apple.android.music.model.BaseContentItem r0 = B3.h.i(r6)
            if (r0 != 0) goto Lb
            r0 = 0
            r4.z(r0, r5, r6)
            return
        Lb:
            com.apple.android.music.common.activity.BaseActivity r6 = r4.K()
            boolean r6 = com.apple.android.music.common.r.R(r6, r0)
            if (r6 != 0) goto L5a
            com.apple.android.music.common.activity.BaseActivity r6 = r4.K()
            com.apple.android.music.common.r.P(r6)
            int r6 = r0.getContentType()
            r1 = 6
            r2 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            if (r6 != r1) goto L2a
            r6 = 2131362056(0x7f0a0108, float:1.8343882E38)
            goto L4d
        L2a:
            int r6 = r0.getContentType()
            r1 = 11
            r3 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            if (r6 != r1) goto L37
        L35:
            r6 = r3
            goto L4d
        L37:
            int r6 = r0.getContentType()
            r1 = 12
            if (r6 != r1) goto L40
            goto L35
        L40:
            int r6 = r0.getContentType()
            r1 = 37
            if (r6 != r1) goto L4c
            r6 = 2131361942(0x7f0a0096, float:1.834365E38)
            goto L4d
        L4c:
            r6 = r2
        L4d:
            if (r6 == r2) goto L5a
            com.apple.android.music.common.activity.BaseActivity r1 = r4.K()
            M9.s$a r6 = r4.D(r6, r5, r1, r0)
            com.apple.android.music.common.r.V(r5, r6)
        L5a:
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r4 = r4.f40941T
            if (r4 == 0) goto L61
            com.apple.android.music.utils.ExtensionsKt.w(r4)
        L61:
            return
    }

    @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
    public final void z(int r36, android.view.View r37, com.apple.android.music.model.CollectionItemView r38) {
            r35 = this;
            r0 = r35
            r4 = r36
            r1 = r37
            r2 = r38
            java.lang.String r5 = "adamId"
            r6 = 2
            r7 = 0
            r8 = 58
            r9 = 57
            r10 = 56
            r11 = 55
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r12 = r0.f40941T
            java.lang.String r13 = "intent_destination_id"
            r15 = 1
            com.apple.android.music.model.CollectionItemView r3 = r0.f40944W
            if (r4 != 0) goto Lf6
            int r14 = r3.getContentType()
            if (r14 == r11) goto Lf6
            int r14 = r3.getContentType()
            if (r14 == r10) goto Lf6
            int r14 = r3.getContentType()
            if (r14 == r9) goto Lf6
            int r14 = r3.getContentType()
            if (r14 == r8) goto Lf6
            int r3 = r2.getContentType()
            if (r3 == r15) goto Lc7
            int r3 = r2.getContentType()
            r8 = 36
            if (r3 != r8) goto L45
            goto Lc7
        L45:
            int r3 = r2.getContentType()
            r8 = 33
            if (r3 != r8) goto L5e
            java.lang.String r3 = r2.getUrl()
            if (r3 != 0) goto L5e
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            r0.g0(r2, r3, r7, r1)
        L5a:
            r25 = r12
            goto Lb35
        L5e:
            int r3 = r2.getContentType()
            r7 = 26
            if (r3 != r7) goto L76
            java.lang.String r3 = r2.getUrl()
            if (r3 != 0) goto L76
            com.apple.android.music.model.BaseShow r2 = (com.apple.android.music.model.BaseShow) r2
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            r0.f0(r2, r3, r1)
            goto L5a
        L76:
            int r3 = r2.getContentType()
            if (r3 == r6) goto L8a
            int r3 = r2.getContentType()
            r6 = 14
            if (r3 != r6) goto L85
            goto L8a
        L85:
            r3 = 0
            r0.a0(r2, r1, r4, r3)
            goto L5a
        L8a:
            java.lang.String r3 = r2.getCollectionId()
            if (r3 == 0) goto L5a
            java.lang.String r3 = r2.getCollectionId()
            java.lang.String r4 = "0"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L5a
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            J9.a r0 = r0.f41695b
            if (r0 == 0) goto Laf
            boolean r0 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.d(r1)
            if (r0 == 0) goto Laf
            r0 = 2131361881(0x7f0a0059, float:1.8343527E38)
            goto Lb2
        Laf:
            r0 = 2131361880(0x7f0a0058, float:1.8343525E38)
        Lb2:
            r3.putInt(r13, r0)
            java.lang.String r0 = r2.getCollectionId()
            r3.putString(r5, r0)
            r0 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r0 = r3.getInt(r13, r0)
            M9.p.o(r1, r0, r3)
            goto L5a
        Lc7:
            com.apple.android.music.model.PlaybackItem r2 = (com.apple.android.music.model.PlaybackItem) r2
            com.apple.android.music.model.AlbumCollectionItem r3 = new com.apple.android.music.model.AlbumCollectionItem
            r3.<init>()
            java.lang.String r5 = r2.getCollectionId()
            r3.setId(r5)
            java.lang.String r5 = r2.getUrl()
            r3.setUrl(r5)
            boolean r5 = r2.isInLibrary()
            r3.setInLibrary(r5)
            boolean r5 = r2.isInLibrary()
            if (r5 == 0) goto Lf0
            long r5 = r2.getCollectionPersistentId()
            r3.setPersistentId(r5)
        Lf0:
            r2 = 0
            r0.a0(r3, r1, r4, r2)
            goto L5a
        Lf6:
            int r14 = r3.getContentType()
            r18 = r15
            java.util.ArrayList r15 = r0.f40942U
            if (r14 == r11) goto L11c
            int r11 = r3.getContentType()
            if (r11 == r10) goto L11c
            int r10 = r3.getContentType()
            if (r10 == r9) goto L11c
            int r9 = r3.getContentType()
            if (r9 != r8) goto L113
            goto L11c
        L113:
            int r8 = r4 + (-1)
            java.lang.Object r8 = r15.get(r8)
            com.apple.android.music.common.actionsheet.C r8 = (com.apple.android.music.common.actionsheet.C) r8
            goto L122
        L11c:
            java.lang.Object r8 = r15.get(r4)
            com.apple.android.music.common.actionsheet.C r8 = (com.apple.android.music.common.actionsheet.C) r8
        L122:
            java.util.List<com.apple.android.music.common.actionsheet.A> r9 = r0.f40943V
            boolean r9 = r9.contains(r8)
            if (r9 == 0) goto L14d
            com.apple.android.medialibrary.library.MediaLibrary r9 = com.apple.android.medialibrary.library.a.d0()
            if (r9 != 0) goto L132
            r9 = r7
            goto L13c
        L132:
            com.apple.android.medialibrary.library.MediaLibrary r9 = com.apple.android.medialibrary.library.a.d0()
            com.apple.android.medialibrary.library.a r9 = (com.apple.android.medialibrary.library.a) r9
            boolean r9 = r9.isReady()
        L13c:
            if (r9 != 0) goto L14d
            if (r12 == 0) goto L145
            androidx.fragment.app.t r0 = r12.getActivity()
            goto L149
        L145:
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
        L149:
            com.apple.android.music.common.r.u0(r0)
            return
        L14d:
            boolean r9 = r2 instanceof com.apple.android.music.model.CommonHeaderCollectionItem
            if (r9 == 0) goto L15c
            r9 = r2
            com.apple.android.music.model.CommonHeaderCollectionItem r9 = (com.apple.android.music.model.CommonHeaderCollectionItem) r9
            boolean r9 = r9.isEnabled()
            if (r9 != 0) goto L15c
            goto Lb3a
        L15c:
            boolean r9 = r8 instanceof com.apple.android.music.common.actionsheet.A
            java.lang.String r10 = "android.intent.action.VIEW"
            java.lang.String r11 = "context"
            N8.q r14 = r0.f40951d0
            if (r9 == 0) goto Lace
            com.apple.android.music.common.actionsheet.A r8 = (com.apple.android.music.common.actionsheet.A) r8
            int[] r9 = com.apple.android.music.common.actionsheet.C3413e.a.f40954a
            int r15 = r8.ordinal()
            r9 = r9[r15]
            java.lang.String r15 = "kind"
            java.lang.String r6 = "contextualAction"
            java.lang.String r7 = "mediaentity_container"
            r24 = r9
            com.apple.android.music.common.actionsheet.J r9 = r0.f40946Y
            r25 = r12
            r26 = 3
            com.apple.android.music.model.CollectionItemView r12 = r0.f40945X
            switch(r24) {
                case 1: goto La84;
                case 2: goto L9e5;
                case 3: goto L9cb;
                case 4: goto L945;
                case 5: goto L945;
                case 6: goto L945;
                case 7: goto L8c5;
                case 8: goto L8a7;
                case 9: goto L871;
                case 10: goto L823;
                case 11: goto L804;
                case 12: goto L804;
                case 13: goto L804;
                case 14: goto L7e5;
                case 15: goto L7e5;
                case 16: goto L7d7;
                case 17: goto L7d7;
                case 18: goto L7d7;
                case 19: goto L7d7;
                case 20: goto L7d7;
                case 21: goto L7d7;
                case 22: goto L7d7;
                case 23: goto L7d7;
                case 24: goto L7d7;
                case 25: goto L7d7;
                case 26: goto L7d7;
                case 27: goto L7d7;
                case 28: goto L7d7;
                case 29: goto L7d7;
                case 30: goto L7ab;
                case 31: goto L74d;
                case 32: goto L725;
                case 33: goto L714;
                case 34: goto L712;
                case 35: goto L702;
                case 36: goto L702;
                case 37: goto L6f2;
                case 38: goto L6f2;
                case 39: goto L6e4;
                case 40: goto L6d4;
                case 41: goto L66c;
                case 42: goto L667;
                case 43: goto L662;
                case 44: goto L65d;
                case 45: goto L5ee;
                case 46: goto L5e9;
                case 47: goto L5e4;
                case 48: goto L5da;
                case 49: goto L5d0;
                case 50: goto L547;
                case 51: goto L520;
                case 52: goto L4cd;
                case 53: goto L4b4;
                case 54: goto L4a5;
                case 55: goto L497;
                case 56: goto L480;
                case 57: goto L43b;
                case 58: goto L435;
                case 59: goto L41c;
                case 60: goto L41c;
                case 61: goto L415;
                case 62: goto L409;
                case 63: goto L3e7;
                case 64: goto L3af;
                case 65: goto L3af;
                case 66: goto L3af;
                case 67: goto L3af;
                case 68: goto L3af;
                case 69: goto L37b;
                case 70: goto L37b;
                case 71: goto L37b;
                case 72: goto L37b;
                case 73: goto L37b;
                case 74: goto L33e;
                case 75: goto L2a7;
                case 76: goto L221;
                case 77: goto L1a3;
                case 78: goto L185;
                default: goto L183;
            }
        L183:
            goto Lb35
        L185:
            boolean r2 = r3 instanceof com.apple.android.music.model.Concert
            if (r2 == 0) goto Lb35
            com.apple.android.music.model.Concert r3 = (com.apple.android.music.model.Concert) r3
            com.apple.android.music.model.CollectionItemView r2 = r3.getArtist()
            r3 = 2131363720(0x7f0a0788, float:1.8347257E38)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            r1.setTag(r3, r5)
            r3 = 2131363713(0x7f0a0781, float:1.8347243E38)
            r1.setTag(r3, r6)
            r3 = 0
            r0.a0(r2, r1, r4, r3)
            goto Lb35
        L1a3:
            boolean r1 = r3 instanceof com.apple.android.music.model.Concert
            if (r1 == 0) goto Lb35
            com.apple.android.music.model.Concert r3 = (com.apple.android.music.model.Concert) r3
            com.apple.android.music.model.CollectionItemView r1 = r3.getArtistStation()
            if (r1 == 0) goto L1f9
            com.apple.android.music.common.activity.BaseActivity r2 = r0.K()
            com.apple.android.music.player.L0 r3 = com.apple.android.music.player.L0.f45981a
            kotlin.jvm.internal.l.g(r2, r11)
            r3 = 0
            com.apple.android.music.player.L0.G(r2, r1, r3)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PLAY
            java.lang.String r7 = r1.getId()
            int r2 = r1.getContentType()
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            N8.c$c r4 = N8.c.Companion
            r4.getClass()
            java.lang.String r2 = N8.c.C0128c.a(r2)
            r3.put(r15, r2)
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            java.lang.String r2 = "actionDetails"
            r10.put(r2, r3)
            java.lang.String r1 = r1.getRecommendationId()
            java.lang.String r2 = "data.reco.dataSetId"
            java.util.HashMap r13 = J3.B.b(r2, r1)
            r8 = 0
            r9 = 0
            N8.q r4 = r0.f40951d0
            r11 = 0
            java.lang.String r12 = "contextualAction"
            com.apple.android.music.metrics.c.g(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto Lb35
        L1f9:
            java.lang.String r0 = r3.getArtistId()
            if (r0 == 0) goto Lb35
            j8.w r1 = p200j8.w.f60352a
            r1.getClass()
            java.lang.String r1 = "metricProvider"
            kotlin.jvm.internal.l.g(r14, r1)
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            Uj.d r2 = p200j8.w.f60353b
            Xj.c r3 = Nj.Y.f13596a
            Xj.b r3 = Xj.b.f26480b
            j8.v r4 = new j8.v
            r5 = 0
            r4.<init>(r0, r1, r14, r5)
            r0 = 2
            Nj.C1699g.c(r2, r3, r5, r4, r0)
            goto Lb35
        L221:
            boolean r1 = r3 instanceof com.apple.android.music.model.Concert
            if (r1 == 0) goto Lb35
            com.apple.android.music.model.Concert r3 = (com.apple.android.music.model.Concert) r3
            java.time.LocalDateTime r1 = r3.getStartDateTime()
            if (r1 == 0) goto L28c
            java.time.LocalDateTime r1 = r3.getEndDateTime()
            if (r1 == 0) goto L28c
            java.time.ZoneId r1 = r3.getZoneId()
            if (r1 == 0) goto L28c
            java.lang.String r1 = r3.getTitle()
            if (r1 == 0) goto L245
            java.lang.String r1 = r3.getTitle()
        L243:
            r5 = r1
            goto L255
        L245:
            com.apple.android.music.model.CollectionItemView r1 = r3.getArtist()
            if (r1 == 0) goto L254
            com.apple.android.music.model.CollectionItemView r1 = r3.getArtist()
            java.lang.String r1 = r1.getTitle()
            goto L243
        L254:
            r5 = 0
        L255:
            j8.w r1 = p200j8.w.f60352a
            com.apple.android.music.common.activity.BaseActivity r4 = r0.K()
            java.time.LocalDateTime r6 = r3.getStartDateTime()
            java.time.LocalDateTime r7 = r3.getEndDateTime()
            java.time.ZoneId r8 = r3.getZoneId()
            java.lang.String r9 = r3.getVenueName()
            r1.getClass()
            p200j8.w.a(r4, r5, r6, r7, r8, r9)
            com.apple.android.music.common.activity.BaseActivity r15 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r16 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r17 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r22 = r14.getMetricPageContext()
            r19 = 0
            java.lang.String r23 = "contextualAction"
            java.lang.String r18 = "AddToCalendar"
            r20 = 0
            r21 = 0
            com.apple.android.music.metrics.b.u(r15, r16, r17, r18, r19, r20, r21, r22, r23)
            goto Lb35
        L28c:
            java.time.LocalDateTime r0 = r3.getStartDateTime()
            if (r0 != 0) goto L295
            java.lang.String r0 = "Add to Calendar fails due to missing data! start time is null;"
            goto L297
        L295:
            java.lang.String r0 = "Add to Calendar fails due to missing data! "
        L297:
            java.time.LocalDateTime r1 = r3.getEndDateTime()
            if (r1 != 0) goto L2a2
            java.lang.String r1 = "end time is null;"
            r0.concat(r1)
        L2a2:
            r3.getZoneId()
            goto Lb35
        L2a7:
            boolean r1 = r3 instanceof com.apple.android.music.model.Concert
            if (r1 == 0) goto Lb35
            com.apple.android.music.model.Concert r3 = (com.apple.android.music.model.Concert) r3
            com.apple.android.music.model.Ticket[] r1 = r3.getTickets()
            if (r1 == 0) goto Lb35
            int r2 = r1.length
            if (r2 != 0) goto L2b8
            goto Lb35
        L2b8:
            int r2 = r1.length
            r3 = r18
            if (r2 <= r3) goto L2fd
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            com.apple.android.music.common.actionsheet.j r2 = new com.apple.android.music.common.actionsheet.j
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            r5 = 2132018028(0x7f14036c, float:1.9674351E38)
            java.lang.String r3 = r3.getString(r5)
            r2.<init>(r3)
            com.apple.android.music.model.CollectionItemView r3 = r0.f40944W
            r5 = 0
            r0.s0(r1, r2, r3, r4, r5)
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r2 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ACTION_SHEET
            java.lang.String r3 = "provider"
            kotlin.jvm.internal.l.g(r0, r3)
            java.lang.String r3 = "targetType"
            kotlin.jvm.internal.l.g(r1, r3)
            java.lang.String r3 = "actionType"
            kotlin.jvm.internal.l.g(r2, r3)
            r8 = 0
            r9 = 0
            java.lang.String r3 = "GetTickets"
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r10 = 1008(0x3f0, float:1.413E-42)
            com.apple.android.music.metrics.c.h(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto Lb35
        L2fd:
            r20 = 0
            r2 = r1[r20]
            java.lang.String r30 = r2.getUrl()
            if (r30 == 0) goto Lb35
            j8.w r2 = p200j8.w.f60352a
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            r2.getClass()
            kotlin.jvm.internal.l.g(r3, r11)
            android.content.Intent r2 = new android.content.Intent
            android.net.Uri r4 = android.net.Uri.parse(r30)
            r2.<init>(r10, r4)
            r3.startActivity(r2)
            com.apple.android.music.common.activity.BaseActivity r26 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r27 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r28 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            r20 = 0
            r0 = r1[r20]
            java.lang.String r29 = r0.getVendor()
            java.lang.String r33 = r14.getMetricPageContext()
            r32 = 0
            java.lang.String r34 = "contextualAction"
            r31 = 0
            com.apple.android.music.metrics.b.u(r26, r27, r28, r29, r30, r31, r32, r33, r34)
            goto Lb35
        L33e:
            boolean r1 = r3 instanceof com.apple.android.music.model.Concert
            if (r1 == 0) goto Lb35
            com.apple.android.music.model.Concert r3 = (com.apple.android.music.model.Concert) r3
            java.lang.String r1 = r3.getShareUrl()
            if (r1 == 0) goto Lb35
            com.apple.android.music.common.E0 r1 = com.apple.android.music.common.E0.f40437a
            com.apple.android.music.common.activity.BaseActivity r2 = r0.K()
            java.lang.String r4 = r3.getShareUrl()
            java.lang.String r5 = r3.getId()
            r1.getClass()
            com.apple.android.music.common.E0.b(r2, r4, r5)
            com.apple.android.music.common.activity.BaseActivity r15 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r16 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r17 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SHARE
            java.lang.String r18 = r3.getArtistId()
            java.lang.String r22 = r14.getMetricPageContext()
            r19 = 0
            java.lang.String r23 = "contextualAction"
            r20 = 0
            r21 = 0
            com.apple.android.music.metrics.b.u(r15, r16, r17, r18, r19, r20, r21, r22, r23)
            goto Lb35
        L37b:
            com.apple.android.music.common.activity.BaseActivity r5 = r0.K()
            r6 = r3
            com.apple.android.music.model.BaseContentItem r6 = (com.apple.android.music.model.BaseContentItem) r6
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r4 = r0.f40948a0
            r8 = 3
            r9 = 0
            r7 = 0
            r4.setPinLibraryItemStatus(r5, r6, r7, r8, r9)
            com.apple.android.music.common.activity.BaseActivity r15 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r16 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r17 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.UNPIN
            java.lang.String r18 = r3.getId()
            java.util.ArrayList r20 = y0(r3)
            int r0 = r3.getContentType()
            java.util.HashMap r21 = x0(r0)
            java.lang.String r22 = r14.getMetricPageContext()
            java.lang.String r23 = "contextualAction"
            r19 = 0
            com.apple.android.music.metrics.b.u(r15, r16, r17, r18, r19, r20, r21, r22, r23)
            goto Lb35
        L3af:
            com.apple.android.music.common.activity.BaseActivity r5 = r0.K()
            r6 = r3
            com.apple.android.music.model.BaseContentItem r6 = (com.apple.android.music.model.BaseContentItem) r6
            com.apple.android.music.common.actionsheet.i r9 = new com.apple.android.music.common.actionsheet.i
            r9.<init>(r0)
            r8 = 1
            com.apple.android.music.common.actionsheet.ActionSheetDialogViewModel r4 = r0.f40948a0
            r7 = 3
            r4.setPinLibraryItemStatus(r5, r6, r7, r8, r9)
            com.apple.android.music.common.activity.BaseActivity r15 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r16 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r17 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.PIN
            java.lang.String r18 = r3.getId()
            java.util.ArrayList r20 = y0(r3)
            int r0 = r3.getContentType()
            java.util.HashMap r21 = x0(r0)
            java.lang.String r22 = r14.getMetricPageContext()
            java.lang.String r23 = "contextualAction"
            r19 = 0
            com.apple.android.music.metrics.b.u(r15, r16, r17, r18, r19, r20, r21, r22, r23)
            goto Lb35
        L3e7:
            P9.e r1 = new P9.e
            com.apple.android.music.viewmodel.g r2 = com.apple.android.music.viewmodel.g.LIBRARY_EDIT_PINS
            r1.<init>(r2)
            P9.f.a(r1)
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r4 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.EDIT_PINS
            java.lang.String r10 = r14.getMetricPageContext()
            r7 = 0
            java.lang.String r11 = "contextualAction"
            java.lang.String r6 = "EditLibraryPins"
            r8 = 0
            r9 = 0
            com.apple.android.music.metrics.b.u(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            goto Lb35
        L409:
            P9.e r0 = new P9.e
            com.apple.android.music.viewmodel.g r1 = com.apple.android.music.viewmodel.g.LIBRARY_EDIT_CATEGORIES
            r0.<init>(r1)
            P9.f.a(r0)
            goto Lb35
        L415:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.A0(r1, r3, r2)
            goto Lb35
        L41c:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r3 = "medialibrary_pid"
            long r4 = r2.getPersistentId()
            r1.putLong(r3, r4)
            com.apple.android.music.common.ActivityViewModel r0 = r0.f40950c0
            if (r0 == 0) goto Lb35
            r2 = 80
            r0.notifyEvent(r2, r1)
            goto Lb35
        L435:
            r2 = 0
            r0.a0(r3, r1, r4, r2)
            goto Lb35
        L43b:
            r2 = 2131364372(0x7f0a0a14, float:1.834858E38)
            android.os.Bundle r2 = F9.f.b(r2, r13)
            boolean r4 = r3 instanceof com.apple.android.music.model.PlaybackItem
            if (r4 == 0) goto L44e
            r4 = r3
            com.apple.android.music.model.PlaybackItem r4 = (com.apple.android.music.model.PlaybackItem) r4
            java.lang.String r4 = r4.getSubscriptionStoreId()
            goto L452
        L44e:
            java.lang.String r4 = r3.getId()
        L452:
            r2.putString(r5, r4)
            r4 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r4 = r2.getInt(r13, r4)
            M9.p.o(r1, r4, r2)
            com.apple.android.music.common.activity.BaseActivity r5 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.CREDITS
            java.lang.String r8 = r3.getId()
            java.lang.String r12 = r14.getMetricPageContext()
            r9 = 0
            java.lang.String r13 = "contextualAction"
            r10 = 0
            r11 = 0
            com.apple.android.music.metrics.b.u(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            com.apple.android.music.common.r.P(r0)
            goto Lb35
        L480:
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = C9.C1012e.i(r3)
            com.apple.android.music.metrics.b.S(r0, r1, r6)
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            r1 = 1
            com.apple.android.medialibrary.library.MediaLibrary$f r0 = com.apple.android.medialibrary.library.MediaLibrary.f.a(r1)
            F9.o.v(r3, r0, r1, r1)
            goto Lb35
        L497:
            r1 = r18
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            com.apple.android.medialibrary.library.MediaLibrary$f r0 = com.apple.android.medialibrary.library.MediaLibrary.f.a(r1)
            r2 = 0
            F9.o.v(r3, r0, r1, r2)
            goto Lb35
        L4a5:
            r1 = r18
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            com.apple.android.medialibrary.library.MediaLibrary$f r0 = com.apple.android.medialibrary.library.MediaLibrary.f.a(r26)
            r2 = r26
            F9.o.v(r3, r0, r2, r1)
            goto Lb35
        L4b4:
            r1 = r18
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            com.apple.android.music.mediaapi.models.MediaEntity r2 = C9.C1012e.i(r3)
            com.apple.android.music.metrics.b.A(r0, r2, r6)
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            r0 = 2
            com.apple.android.medialibrary.library.MediaLibrary$f r2 = com.apple.android.medialibrary.library.MediaLibrary.f.a(r0)
            F9.o.v(r3, r2, r0, r1)
            goto Lb35
        L4cd:
            r3.getTitle()     // Catch: java.lang.Exception -> L4e2
            r3.getContentType()     // Catch: java.lang.Exception -> L4e2
            r12.getTitle()     // Catch: java.lang.Exception -> L4e2
            r12.getContentType()     // Catch: java.lang.Exception -> L4e2
            com.apple.android.music.mediaapi.models.MediaEntity r1 = C9.C1012e.i(r3)     // Catch: java.lang.Exception -> L4e2
            com.apple.android.music.mediaapi.models.MediaEntity r2 = C9.C1012e.i(r12)     // Catch: java.lang.Exception -> L4e3
            goto L4e4
        L4e2:
            r1 = 0
        L4e3:
            r2 = 0
        L4e4:
            com.apple.android.music.common.actionsheet.d0 r4 = new com.apple.android.music.common.actionsheet.d0
            r4.<init>()
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            java.lang.String r6 = "mediaentity_item"
            r5.putSerializable(r6, r1)
            r5.putSerializable(r7, r2)
            r4.setArguments(r5)
            com.apple.android.music.common.activity.BaseActivity r1 = r0.I()
            androidx.fragment.app.H r1 = r1.M()
            java.lang.String r2 = "SleepTimerSheet"
            r4.show(r1, r2)
            com.apple.android.music.common.activity.BaseActivity r5 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SLEEPTIMER
            java.lang.String r8 = r3.getId()
            java.lang.String r12 = r14.getMetricPageContext()
            r9 = 0
            java.lang.String r13 = "contextualAction"
            r10 = 0
            r11 = 0
            com.apple.android.music.metrics.b.u(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            goto Lb35
        L520:
            com.apple.android.music.mediaapi.models.MediaEntity r1 = C9.C1012e.i(r3)
            com.apple.android.music.common.actionsheet.M r2 = new com.apple.android.music.common.actionsheet.M
            r2.<init>()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            r3.putSerializable(r7, r1)
            r2.setArguments(r3)
            com.apple.android.music.common.activity.BaseActivity r0 = r0.I()
            androidx.fragment.app.H r0 = r0.M()
            java.lang.Class<com.apple.android.music.common.actionsheet.M> r1 = com.apple.android.music.common.actionsheet.M.class
            java.lang.String r1 = r1.getSimpleName()
            r2.show(r0, r1)
            goto Lb35
        L547:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            com.apple.android.music.common.activity.BaseActivity r4 = r0.K()
            android.content.res.Resources r4 = r4.getResources()
            r5 = 2131034127(0x7f05000f, float:1.7678763E38)
            boolean r4 = r4.getBoolean(r5)
            if (r4 != 0) goto L56f
            boolean r4 = r3.isEditable()
            if (r4 == 0) goto L571
            boolean r4 = r3.isSmartGenius()
            if (r4 != 0) goto L571
            boolean r4 = r3.isSmart()
            if (r4 != 0) goto L571
        L56f:
            r5 = 1
            goto L57d
        L571:
            com.apple.android.music.utils.w0 r4 = com.apple.android.music.utils.EnumC4181w0.COVER_ONLY
            com.apple.android.music.utils.ExtensionsKt.k(r2, r4)
            java.lang.String r4 = "intent_key_edit_title"
            r5 = 1
            r2.putBoolean(r4, r5)
            goto L582
        L57d:
            com.apple.android.music.utils.w0 r4 = com.apple.android.music.utils.EnumC4181w0.EXISTING_PLAYLIST
            com.apple.android.music.utils.ExtensionsKt.k(r2, r4)
        L582:
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r2)
            java.lang.String r4 = "intent_key_edit_playlist_item"
            r2.putSerializable(r4, r3)
            java.lang.String r6 = "launchMode"
            r2.putInt(r6, r5)
            long r5 = r3.getPersistentId()
            java.lang.String r7 = "intent_key_edit_playlist_item_id"
            r2.putLong(r7, r5)
            r2.putSerializable(r4, r3)
            boolean r4 = r3 instanceof com.apple.android.music.model.Playlist
            if (r4 == 0) goto L5ab
            r4 = r3
            com.apple.android.music.model.Playlist r4 = (com.apple.android.music.model.Playlist) r4
            boolean r4 = r4.isCollaborative()
            java.lang.String r5 = "intent_key_is_editing_collaboration_playlist"
            r2.putBoolean(r5, r4)
        L5ab:
            java.lang.String r4 = "artworks_url"
            java.lang.String[] r5 = r3.getImageUrls()
            r2.putStringArray(r4, r5)
            java.lang.String r4 = "artwork_url"
            java.lang.String r3 = r3.getImageUrl()
            r2.putString(r4, r3)
            java.lang.String r3 = "intent_key_add_item_to_playlist_in_mode"
            boolean r0 = r0.f41691H
            r2.putBoolean(r3, r0)
            r0 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r0 = r2.getInt(r13, r0)
            M9.p.o(r1, r0, r2)
            goto Lb35
        L5d0:
            Xa.c$b r1 = Xa.c.b.unhide
            r0.K()
            r0.t0(r3, r1, r4)
            goto Lb35
        L5da:
            Xa.c$b r1 = Xa.c.b.hide
            r0.K()
            r0.t0(r3, r1, r4)
            goto Lb35
        L5e4:
            r0.y(r4, r1, r3)
            goto Lb35
        L5e9:
            r0.y(r4, r1, r3)
            goto Lb35
        L5ee:
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 3
            r2.<init>(r4)
            com.apple.android.music.commerce.fragments.b$e r4 = com.apple.android.music.commerce.fragments.C3368b.e.VERTICAL
            java.lang.String r5 = r3.getTitle()
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            r6 = 2132019330(0x7f140882, float:1.9676992E38)
            java.lang.String r5 = r1.getString(r6, r5)
            r6 = 2132019329(0x7f140881, float:1.967699E38)
            java.lang.String r6 = r1.getString(r6)
            com.apple.android.music.commerce.fragments.b$d r7 = new com.apple.android.music.commerce.fragments.b$d
            r8 = 2132017505(0x7f140161, float:1.967329E38)
            java.lang.String r8 = r1.getString(r8)
            com.apple.android.music.common.actionsheet.m r9 = new com.apple.android.music.common.actionsheet.m
            r9.<init>(r0, r3)
            r7.<init>(r8, r9)
            r2.add(r7)
            com.apple.android.music.commerce.fragments.b$d r7 = new com.apple.android.music.commerce.fragments.b$d
            r8 = 2132017504(0x7f140160, float:1.9673288E38)
            java.lang.String r8 = r1.getString(r8)
            com.apple.android.music.common.actionsheet.n r9 = new com.apple.android.music.common.actionsheet.n
            r9.<init>(r0, r3)
            r7.<init>(r8, r9)
            r2.add(r7)
            com.apple.android.music.commerce.fragments.b$d r0 = new com.apple.android.music.commerce.fragments.b$d
            r3 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r3 = r1.getString(r3)
            r7 = 0
            r0.<init>(r3, r7)
            com.apple.android.music.commerce.fragments.b$c r0 = I6.P.d(r2, r0)
            r0.f40223a = r5
            r0.f40224b = r6
            r0.f40225c = r2
            r3 = 1
            r0.f40226d = r3
            if (r4 == 0) goto L658
            r0.f40228f = r4
        L658:
            r1.l0(r0)
            goto Lb35
        L65d:
            r0.y(r4, r1, r3)
            goto Lb35
        L662:
            r0.y(r4, r1, r3)
            goto Lb35
        L667:
            r0.y(r4, r1, r3)
            goto Lb35
        L66c:
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            java.util.ArrayList r2 = new java.util.ArrayList
            r5 = 3
            r2.<init>(r5)
            com.apple.android.music.commerce.fragments.b$e r5 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
            java.lang.String r6 = r3.getTitle()
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            r7 = 2132017772(0x7f14026c, float:1.9673832E38)
            java.lang.String r6 = r1.getString(r7, r6)
            r7 = 2132017771(0x7f14026b, float:1.967383E38)
            java.lang.String r7 = r1.getString(r7)
            com.apple.android.music.commerce.fragments.b$d r8 = new com.apple.android.music.commerce.fragments.b$d
            r9 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r9 = r1.getString(r9)
            r10 = 0
            r8.<init>(r9, r10)
            r2.add(r8)
            com.apple.android.music.commerce.fragments.b$d r8 = new com.apple.android.music.commerce.fragments.b$d
            r9 = 2132017770(0x7f14026a, float:1.9673828E38)
            java.lang.String r9 = r1.getString(r9)
            com.apple.android.music.common.actionsheet.l r10 = new com.apple.android.music.common.actionsheet.l
            r10.<init>(r0, r3, r4)
            r8.<init>(r9, r10)
            r0 = 2131099839(0x7f0600bf, float:1.7812043E38)
            int r0 = r1.getColor(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r8.f40231c = r0
            com.apple.android.music.commerce.fragments.b$c r0 = I6.P.d(r2, r8)
            r0.f40223a = r6
            r0.f40224b = r7
            r0.f40225c = r2
            r3 = 1
            r0.f40226d = r3
            if (r5 == 0) goto L6cf
            r0.f40228f = r5
        L6cf:
            r1.l0(r0)
            goto Lb35
        L6d4:
            r20 = 0
            p202ja.C5120i0.n(r20)
            boolean r0 = p202ja.C5120i0.f()
            if (r0 != 0) goto Lb35
            p202ja.C5120i0.l()
            goto Lb35
        L6e4:
            p202ja.C5120i0.n(r18)
            boolean r0 = p202ja.C5120i0.f()
            if (r0 != 0) goto Lb35
            p202ja.C5120i0.l()
            goto Lb35
        L6f2:
            r20 = 0
            p202ja.C5120i0.m(r20)
            boolean r0 = p202ja.C5120i0.f()
            if (r0 != 0) goto Lb35
            p202ja.C5120i0.l()
            goto Lb35
        L702:
            r1 = r18
            p202ja.C5120i0.m(r1)
            boolean r0 = p202ja.C5120i0.f()
            if (r0 != 0) goto Lb35
            p202ja.C5120i0.l()
            goto Lb35
        L712:
            r14 = 0
            goto L720
        L714:
            r1 = r18
            android.os.Bundle r14 = new android.os.Bundle
            r14.<init>()
            java.lang.String r2 = "BUNDLE_LYRICS_LOAD_REQUESTED"
            r14.putBoolean(r2, r1)
        L720:
            r0.B0(r14)
            goto Lb35
        L725:
            boolean r1 = r3 instanceof com.apple.android.music.model.AlbumCollectionItem
            if (r1 == 0) goto L730
            com.apple.android.music.model.AlbumCollectionItem r3 = (com.apple.android.music.model.AlbumCollectionItem) r3
            java.lang.String r14 = r3.getClassicalUrl()
            goto L73c
        L730:
            boolean r1 = r3 instanceof com.apple.android.music.model.ArtistCollectionItem
            if (r1 == 0) goto L73b
            com.apple.android.music.model.ArtistCollectionItem r3 = (com.apple.android.music.model.ArtistCollectionItem) r3
            java.lang.String r14 = r3.getClassicalUrl()
            goto L73c
        L73b:
            r14 = 0
        L73c:
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            if (r14 == 0) goto Lb35
            if (r1 == 0) goto Lb35
            k7.e r0 = r0.f40952e0
            k7.c r2 = p220k7.c.CONTEXTUAL_MENU_ITEM
            r0.e(r1, r14, r2)
            goto Lb35
        L74d:
            java.io.Serializable r5 = r9.f40803h
            if (r5 == 0) goto Lb35
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            r7 = 2131363614(0x7f0a071e, float:1.8347042E38)
            r6.putInt(r13, r7)
            java.lang.String r7 = "key_multiply_radio_upcoming_shows"
            r6.putSerializable(r7, r5)
            java.lang.String r5 = r3.getId()
            java.lang.String r7 = "key_multiply_radio_station_id"
            r6.putString(r7, r5)
            java.lang.String r5 = "titleOfPage"
            java.lang.String r7 = r3.getTitle()
            r6.putString(r5, r7)
            java.lang.String r5 = "key_id"
            java.lang.String r7 = r3.getId()
            r6.putString(r5, r7)
            r5 = 2131362547(0x7f0a02f3, float:1.8344878E38)
            int r5 = r6.getInt(r13, r5)
            M9.p.o(r1, r5, r6)
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
            java.lang.String r1 = "station"
            java.lang.String r5 = r3.getId()
            r13.put(r1, r5)
            com.apple.android.music.common.activity.BaseActivity r7 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r9 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r11 = r3.getUrl()
            java.util.ArrayList r12 = r0.L(r4, r2)
            java.lang.String r10 = "fullSchedule"
            com.apple.android.music.metrics.b.t(r7, r8, r9, r10, r11, r12, r13)
            goto Lb35
        L7ab:
            int r1 = r3.getContentType()
            r4 = 9
            if (r1 != r4) goto L7c1
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            java.lang.String r2 = r2.getTitle()
            r5 = 0
            r0.j0(r1, r3, r2, r5)
            goto Lb35
        L7c1:
            r5 = 0
            if (r12 == 0) goto Lb35
            int r1 = r12.getContentType()
            if (r1 != r4) goto Lb35
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            java.lang.String r2 = r2.getTitle()
            r0.j0(r1, r12, r2, r5)
            goto Lb35
        L7d7:
            r5 = 0
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            java.lang.String r2 = r2.getTitle()
            r0.j0(r1, r3, r2, r5)
            goto Lb35
        L7e5:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r0.A0(r1, r3, r2)
            com.apple.android.music.common.activity.BaseActivity r4 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REPORTCONCERNS
            java.lang.String r7 = r3.getId()
            java.lang.String r11 = r14.getMetricPageContext()
            r8 = 0
            java.lang.String r12 = "contextualAction"
            r9 = 0
            r10 = 0
            com.apple.android.music.metrics.b.u(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            goto Lb35
        L804:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            r0.A0(r1, r3, r2)
            com.apple.android.music.common.activity.BaseActivity r4 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.REPORTCONCERNS
            java.lang.String r7 = r3.getId()
            java.lang.String r11 = r14.getMetricPageContext()
            r8 = 0
            java.lang.String r12 = "contextualAction"
            r9 = 0
            r10 = 0
            com.apple.android.music.metrics.b.u(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            goto Lb35
        L823:
            if (r9 == 0) goto L82a
            java.lang.String r1 = r9.f40801f
            if (r1 == 0) goto L82a
            goto L82b
        L82a:
            r1 = 0
        L82b:
            com.apple.android.music.common.activity.BaseActivity r26 = r0.K()
            com.apple.android.music.metrics.b r2 = com.apple.android.music.metrics.b.INSTANCE
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            int r4 = r3.getContentType()
            N8.c$c r5 = N8.c.Companion
            r5.getClass()
            java.lang.String r4 = N8.c.C0128c.a(r4)
            r2.put(r15, r4)
            if (r1 != 0) goto L84c
            java.lang.String r1 = r3.getId()
        L84c:
            r29 = r1
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r27 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r28 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
            r30 = 0
            r31 = 0
            r33 = 0
            java.lang.String r34 = "contextualAction"
            r32 = r2
            com.apple.android.music.metrics.b.u(r26, r27, r28, r29, r30, r31, r32, r33, r34)
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            F9.a r0 = r0.f41704x
            com.apple.android.music.player.L0 r2 = com.apple.android.music.player.L0.f45981a
            kotlin.jvm.internal.l.g(r1, r11)
            r2 = 2
            r5 = 0
            com.apple.android.music.player.L0.C(r3, r1, r0, r2, r5)
            goto Lb35
        L871:
            com.apple.android.music.common.activity.BaseActivity r6 = r0.K()
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            java.util.HashMap r12 = new java.util.HashMap
            r12.<init>()
            int r1 = r3.getContentType()
            N8.c$c r2 = N8.c.Companion
            r2.getClass()
            java.lang.String r1 = N8.c.C0128c.a(r1)
            r12.put(r15, r1)
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r8 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            java.lang.String r9 = r3.getId()
            r10 = 0
            r11 = 0
            r13 = 0
            java.lang.String r14 = "contextualAction"
            com.apple.android.music.metrics.b.u(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            F9.a r0 = r0.f41704x
            com.apple.android.music.player.L0.b(r0, r1, r3)
            goto Lb35
        L8a7:
            boolean r1 = r3 instanceof com.apple.android.music.model.BaseContentItem
            if (r1 == 0) goto Lb35
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            com.apple.android.music.metrics.b.z(r1, r3, r6)
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            com.apple.android.music.download.controller.a r1 = com.apple.android.music.download.controller.a.f43025a
            kotlin.jvm.internal.l.g(r0, r11)
            r1 = 28
            r2 = 0
            com.apple.android.music.download.controller.a.d(r0, r3, r2, r1)
            goto Lb35
        L8c5:
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            if (r1 == 0) goto Lb35
            boolean r1 = r3 instanceof com.apple.android.music.model.BaseContentItem
            if (r1 == 0) goto Lb35
            boolean r1 = r3.isDownloaded()
            if (r1 == 0) goto L921
            com.apple.android.music.settings.services.MediaTransferService$b r1 = com.apple.android.music.settings.services.MediaTransferService.f49220f
            com.apple.android.music.settings.services.MediaTransferService$b r2 = com.apple.android.music.settings.services.MediaTransferService.b.ONGOING
            if (r1 != r2) goto L921
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            com.apple.android.music.commerce.fragments.b$c r2 = new com.apple.android.music.commerce.fragments.b$c
            r2.<init>()
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2132018946(0x7f140702, float:1.9676213E38)
            java.lang.String r3 = r3.getString(r4)
            r2.f40223a = r3
            com.apple.android.music.download.g r3 = com.apple.android.music.settings.services.MediaTransferService.f49219e
            com.apple.android.music.download.g r4 = com.apple.android.music.download.g.SDCARD
            if (r3 != r4) goto L90b
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            android.content.res.Resources r0 = r0.getResources()
            r3 = 2132018944(0x7f140700, float:1.9676209E38)
            java.lang.String r0 = r0.getString(r3)
            goto L91a
        L90b:
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            android.content.res.Resources r0 = r0.getResources()
            r3 = 2132018942(0x7f1406fe, float:1.9676205E38)
            java.lang.String r0 = r0.getString(r3)
        L91a:
            r2.f40224b = r0
            r1.l0(r2)
            goto Lb35
        L921:
            if (r9 == 0) goto Lb35
            long r0 = r9.f40797b
            r4 = -1
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 == 0) goto Lb35
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            boolean r2 = F9.o.s(r3)
            if (r2 != 0) goto L935
            goto Lb35
        L935:
            D9.i r2 = new D9.i
            java.lang.String r4 = r9.f40796a
            r2.<init>(r4, r0, r3)
            int r0 = r9.f40800e
            r2.f2834f = r0
            r2.d()
            goto Lb35
        L945:
            r1 = r18
            r2 = 0
            com.apple.android.music.common.activity.BaseActivity r4 = r0.K()
            if (r4 == 0) goto Lb35
            boolean r4 = r3 instanceof com.apple.android.music.model.BaseContentItem
            if (r4 == 0) goto Lb35
            boolean r4 = r3.isDownloaded()
            if (r4 == 0) goto L9a4
            com.apple.android.music.settings.services.MediaTransferService$b r4 = com.apple.android.music.settings.services.MediaTransferService.f49220f
            com.apple.android.music.settings.services.MediaTransferService$b r5 = com.apple.android.music.settings.services.MediaTransferService.b.ONGOING
            if (r4 != r5) goto L9a4
            com.apple.android.music.common.activity.BaseActivity r1 = r0.K()
            com.apple.android.music.commerce.fragments.b$c r2 = new com.apple.android.music.commerce.fragments.b$c
            r2.<init>()
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            android.content.res.Resources r3 = r3.getResources()
            r4 = 2132018946(0x7f140702, float:1.9676213E38)
            java.lang.String r3 = r3.getString(r4)
            r2.f40223a = r3
            com.apple.android.music.download.g r3 = com.apple.android.music.settings.services.MediaTransferService.f49219e
            com.apple.android.music.download.g r4 = com.apple.android.music.download.g.SDCARD
            if (r3 != r4) goto L98e
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            android.content.res.Resources r0 = r0.getResources()
            r3 = 2132018944(0x7f140700, float:1.9676209E38)
            java.lang.String r0 = r0.getString(r3)
            goto L99d
        L98e:
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            android.content.res.Resources r0 = r0.getResources()
            r3 = 2132018942(0x7f1406fe, float:1.9676205E38)
            java.lang.String r0 = r0.getString(r3)
        L99d:
            r2.f40224b = r0
            r1.l0(r2)
            goto Lb35
        L9a4:
            boolean r4 = r3.isInLibrary()
            if (r4 != 0) goto L9b3
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            boolean r0 = r0.f41691H
            F9.o.z(r3, r0)
            goto Lb35
        L9b3:
            com.apple.android.music.common.activity.BaseActivity r4 = r0.K()
            r5 = r3
            com.apple.android.music.model.BaseContentItem r5 = (com.apple.android.music.model.BaseContentItem) r5
            boolean r6 = r0.f41691H
            com.apple.android.music.common.actionsheet.A r3 = com.apple.android.music.common.actionsheet.A.DELETE_FROM_LIBRARY
            if (r8 != r3) goto L9c2
            r9 = r1
            goto L9c3
        L9c2:
            r9 = r2
        L9c3:
            com.apple.android.music.common.actionsheet.J r7 = r0.f40946Y
            r8 = 0
            com.apple.android.music.common.actionsheet.C3427s.e(r4, r5, r6, r7, r8, r9)
            goto Lb35
        L9cb:
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            com.apple.android.music.player.L0.n(r0, r3)
            androidx.fragment.app.t r0 = r25.getActivity()
            boolean r0 = r0 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r0 == 0) goto Lb35
            androidx.fragment.app.t r0 = r25.getActivity()
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            r0.O0()
            goto Lb35
        L9e5:
            ja.L0 r2 = p202ja.L0.f60507a
            ja.E0 r2 = p202ja.L0.a()
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r4 = p202ja.L0.l
            java.lang.Object r2 = r2.d(r4, r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            boolean r3 = p202ja.Y.g()
            if (r2 != 0) goto La76
            if (r3 == 0) goto La76
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.apple.android.music.commerce.fragments.b$d r3 = new com.apple.android.music.commerce.fragments.b$d
            com.apple.android.music.common.activity.BaseActivity r5 = r0.K()
            r6 = 2132017682(0x7f140212, float:1.967365E38)
            java.lang.String r5 = r5.getString(r6)
            com.apple.android.music.common.actionsheet.f r6 = new com.apple.android.music.common.actionsheet.f
            r6.<init>(r0, r1)
            r3.<init>(r5, r6)
            r2.add(r3)
            com.apple.android.music.commerce.fragments.b$d r3 = new com.apple.android.music.commerce.fragments.b$d
            com.apple.android.music.common.activity.BaseActivity r5 = r0.K()
            r6 = 2132017681(0x7f140211, float:1.9673647E38)
            java.lang.String r5 = r5.getString(r6)
            com.apple.android.music.common.actionsheet.g r6 = new com.apple.android.music.common.actionsheet.g
            r6.<init>(r0, r1)
            r3.<init>(r5, r6)
            com.apple.android.music.commerce.fragments.b$c r1 = I6.P.d(r2, r3)
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            r5 = 2132017684(0x7f140214, float:1.9673653E38)
            java.lang.String r3 = r3.getString(r5)
            r1.f40223a = r3
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            r5 = 2132017683(0x7f140213, float:1.9673651E38)
            java.lang.String r3 = r3.getString(r5)
            r1.f40224b = r3
            r1.f40225c = r2
            com.apple.android.music.common.actionsheet.h r2 = new com.apple.android.music.common.actionsheet.h
            r2.<init>(r0)
            r1.f40227e = r2
            com.apple.android.music.commerce.fragments.b r1 = com.apple.android.music.commerce.fragments.C3368b.e1(r1)
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            androidx.fragment.app.H r0 = r0.M()
            java.lang.String r2 = "b"
            r1.show(r0, r2)
            ja.E0 r0 = p202ja.L0.a()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r0.h(r4, r1)
            goto Lb35
        La76:
            if (r2 == 0) goto Lb35
            r0.z0(r1)
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            com.apple.android.music.common.r.P(r0)
            goto Lb35
        La84:
            gc.d r1 = p144gc.d.d()
            com.apple.android.music.common.activity.BaseActivity r2 = r0.K()
            r1.getClass()
            boolean r1 = p144gc.d.f(r2)
            if (r1 != 0) goto Laaa
            if (r25 == 0) goto La9a
            com.apple.android.music.utils.ExtensionsKt.w(r25)
        La9a:
            gc.d r1 = p144gc.d.d()
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            r1.getClass()
            p144gc.d.i(r0)
            goto Lb35
        Laaa:
            boolean r1 = r3 instanceof com.apple.android.music.model.BaseContentItem
            if (r1 == 0) goto Lb35
            com.apple.android.music.common.activity.BaseActivity r4 = r0.K()
            com.apple.android.music.metrics.b r1 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r5 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.menuItem
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.ADD
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r1 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.ADD_TO_LIBRARY
            java.lang.String r7 = r1.getDetailName()
            r9 = 0
            r10 = 0
            r8 = 0
            com.apple.android.music.metrics.b.t(r4, r5, r6, r7, r8, r9, r10)
            com.apple.android.music.model.BaseContentItem r3 = (com.apple.android.music.model.BaseContentItem) r3
            com.apple.android.music.common.activity.BaseActivity r0 = r0.K()
            F9.o.a(r3, r0)
            goto Lb35
        Lace:
            r25 = r12
            r5 = 0
            boolean r1 = r8 instanceof com.apple.android.music.common.actionsheet.D
            if (r1 == 0) goto Lb35
            com.apple.android.music.common.actionsheet.D r8 = (com.apple.android.music.common.actionsheet.D) r8
            com.apple.android.music.model.CollectionItemView r1 = r8.f40772a
            boolean r2 = r1 instanceof com.apple.android.music.model.Concert
            if (r2 == 0) goto Laee
            com.apple.android.music.model.Concert r1 = (com.apple.android.music.model.Concert) r1
            com.apple.android.music.model.Ticket[] r1 = r1.getTickets()
            if (r1 == 0) goto Laee
            int r2 = r8.f40773b
            java.lang.Object r1 = p042bi.n.W(r2, r1)
            com.apple.android.music.model.Ticket r1 = (com.apple.android.music.model.Ticket) r1
            goto Laef
        Laee:
            r1 = r5
        Laef:
            if (r1 == 0) goto Lb35
            java.lang.String r2 = r1.getUrl()
            if (r2 == 0) goto Lb35
            j8.w r2 = p200j8.w.f60352a
            com.apple.android.music.common.activity.BaseActivity r3 = r0.K()
            java.lang.String r4 = r1.getUrl()
            r2.getClass()
            kotlin.jvm.internal.l.g(r3, r11)
            java.lang.String r2 = "url"
            kotlin.jvm.internal.l.g(r4, r2)
            android.content.Intent r2 = new android.content.Intent
            android.net.Uri r4 = android.net.Uri.parse(r4)
            r2.<init>(r10, r4)
            r3.startActivity(r2)
            com.apple.android.music.common.activity.BaseActivity r15 = r0.K()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r16 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r17 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.NAVIGATE
            java.lang.String r18 = r1.getVendor()
            java.lang.String r19 = r1.getUrl()
            java.lang.String r22 = r14.getMetricPageContext()
            r21 = 0
            java.lang.String r23 = "contextualAction"
            r20 = 0
            com.apple.android.music.metrics.b.u(r15, r16, r17, r18, r19, r20, r21, r22, r23)
        Lb35:
            if (r25 == 0) goto Lb3a
            com.apple.android.music.utils.ExtensionsKt.w(r25)
        Lb3a:
            return
    }

    public final void z0(android.view.View r13) {
            r12 = this;
            boolean r0 = F9.o.t()
            if (r0 != 0) goto L17
            com.apple.android.music.common.actionsheet.ActionSheetDialogFragment r13 = r12.f40941T
            if (r13 == 0) goto Lf
            androidx.fragment.app.t r12 = r13.getActivity()
            goto L13
        Lf:
            com.apple.android.music.common.activity.BaseActivity r12 = r12.K()
        L13:
            com.apple.android.music.common.r.u0(r12)
            return
        L17:
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "intent_destination_id"
            r2 = 2131361931(0x7f0a008b, float:1.8343628E38)
            r0.putInt(r1, r2)
            com.apple.android.music.collection.fragment.DialogHostFragmentKt.b(r0)
            com.apple.android.music.library.model.LibrarySections r1 = com.apple.android.music.library.model.LibrarySections.PLAYLISTS
            int r1 = r1.getPosition()
            java.lang.String r3 = "intent_key_library_detail_pagetype_position"
            r0.putInt(r3, r1)
            java.lang.String r1 = "intent_key_add_item_to_playlist"
            com.apple.android.music.model.CollectionItemView r3 = r12.f40944W
            r0.putSerializable(r1, r3)
            java.lang.String r1 = "startEnterTransition"
            r4 = 2130771988(0x7f010014, float:1.7147082E38)
            r0.putInt(r1, r4)
            java.lang.String r1 = "startExitTransition"
            r4 = 2130771982(0x7f01000e, float:1.714707E38)
            r0.putInt(r1, r4)
            java.lang.String r1 = "finishEnterTransition"
            r0.putInt(r1, r4)
            java.lang.String r1 = "finishExitTransition"
            r4 = 2130771983(0x7f01000f, float:1.7147072E38)
            r0.putInt(r1, r4)
            java.lang.String r1 = "intent_key_add_item_to_playlist_in_mode"
            boolean r4 = r12.f41691H
            r0.putBoolean(r1, r4)
            java.lang.String r1 = "intent_key_filter_by_entity"
            F9.a r4 = r12.f41704x
            r0.putParcelable(r1, r4)
            java.lang.String r1 = "intent_key_fragments_to_pop"
            r4 = 1
            r0.putInt(r1, r4)
            com.apple.android.music.common.activity.BaseActivity r5 = r12.K()
            java.lang.String r8 = r3.getId()
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionDetail r12 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionDetail.ADD_TO_PLAYLIST
            java.util.HashMap r11 = r12.getActionDetail()
            com.apple.android.music.metrics.b r12 = com.apple.android.music.metrics.b.INSTANCE
            com.apple.android.music.figarometrics.events.ClickEvent$ClickTargetType r6 = com.apple.android.music.figarometrics.events.ClickEvent.ClickTargetType.button
            com.apple.android.music.figarometrics.events.ClickEvent$ClickActionType r7 = com.apple.android.music.figarometrics.events.ClickEvent.ClickActionType.SELECT
            r9 = 0
            r10 = 0
            com.apple.android.music.metrics.b.t(r5, r6, r7, r8, r9, r10, r11)
            M9.p.o(r13, r2, r0)
            return
    }
}
