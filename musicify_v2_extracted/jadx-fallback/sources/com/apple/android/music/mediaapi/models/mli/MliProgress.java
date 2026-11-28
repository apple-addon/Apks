package com.apple.android.music.mediaapi.models.mli;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000  2\u00020\u0001:\u0004!\"# B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B5\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R0\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u001a\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006$"}, d2 = {"Lcom/apple/android/music/mediaapi/models/mli/MliProgress;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "results", "", "Lcom/apple/android/music/mediaapi/models/Error;", "errors", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;[Lcom/apple/android/music/mediaapi/models/Error;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/mli/MliProgress;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "getResults", "()Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "[Lcom/apple/android/music/mediaapi/models/Error;", "getErrors", "()[Lcom/apple/android/music/mediaapi/models/Error;", "setErrors", "([Lcom/apple/android/music/mediaapi/models/Error;)V", "getErrors$annotations", "Companion", "MliProgressResult", "ReviewItems", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class MliProgress {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.mli.MliProgress.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.Error[] errors;
    private final com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult results;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/mli/MliProgress$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.mli.MliProgress> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.mli.MliProgress$$serializer r0 = com.apple.android.music.mediaapi.models.mli.MliProgress$$serializer.INSTANCE
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 22\u00020\u0001:\u000232B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bs\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0002\u0010\u0015J'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b(\u0010'R\u001a\u0010\f\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b)\u0010'R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b0\u0010'R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b1\u0010'¨\u00064"}, d2 = {"Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "", "<init>", "()V", "", "seen0", "", "progress", "nextRefreshInSeconds", "", "title", "subtitle", "actionString", "Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;", "action", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;", "itemsToReview", "dismissTitle", "dismissSubtitle", "Lfk/k0;", "serializationConstructorMarker", "(IFLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;Lek/b;Ldk/e;)V", "write$Self", "F", "getProgress", "()F", "Ljava/lang/Integer;", "getNextRefreshInSeconds", "()Ljava/lang/Integer;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getActionString", "Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;", "getAction", "()Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;", "getItemsToReview", "()Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;", "getDismissTitle", "getDismissSubtitle", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final class MliProgressResult {
        private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
        public static final com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult.Companion Companion = null;
        private final com.apple.android.music.mediaapi.models.mli.ProgressAction action;
        private final java.lang.String actionString;
        private final java.lang.String dismissSubtitle;
        private final java.lang.String dismissTitle;
        private final com.apple.android.music.mediaapi.models.mli.MliProgress.ReviewItems itemsToReview;
        private final java.lang.Integer nextRefreshInSeconds;
        private final float progress;
        private final java.lang.String subtitle;
        private final java.lang.String title;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final p044bk.c<com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult> serializer() {
                    r0 = this;
                    com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$$serializer r0 = com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$Companion r0 = new com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult.Companion = r0
                com.apple.android.music.mediaapi.models.mli.ProgressAction$Companion r0 = com.apple.android.music.mediaapi.models.mli.ProgressAction.Companion
                bk.c r0 = r0.serializer()
                r2 = 9
                bk.c[] r2 = new p044bk.c[r2]
                r3 = 0
                r2[r3] = r1
                r3 = 1
                r2[r3] = r1
                r3 = 2
                r2[r3] = r1
                r3 = 3
                r2[r3] = r1
                r3 = 4
                r2[r3] = r1
                r3 = 5
                r2[r3] = r0
                r0 = 6
                r2[r0] = r1
                r0 = 7
                r2[r0] = r1
                r0 = 8
                r2[r0] = r1
                com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult.$childSerializers = r2
                return
        }

        public MliProgressResult() {
                r1 = this;
                r1.<init>()
                r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                r1.progress = r0
                java.lang.String r0 = ""
                r1.title = r0
                r1.subtitle = r0
                r1.actionString = r0
                return
        }

        public /* synthetic */ MliProgressResult(int r1, float r2, java.lang.Integer r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, com.apple.android.music.mediaapi.models.mli.ProgressAction r7, com.apple.android.music.mediaapi.models.mli.MliProgress.ReviewItems r8, java.lang.String r9, java.lang.String r10, fk.k0 r11) {
                r0 = this;
                r0.<init>()
                r11 = r1 & 1
                if (r11 != 0) goto L9
                r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            L9:
                r0.progress = r2
                r2 = r1 & 2
                r11 = 0
                if (r2 != 0) goto L13
                r0.nextRefreshInSeconds = r11
                goto L15
            L13:
                r0.nextRefreshInSeconds = r3
            L15:
                r2 = r1 & 4
                java.lang.String r3 = ""
                if (r2 != 0) goto L1e
                r0.title = r3
                goto L20
            L1e:
                r0.title = r4
            L20:
                r2 = r1 & 8
                if (r2 != 0) goto L27
                r0.subtitle = r3
                goto L29
            L27:
                r0.subtitle = r5
            L29:
                r2 = r1 & 16
                if (r2 != 0) goto L30
                r0.actionString = r3
                goto L32
            L30:
                r0.actionString = r6
            L32:
                r2 = r1 & 32
                if (r2 != 0) goto L39
                r0.action = r11
                goto L3b
            L39:
                r0.action = r7
            L3b:
                r2 = r1 & 64
                if (r2 != 0) goto L42
                r0.itemsToReview = r11
                goto L44
            L42:
                r0.itemsToReview = r8
            L44:
                r2 = r1 & 128(0x80, float:1.8E-43)
                if (r2 != 0) goto L4b
                r0.dismissTitle = r11
                goto L4d
            L4b:
                r0.dismissTitle = r9
            L4d:
                r1 = r1 & 256(0x100, float:3.59E-43)
                if (r1 != 0) goto L54
                r0.dismissSubtitle = r11
                return
            L54:
                r0.dismissSubtitle = r10
                return
        }

        public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult.$childSerializers
                return r0
        }

        public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult r4, ek.b r5, p088dk.e r6) {
                bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult.$childSerializers
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L9
                goto L13
            L9:
                float r1 = r4.progress
                r2 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r1 = java.lang.Float.compare(r1, r2)
                if (r1 == 0) goto L19
            L13:
                float r1 = r4.progress
                r2 = 0
                r5.D(r6, r2, r1)
            L19:
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L20
                goto L24
            L20:
                java.lang.Integer r1 = r4.nextRefreshInSeconds
                if (r1 == 0) goto L2c
            L24:
                fk.J r1 = fk.J.f58272a
                java.lang.Integer r2 = r4.nextRefreshInSeconds
                r3 = 1
                r5.Z(r6, r3, r1, r2)
            L2c:
                boolean r1 = r5.u0(r6)
                java.lang.String r2 = ""
                if (r1 == 0) goto L35
                goto L3d
            L35:
                java.lang.String r1 = r4.title
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L43
            L3d:
                java.lang.String r1 = r4.title
                r3 = 2
                r5.w0(r6, r3, r1)
            L43:
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L4a
                goto L52
            L4a:
                java.lang.String r1 = r4.subtitle
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L58
            L52:
                java.lang.String r1 = r4.subtitle
                r3 = 3
                r5.w0(r6, r3, r1)
            L58:
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L5f
                goto L67
            L5f:
                java.lang.String r1 = r4.actionString
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L6d
            L67:
                java.lang.String r1 = r4.actionString
                r2 = 4
                r5.w0(r6, r2, r1)
            L6d:
                boolean r1 = r5.u0(r6)
                if (r1 == 0) goto L74
                goto L78
            L74:
                com.apple.android.music.mediaapi.models.mli.ProgressAction r1 = r4.action
                if (r1 == 0) goto L80
            L78:
                r1 = 5
                r0 = r0[r1]
                com.apple.android.music.mediaapi.models.mli.ProgressAction r2 = r4.action
                r5.Z(r6, r1, r0, r2)
            L80:
                boolean r0 = r5.u0(r6)
                if (r0 == 0) goto L87
                goto L8b
            L87:
                com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems r0 = r4.itemsToReview
                if (r0 == 0) goto L93
            L8b:
                com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems$$serializer r0 = com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems$$serializer.INSTANCE
                com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems r1 = r4.itemsToReview
                r2 = 6
                r5.Z(r6, r2, r0, r1)
            L93:
                boolean r0 = r5.u0(r6)
                if (r0 == 0) goto L9a
                goto L9e
            L9a:
                java.lang.String r0 = r4.dismissTitle
                if (r0 == 0) goto La6
            L9e:
                fk.o0 r0 = fk.o0.f58340a
                java.lang.String r1 = r4.dismissTitle
                r2 = 7
                r5.Z(r6, r2, r0, r1)
            La6:
                boolean r0 = r5.u0(r6)
                if (r0 == 0) goto Lad
                goto Lb1
            Lad:
                java.lang.String r0 = r4.dismissSubtitle
                if (r0 == 0) goto Lba
            Lb1:
                fk.o0 r0 = fk.o0.f58340a
                java.lang.String r4 = r4.dismissSubtitle
                r1 = 8
                r5.Z(r6, r1, r0, r4)
            Lba:
                return
        }

        public final com.apple.android.music.mediaapi.models.mli.ProgressAction getAction() {
                r0 = this;
                com.apple.android.music.mediaapi.models.mli.ProgressAction r0 = r0.action
                return r0
        }

        public final java.lang.String getActionString() {
                r0 = this;
                java.lang.String r0 = r0.actionString
                return r0
        }

        public final java.lang.String getDismissSubtitle() {
                r0 = this;
                java.lang.String r0 = r0.dismissSubtitle
                return r0
        }

        public final java.lang.String getDismissTitle() {
                r0 = this;
                java.lang.String r0 = r0.dismissTitle
                return r0
        }

        public final com.apple.android.music.mediaapi.models.mli.MliProgress.ReviewItems getItemsToReview() {
                r0 = this;
                com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems r0 = r0.itemsToReview
                return r0
        }

        public final java.lang.Integer getNextRefreshInSeconds() {
                r0 = this;
                java.lang.Integer r0 = r0.nextRefreshInSeconds
                return r0
        }

        public final float getProgress() {
                r0 = this;
                float r0 = r0.progress
                return r0
        }

        public final java.lang.String getSubtitle() {
                r0 = this;
                java.lang.String r0 = r0.subtitle
                return r0
        }

        public final java.lang.String getTitle() {
                r0 = this;
                java.lang.String r0 = r0.title
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B3\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R \u0010\b\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;", "", "<init>", "()V", "", "seen0", "albums", "songs", "musicVideos", "Lfk/k0;", "serializationConstructorMarker", "(IIIILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;Lek/b;Ldk/e;)V", "write$Self", "I", "getAlbums", "()I", "getSongs", "getMusicVideos", "getMusicVideos$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p044bk.h
    public static final class ReviewItems {
        public static final com.apple.android.music.mediaapi.models.mli.MliProgress.ReviewItems.Companion Companion = null;
        private final int albums;
        private final int musicVideos;
        private final int songs;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final p044bk.c<com.apple.android.music.mediaapi.models.mli.MliProgress.ReviewItems> serializer() {
                    r0 = this;
                    com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems$$serializer r0 = com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems$$serializer.INSTANCE
                    return r0
            }
        }

        static {
                com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems$Companion r0 = new com.apple.android.music.mediaapi.models.mli.MliProgress$ReviewItems$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.android.music.mediaapi.models.mli.MliProgress.ReviewItems.Companion = r0
                return
        }

        public ReviewItems() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ ReviewItems(int r2, int r3, int r4, int r5, fk.k0 r6) {
                r1 = this;
                r1.<init>()
                r6 = r2 & 1
                r0 = 0
                if (r6 != 0) goto Lb
                r1.albums = r0
                goto Ld
            Lb:
                r1.albums = r3
            Ld:
                r3 = r2 & 2
                if (r3 != 0) goto L14
                r1.songs = r0
                goto L16
            L14:
                r1.songs = r4
            L16:
                r2 = r2 & 4
                if (r2 != 0) goto L1d
                r1.musicVideos = r0
                return
            L1d:
                r1.musicVideos = r5
                return
        }

        public static /* synthetic */ void getMusicVideos$annotations() {
                return
        }

        public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.mli.MliProgress.ReviewItems r2, ek.b r3, p088dk.e r4) {
                boolean r0 = r3.u0(r4)
                if (r0 == 0) goto L7
                goto Lb
            L7:
                int r0 = r2.albums
                if (r0 == 0) goto L11
            Lb:
                int r0 = r2.albums
                r1 = 0
                r3.Y(r1, r0, r4)
            L11:
                boolean r0 = r3.u0(r4)
                if (r0 == 0) goto L18
                goto L1c
            L18:
                int r0 = r2.songs
                if (r0 == 0) goto L22
            L1c:
                int r0 = r2.songs
                r1 = 1
                r3.Y(r1, r0, r4)
            L22:
                boolean r0 = r3.u0(r4)
                if (r0 == 0) goto L29
                goto L2d
            L29:
                int r0 = r2.musicVideos
                if (r0 == 0) goto L33
            L2d:
                int r2 = r2.musicVideos
                r0 = 2
                r3.Y(r0, r2, r4)
            L33:
                return
        }

        public final int getAlbums() {
                r0 = this;
                int r0 = r0.albums
                return r0
        }

        public final int getMusicVideos() {
                r0 = this;
                int r0 = r0.musicVideos
                return r0
        }

        public final int getSongs() {
                r0 = this;
                int r0 = r0.songs
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.mli.MliProgress$Companion r0 = new com.apple.android.music.mediaapi.models.mli.MliProgress$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.mli.MliProgress.Companion = r0
            fk.i0 r0 = new fk.i0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.mediaapi.models.Error> r3 = com.apple.android.music.mediaapi.models.Error.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.mediaapi.models.Error$$serializer r3 = com.apple.android.music.mediaapi.models.Error$$serializer.INSTANCE
            r0.<init>(r2, r3)
            r2 = 2
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r1 = 1
            r2[r1] = r0
            com.apple.android.music.mediaapi.models.mli.MliProgress.$childSerializers = r2
            return
    }

    public MliProgress() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ MliProgress(int r2, com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult r3, com.apple.android.music.mediaapi.models.Error[] r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.results = r0
            goto Ld
        Lb:
            r1.results = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.errors = r0
            return
        L14:
            r1.errors = r4
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.mli.MliProgress.$childSerializers
            return r0
    }

    public static /* synthetic */ void getErrors$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.mli.MliProgress r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.mli.MliProgress.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult r1 = r4.results
            if (r1 == 0) goto L15
        Ld:
            com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$$serializer r1 = com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult r2 = r4.results
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            com.apple.android.music.mediaapi.models.Error[] r1 = r4.errors
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r0 = r0[r1]
            com.apple.android.music.mediaapi.models.Error[] r4 = r4.errors
            r5.Z(r6, r1, r0, r4)
        L28:
            return
    }

    public final com.apple.android.music.mediaapi.models.Error[] getErrors() {
            r0 = this;
            com.apple.android.music.mediaapi.models.Error[] r0 = r0.errors
            return r0
    }

    public final com.apple.android.music.mediaapi.models.mli.MliProgress.MliProgressResult getResults() {
            r0 = this;
            com.apple.android.music.mediaapi.models.mli.MliProgress$MliProgressResult r0 = r0.results
            return r0
    }

    public final void setErrors(com.apple.android.music.mediaapi.models.Error[] r1) {
            r0 = this;
            r0.errors = r1
            return
    }
}
