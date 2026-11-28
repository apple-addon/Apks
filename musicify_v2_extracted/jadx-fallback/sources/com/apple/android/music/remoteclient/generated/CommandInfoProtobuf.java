package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class CommandInfoProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder {
    public static final int ACTIVE_FIELD_NUMBER = 3;
    public static final int CANSCRUB_FIELD_NUMBER = 16;
    public static final int COMMAND_FIELD_NUMBER = 1;
    public static final int CURRENTPLAYBACKSESSIONTYPES_FIELD_NUMBER = 24;
    public static final int CURRENTQUEUEENDACTION_FIELD_NUMBER = 26;
    private static final com.apple.android.music.remoteclient.generated.CommandInfoProtobuf DEFAULT_INSTANCE = null;
    public static final int DISABLEDREASON_FIELD_NUMBER = 28;
    public static final int ENABLED_FIELD_NUMBER = 2;
    public static final int LOCALIZEDSHORTTITLE_FIELD_NUMBER = 9;
    public static final int LOCALIZEDTITLE_FIELD_NUMBER = 5;
    public static final int MAXIMUMRATING_FIELD_NUMBER = 7;
    public static final int MINIMUMRATING_FIELD_NUMBER = 6;
    public static final int NUMAVAILABLESKIPS_FIELD_NUMBER = 14;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> PARSER = null;
    public static final int PLAYBACKSESSIONIDENTIFIER_FIELD_NUMBER = 25;
    public static final int PREFERREDINTERVAL_FIELD_NUMBER = 4;
    public static final int PREFERREDPLAYBACKRATE_FIELD_NUMBER = 22;
    public static final int PRESENTATIONSTYLE_FIELD_NUMBER = 12;
    public static final int PROACTIVECOMMANDOPTIONS_FIELD_NUMBER = 30;
    public static final int REPEATMODE_FIELD_NUMBER = 10;
    public static final int SHUFFLEMODE_FIELD_NUMBER = 11;
    public static final int SKIPFREQUENCY_FIELD_NUMBER = 15;
    public static final int SKIPINTERVAL_FIELD_NUMBER = 13;
    public static final int SLEEPTIMERFIREDATE_FIELD_NUMBER = 39;
    public static final int SLEEPTIMERSTOPMODE_FIELD_NUMBER = 38;
    public static final int SLEEPTIMERTIME_FIELD_NUMBER = 36;
    public static final int SUPPORTEDCUSTOMQUEUEIDENTIFIER_FIELD_NUMBER = 18;
    public static final int SUPPORTEDINSERTIONPOSITIONS_FIELD_NUMBER = 19;
    public static final int SUPPORTEDPLAYBACKQUEUETYPES_FIELD_NUMBER = 17;
    public static final int SUPPORTEDPLAYBACKSESSIONIDENTIFIERS_FIELD_NUMBER = 29;
    public static final int SUPPORTEDPLAYBACKSESSIONTYPES_FIELD_NUMBER = 23;
    public static final int SUPPORTEDQUEUEENDACTIONS_FIELD_NUMBER = 27;
    public static final int SUPPORTEDRATE_FIELD_NUMBER = 8;
    public static final int TAILINSERTIONCONTENTITEMID_FIELD_NUMBER = 40;
    public static final int UPNEXTITEMCOUNT_FIELD_NUMBER = 21;
    public static final int VOCALSCONTROLACTIVE_FIELD_NUMBER = 31;
    public static final int VOCALSCONTROLCONTINUOUS_FIELD_NUMBER = 35;
    public static final int VOCALSCONTROLLEVEL_FIELD_NUMBER = 32;
    public static final int VOCALSCONTROLMAXLEVEL_FIELD_NUMBER = 33;
    public static final int VOCALSCONTROLMINLEVEL_FIELD_NUMBER = 34;
    private static final long serialVersionUID = 0;
    private static final com.google.protobuf.K.h.a<java.lang.Integer, com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf> supportedQueueEndActions_converter_ = null;
    private boolean active_;
    private int bitField0_;
    private int canScrub_;
    private int command_;
    private com.google.protobuf.Q currentPlaybackSessionTypes_;
    private int currentQueueEndAction_;
    private int disabledReason_;
    private boolean enabled_;
    private volatile java.lang.Object localizedShortTitle_;
    private volatile java.lang.Object localizedTitle_;
    private float maximumRating_;
    private byte memoizedIsInitialized;
    private float minimumRating_;
    private int numAvailableSkips_;
    private volatile java.lang.Object playbackSessionIdentifier_;
    private com.google.protobuf.K.b preferredInterval_;
    private float preferredPlaybackRate_;
    private int presentationStyle_;
    private com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf proactiveCommandOptions_;
    private int repeatMode_;
    private int shuffleMode_;
    private int skipFrequency_;
    private int skipInterval_;
    private double sleepTimerFireDate_;
    private int sleepTimerStopMode_;
    private double sleepTimerTime_;
    private com.google.protobuf.Q supportedCustomQueueIdentifier_;
    private com.google.protobuf.K.g supportedInsertionPositions_;
    private com.google.protobuf.K.g supportedPlaybackQueueTypes_;
    private java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> supportedPlaybackSessionIdentifiers_;
    private com.google.protobuf.Q supportedPlaybackSessionTypes_;
    private java.util.List<java.lang.Integer> supportedQueueEndActions_;
    private com.google.protobuf.K.f supportedRate_;
    private volatile java.lang.Object tailInsertionContentItemID_;
    private int upNextItemCount_;
    private boolean vocalsControlActive_;
    private boolean vocalsControlContinuous_;
    private float vocalsControlLevel_;
    private float vocalsControlMaxLevel_;
    private float vocalsControlMinLevel_;



    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder {
        private boolean active_;
        private int bitField0_;
        private int bitField1_;
        private int canScrub_;
        private int command_;
        private com.google.protobuf.Q currentPlaybackSessionTypes_;
        private int currentQueueEndAction_;
        private int disabledReason_;
        private boolean enabled_;
        private java.lang.Object localizedShortTitle_;
        private java.lang.Object localizedTitle_;
        private float maximumRating_;
        private float minimumRating_;
        private int numAvailableSkips_;
        private java.lang.Object playbackSessionIdentifier_;
        private com.google.protobuf.K.b preferredInterval_;
        private float preferredPlaybackRate_;
        private int presentationStyle_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder, com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder> proactiveCommandOptionsBuilder_;
        private com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf proactiveCommandOptions_;
        private int repeatMode_;
        private int shuffleMode_;
        private int skipFrequency_;
        private int skipInterval_;
        private double sleepTimerFireDate_;
        private int sleepTimerStopMode_;
        private double sleepTimerTime_;
        private com.google.protobuf.Q supportedCustomQueueIdentifier_;
        private com.google.protobuf.K.g supportedInsertionPositions_;
        private com.google.protobuf.K.g supportedPlaybackQueueTypes_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> supportedPlaybackSessionIdentifiersBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> supportedPlaybackSessionIdentifiers_;
        private com.google.protobuf.Q supportedPlaybackSessionTypes_;
        private java.util.List<java.lang.Integer> supportedQueueEndActions_;
        private com.google.protobuf.K.f supportedRate_;
        private java.lang.Object tailInsertionContentItemID_;
        private int upNextItemCount_;
        private boolean vocalsControlActive_;
        private boolean vocalsControlContinuous_;
        private float vocalsControlLevel_;
        private float vocalsControlMaxLevel_;
        private float vocalsControlMinLevel_;

        private Builder() {
                r4 = this;
                r4.<init>()
                r0 = 0
                r4.command_ = r0
                com.google.protobuf.K$b r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$600()
                r4.preferredInterval_ = r1
                java.lang.String r1 = ""
                r4.localizedTitle_ = r1
                r4.localizedShortTitle_ = r1
                com.google.protobuf.K$f r2 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$900()
                r4.supportedRate_ = r2
                r4.repeatMode_ = r0
                r4.shuffleMode_ = r0
                com.google.protobuf.K$g r2 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$1200()
                r4.supportedPlaybackQueueTypes_ = r2
                com.google.protobuf.P r2 = com.google.protobuf.P.f55801c
                r4.supportedCustomQueueIdentifier_ = r2
                com.google.protobuf.K$g r3 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$1500()
                r4.supportedInsertionPositions_ = r3
                r4.supportedPlaybackSessionTypes_ = r2
                r4.currentPlaybackSessionTypes_ = r2
                r4.playbackSessionIdentifier_ = r1
                r4.currentQueueEndAction_ = r0
                java.util.List r2 = java.util.Collections.EMPTY_LIST
                r4.supportedQueueEndActions_ = r2
                r4.disabledReason_ = r0
                r4.supportedPlaybackSessionIdentifiers_ = r2
                r4.sleepTimerStopMode_ = r0
                r4.tailInsertionContentItemID_ = r1
                r4.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private Builder(com.google.protobuf.I.c r4) {
                r3 = this;
                r3.<init>(r4)
                r4 = 0
                r3.command_ = r4
                com.google.protobuf.K$b r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$600()
                r3.preferredInterval_ = r0
                java.lang.String r0 = ""
                r3.localizedTitle_ = r0
                r3.localizedShortTitle_ = r0
                com.google.protobuf.K$f r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$900()
                r3.supportedRate_ = r1
                r3.repeatMode_ = r4
                r3.shuffleMode_ = r4
                com.google.protobuf.K$g r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$1200()
                r3.supportedPlaybackQueueTypes_ = r1
                com.google.protobuf.P r1 = com.google.protobuf.P.f55801c
                r3.supportedCustomQueueIdentifier_ = r1
                com.google.protobuf.K$g r2 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$1500()
                r3.supportedInsertionPositions_ = r2
                r3.supportedPlaybackSessionTypes_ = r1
                r3.currentPlaybackSessionTypes_ = r1
                r3.playbackSessionIdentifier_ = r0
                r3.currentQueueEndAction_ = r4
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r3.supportedQueueEndActions_ = r1
                r3.disabledReason_ = r4
                r3.supportedPlaybackSessionIdentifiers_ = r1
                r3.sleepTimerStopMode_ = r4
                r3.tailInsertionContentItemID_ = r0
                r3.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r7) {
                r6 = this;
                int r0 = r6.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r6.command_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.r(r1, r7)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                boolean r2 = r6.enabled_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.v(r7, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                boolean r2 = r6.active_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.o(r7, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 16
                if (r2 == 0) goto L2f
                java.lang.Object r2 = r6.localizedTitle_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.x(r7, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 32
                if (r2 == 0) goto L3a
                java.lang.Object r2 = r6.localizedShortTitle_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.w(r7, r2)
                r1 = r1 | 16
            L3a:
                r2 = r0 & 64
                if (r2 == 0) goto L45
                float r2 = r6.minimumRating_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.z(r7, r2)
                r1 = r1 | 32
            L45:
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L50
                float r2 = r6.maximumRating_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.y(r7, r2)
                r1 = r1 | 64
            L50:
                r2 = r0 & 512(0x200, float:7.17E-43)
                if (r2 == 0) goto L5b
                int r2 = r6.repeatMode_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.G(r2, r7)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L5b:
                r2 = r0 & 1024(0x400, float:1.435E-42)
                if (r2 == 0) goto L66
                int r2 = r6.shuffleMode_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.H(r2, r7)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L66:
                r2 = r0 & 2048(0x800, float:2.87E-42)
                if (r2 == 0) goto L71
                int r2 = r6.presentationStyle_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.E(r2, r7)
                r1 = r1 | 512(0x200, float:7.17E-43)
            L71:
                r2 = r0 & 4096(0x1000, float:5.74E-42)
                if (r2 == 0) goto L7c
                int r2 = r6.skipInterval_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.J(r2, r7)
                r1 = r1 | 1024(0x400, float:1.435E-42)
            L7c:
                r2 = r0 & 8192(0x2000, float:1.148E-41)
                if (r2 == 0) goto L87
                int r2 = r6.numAvailableSkips_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.A(r2, r7)
                r1 = r1 | 2048(0x800, float:2.87E-42)
            L87:
                r2 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r2 == 0) goto L92
                int r2 = r6.skipFrequency_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.I(r2, r7)
                r1 = r1 | 4096(0x1000, float:5.74E-42)
            L92:
                r2 = 32768(0x8000, float:4.5918E-41)
                r3 = r0 & r2
                if (r3 == 0) goto La0
                int r3 = r6.canScrub_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.q(r3, r7)
                r1 = r1 | 8192(0x2000, float:1.148E-41)
            La0:
                r3 = 524288(0x80000, float:7.34684E-40)
                r4 = r0 & r3
                if (r4 == 0) goto Lad
                int r4 = r6.upNextItemCount_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.V(r4, r7)
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
            Lad:
                r4 = 1048576(0x100000, float:1.469368E-39)
                r5 = r0 & r4
                if (r5 == 0) goto Lb9
                float r5 = r6.preferredPlaybackRate_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.D(r7, r5)
                r1 = r1 | r2
            Lb9:
                r2 = 8388608(0x800000, float:1.1754944E-38)
                r2 = r2 & r0
                if (r2 == 0) goto Lc6
                java.lang.Object r2 = r6.playbackSessionIdentifier_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.B(r7, r2)
                r2 = 65536(0x10000, float:9.1835E-41)
                r1 = r1 | r2
            Lc6:
                r2 = 16777216(0x1000000, float:2.3509887E-38)
                r2 = r2 & r0
                if (r2 == 0) goto Ld3
                int r2 = r6.currentQueueEndAction_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.t(r2, r7)
                r2 = 131072(0x20000, float:1.83671E-40)
                r1 = r1 | r2
            Ld3:
                r2 = 67108864(0x4000000, float:1.5046328E-36)
                r2 = r2 & r0
                if (r2 == 0) goto Le0
                int r2 = r6.disabledReason_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.u(r2, r7)
                r2 = 262144(0x40000, float:3.67342E-40)
                r1 = r1 | r2
            Le0:
                r2 = 268435456(0x10000000, float:2.524355E-29)
                r2 = r2 & r0
                if (r2 == 0) goto Lf6
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder> r2 = r6.proactiveCommandOptionsBuilder_
                if (r2 != 0) goto Lec
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r2 = r6.proactiveCommandOptions_
                goto Lf2
            Lec:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r2 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r2
            Lf2:
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.F(r7, r2)
                r1 = r1 | r3
            Lf6:
                r2 = 536870912(0x20000000, float:1.0842022E-19)
                r2 = r2 & r0
                if (r2 == 0) goto L101
                boolean r2 = r6.vocalsControlActive_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.W(r7, r2)
                r1 = r1 | r4
            L101:
                r2 = 1073741824(0x40000000, float:2.0)
                r2 = r2 & r0
                if (r2 == 0) goto L10e
                float r2 = r6.vocalsControlLevel_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Y(r7, r2)
                r2 = 2097152(0x200000, float:2.938736E-39)
                r1 = r1 | r2
            L10e:
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r0 & r2
                if (r0 == 0) goto L11b
                float r6 = r6.vocalsControlMaxLevel_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Z(r7, r6)
                r6 = 4194304(0x400000, float:5.877472E-39)
                r1 = r1 | r6
            L11b:
                int r6 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.a(r7)
                r6 = r6 | r1
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.p(r6, r7)
                return
        }

        private void buildPartial1(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r5) {
                r4 = this;
                int r0 = r4.bitField1_
                r1 = r0 & 1
                if (r1 == 0) goto Le
                float r1 = r4.vocalsControlMinLevel_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.a0(r5, r1)
                r1 = 8388608(0x800000, float:1.1754944E-38)
                goto Lf
            Le:
                r1 = 0
            Lf:
                r2 = r0 & 2
                if (r2 == 0) goto L1b
                boolean r2 = r4.vocalsControlContinuous_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.X(r5, r2)
                r2 = 16777216(0x1000000, float:2.3509887E-38)
                r1 = r1 | r2
            L1b:
                r2 = r0 & 4
                if (r2 == 0) goto L27
                double r2 = r4.sleepTimerTime_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.M(r5, r2)
                r2 = 33554432(0x2000000, float:9.403955E-38)
                r1 = r1 | r2
            L27:
                r2 = r0 & 8
                if (r2 == 0) goto L33
                int r2 = r4.sleepTimerStopMode_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.L(r2, r5)
                r2 = 67108864(0x4000000, float:1.5046328E-36)
                r1 = r1 | r2
            L33:
                r2 = r0 & 16
                if (r2 == 0) goto L3f
                double r2 = r4.sleepTimerFireDate_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.K(r5, r2)
                r2 = 134217728(0x8000000, float:3.85186E-34)
                r1 = r1 | r2
            L3f:
                r0 = r0 & 32
                if (r0 == 0) goto L4b
                java.lang.Object r4 = r4.tailInsertionContentItemID_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.U(r5, r4)
                r4 = 268435456(0x10000000, float:2.524355E-29)
                r1 = r1 | r4
            L4b:
                int r4 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.a(r5)
                r4 = r4 | r1
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.p(r4, r5)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 8
                r2 = 0
                if (r1 == 0) goto L11
                com.google.protobuf.K$b r1 = r3.preferredInterval_
                com.google.protobuf.d r1 = (com.google.protobuf.AbstractC4882d) r1
                r1.f55848a = r2
                r0 = r0 & (-9)
                r3.bitField0_ = r0
            L11:
                com.google.protobuf.K$b r0 = r3.preferredInterval_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.C(r4, r0)
                int r0 = r3.bitField0_
                r1 = r0 & 256(0x100, float:3.59E-43)
                if (r1 == 0) goto L26
                com.google.protobuf.K$f r1 = r3.supportedRate_
                com.google.protobuf.d r1 = (com.google.protobuf.AbstractC4882d) r1
                r1.f55848a = r2
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r3.bitField0_ = r0
            L26:
                com.google.protobuf.K$f r0 = r3.supportedRate_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.T(r4, r0)
                int r0 = r3.bitField0_
                r1 = 65536(0x10000, float:9.1835E-41)
                r1 = r1 & r0
                if (r1 == 0) goto L3e
                com.google.protobuf.K$g r1 = r3.supportedPlaybackQueueTypes_
                com.google.protobuf.d r1 = (com.google.protobuf.AbstractC4882d) r1
                r1.f55848a = r2
                r1 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r1
                r3.bitField0_ = r0
            L3e:
                com.google.protobuf.K$g r0 = r3.supportedPlaybackQueueTypes_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.P(r4, r0)
                int r0 = r3.bitField0_
                r1 = 131072(0x20000, float:1.83671E-40)
                r0 = r0 & r1
                if (r0 == 0) goto L5a
                com.google.protobuf.Q r0 = r3.supportedCustomQueueIdentifier_
                com.google.protobuf.Q r0 = r0.o()
                r3.supportedCustomQueueIdentifier_ = r0
                int r0 = r3.bitField0_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r3.bitField0_ = r0
            L5a:
                com.google.protobuf.Q r0 = r3.supportedCustomQueueIdentifier_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.N(r4, r0)
                int r0 = r3.bitField0_
                r1 = 262144(0x40000, float:3.67342E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L72
                com.google.protobuf.K$g r1 = r3.supportedInsertionPositions_
                com.google.protobuf.d r1 = (com.google.protobuf.AbstractC4882d) r1
                r1.f55848a = r2
                r1 = -262145(0xfffffffffffbffff, float:NaN)
                r0 = r0 & r1
                r3.bitField0_ = r0
            L72:
                com.google.protobuf.K$g r0 = r3.supportedInsertionPositions_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.O(r4, r0)
                int r0 = r3.bitField0_
                r1 = 2097152(0x200000, float:2.938736E-39)
                r0 = r0 & r1
                if (r0 == 0) goto L8e
                com.google.protobuf.Q r0 = r3.supportedPlaybackSessionTypes_
                com.google.protobuf.Q r0 = r0.o()
                r3.supportedPlaybackSessionTypes_ = r0
                int r0 = r3.bitField0_
                r1 = -2097153(0xffffffffffdfffff, float:NaN)
                r0 = r0 & r1
                r3.bitField0_ = r0
            L8e:
                com.google.protobuf.Q r0 = r3.supportedPlaybackSessionTypes_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.R(r4, r0)
                int r0 = r3.bitField0_
                r1 = 4194304(0x400000, float:5.877472E-39)
                r0 = r0 & r1
                if (r0 == 0) goto Laa
                com.google.protobuf.Q r0 = r3.currentPlaybackSessionTypes_
                com.google.protobuf.Q r0 = r0.o()
                r3.currentPlaybackSessionTypes_ = r0
                int r0 = r3.bitField0_
                r1 = -4194305(0xffffffffffbfffff, float:NaN)
                r0 = r0 & r1
                r3.bitField0_ = r0
            Laa:
                com.google.protobuf.Q r0 = r3.currentPlaybackSessionTypes_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.s(r4, r0)
                int r0 = r3.bitField0_
                r1 = 33554432(0x2000000, float:9.403955E-38)
                r0 = r0 & r1
                if (r0 == 0) goto Lc6
                java.util.List<java.lang.Integer> r0 = r3.supportedQueueEndActions_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r3.supportedQueueEndActions_ = r0
                int r0 = r3.bitField0_
                r1 = -33554433(0xfffffffffdffffff, float:-4.2535293E37)
                r0 = r0 & r1
                r3.bitField0_ = r0
            Lc6:
                java.util.List<java.lang.Integer> r0 = r3.supportedQueueEndActions_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.S(r4, r0)
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r3.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto Lec
                int r0 = r3.bitField0_
                r1 = 134217728(0x8000000, float:3.85186E-34)
                r0 = r0 & r1
                if (r0 == 0) goto Le6
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r3.supportedPlaybackSessionIdentifiers_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r3.supportedPlaybackSessionIdentifiers_ = r0
                int r0 = r3.bitField0_
                r1 = -134217729(0xfffffffff7ffffff, float:-1.0384593E34)
                r0 = r0 & r1
                r3.bitField0_ = r0
            Le6:
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r3 = r3.supportedPlaybackSessionIdentifiers_
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Q(r4, r3)
                return
            Lec:
                java.util.List r3 = r0.g()
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Q(r4, r3)
                return
        }

        private void ensureCurrentPlaybackSessionTypesIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 4194304(0x400000, float:5.877472E-39)
                r0 = r0 & r1
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r2 = r3.currentPlaybackSessionTypes_
                r0.<init>(r2)
                r3.currentPlaybackSessionTypes_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L15:
                return
        }

        private void ensurePreferredIntervalIsMutable() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 8
                if (r0 != 0) goto L14
                com.google.protobuf.K$b r0 = r1.preferredInterval_
                com.google.protobuf.K$b r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$700(r0)
                r1.preferredInterval_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 8
                r1.bitField0_ = r0
            L14:
                return
        }

        private void ensureSupportedCustomQueueIdentifierIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 131072(0x20000, float:1.83671E-40)
                r0 = r0 & r1
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r2 = r3.supportedCustomQueueIdentifier_
                r0.<init>(r2)
                r3.supportedCustomQueueIdentifier_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L15:
                return
        }

        private void ensureSupportedInsertionPositionsIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 262144(0x40000, float:3.67342E-40)
                r0 = r0 & r1
                if (r0 != 0) goto L14
                com.google.protobuf.K$g r0 = r2.supportedInsertionPositions_
                com.google.protobuf.K$g r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$1600(r0)
                r2.supportedInsertionPositions_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | r1
                r2.bitField0_ = r0
            L14:
                return
        }

        private void ensureSupportedPlaybackQueueTypesIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 65536(0x10000, float:9.1835E-41)
                r0 = r0 & r1
                if (r0 != 0) goto L14
                com.google.protobuf.K$g r0 = r2.supportedPlaybackQueueTypes_
                com.google.protobuf.K$g r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$1300(r0)
                r2.supportedPlaybackQueueTypes_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | r1
                r2.bitField0_ = r0
            L14:
                return
        }

        private void ensureSupportedPlaybackSessionIdentifiersIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 134217728(0x8000000, float:3.85186E-34)
                r0 = r0 & r1
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r2 = r3.supportedPlaybackSessionIdentifiers_
                r0.<init>(r2)
                r3.supportedPlaybackSessionIdentifiers_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L15:
                return
        }

        private void ensureSupportedPlaybackSessionTypesIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 2097152(0x200000, float:2.938736E-39)
                r0 = r0 & r1
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r2 = r3.supportedPlaybackSessionTypes_
                r0.<init>(r2)
                r3.supportedPlaybackSessionTypes_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L15:
                return
        }

        private void ensureSupportedQueueEndActionsIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 33554432(0x2000000, float:9.403955E-38)
                r0 = r0 & r1
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<java.lang.Integer> r2 = r3.supportedQueueEndActions_
                r0.<init>(r2)
                r3.supportedQueueEndActions_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L15:
                return
        }

        private void ensureSupportedRateIsMutable() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 != 0) goto L14
                com.google.protobuf.K$f r0 = r1.supportedRate_
                com.google.protobuf.K$f r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$1000(r0)
                r1.supportedRate_ = r0
                int r0 = r1.bitField0_
                r0 = r0 | 256(0x100, float:3.59E-43)
                r1.bitField0_ = r0
            L14:
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRCommandInfoProto.internal_static_CommandInfoProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder, com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder> getProactiveCommandOptionsFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder> r0 = r4.proactiveCommandOptionsBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = r4.getProactiveCommandOptions()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.proactiveCommandOptionsBuilder_ = r0
                r0 = 0
                r4.proactiveCommandOptions_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder> r4 = r4.proactiveCommandOptionsBuilder_
                return r4
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> getSupportedPlaybackSessionIdentifiersFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r5.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto L22
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r1 = r5.supportedPlaybackSessionIdentifiers_
                int r2 = r5.bitField0_
                r3 = 134217728(0x8000000, float:3.85186E-34)
                r2 = r2 & r3
                if (r2 == 0) goto L11
                r2 = 1
                goto L12
            L11:
                r2 = 0
            L12:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.supportedPlaybackSessionIdentifiersBuilder_ = r0
                r0 = 0
                r5.supportedPlaybackSessionIdentifiers_ = r0
            L22:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r5 = r5.supportedPlaybackSessionIdentifiersBuilder_
                return r5
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$000()
                if (r0 == 0) goto Lc
                r1.getSupportedPlaybackSessionIdentifiersFieldBuilder()
                r1.getProactiveCommandOptionsFieldBuilder()
            Lc:
                return
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addAllCurrentPlaybackSessionTypes(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureCurrentPlaybackSessionTypesIsMutable()
                com.google.protobuf.Q r0 = r1.currentPlaybackSessionTypes_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addAllPreferredInterval(java.lang.Iterable<? extends java.lang.Double> r2) {
                r1 = this;
                r1.ensurePreferredIntervalIsMutable()
                com.google.protobuf.K$b r0 = r1.preferredInterval_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addAllSupportedCustomQueueIdentifier(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureSupportedCustomQueueIdentifierIsMutable()
                com.google.protobuf.Q r0 = r1.supportedCustomQueueIdentifier_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addAllSupportedInsertionPositions(java.lang.Iterable<? extends java.lang.Integer> r2) {
                r1 = this;
                r1.ensureSupportedInsertionPositionsIsMutable()
                com.google.protobuf.K$g r0 = r1.supportedInsertionPositions_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addAllSupportedPlaybackQueueTypes(java.lang.Iterable<? extends java.lang.Integer> r2) {
                r1 = this;
                r1.ensureSupportedPlaybackQueueTypesIsMutable()
                com.google.protobuf.K$g r0 = r1.supportedPlaybackQueueTypes_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addAllSupportedPlaybackSessionIdentifiers(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto L10
                r1.ensureSupportedPlaybackSessionIdentifiersIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r1.supportedPlaybackSessionIdentifiers_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addAllSupportedPlaybackSessionTypes(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureSupportedPlaybackSessionTypesIsMutable()
                com.google.protobuf.Q r0 = r1.supportedPlaybackSessionTypes_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addAllSupportedQueueEndActions(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf> r3) {
                r2 = this;
                r2.ensureSupportedQueueEndActionsIsMutable()
                java.util.Iterator r3 = r3.iterator()
            L7:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L21
                java.lang.Object r0 = r3.next()
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r0 = (com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf) r0
                java.util.List<java.lang.Integer> r1 = r2.supportedQueueEndActions_
                int r0 = r0.getNumber()
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                r1.add(r0)
                goto L7
            L21:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addAllSupportedRate(java.lang.Iterable<? extends java.lang.Float> r2) {
                r1 = this;
                r1.ensureSupportedRateIsMutable()
                com.google.protobuf.K$f r0 = r1.supportedRate_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addCurrentPlaybackSessionTypes(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureCurrentPlaybackSessionTypesIsMutable()
                com.google.protobuf.Q r0 = r1.currentPlaybackSessionTypes_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addCurrentPlaybackSessionTypesBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureCurrentPlaybackSessionTypesIsMutable()
                com.google.protobuf.Q r0 = r1.currentPlaybackSessionTypes_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addPreferredInterval(double r2) {
                r1 = this;
                r1.ensurePreferredIntervalIsMutable()
                com.google.protobuf.K$b r0 = r1.preferredInterval_
                com.google.protobuf.r r0 = (com.google.protobuf.r) r0
                r0.e(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedCustomQueueIdentifier(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureSupportedCustomQueueIdentifierIsMutable()
                com.google.protobuf.Q r0 = r1.supportedCustomQueueIdentifier_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedCustomQueueIdentifierBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureSupportedCustomQueueIdentifierIsMutable()
                com.google.protobuf.Q r0 = r1.supportedCustomQueueIdentifier_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedInsertionPositions(int r2) {
                r1 = this;
                r1.ensureSupportedInsertionPositionsIsMutable()
                com.google.protobuf.K$g r0 = r1.supportedInsertionPositions_
                com.google.protobuf.J r0 = (com.google.protobuf.J) r0
                r0.e(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedPlaybackQueueTypes(int r2) {
                r1 = this;
                r1.ensureSupportedPlaybackQueueTypesIsMutable()
                com.google.protobuf.K$g r0 = r1.supportedPlaybackQueueTypes_
                com.google.protobuf.J r0 = (com.google.protobuf.J) r0
                r0.e(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedPlaybackSessionIdentifiers(int r2, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto L14
                r1.ensureSupportedPlaybackSessionIdentifiersIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r1.supportedPlaybackSessionIdentifiers_
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedPlaybackSessionIdentifiers(int r2, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureSupportedPlaybackSessionIdentifiersIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r1.supportedPlaybackSessionIdentifiers_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedPlaybackSessionIdentifiers(com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto L14
                r1.ensureSupportedPlaybackSessionIdentifiersIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r1.supportedPlaybackSessionIdentifiers_
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedPlaybackSessionIdentifiers(com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureSupportedPlaybackSessionIdentifiersIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r1.supportedPlaybackSessionIdentifiers_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder addSupportedPlaybackSessionIdentifiersBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getSupportedPlaybackSessionIdentifiersFieldBuilder()
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder addSupportedPlaybackSessionIdentifiersBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getSupportedPlaybackSessionIdentifiersFieldBuilder()
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedPlaybackSessionTypes(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureSupportedPlaybackSessionTypesIsMutable()
                com.google.protobuf.Q r0 = r1.supportedPlaybackSessionTypes_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedPlaybackSessionTypesBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureSupportedPlaybackSessionTypesIsMutable()
                com.google.protobuf.Q r0 = r1.supportedPlaybackSessionTypes_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedQueueEndActions(com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r2) {
                r1 = this;
                r2.getClass()
                r1.ensureSupportedQueueEndActionsIsMutable()
                java.util.List<java.lang.Integer> r0 = r1.supportedQueueEndActions_
                int r2 = r2.getNumber()
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder addSupportedRate(float r2) {
                r1 = this;
                r1.ensureSupportedRateIsMutable()
                com.google.protobuf.K$f r0 = r1.supportedRate_
                com.google.protobuf.F r0 = (com.google.protobuf.F) r0
                r0.e(r2)
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = r1.buildPartial()
                boolean r0 = r1.isInitialized()
                if (r0 == 0) goto Lb
                return r1
            Lb:
                com.google.protobuf.K0 r1 = com.google.protobuf.AbstractC4876a.AbstractC0645a.newUninitializedMessageException(r1)
                throw r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = new com.apple.android.music.remoteclient.generated.CommandInfoProtobuf
                r0.<init>(r2)
                r2.buildPartialRepeatedFields(r0)
                int r1 = r2.bitField0_
                if (r1 == 0) goto Lf
                r2.buildPartial0(r0)
            Lf:
                int r1 = r2.bitField1_
                if (r1 == 0) goto L16
                r2.buildPartial1(r0)
            L16:
                r2.onBuilt()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clear() {
                r6 = this;
                super.clear()
                r0 = 0
                r6.bitField0_ = r0
                r6.bitField1_ = r0
                r6.command_ = r0
                r6.enabled_ = r0
                r6.active_ = r0
                com.google.protobuf.K$b r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$100()
                r6.preferredInterval_ = r1
                java.lang.String r1 = ""
                r6.localizedTitle_ = r1
                r6.localizedShortTitle_ = r1
                r2 = 0
                r6.minimumRating_ = r2
                r6.maximumRating_ = r2
                com.google.protobuf.K$f r3 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$200()
                r6.supportedRate_ = r3
                r6.repeatMode_ = r0
                r6.shuffleMode_ = r0
                r6.presentationStyle_ = r0
                r6.skipInterval_ = r0
                r6.numAvailableSkips_ = r0
                r6.skipFrequency_ = r0
                r6.canScrub_ = r0
                com.google.protobuf.K$g r3 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$300()
                r6.supportedPlaybackQueueTypes_ = r3
                com.google.protobuf.P r3 = com.google.protobuf.P.f55801c
                r6.supportedCustomQueueIdentifier_ = r3
                int r4 = r6.bitField0_
                r5 = -131073(0xfffffffffffdffff, float:NaN)
                r4 = r4 & r5
                r6.bitField0_ = r4
                com.google.protobuf.K$g r4 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$400()
                r6.supportedInsertionPositions_ = r4
                r6.upNextItemCount_ = r0
                r6.preferredPlaybackRate_ = r2
                r6.supportedPlaybackSessionTypes_ = r3
                int r4 = r6.bitField0_
                r6.currentPlaybackSessionTypes_ = r3
                r3 = -6291457(0xffffffffff9fffff, float:NaN)
                r3 = r3 & r4
                r6.bitField0_ = r3
                r6.playbackSessionIdentifier_ = r1
                r6.currentQueueEndAction_ = r0
                java.util.List r3 = java.util.Collections.EMPTY_LIST
                r6.supportedQueueEndActions_ = r3
                r5 = -39845889(0xfffffffffd9fffff, float:-2.6584557E37)
                r4 = r4 & r5
                r6.bitField0_ = r4
                r6.disabledReason_ = r0
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r4 = r6.supportedPlaybackSessionIdentifiersBuilder_
                r5 = 0
                if (r4 != 0) goto L73
                r6.supportedPlaybackSessionIdentifiers_ = r3
                goto L78
            L73:
                r6.supportedPlaybackSessionIdentifiers_ = r5
                r4.h()
            L78:
                int r3 = r6.bitField0_
                r4 = -134217729(0xfffffffff7ffffff, float:-1.0384593E34)
                r3 = r3 & r4
                r6.bitField0_ = r3
                r6.proactiveCommandOptions_ = r5
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder> r3 = r6.proactiveCommandOptionsBuilder_
                if (r3 == 0) goto L8a
                r3.f55632a = r5
                r6.proactiveCommandOptionsBuilder_ = r5
            L8a:
                r6.vocalsControlActive_ = r0
                r6.vocalsControlLevel_ = r2
                r6.vocalsControlMaxLevel_ = r2
                r6.vocalsControlMinLevel_ = r2
                r6.vocalsControlContinuous_ = r0
                r2 = 0
                r6.sleepTimerTime_ = r2
                r6.sleepTimerStopMode_ = r0
                r6.sleepTimerFireDate_ = r2
                r6.tailInsertionContentItemID_ = r1
                return r6
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearActive() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r0 = 0
                r1.active_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearCanScrub() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -32769(0xffffffffffff7fff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.canScrub_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearCommand() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.command_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearCurrentPlaybackSessionTypes() {
                r2 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r2.currentPlaybackSessionTypes_ = r0
                int r0 = r2.bitField0_
                r1 = -4194305(0xffffffffffbfffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearCurrentQueueEndAction() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -16777217(0xfffffffffeffffff, float:-1.7014117E38)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.currentQueueEndAction_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearDisabledReason() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -67108865(0xfffffffffbffffff, float:-2.6584558E36)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.disabledReason_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearEnabled() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r0 = 0
                r1.enabled_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearLocalizedShortTitle() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getLocalizedShortTitle()
                r1.localizedShortTitle_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearLocalizedTitle() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getLocalizedTitle()
                r1.localizedTitle_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearMaximumRating() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.maximumRating_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearMinimumRating() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                r0 = 0
                r1.minimumRating_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearNumAvailableSkips() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.numAvailableSkips_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearPlaybackSessionIdentifier() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getPlaybackSessionIdentifier()
                r2.playbackSessionIdentifier_ = r0
                int r0 = r2.bitField0_
                r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearPreferredInterval() {
                r1 = this;
                com.google.protobuf.K$b r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$800()
                r1.preferredInterval_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearPreferredPlaybackRate() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -1048577(0xffffffffffefffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.preferredPlaybackRate_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearPresentationStyle() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.presentationStyle_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearProactiveCommandOptions() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -268435457(0xffffffffefffffff, float:-1.5845632E29)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.proactiveCommandOptions_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder> r1 = r2.proactiveCommandOptionsBuilder_
                if (r1 == 0) goto L13
                r1.f55632a = r0
                r2.proactiveCommandOptionsBuilder_ = r0
            L13:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearRepeatMode() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.repeatMode_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearShuffleMode() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.shuffleMode_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearSkipFrequency() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.skipFrequency_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearSkipInterval() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-4097(0xffffffffffffefff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.skipInterval_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearSleepTimerFireDate() {
                r2 = this;
                int r0 = r2.bitField1_
                r0 = r0 & (-17)
                r2.bitField1_ = r0
                r0 = 0
                r2.sleepTimerFireDate_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearSleepTimerStopMode() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-9)
                r1.bitField1_ = r0
                r0 = 0
                r1.sleepTimerStopMode_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearSleepTimerTime() {
                r2 = this;
                int r0 = r2.bitField1_
                r0 = r0 & (-5)
                r2.bitField1_ = r0
                r0 = 0
                r2.sleepTimerTime_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearSupportedCustomQueueIdentifier() {
                r2 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r2.supportedCustomQueueIdentifier_ = r0
                int r0 = r2.bitField0_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearSupportedInsertionPositions() {
                r2 = this;
                com.google.protobuf.K$g r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$1700()
                r2.supportedInsertionPositions_ = r0
                int r0 = r2.bitField0_
                r1 = -262145(0xfffffffffffbffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearSupportedPlaybackQueueTypes() {
                r2 = this;
                com.google.protobuf.K$g r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$1400()
                r2.supportedPlaybackQueueTypes_ = r0
                int r0 = r2.bitField0_
                r1 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearSupportedPlaybackSessionIdentifiers() {
                r2 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r2.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto L14
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.supportedPlaybackSessionIdentifiers_ = r0
                int r0 = r2.bitField0_
                r1 = -134217729(0xfffffffff7ffffff, float:-1.0384593E34)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
            L14:
                r0.h()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearSupportedPlaybackSessionTypes() {
                r2 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r2.supportedPlaybackSessionTypes_ = r0
                int r0 = r2.bitField0_
                r1 = -2097153(0xffffffffffdfffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearSupportedQueueEndActions() {
                r2 = this;
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.supportedQueueEndActions_ = r0
                int r0 = r2.bitField0_
                r1 = -33554433(0xfffffffffdffffff, float:-4.2535293E37)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearSupportedRate() {
                r1 = this;
                com.google.protobuf.K$f r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$1100()
                r1.supportedRate_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearTailInsertionContentItemID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getTailInsertionContentItemID()
                r1.tailInsertionContentItemID_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-33)
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearUpNextItemCount() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -524289(0xfffffffffff7ffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.upNextItemCount_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearVocalsControlActive() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -536870913(0xffffffffdfffffff, float:-3.6893486E19)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.vocalsControlActive_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearVocalsControlContinuous() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-3)
                r1.bitField1_ = r0
                r0 = 0
                r1.vocalsControlContinuous_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearVocalsControlLevel() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -1073741825(0xffffffffbfffffff, float:-1.9999999)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.vocalsControlLevel_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearVocalsControlMaxLevel() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 2147483647(0x7fffffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.vocalsControlMaxLevel_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clearVocalsControlMinLevel() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-2)
                r1.bitField1_ = r0
                r0 = 0
                r1.vocalsControlMinLevel_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean getActive() {
                r0 = this;
                boolean r0 = r0.active_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getCanScrub() {
                r0 = this;
                int r0 = r0.canScrub_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.CommandProtobuf getCommand() {
                r0 = this;
                int r0 = r0.command_
                com.apple.android.music.remoteclient.generated.CommandProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.CommandProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.lang.String getCurrentPlaybackSessionTypes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.currentPlaybackSessionTypes_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getCurrentPlaybackSessionTypesBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.currentPlaybackSessionTypes_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getCurrentPlaybackSessionTypesCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.currentPlaybackSessionTypes_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.google.protobuf.w0 getCurrentPlaybackSessionTypesList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.currentPlaybackSessionTypes_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getCurrentPlaybackSessionTypesList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getCurrentPlaybackSessionTypesList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf getCurrentQueueEndAction() {
                r0 = this;
                int r0 = r0.currentQueueEndAction_
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r0 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r0 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.Clear
            La:
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRCommandInfoProto.internal_static_CommandInfoProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf getDisabledReason() {
                r0 = this;
                int r0 = r0.disabledReason_
                com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf r0 = com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf r0 = com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf.Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean getEnabled() {
                r0 = this;
                boolean r0 = r0.enabled_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.lang.String getLocalizedShortTitle() {
                r2 = this;
                java.lang.Object r0 = r2.localizedShortTitle_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.localizedShortTitle_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getLocalizedShortTitleBytes() {
                r2 = this;
                java.lang.Object r0 = r2.localizedShortTitle_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.localizedShortTitle_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.lang.String getLocalizedTitle() {
                r2 = this;
                java.lang.Object r0 = r2.localizedTitle_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.localizedTitle_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getLocalizedTitleBytes() {
                r2 = this;
                java.lang.Object r0 = r2.localizedTitle_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.localizedTitle_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getMaximumRating() {
                r0 = this;
                float r0 = r0.maximumRating_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getMinimumRating() {
                r0 = this;
                float r0 = r0.minimumRating_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getNumAvailableSkips() {
                r0 = this;
                int r0 = r0.numAvailableSkips_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.lang.String getPlaybackSessionIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.playbackSessionIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.playbackSessionIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackSessionIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playbackSessionIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playbackSessionIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public double getPreferredInterval(int r1) {
                r0 = this;
                com.google.protobuf.K$b r0 = r0.preferredInterval_
                com.google.protobuf.r r0 = (com.google.protobuf.r) r0
                r0.f(r1)
                double[] r0 = r0.f56453b
                r0 = r0[r1]
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getPreferredIntervalCount() {
                r0 = this;
                com.google.protobuf.K$b r0 = r0.preferredInterval_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.util.List<java.lang.Double> getPreferredIntervalList() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto Ld
                com.google.protobuf.K$b r1 = r1.preferredInterval_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Ld:
                com.google.protobuf.K$b r1 = r1.preferredInterval_
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getPreferredPlaybackRate() {
                r0 = this;
                float r0 = r0.preferredPlaybackRate_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getPresentationStyle() {
                r0 = this;
                int r0 = r0.presentationStyle_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf getProactiveCommandOptions() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder> r0 = r1.proactiveCommandOptionsBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = r1.proactiveCommandOptions_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder getProactiveCommandOptionsBuilder() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 268435456(0x10000000, float:2.524355E-29)
                r0 = r0 | r1
                r2.bitField0_ = r0
                r2.onChanged()
                com.google.protobuf.C0 r2 = r2.getProactiveCommandOptionsFieldBuilder()
                com.google.protobuf.a$a r2 = r2.d()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r2 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder) r2
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder getProactiveCommandOptionsOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder> r0 = r1.proactiveCommandOptionsBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = r1.proactiveCommandOptions_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RepeatModeProtobuf getRepeatMode() {
                r0 = this;
                int r0 = r0.repeatMode_
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf getShuffleMode() {
                r0 = this;
                int r0 = r0.shuffleMode_
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSkipFrequency() {
                r0 = this;
                int r0 = r0.skipFrequency_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSkipInterval() {
                r0 = this;
                int r0 = r0.skipInterval_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public double getSleepTimerFireDate() {
                r2 = this;
                double r0 = r2.sleepTimerFireDate_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf getSleepTimerStopMode() {
                r0 = this;
                int r0 = r0.sleepTimerStopMode_
                com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_Off
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public double getSleepTimerTime() {
                r2 = this;
                double r0 = r2.sleepTimerTime_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.lang.String getSupportedCustomQueueIdentifier(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.supportedCustomQueueIdentifier_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSupportedCustomQueueIdentifierBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.supportedCustomQueueIdentifier_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedCustomQueueIdentifierCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.supportedCustomQueueIdentifier_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.google.protobuf.w0 getSupportedCustomQueueIdentifierList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.supportedCustomQueueIdentifier_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getSupportedCustomQueueIdentifierList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getSupportedCustomQueueIdentifierList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedInsertionPositions(int r1) {
                r0 = this;
                com.google.protobuf.K$g r0 = r0.supportedInsertionPositions_
                com.google.protobuf.J r0 = (com.google.protobuf.J) r0
                int r0 = r0.g(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedInsertionPositionsCount() {
                r0 = this;
                com.google.protobuf.K$g r0 = r0.supportedInsertionPositions_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.util.List<java.lang.Integer> getSupportedInsertionPositionsList() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 262144(0x40000, float:3.67342E-40)
                r0 = r0 & r1
                if (r0 == 0) goto Le
                com.google.protobuf.K$g r2 = r2.supportedInsertionPositions_
                java.util.List r2 = java.util.Collections.unmodifiableList(r2)
                return r2
            Le:
                com.google.protobuf.K$g r2 = r2.supportedInsertionPositions_
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedPlaybackQueueTypes(int r1) {
                r0 = this;
                com.google.protobuf.K$g r0 = r0.supportedPlaybackQueueTypes_
                com.google.protobuf.J r0 = (com.google.protobuf.J) r0
                int r0 = r0.g(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedPlaybackQueueTypesCount() {
                r0 = this;
                com.google.protobuf.K$g r0 = r0.supportedPlaybackQueueTypes_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.util.List<java.lang.Integer> getSupportedPlaybackQueueTypesList() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = 65536(0x10000, float:9.1835E-41)
                r0 = r0 & r1
                if (r0 == 0) goto Le
                com.google.protobuf.K$g r2 = r2.supportedPlaybackQueueTypes_
                java.util.List r2 = java.util.Collections.unmodifiableList(r2)
                return r2
            Le:
                com.google.protobuf.K$g r2 = r2.supportedPlaybackQueueTypes_
                return r2
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo getSupportedPlaybackSessionIdentifiers(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r1 = r1.supportedPlaybackSessionIdentifiers_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder getSupportedPlaybackSessionIdentifiersBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getSupportedPlaybackSessionIdentifiersFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder r0 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder> getSupportedPlaybackSessionIdentifiersBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getSupportedPlaybackSessionIdentifiersFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedPlaybackSessionIdentifiersCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r1 = r1.supportedPlaybackSessionIdentifiers_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> getSupportedPlaybackSessionIdentifiersList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r1 = r1.supportedPlaybackSessionIdentifiers_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder getSupportedPlaybackSessionIdentifiersOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r1 = r1.supportedPlaybackSessionIdentifiers_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> getSupportedPlaybackSessionIdentifiersOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r1 = r1.supportedPlaybackSessionIdentifiers_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.lang.String getSupportedPlaybackSessionTypes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.supportedPlaybackSessionTypes_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSupportedPlaybackSessionTypesBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.supportedPlaybackSessionTypes_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedPlaybackSessionTypesCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.supportedPlaybackSessionTypes_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.google.protobuf.w0 getSupportedPlaybackSessionTypesList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.supportedPlaybackSessionTypes_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getSupportedPlaybackSessionTypesList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getSupportedPlaybackSessionTypesList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf getSupportedQueueEndActions(int r2) {
                r1 = this;
                com.google.protobuf.K$h$a r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.b0()
                java.util.List<java.lang.Integer> r1 = r1.supportedQueueEndActions_
                java.lang.Object r1 = r1.get(r2)
                java.lang.Integer r1 = (java.lang.Integer) r1
                java.lang.Object r1 = r0.convert(r1)
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedQueueEndActionsCount() {
                r0 = this;
                java.util.List<java.lang.Integer> r0 = r0.supportedQueueEndActions_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf> getSupportedQueueEndActionsList() {
                r2 = this;
                com.google.protobuf.K$h r0 = new com.google.protobuf.K$h
                java.util.List<java.lang.Integer> r2 = r2.supportedQueueEndActions_
                com.google.protobuf.K$h$a r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.b0()
                r0.<init>(r2, r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getSupportedRate(int r1) {
                r0 = this;
                com.google.protobuf.K$f r0 = r0.supportedRate_
                com.google.protobuf.F r0 = (com.google.protobuf.F) r0
                r0.f(r1)
                float[] r0 = r0.f55672b
                r0 = r0[r1]
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getSupportedRateCount() {
                r0 = this;
                com.google.protobuf.K$f r0 = r0.supportedRate_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.util.List<java.lang.Float> getSupportedRateList() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto Ld
                com.google.protobuf.K$f r1 = r1.supportedRate_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Ld:
                com.google.protobuf.K$f r1 = r1.supportedRate_
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public java.lang.String getTailInsertionContentItemID() {
                r2 = this;
                java.lang.Object r0 = r2.tailInsertionContentItemID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.tailInsertionContentItemID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getTailInsertionContentItemIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.tailInsertionContentItemID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.tailInsertionContentItemID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public int getUpNextItemCount() {
                r0 = this;
                int r0 = r0.upNextItemCount_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean getVocalsControlActive() {
                r0 = this;
                boolean r0 = r0.vocalsControlActive_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean getVocalsControlContinuous() {
                r0 = this;
                boolean r0 = r0.vocalsControlContinuous_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getVocalsControlLevel() {
                r0 = this;
                float r0 = r0.vocalsControlLevel_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getVocalsControlMaxLevel() {
                r0 = this;
                float r0 = r0.vocalsControlMaxLevel_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public float getVocalsControlMinLevel() {
                r0 = this;
                float r0 = r0.vocalsControlMinLevel_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasActive() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasCanScrub() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 & r0
                if (r1 == 0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasCommand() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1
                r1 = r1 & r0
                if (r1 == 0) goto L7
                return r0
            L7:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasCurrentQueueEndAction() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 16777216(0x1000000, float:2.3509887E-38)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasDisabledReason() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 67108864(0x4000000, float:1.5046328E-36)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasEnabled() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasLocalizedShortTitle() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasLocalizedTitle() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasMaximumRating() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasMinimumRating() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasNumAvailableSkips() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 8192(0x2000, float:1.148E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasPlaybackSessionIdentifier() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 8388608(0x800000, float:1.1754944E-38)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasPreferredPlaybackRate() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasPresentationStyle() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasProactiveCommandOptions() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 268435456(0x10000000, float:2.524355E-29)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasRepeatMode() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasShuffleMode() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasSkipFrequency() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasSkipInterval() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasSleepTimerFireDate() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 16
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasSleepTimerStopMode() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 8
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasSleepTimerTime() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 4
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasTailInsertionContentItemID() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 32
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasUpNextItemCount() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 524288(0x80000, float:7.34684E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasVocalsControlActive() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 536870912(0x20000000, float:1.0842022E-19)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasVocalsControlContinuous() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 2
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasVocalsControlLevel() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1073741824(0x40000000, float:2.0)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasVocalsControlMaxLevel() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
        public boolean hasVocalsControlMinLevel() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 1
                r1 = r1 & r0
                if (r1 == 0) goto L7
                return r0
            L7:
                r1 = 0
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRCommandInfoProto.internal_static_CommandInfoProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r1 = this;
                boolean r0 = r1.hasProactiveCommandOptions()
                if (r0 == 0) goto L12
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = r1.getProactiveCommandOptions()
                boolean r1 = r1.isInitialized()
                if (r1 != 0) goto L12
                r1 = 0
                return r1
            L12:
                r1 = 1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r4) {
                r3 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.getDefaultInstance()
                if (r4 != r0) goto L7
                return r3
            L7:
                boolean r0 = r4.hasCommand()
                if (r0 == 0) goto L14
                com.apple.android.music.remoteclient.generated.CommandProtobuf r0 = r4.getCommand()
                r3.setCommand(r0)
            L14:
                boolean r0 = r4.hasEnabled()
                if (r0 == 0) goto L21
                boolean r0 = r4.getEnabled()
                r3.setEnabled(r0)
            L21:
                boolean r0 = r4.hasActive()
                if (r0 == 0) goto L2e
                boolean r0 = r4.getActive()
                r3.setActive(r0)
            L2e:
                com.google.protobuf.K$b r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.f(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L5c
                com.google.protobuf.K$b r0 = r3.preferredInterval_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L4d
                com.google.protobuf.K$b r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.f(r4)
                r3.preferredInterval_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-9)
                r3.bitField0_ = r0
                goto L59
            L4d:
                r3.ensurePreferredIntervalIsMutable()
                com.google.protobuf.K$b r0 = r3.preferredInterval_
                com.google.protobuf.K$b r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.f(r4)
                r0.addAll(r1)
            L59:
                r3.onChanged()
            L5c:
                boolean r0 = r4.hasLocalizedTitle()
                if (r0 == 0) goto L71
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.d(r4)
                r3.localizedTitle_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 16
                r3.bitField0_ = r0
                r3.onChanged()
            L71:
                boolean r0 = r4.hasLocalizedShortTitle()
                if (r0 == 0) goto L86
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.c(r4)
                r3.localizedShortTitle_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 32
                r3.bitField0_ = r0
                r3.onChanged()
            L86:
                boolean r0 = r4.hasMinimumRating()
                if (r0 == 0) goto L93
                float r0 = r4.getMinimumRating()
                r3.setMinimumRating(r0)
            L93:
                boolean r0 = r4.hasMaximumRating()
                if (r0 == 0) goto La0
                float r0 = r4.getMaximumRating()
                r3.setMaximumRating(r0)
            La0:
                com.google.protobuf.K$f r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.m(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lce
                com.google.protobuf.K$f r0 = r3.supportedRate_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Lbf
                com.google.protobuf.K$f r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.m(r4)
                r3.supportedRate_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r3.bitField0_ = r0
                goto Lcb
            Lbf:
                r3.ensureSupportedRateIsMutable()
                com.google.protobuf.K$f r0 = r3.supportedRate_
                com.google.protobuf.K$f r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.m(r4)
                r0.addAll(r1)
            Lcb:
                r3.onChanged()
            Lce:
                boolean r0 = r4.hasRepeatMode()
                if (r0 == 0) goto Ldb
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = r4.getRepeatMode()
                r3.setRepeatMode(r0)
            Ldb:
                boolean r0 = r4.hasShuffleMode()
                if (r0 == 0) goto Le8
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = r4.getShuffleMode()
                r3.setShuffleMode(r0)
            Le8:
                boolean r0 = r4.hasPresentationStyle()
                if (r0 == 0) goto Lf5
                int r0 = r4.getPresentationStyle()
                r3.setPresentationStyle(r0)
            Lf5:
                boolean r0 = r4.hasSkipInterval()
                if (r0 == 0) goto L102
                int r0 = r4.getSkipInterval()
                r3.setSkipInterval(r0)
            L102:
                boolean r0 = r4.hasNumAvailableSkips()
                if (r0 == 0) goto L10f
                int r0 = r4.getNumAvailableSkips()
                r3.setNumAvailableSkips(r0)
            L10f:
                boolean r0 = r4.hasSkipFrequency()
                if (r0 == 0) goto L11c
                int r0 = r4.getSkipFrequency()
                r3.setSkipFrequency(r0)
            L11c:
                boolean r0 = r4.hasCanScrub()
                if (r0 == 0) goto L129
                int r0 = r4.getCanScrub()
                r3.setCanScrub(r0)
            L129:
                com.google.protobuf.K$g r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.i(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L159
                com.google.protobuf.K$g r0 = r3.supportedPlaybackQueueTypes_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L14a
                com.google.protobuf.K$g r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.i(r4)
                r3.supportedPlaybackQueueTypes_ = r0
                int r0 = r3.bitField0_
                r1 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r1
                r3.bitField0_ = r0
                goto L156
            L14a:
                r3.ensureSupportedPlaybackQueueTypesIsMutable()
                com.google.protobuf.K$g r0 = r3.supportedPlaybackQueueTypes_
                com.google.protobuf.K$g r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.i(r4)
                r0.addAll(r1)
            L156:
                r3.onChanged()
            L159:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.g(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L189
                com.google.protobuf.Q r0 = r3.supportedCustomQueueIdentifier_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L17a
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.g(r4)
                r3.supportedCustomQueueIdentifier_ = r0
                int r0 = r3.bitField0_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r3.bitField0_ = r0
                goto L186
            L17a:
                r3.ensureSupportedCustomQueueIdentifierIsMutable()
                com.google.protobuf.Q r0 = r3.supportedCustomQueueIdentifier_
                com.google.protobuf.Q r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.g(r4)
                r0.addAll(r1)
            L186:
                r3.onChanged()
            L189:
                com.google.protobuf.K$g r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.h(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L1b9
                com.google.protobuf.K$g r0 = r3.supportedInsertionPositions_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L1aa
                com.google.protobuf.K$g r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.h(r4)
                r3.supportedInsertionPositions_ = r0
                int r0 = r3.bitField0_
                r1 = -262145(0xfffffffffffbffff, float:NaN)
                r0 = r0 & r1
                r3.bitField0_ = r0
                goto L1b6
            L1aa:
                r3.ensureSupportedInsertionPositionsIsMutable()
                com.google.protobuf.K$g r0 = r3.supportedInsertionPositions_
                com.google.protobuf.K$g r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.h(r4)
                r0.addAll(r1)
            L1b6:
                r3.onChanged()
            L1b9:
                boolean r0 = r4.hasUpNextItemCount()
                if (r0 == 0) goto L1c6
                int r0 = r4.getUpNextItemCount()
                r3.setUpNextItemCount(r0)
            L1c6:
                boolean r0 = r4.hasPreferredPlaybackRate()
                if (r0 == 0) goto L1d3
                float r0 = r4.getPreferredPlaybackRate()
                r3.setPreferredPlaybackRate(r0)
            L1d3:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.k(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L203
                com.google.protobuf.Q r0 = r3.supportedPlaybackSessionTypes_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L1f4
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.k(r4)
                r3.supportedPlaybackSessionTypes_ = r0
                int r0 = r3.bitField0_
                r1 = -2097153(0xffffffffffdfffff, float:NaN)
                r0 = r0 & r1
                r3.bitField0_ = r0
                goto L200
            L1f4:
                r3.ensureSupportedPlaybackSessionTypesIsMutable()
                com.google.protobuf.Q r0 = r3.supportedPlaybackSessionTypes_
                com.google.protobuf.Q r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.k(r4)
                r0.addAll(r1)
            L200:
                r3.onChanged()
            L203:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.b(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L233
                com.google.protobuf.Q r0 = r3.currentPlaybackSessionTypes_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L224
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.b(r4)
                r3.currentPlaybackSessionTypes_ = r0
                int r0 = r3.bitField0_
                r1 = -4194305(0xffffffffffbfffff, float:NaN)
                r0 = r0 & r1
                r3.bitField0_ = r0
                goto L230
            L224:
                r3.ensureCurrentPlaybackSessionTypesIsMutable()
                com.google.protobuf.Q r0 = r3.currentPlaybackSessionTypes_
                com.google.protobuf.Q r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.b(r4)
                r0.addAll(r1)
            L230:
                r3.onChanged()
            L233:
                boolean r0 = r4.hasPlaybackSessionIdentifier()
                if (r0 == 0) goto L249
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.e(r4)
                r3.playbackSessionIdentifier_ = r0
                int r0 = r3.bitField0_
                r1 = 8388608(0x800000, float:1.1754944E-38)
                r0 = r0 | r1
                r3.bitField0_ = r0
                r3.onChanged()
            L249:
                boolean r0 = r4.hasCurrentQueueEndAction()
                if (r0 == 0) goto L256
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r0 = r4.getCurrentQueueEndAction()
                r3.setCurrentQueueEndAction(r0)
            L256:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.l(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L286
                java.util.List<java.lang.Integer> r0 = r3.supportedQueueEndActions_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L277
                java.util.List r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.l(r4)
                r3.supportedQueueEndActions_ = r0
                int r0 = r3.bitField0_
                r1 = -33554433(0xfffffffffdffffff, float:-4.2535293E37)
                r0 = r0 & r1
                r3.bitField0_ = r0
                goto L283
            L277:
                r3.ensureSupportedQueueEndActionsIsMutable()
                java.util.List<java.lang.Integer> r0 = r3.supportedQueueEndActions_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.l(r4)
                r0.addAll(r1)
            L283:
                r3.onChanged()
            L286:
                boolean r0 = r4.hasDisabledReason()
                if (r0 == 0) goto L293
                com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf r0 = r4.getDisabledReason()
                r3.setDisabledReason(r0)
            L293:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r3.supportedPlaybackSessionIdentifiersBuilder_
                r1 = -134217729(0xfffffffff7ffffff, float:-1.0384593E34)
                if (r0 != 0) goto L2c8
                java.util.List r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.j(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L304
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r3.supportedPlaybackSessionIdentifiers_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L2b8
                java.util.List r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.j(r4)
                r3.supportedPlaybackSessionIdentifiers_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & r1
                r3.bitField0_ = r0
                goto L2c4
            L2b8:
                r3.ensureSupportedPlaybackSessionIdentifiersIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r3.supportedPlaybackSessionIdentifiers_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.j(r4)
                r0.addAll(r1)
            L2c4:
                r3.onChanged()
                goto L304
            L2c8:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.j(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L304
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r3.supportedPlaybackSessionIdentifiersBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L2fb
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r3.supportedPlaybackSessionIdentifiersBuilder_
                r2 = 0
                r0.f56487a = r2
                r3.supportedPlaybackSessionIdentifiersBuilder_ = r2
                java.util.List r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.j(r4)
                r3.supportedPlaybackSessionIdentifiers_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & r1
                r3.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.access$500()
                if (r0 == 0) goto L2f8
                com.google.protobuf.z0 r2 = r3.getSupportedPlaybackSessionIdentifiersFieldBuilder()
            L2f8:
                r3.supportedPlaybackSessionIdentifiersBuilder_ = r2
                goto L304
            L2fb:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r3.supportedPlaybackSessionIdentifiersBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.j(r4)
                r0.b(r1)
            L304:
                boolean r0 = r4.hasProactiveCommandOptions()
                if (r0 == 0) goto L311
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r4.getProactiveCommandOptions()
                r3.mergeProactiveCommandOptions(r0)
            L311:
                boolean r0 = r4.hasVocalsControlActive()
                if (r0 == 0) goto L31e
                boolean r0 = r4.getVocalsControlActive()
                r3.setVocalsControlActive(r0)
            L31e:
                boolean r0 = r4.hasVocalsControlLevel()
                if (r0 == 0) goto L32b
                float r0 = r4.getVocalsControlLevel()
                r3.setVocalsControlLevel(r0)
            L32b:
                boolean r0 = r4.hasVocalsControlMaxLevel()
                if (r0 == 0) goto L338
                float r0 = r4.getVocalsControlMaxLevel()
                r3.setVocalsControlMaxLevel(r0)
            L338:
                boolean r0 = r4.hasVocalsControlMinLevel()
                if (r0 == 0) goto L345
                float r0 = r4.getVocalsControlMinLevel()
                r3.setVocalsControlMinLevel(r0)
            L345:
                boolean r0 = r4.hasVocalsControlContinuous()
                if (r0 == 0) goto L352
                boolean r0 = r4.getVocalsControlContinuous()
                r3.setVocalsControlContinuous(r0)
            L352:
                boolean r0 = r4.hasSleepTimerTime()
                if (r0 == 0) goto L35f
                double r0 = r4.getSleepTimerTime()
                r3.setSleepTimerTime(r0)
            L35f:
                boolean r0 = r4.hasSleepTimerStopMode()
                if (r0 == 0) goto L36c
                com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = r4.getSleepTimerStopMode()
                r3.setSleepTimerStopMode(r0)
            L36c:
                boolean r0 = r4.hasSleepTimerFireDate()
                if (r0 == 0) goto L379
                double r0 = r4.getSleepTimerFireDate()
                r3.setSleepTimerFireDate(r0)
            L379:
                boolean r0 = r4.hasTailInsertionContentItemID()
                if (r0 == 0) goto L38e
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.n(r4)
                r3.tailInsertionContentItemID_ = r0
                int r0 = r3.bitField1_
                r0 = r0 | 32
                r3.bitField1_ = r0
                r3.onChanged()
            L38e:
                com.google.protobuf.M0 r4 = r4.getUnknownFields()
                r3.mergeUnknownFields(r4)
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.CommandInfoProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r2 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r2
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                r5 = this;
                r7.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L368
                int r1 = r6.F()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2 = 27
                r3 = 1
                switch(r1) {
                    case 0: goto L16;
                    case 8: goto L347;
                    case 16: goto L339;
                    case 24: goto L32b;
                    case 33: goto L31b;
                    case 34: goto L2f9;
                    case 42: goto L2eb;
                    case 53: goto L2dd;
                    case 61: goto L2cf;
                    case 66: goto L2ad;
                    case 69: goto L29d;
                    case 74: goto L28f;
                    case 80: goto L274;
                    case 88: goto L259;
                    case 96: goto L24b;
                    case 104: goto L23d;
                    case 112: goto L22f;
                    case 120: goto L221;
                    case 128: goto L211;
                    case 136: goto L201;
                    case 138: goto L1df;
                    case 146: goto L1d1;
                    case 152: goto L1c1;
                    case 154: goto L19f;
                    case 168: goto L190;
                    case 181: goto L181;
                    case 186: goto L173;
                    case 194: goto L165;
                    case 202: goto L156;
                    case 208: goto L13a;
                    case 216: goto L11d;
                    case 218: goto Lef;
                    case 224: goto Ld3;
                    case 234: goto Lb8;
                    case 242: goto La4;
                    case 248: goto L95;
                    case 261: goto L86;
                    case 269: goto L77;
                    case 277: goto L6b;
                    case 280: goto L5e;
                    case 289: goto L51;
                    case 304: goto L38;
                    case 313: goto L2b;
                    case 322: goto L1e;
                    default: goto L10;
                }     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
            L10:
                boolean r1 = super.parseUnknownField(r6, r7, r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r1 != 0) goto L4
            L16:
                r0 = r3
                goto L4
            L18:
                r6 = move-exception
                goto L364
            L1b:
                r6 = move-exception
                goto L35f
            L1e:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.tailInsertionContentItemID_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField1_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 32
                r5.bitField1_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L2b:
                double r1 = r6.n()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.sleepTimerFireDate_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField1_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 16
                r5.bitField1_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L38:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r2 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.forNumber(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r2 != 0) goto L48
                r2 = 38
                r5.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L48:
                r5.sleepTimerStopMode_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField1_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 8
                r5.bitField1_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L51:
                double r1 = r6.n()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.sleepTimerTime_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField1_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 4
                r5.bitField1_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L5e:
                boolean r1 = r6.l()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.vocalsControlContinuous_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField1_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 2
                r5.bitField1_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L6b:
                float r1 = r6.r()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.vocalsControlMinLevel_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField1_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | r3
                r5.bitField1_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L77:
                float r1 = r6.r()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.vocalsControlMaxLevel_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L86:
                float r1 = r6.r()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.vocalsControlLevel_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2 = 1073741824(0x40000000, float:2.0)
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L95:
                boolean r1 = r6.l()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.vocalsControlActive_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2 = 536870912(0x20000000, float:1.0842022E-19)
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            La4:
                com.google.protobuf.C0 r1 = r5.getProactiveCommandOptionsFieldBuilder()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r6.w(r1, r7)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2 = 268435456(0x10000000, float:2.524355E-29)
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            Lb8:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r1 = com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.PARSER     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.g0 r1 = r6.v(r1, r7)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r1 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r2 = r5.supportedPlaybackSessionIdentifiersBuilder_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r2 != 0) goto Lce
                r5.ensureSupportedPlaybackSessionIdentifiersIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r2 = r5.supportedPlaybackSessionIdentifiers_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.add(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            Lce:
                r2.f(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            Ld3:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf r2 = com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf.forNumber(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r2 != 0) goto Le4
                r2 = 28
                r5.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            Le4:
                r5.disabledReason_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2 = 67108864(0x4000000, float:1.5046328E-36)
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            Lef:
                int r1 = r6.x()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r6.k(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
            Lf7:
                int r3 = r6.e()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r3 <= 0) goto L118
                int r3 = r6.o()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r4 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.forNumber(r3)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r4 != 0) goto L10b
                r5.mergeUnknownVarintField(r2, r3)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto Lf7
            L10b:
                r5.ensureSupportedQueueEndActionsIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                java.util.List<java.lang.Integer> r4 = r5.supportedQueueEndActions_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r4.add(r3)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto Lf7
            L118:
                r6.j(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L11d:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r3 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.forNumber(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r3 != 0) goto L12c
                r5.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L12c:
                r5.ensureSupportedQueueEndActionsIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                java.util.List<java.lang.Integer> r2 = r5.supportedQueueEndActions_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.add(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L13a:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r2 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.forNumber(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r2 != 0) goto L14b
                r2 = 26
                r5.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L14b:
                r5.currentQueueEndAction_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2 = 16777216(0x1000000, float:2.3509887E-38)
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L156:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.playbackSessionIdentifier_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2 = 8388608(0x800000, float:1.1754944E-38)
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L165:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.ensureCurrentPlaybackSessionTypesIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.Q r2 = r5.currentPlaybackSessionTypes_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.G(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L173:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.ensureSupportedPlaybackSessionTypesIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.Q r2 = r5.supportedPlaybackSessionTypes_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.G(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L181:
                float r1 = r6.r()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.preferredPlaybackRate_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2 = 1048576(0x100000, float:1.469368E-39)
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L190:
                int r1 = r6.t()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.upNextItemCount_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2 = 524288(0x80000, float:7.34684E-40)
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L19f:
                int r1 = r6.x()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r6.k(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.ensureSupportedInsertionPositionsIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
            L1aa:
                int r2 = r6.e()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r2 <= 0) goto L1bc
                com.google.protobuf.K$g r2 = r5.supportedInsertionPositions_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r3 = r6.t()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.J r2 = (com.google.protobuf.J) r2     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.e(r3)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L1aa
            L1bc:
                r6.j(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L1c1:
                int r1 = r6.t()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.ensureSupportedInsertionPositionsIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.K$g r2 = r5.supportedInsertionPositions_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.J r2 = (com.google.protobuf.J) r2     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.e(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L1d1:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.ensureSupportedCustomQueueIdentifierIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.Q r2 = r5.supportedCustomQueueIdentifier_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.G(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L1df:
                int r1 = r6.x()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r6.k(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.ensureSupportedPlaybackQueueTypesIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
            L1ea:
                int r2 = r6.e()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r2 <= 0) goto L1fc
                com.google.protobuf.K$g r2 = r5.supportedPlaybackQueueTypes_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r3 = r6.t()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.J r2 = (com.google.protobuf.J) r2     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.e(r3)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L1ea
            L1fc:
                r6.j(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L201:
                int r1 = r6.t()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.ensureSupportedPlaybackQueueTypesIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.K$g r2 = r5.supportedPlaybackQueueTypes_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.J r2 = (com.google.protobuf.J) r2     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.e(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L211:
                int r1 = r6.t()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.canScrub_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L221:
                int r1 = r6.t()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.skipFrequency_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L22f:
                int r1 = r6.t()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.numAvailableSkips_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L23d:
                int r1 = r6.t()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.skipInterval_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L24b:
                int r1 = r6.t()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.presentationStyle_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L259:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r2 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.forNumber(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r2 != 0) goto L26a
                r2 = 11
                r5.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L26a:
                r5.shuffleMode_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L274:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r2 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.forNumber(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r2 != 0) goto L285
                r2 = 10
                r5.mergeUnknownVarintField(r2, r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L285:
                r5.repeatMode_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 512(0x200, float:7.17E-43)
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L28f:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.localizedShortTitle_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 32
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L29d:
                float r1 = r6.r()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.ensureSupportedRateIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.K$f r2 = r5.supportedRate_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.F r2 = (com.google.protobuf.F) r2     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.e(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L2ad:
                int r1 = r6.x()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r6.k(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.ensureSupportedRateIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
            L2b8:
                int r2 = r6.e()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r2 <= 0) goto L2ca
                com.google.protobuf.K$f r2 = r5.supportedRate_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                float r3 = r6.r()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.F r2 = (com.google.protobuf.F) r2     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.e(r3)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L2b8
            L2ca:
                r6.j(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L2cf:
                float r1 = r6.r()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.maximumRating_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 128(0x80, float:1.8E-43)
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L2dd:
                float r1 = r6.r()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.minimumRating_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 64
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L2eb:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.localizedTitle_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 16
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L2f9:
                int r1 = r6.x()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r6.k(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.ensurePreferredIntervalIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
            L304:
                int r2 = r6.e()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r2 <= 0) goto L316
                com.google.protobuf.K$b r2 = r5.preferredInterval_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                double r3 = r6.n()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.r r2 = (com.google.protobuf.r) r2     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r2.e(r3)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L304
            L316:
                r6.j(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L31b:
                double r1 = r6.n()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.ensurePreferredIntervalIsMutable()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.K$b r3 = r5.preferredInterval_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.google.protobuf.r r3 = (com.google.protobuf.r) r3     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r3.e(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L32b:
                boolean r1 = r6.l()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.active_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 4
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L339:
                boolean r1 = r6.l()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r5.enabled_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | 2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L347:
                int r1 = r6.o()     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                com.apple.android.music.remoteclient.generated.CommandProtobuf r2 = com.apple.android.music.remoteclient.generated.CommandProtobuf.forNumber(r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                if (r2 != 0) goto L356
                r5.mergeUnknownVarintField(r3, r1)     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L356:
                r5.command_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                r1 = r1 | r3
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L18 com.google.protobuf.L -> L1b
                goto L4
            L35f:
                java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L18
                throw r6     // Catch: java.lang.Throwable -> L18
            L364:
                r5.onChanged()
                throw r6
            L368:
                r5.onChanged()
                return r5
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder mergeProactiveCommandOptions(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r4) {
                r3 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder> r0 = r3.proactiveCommandOptionsBuilder_
                r1 = 268435456(0x10000000, float:2.524355E-29)
                if (r0 != 0) goto L20
                int r0 = r3.bitField0_
                r0 = r0 & r1
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r3.proactiveCommandOptions_
                if (r0 == 0) goto L1d
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r2 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                if (r0 == r2) goto L1d
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r3.getProactiveCommandOptionsBuilder()
                r0.mergeFrom(r4)
                goto L23
            L1d:
                r3.proactiveCommandOptions_ = r4
                goto L23
            L20:
                r0.g(r4)
            L23:
                int r4 = r3.bitField0_
                r4 = r4 | r1
                r3.bitField0_ = r4
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder removeSupportedPlaybackSessionIdentifiers(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto L10
                r1.ensureSupportedPlaybackSessionIdentifiersIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r1.supportedPlaybackSessionIdentifiers_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setActive(boolean r1) {
                r0 = this;
                r0.active_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setCanScrub(int r2) {
                r1 = this;
                r1.canScrub_ = r2
                int r2 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setCommand(com.apple.android.music.remoteclient.generated.CommandProtobuf r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 1
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.command_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setCurrentPlaybackSessionTypes(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureCurrentPlaybackSessionTypesIsMutable()
                com.google.protobuf.Q r0 = r1.currentPlaybackSessionTypes_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setCurrentQueueEndAction(com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r3) {
                r2 = this;
                r3.getClass()
                int r0 = r2.bitField0_
                r1 = 16777216(0x1000000, float:2.3509887E-38)
                r0 = r0 | r1
                r2.bitField0_ = r0
                int r3 = r3.getNumber()
                r2.currentQueueEndAction_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setDisabledReason(com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf r3) {
                r2 = this;
                r3.getClass()
                int r0 = r2.bitField0_
                r1 = 67108864(0x4000000, float:1.5046328E-36)
                r0 = r0 | r1
                r2.bitField0_ = r0
                int r3 = r3.getNumber()
                r2.disabledReason_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setEnabled(boolean r1) {
                r0 = this;
                r0.enabled_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setLocalizedShortTitle(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.localizedShortTitle_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setLocalizedShortTitleBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.localizedShortTitle_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setLocalizedTitle(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.localizedTitle_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setLocalizedTitleBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.localizedTitle_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setMaximumRating(float r1) {
                r0 = this;
                r0.maximumRating_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setMinimumRating(float r1) {
                r0 = this;
                r0.minimumRating_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setNumAvailableSkips(int r1) {
                r0 = this;
                r0.numAvailableSkips_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setPlaybackSessionIdentifier(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.playbackSessionIdentifier_ = r2
                int r2 = r1.bitField0_
                r0 = 8388608(0x800000, float:1.1754944E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setPlaybackSessionIdentifierBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.playbackSessionIdentifier_ = r2
                int r2 = r1.bitField0_
                r0 = 8388608(0x800000, float:1.1754944E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setPreferredInterval(int r4, double r5) {
                r3 = this;
                r3.ensurePreferredIntervalIsMutable()
                com.google.protobuf.K$b r0 = r3.preferredInterval_
                com.google.protobuf.r r0 = (com.google.protobuf.r) r0
                r0.d()
                r0.f(r4)
                double[] r0 = r0.f56453b
                r1 = r0[r4]
                r0[r4] = r5
                r3.onChanged()
                return r3
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setPreferredPlaybackRate(float r2) {
                r1 = this;
                r1.preferredPlaybackRate_ = r2
                int r2 = r1.bitField0_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setPresentationStyle(int r1) {
                r0 = this;
                r0.presentationStyle_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setProactiveCommandOptions(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder> r0 = r1.proactiveCommandOptionsBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r2 = r2.build()
                r1.proactiveCommandOptions_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r0 = 268435456(0x10000000, float:2.524355E-29)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setProactiveCommandOptions(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder, com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder> r0 = r1.proactiveCommandOptionsBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.proactiveCommandOptions_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r0 = 268435456(0x10000000, float:2.524355E-29)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setRepeatMode(com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 512(0x200, float:7.17E-43)
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.repeatMode_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setShuffleMode(com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 1024(0x400, float:1.435E-42)
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.shuffleMode_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSkipFrequency(int r1) {
                r0 = this;
                r0.skipFrequency_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSkipInterval(int r1) {
                r0 = this;
                r0.skipInterval_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSleepTimerFireDate(double r1) {
                r0 = this;
                r0.sleepTimerFireDate_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 16
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSleepTimerStopMode(com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField1_
                r0 = r0 | 8
                r1.bitField1_ = r0
                int r2 = r2.getNumber()
                r1.sleepTimerStopMode_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSleepTimerTime(double r1) {
                r0 = this;
                r0.sleepTimerTime_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 4
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSupportedCustomQueueIdentifier(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureSupportedCustomQueueIdentifierIsMutable()
                com.google.protobuf.Q r0 = r1.supportedCustomQueueIdentifier_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSupportedInsertionPositions(int r3, int r4) {
                r2 = this;
                r2.ensureSupportedInsertionPositionsIsMutable()
                com.google.protobuf.K$g r0 = r2.supportedInsertionPositions_
                com.google.protobuf.J r0 = (com.google.protobuf.J) r0
                r0.d()
                r0.f(r3)
                int[] r0 = r0.f55767b
                r1 = r0[r3]
                r0[r3] = r4
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSupportedPlaybackQueueTypes(int r3, int r4) {
                r2 = this;
                r2.ensureSupportedPlaybackQueueTypesIsMutable()
                com.google.protobuf.K$g r0 = r2.supportedPlaybackQueueTypes_
                com.google.protobuf.J r0 = (com.google.protobuf.J) r0
                r0.d()
                r0.f(r3)
                int[] r0 = r0.f55767b
                r1 = r0[r3]
                r0[r3] = r4
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSupportedPlaybackSessionIdentifiers(int r2, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto L14
                r1.ensureSupportedPlaybackSessionIdentifiersIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r1.supportedPlaybackSessionIdentifiers_
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSupportedPlaybackSessionIdentifiers(int r2, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo$Builder, com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> r0 = r1.supportedPlaybackSessionIdentifiersBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureSupportedPlaybackSessionIdentifiersIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r1.supportedPlaybackSessionIdentifiers_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSupportedPlaybackSessionTypes(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureSupportedPlaybackSessionTypesIsMutable()
                com.google.protobuf.Q r0 = r1.supportedPlaybackSessionTypes_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSupportedQueueEndActions(int r2, com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r3) {
                r1 = this;
                r3.getClass()
                r1.ensureSupportedQueueEndActionsIsMutable()
                java.util.List<java.lang.Integer> r0 = r1.supportedQueueEndActions_
                int r3 = r3.getNumber()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setSupportedRate(int r3, float r4) {
                r2 = this;
                r2.ensureSupportedRateIsMutable()
                com.google.protobuf.K$f r0 = r2.supportedRate_
                com.google.protobuf.F r0 = (com.google.protobuf.F) r0
                r0.d()
                r0.f(r3)
                float[] r0 = r0.f55672b
                r1 = r0[r3]
                r0[r3] = r4
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setTailInsertionContentItemID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.tailInsertionContentItemID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 32
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setTailInsertionContentItemIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.tailInsertionContentItemID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 32
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setUpNextItemCount(int r2) {
                r1 = this;
                r1.upNextItemCount_ = r2
                int r2 = r1.bitField0_
                r0 = 524288(0x80000, float:7.34684E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setVocalsControlActive(boolean r2) {
                r1 = this;
                r1.vocalsControlActive_ = r2
                int r2 = r1.bitField0_
                r0 = 536870912(0x20000000, float:1.0842022E-19)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setVocalsControlContinuous(boolean r1) {
                r0 = this;
                r0.vocalsControlContinuous_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 2
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setVocalsControlLevel(float r2) {
                r1 = this;
                r1.vocalsControlLevel_ = r2
                int r2 = r1.bitField0_
                r0 = 1073741824(0x40000000, float:2.0)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setVocalsControlMaxLevel(float r2) {
                r1 = this;
                r1.vocalsControlMaxLevel_ = r2
                int r2 = r1.bitField0_
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder setVocalsControlMinLevel(float r1) {
                r0 = this;
                r0.vocalsControlMinLevel_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 1
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.supportedQueueEndActions_converter_ = r0
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = new com.apple.android.music.remoteclient.generated.CommandInfoProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$2 r0 = new com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$2
            r0.<init>()
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER = r0
            return
    }

    private CommandInfoProtobuf() {
            r4 = this;
            r4.<init>()
            r0 = 0
            r4.command_ = r0
            r4.enabled_ = r0
            r4.active_ = r0
            java.lang.String r1 = ""
            r4.localizedTitle_ = r1
            r4.localizedShortTitle_ = r1
            r2 = 0
            r4.minimumRating_ = r2
            r4.maximumRating_ = r2
            r4.repeatMode_ = r0
            r4.shuffleMode_ = r0
            r4.presentationStyle_ = r0
            r4.skipInterval_ = r0
            r4.numAvailableSkips_ = r0
            r4.skipFrequency_ = r0
            r4.canScrub_ = r0
            r4.upNextItemCount_ = r0
            r4.preferredPlaybackRate_ = r2
            r4.playbackSessionIdentifier_ = r1
            r4.currentQueueEndAction_ = r0
            r4.disabledReason_ = r0
            r4.vocalsControlActive_ = r0
            r4.vocalsControlLevel_ = r2
            r4.vocalsControlMaxLevel_ = r2
            r4.vocalsControlMinLevel_ = r2
            r4.vocalsControlContinuous_ = r0
            r2 = 0
            r4.sleepTimerTime_ = r2
            r4.sleepTimerStopMode_ = r0
            r4.sleepTimerFireDate_ = r2
            r4.tailInsertionContentItemID_ = r1
            r2 = -1
            r4.memoizedIsInitialized = r2
            r4.command_ = r0
            com.google.protobuf.K$b r2 = com.google.protobuf.I.emptyDoubleList()
            r4.preferredInterval_ = r2
            r4.localizedTitle_ = r1
            r4.localizedShortTitle_ = r1
            com.google.protobuf.K$f r2 = com.google.protobuf.I.emptyFloatList()
            r4.supportedRate_ = r2
            r4.repeatMode_ = r0
            r4.shuffleMode_ = r0
            com.google.protobuf.K$g r2 = com.google.protobuf.I.emptyIntList()
            r4.supportedPlaybackQueueTypes_ = r2
            com.google.protobuf.P r2 = com.google.protobuf.P.f55801c
            r4.supportedCustomQueueIdentifier_ = r2
            com.google.protobuf.K$g r3 = com.google.protobuf.I.emptyIntList()
            r4.supportedInsertionPositions_ = r3
            r4.supportedPlaybackSessionTypes_ = r2
            r4.currentPlaybackSessionTypes_ = r2
            r4.playbackSessionIdentifier_ = r1
            r4.currentQueueEndAction_ = r0
            java.util.List r2 = java.util.Collections.EMPTY_LIST
            r4.supportedQueueEndActions_ = r2
            r4.disabledReason_ = r0
            r4.supportedPlaybackSessionIdentifiers_ = r2
            r4.sleepTimerStopMode_ = r0
            r4.tailInsertionContentItemID_ = r1
            return
    }

    public /* synthetic */ CommandInfoProtobuf(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private CommandInfoProtobuf(com.google.protobuf.I.b<?> r4) {
            r3 = this;
            r3.<init>(r4)
            r4 = 0
            r3.command_ = r4
            r3.enabled_ = r4
            r3.active_ = r4
            java.lang.String r0 = ""
            r3.localizedTitle_ = r0
            r3.localizedShortTitle_ = r0
            r1 = 0
            r3.minimumRating_ = r1
            r3.maximumRating_ = r1
            r3.repeatMode_ = r4
            r3.shuffleMode_ = r4
            r3.presentationStyle_ = r4
            r3.skipInterval_ = r4
            r3.numAvailableSkips_ = r4
            r3.skipFrequency_ = r4
            r3.canScrub_ = r4
            r3.upNextItemCount_ = r4
            r3.preferredPlaybackRate_ = r1
            r3.playbackSessionIdentifier_ = r0
            r3.currentQueueEndAction_ = r4
            r3.disabledReason_ = r4
            r3.vocalsControlActive_ = r4
            r3.vocalsControlLevel_ = r1
            r3.vocalsControlMaxLevel_ = r1
            r3.vocalsControlMinLevel_ = r1
            r3.vocalsControlContinuous_ = r4
            r1 = 0
            r3.sleepTimerTime_ = r1
            r3.sleepTimerStopMode_ = r4
            r3.sleepTimerFireDate_ = r1
            r3.tailInsertionContentItemID_ = r0
            r4 = -1
            r3.memoizedIsInitialized = r4
            return
    }

    public static /* bridge */ /* synthetic */ void A(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.numAvailableSkips_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void B(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, java.lang.Object r1) {
            r0.playbackSessionIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void C(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, com.google.protobuf.K.b r1) {
            r0.preferredInterval_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void D(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, float r1) {
            r0.preferredPlaybackRate_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void E(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.presentationStyle_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void F(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1) {
            r0.proactiveCommandOptions_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void G(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.repeatMode_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void H(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.shuffleMode_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void I(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.skipFrequency_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void J(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.skipInterval_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void K(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, double r1) {
            r0.sleepTimerFireDate_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void L(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.sleepTimerStopMode_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void M(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, double r1) {
            r0.sleepTimerTime_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void N(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, com.google.protobuf.Q r1) {
            r0.supportedCustomQueueIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void O(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, com.google.protobuf.K.g r1) {
            r0.supportedInsertionPositions_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void P(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, com.google.protobuf.K.g r1) {
            r0.supportedPlaybackQueueTypes_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void Q(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, java.util.List r1) {
            r0.supportedPlaybackSessionIdentifiers_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void R(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, com.google.protobuf.Q r1) {
            r0.supportedPlaybackSessionTypes_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void S(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, java.util.List r1) {
            r0.supportedQueueEndActions_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void T(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, com.google.protobuf.K.f r1) {
            r0.supportedRate_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void U(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, java.lang.Object r1) {
            r0.tailInsertionContentItemID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void V(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.upNextItemCount_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void W(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, boolean r1) {
            r0.vocalsControlActive_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void X(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, boolean r1) {
            r0.vocalsControlContinuous_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void Y(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, float r1) {
            r0.vocalsControlLevel_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void Z(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, float r1) {
            r0.vocalsControlMaxLevel_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ void a0(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, float r1) {
            r0.vocalsControlMinLevel_ = r1
            return
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.b access$100() {
            com.google.protobuf.K$b r0 = com.google.protobuf.I.emptyDoubleList()
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.f access$1000(com.google.protobuf.K.f r0) {
            com.google.protobuf.K$f r0 = com.google.protobuf.I.mutableCopy(r0)
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.f access$1100() {
            com.google.protobuf.K$f r0 = com.google.protobuf.I.emptyFloatList()
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.g access$1200() {
            com.google.protobuf.K$g r0 = com.google.protobuf.I.emptyIntList()
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.g access$1300(com.google.protobuf.K.g r0) {
            com.google.protobuf.K$g r0 = com.google.protobuf.I.mutableCopy(r0)
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.g access$1400() {
            com.google.protobuf.K$g r0 = com.google.protobuf.I.emptyIntList()
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.g access$1500() {
            com.google.protobuf.K$g r0 = com.google.protobuf.I.emptyIntList()
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.g access$1600(com.google.protobuf.K.g r0) {
            com.google.protobuf.K$g r0 = com.google.protobuf.I.mutableCopy(r0)
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.g access$1700() {
            com.google.protobuf.K$g r0 = com.google.protobuf.I.emptyIntList()
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.f access$200() {
            com.google.protobuf.K$f r0 = com.google.protobuf.I.emptyFloatList()
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.g access$300() {
            com.google.protobuf.K$g r0 = com.google.protobuf.I.emptyIntList()
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.g access$400() {
            com.google.protobuf.K$g r0 = com.google.protobuf.I.emptyIntList()
            return r0
    }

    public static /* synthetic */ boolean access$500() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.b access$600() {
            com.google.protobuf.K$b r0 = com.google.protobuf.I.emptyDoubleList()
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.b access$700(com.google.protobuf.K.b r0) {
            com.google.protobuf.K$b r0 = com.google.protobuf.I.mutableCopy(r0)
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.b access$800() {
            com.google.protobuf.K$b r0 = com.google.protobuf.I.emptyDoubleList()
            return r0
    }

    public static /* synthetic */ com.google.protobuf.K.f access$900() {
            com.google.protobuf.K$f r0 = com.google.protobuf.I.emptyFloatList()
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q b(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            com.google.protobuf.Q r0 = r0.currentPlaybackSessionTypes_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.K.h.a b0() {
            com.google.protobuf.K$h$a<java.lang.Integer, com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.supportedQueueEndActions_converter_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object c(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            java.lang.Object r0 = r0.localizedShortTitle_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object d(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            java.lang.Object r0 = r0.localizedTitle_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object e(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            java.lang.Object r0 = r0.playbackSessionIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.K.b f(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            com.google.protobuf.K$b r0 = r0.preferredInterval_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q g(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            com.google.protobuf.Q r0 = r0.supportedCustomQueueIdentifier_
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRCommandInfoProto.internal_static_CommandInfoProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.K.g h(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            com.google.protobuf.K$g r0 = r0.supportedInsertionPositions_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.K.g i(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            com.google.protobuf.K$g r0 = r0.supportedPlaybackQueueTypes_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List j(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r0.supportedPlaybackSessionIdentifiers_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q k(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            com.google.protobuf.Q r0 = r0.supportedPlaybackSessionTypes_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List l(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            java.util.List<java.lang.Integer> r0 = r0.supportedQueueEndActions_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.K.f m(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            com.google.protobuf.K$f r0 = r0.supportedRate_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object n(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0) {
            java.lang.Object r0 = r0.tailInsertionContentItemID_
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ void o(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, boolean r1) {
            r0.active_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void p(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.bitField0_ = r0
            return
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandInfoProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            return r0
    }

    public static /* bridge */ /* synthetic */ void q(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.canScrub_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void r(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.command_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void s(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, com.google.protobuf.Q r1) {
            r0.currentPlaybackSessionTypes_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void t(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.currentQueueEndAction_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void u(int r0, com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r1) {
            r1.disabledReason_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void v(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, boolean r1) {
            r0.enabled_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void w(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, java.lang.Object r1) {
            r0.localizedShortTitle_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void x(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, java.lang.Object r1) {
            r0.localizedTitle_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void y(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, float r1) {
            r0.maximumRating_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void z(com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0, float r1) {
            r0.minimumRating_ = r1
            return
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.CommandInfoProtobuf
            if (r1 != 0) goto Ld
            boolean r6 = super.equals(r7)
            return r6
        Ld:
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r7 = (com.apple.android.music.remoteclient.generated.CommandInfoProtobuf) r7
            boolean r1 = r6.hasCommand()
            boolean r2 = r7.hasCommand()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r6.hasCommand()
            if (r1 == 0) goto L28
            int r1 = r6.command_
            int r2 = r7.command_
            if (r1 == r2) goto L28
            return r3
        L28:
            boolean r1 = r6.hasEnabled()
            boolean r2 = r7.hasEnabled()
            if (r1 == r2) goto L33
            return r3
        L33:
            boolean r1 = r6.hasEnabled()
            if (r1 == 0) goto L44
            boolean r1 = r6.getEnabled()
            boolean r2 = r7.getEnabled()
            if (r1 == r2) goto L44
            return r3
        L44:
            boolean r1 = r6.hasActive()
            boolean r2 = r7.hasActive()
            if (r1 == r2) goto L4f
            return r3
        L4f:
            boolean r1 = r6.hasActive()
            if (r1 == 0) goto L60
            boolean r1 = r6.getActive()
            boolean r2 = r7.getActive()
            if (r1 == r2) goto L60
            return r3
        L60:
            java.util.List r1 = r6.getPreferredIntervalList()
            java.util.List r2 = r7.getPreferredIntervalList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L6f
            return r3
        L6f:
            boolean r1 = r6.hasLocalizedTitle()
            boolean r2 = r7.hasLocalizedTitle()
            if (r1 == r2) goto L7a
            return r3
        L7a:
            boolean r1 = r6.hasLocalizedTitle()
            if (r1 == 0) goto L8f
            java.lang.String r1 = r6.getLocalizedTitle()
            java.lang.String r2 = r7.getLocalizedTitle()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L8f
            return r3
        L8f:
            boolean r1 = r6.hasLocalizedShortTitle()
            boolean r2 = r7.hasLocalizedShortTitle()
            if (r1 == r2) goto L9a
            return r3
        L9a:
            boolean r1 = r6.hasLocalizedShortTitle()
            if (r1 == 0) goto Laf
            java.lang.String r1 = r6.getLocalizedShortTitle()
            java.lang.String r2 = r7.getLocalizedShortTitle()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Laf
            return r3
        Laf:
            boolean r1 = r6.hasMinimumRating()
            boolean r2 = r7.hasMinimumRating()
            if (r1 == r2) goto Lba
            return r3
        Lba:
            boolean r1 = r6.hasMinimumRating()
            if (r1 == 0) goto Ld3
            float r1 = r6.getMinimumRating()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getMinimumRating()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto Ld3
            return r3
        Ld3:
            boolean r1 = r6.hasMaximumRating()
            boolean r2 = r7.hasMaximumRating()
            if (r1 == r2) goto Lde
            return r3
        Lde:
            boolean r1 = r6.hasMaximumRating()
            if (r1 == 0) goto Lf7
            float r1 = r6.getMaximumRating()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getMaximumRating()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto Lf7
            return r3
        Lf7:
            java.util.List r1 = r6.getSupportedRateList()
            java.util.List r2 = r7.getSupportedRateList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L106
            return r3
        L106:
            boolean r1 = r6.hasRepeatMode()
            boolean r2 = r7.hasRepeatMode()
            if (r1 == r2) goto L111
            return r3
        L111:
            boolean r1 = r6.hasRepeatMode()
            if (r1 == 0) goto L11e
            int r1 = r6.repeatMode_
            int r2 = r7.repeatMode_
            if (r1 == r2) goto L11e
            return r3
        L11e:
            boolean r1 = r6.hasShuffleMode()
            boolean r2 = r7.hasShuffleMode()
            if (r1 == r2) goto L129
            return r3
        L129:
            boolean r1 = r6.hasShuffleMode()
            if (r1 == 0) goto L136
            int r1 = r6.shuffleMode_
            int r2 = r7.shuffleMode_
            if (r1 == r2) goto L136
            return r3
        L136:
            boolean r1 = r6.hasPresentationStyle()
            boolean r2 = r7.hasPresentationStyle()
            if (r1 == r2) goto L141
            return r3
        L141:
            boolean r1 = r6.hasPresentationStyle()
            if (r1 == 0) goto L152
            int r1 = r6.getPresentationStyle()
            int r2 = r7.getPresentationStyle()
            if (r1 == r2) goto L152
            return r3
        L152:
            boolean r1 = r6.hasSkipInterval()
            boolean r2 = r7.hasSkipInterval()
            if (r1 == r2) goto L15d
            return r3
        L15d:
            boolean r1 = r6.hasSkipInterval()
            if (r1 == 0) goto L16e
            int r1 = r6.getSkipInterval()
            int r2 = r7.getSkipInterval()
            if (r1 == r2) goto L16e
            return r3
        L16e:
            boolean r1 = r6.hasNumAvailableSkips()
            boolean r2 = r7.hasNumAvailableSkips()
            if (r1 == r2) goto L179
            return r3
        L179:
            boolean r1 = r6.hasNumAvailableSkips()
            if (r1 == 0) goto L18a
            int r1 = r6.getNumAvailableSkips()
            int r2 = r7.getNumAvailableSkips()
            if (r1 == r2) goto L18a
            return r3
        L18a:
            boolean r1 = r6.hasSkipFrequency()
            boolean r2 = r7.hasSkipFrequency()
            if (r1 == r2) goto L195
            return r3
        L195:
            boolean r1 = r6.hasSkipFrequency()
            if (r1 == 0) goto L1a6
            int r1 = r6.getSkipFrequency()
            int r2 = r7.getSkipFrequency()
            if (r1 == r2) goto L1a6
            return r3
        L1a6:
            boolean r1 = r6.hasCanScrub()
            boolean r2 = r7.hasCanScrub()
            if (r1 == r2) goto L1b1
            return r3
        L1b1:
            boolean r1 = r6.hasCanScrub()
            if (r1 == 0) goto L1c2
            int r1 = r6.getCanScrub()
            int r2 = r7.getCanScrub()
            if (r1 == r2) goto L1c2
            return r3
        L1c2:
            java.util.List r1 = r6.getSupportedPlaybackQueueTypesList()
            java.util.List r2 = r7.getSupportedPlaybackQueueTypesList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1d1
            return r3
        L1d1:
            com.google.protobuf.w0 r1 = r6.getSupportedCustomQueueIdentifierList()
            com.google.protobuf.w0 r2 = r7.getSupportedCustomQueueIdentifierList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1e0
            return r3
        L1e0:
            java.util.List r1 = r6.getSupportedInsertionPositionsList()
            java.util.List r2 = r7.getSupportedInsertionPositionsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1ef
            return r3
        L1ef:
            boolean r1 = r6.hasUpNextItemCount()
            boolean r2 = r7.hasUpNextItemCount()
            if (r1 == r2) goto L1fa
            return r3
        L1fa:
            boolean r1 = r6.hasUpNextItemCount()
            if (r1 == 0) goto L20b
            int r1 = r6.getUpNextItemCount()
            int r2 = r7.getUpNextItemCount()
            if (r1 == r2) goto L20b
            return r3
        L20b:
            boolean r1 = r6.hasPreferredPlaybackRate()
            boolean r2 = r7.hasPreferredPlaybackRate()
            if (r1 == r2) goto L216
            return r3
        L216:
            boolean r1 = r6.hasPreferredPlaybackRate()
            if (r1 == 0) goto L22f
            float r1 = r6.getPreferredPlaybackRate()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getPreferredPlaybackRate()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto L22f
            return r3
        L22f:
            com.google.protobuf.w0 r1 = r6.getSupportedPlaybackSessionTypesList()
            com.google.protobuf.w0 r2 = r7.getSupportedPlaybackSessionTypesList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L23e
            return r3
        L23e:
            com.google.protobuf.w0 r1 = r6.getCurrentPlaybackSessionTypesList()
            com.google.protobuf.w0 r2 = r7.getCurrentPlaybackSessionTypesList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L24d
            return r3
        L24d:
            boolean r1 = r6.hasPlaybackSessionIdentifier()
            boolean r2 = r7.hasPlaybackSessionIdentifier()
            if (r1 == r2) goto L258
            return r3
        L258:
            boolean r1 = r6.hasPlaybackSessionIdentifier()
            if (r1 == 0) goto L26d
            java.lang.String r1 = r6.getPlaybackSessionIdentifier()
            java.lang.String r2 = r7.getPlaybackSessionIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L26d
            return r3
        L26d:
            boolean r1 = r6.hasCurrentQueueEndAction()
            boolean r2 = r7.hasCurrentQueueEndAction()
            if (r1 == r2) goto L278
            return r3
        L278:
            boolean r1 = r6.hasCurrentQueueEndAction()
            if (r1 == 0) goto L285
            int r1 = r6.currentQueueEndAction_
            int r2 = r7.currentQueueEndAction_
            if (r1 == r2) goto L285
            return r3
        L285:
            java.util.List<java.lang.Integer> r1 = r6.supportedQueueEndActions_
            java.util.List<java.lang.Integer> r2 = r7.supportedQueueEndActions_
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L290
            return r3
        L290:
            boolean r1 = r6.hasDisabledReason()
            boolean r2 = r7.hasDisabledReason()
            if (r1 == r2) goto L29b
            return r3
        L29b:
            boolean r1 = r6.hasDisabledReason()
            if (r1 == 0) goto L2a8
            int r1 = r6.disabledReason_
            int r2 = r7.disabledReason_
            if (r1 == r2) goto L2a8
            return r3
        L2a8:
            java.util.List r1 = r6.getSupportedPlaybackSessionIdentifiersList()
            java.util.List r2 = r7.getSupportedPlaybackSessionIdentifiersList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2b7
            return r3
        L2b7:
            boolean r1 = r6.hasProactiveCommandOptions()
            boolean r2 = r7.hasProactiveCommandOptions()
            if (r1 == r2) goto L2c2
            return r3
        L2c2:
            boolean r1 = r6.hasProactiveCommandOptions()
            if (r1 == 0) goto L2d7
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = r6.getProactiveCommandOptions()
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r2 = r7.getProactiveCommandOptions()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2d7
            return r3
        L2d7:
            boolean r1 = r6.hasVocalsControlActive()
            boolean r2 = r7.hasVocalsControlActive()
            if (r1 == r2) goto L2e2
            return r3
        L2e2:
            boolean r1 = r6.hasVocalsControlActive()
            if (r1 == 0) goto L2f3
            boolean r1 = r6.getVocalsControlActive()
            boolean r2 = r7.getVocalsControlActive()
            if (r1 == r2) goto L2f3
            return r3
        L2f3:
            boolean r1 = r6.hasVocalsControlLevel()
            boolean r2 = r7.hasVocalsControlLevel()
            if (r1 == r2) goto L2fe
            return r3
        L2fe:
            boolean r1 = r6.hasVocalsControlLevel()
            if (r1 == 0) goto L317
            float r1 = r6.getVocalsControlLevel()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getVocalsControlLevel()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto L317
            return r3
        L317:
            boolean r1 = r6.hasVocalsControlMaxLevel()
            boolean r2 = r7.hasVocalsControlMaxLevel()
            if (r1 == r2) goto L322
            return r3
        L322:
            boolean r1 = r6.hasVocalsControlMaxLevel()
            if (r1 == 0) goto L33b
            float r1 = r6.getVocalsControlMaxLevel()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getVocalsControlMaxLevel()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto L33b
            return r3
        L33b:
            boolean r1 = r6.hasVocalsControlMinLevel()
            boolean r2 = r7.hasVocalsControlMinLevel()
            if (r1 == r2) goto L346
            return r3
        L346:
            boolean r1 = r6.hasVocalsControlMinLevel()
            if (r1 == 0) goto L35f
            float r1 = r6.getVocalsControlMinLevel()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getVocalsControlMinLevel()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto L35f
            return r3
        L35f:
            boolean r1 = r6.hasVocalsControlContinuous()
            boolean r2 = r7.hasVocalsControlContinuous()
            if (r1 == r2) goto L36a
            return r3
        L36a:
            boolean r1 = r6.hasVocalsControlContinuous()
            if (r1 == 0) goto L37b
            boolean r1 = r6.getVocalsControlContinuous()
            boolean r2 = r7.getVocalsControlContinuous()
            if (r1 == r2) goto L37b
            return r3
        L37b:
            boolean r1 = r6.hasSleepTimerTime()
            boolean r2 = r7.hasSleepTimerTime()
            if (r1 == r2) goto L386
            return r3
        L386:
            boolean r1 = r6.hasSleepTimerTime()
            if (r1 == 0) goto L3a1
            double r1 = r6.getSleepTimerTime()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getSleepTimerTime()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L3a1
            return r3
        L3a1:
            boolean r1 = r6.hasSleepTimerStopMode()
            boolean r2 = r7.hasSleepTimerStopMode()
            if (r1 == r2) goto L3ac
            return r3
        L3ac:
            boolean r1 = r6.hasSleepTimerStopMode()
            if (r1 == 0) goto L3b9
            int r1 = r6.sleepTimerStopMode_
            int r2 = r7.sleepTimerStopMode_
            if (r1 == r2) goto L3b9
            return r3
        L3b9:
            boolean r1 = r6.hasSleepTimerFireDate()
            boolean r2 = r7.hasSleepTimerFireDate()
            if (r1 == r2) goto L3c4
            return r3
        L3c4:
            boolean r1 = r6.hasSleepTimerFireDate()
            if (r1 == 0) goto L3df
            double r1 = r6.getSleepTimerFireDate()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getSleepTimerFireDate()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L3df
            return r3
        L3df:
            boolean r1 = r6.hasTailInsertionContentItemID()
            boolean r2 = r7.hasTailInsertionContentItemID()
            if (r1 == r2) goto L3ea
            return r3
        L3ea:
            boolean r1 = r6.hasTailInsertionContentItemID()
            if (r1 == 0) goto L3ff
            java.lang.String r1 = r6.getTailInsertionContentItemID()
            java.lang.String r2 = r7.getTailInsertionContentItemID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3ff
            return r3
        L3ff:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            com.google.protobuf.M0 r7 = r7.getUnknownFields()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L40e
            return r3
        L40e:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean getActive() {
            r0 = this;
            boolean r0 = r0.active_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getCanScrub() {
            r0 = this;
            int r0 = r0.canScrub_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.CommandProtobuf getCommand() {
            r0 = this;
            int r0 = r0.command_
            com.apple.android.music.remoteclient.generated.CommandProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.CommandProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandProtobuf.CommandProtobuf_Unknown
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.lang.String getCurrentPlaybackSessionTypes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.currentPlaybackSessionTypes_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getCurrentPlaybackSessionTypesBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.currentPlaybackSessionTypes_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getCurrentPlaybackSessionTypesCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.currentPlaybackSessionTypes_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.google.protobuf.w0 getCurrentPlaybackSessionTypesList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.currentPlaybackSessionTypes_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getCurrentPlaybackSessionTypesList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getCurrentPlaybackSessionTypesList()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf getCurrentQueueEndAction() {
            r0 = this;
            int r0 = r0.currentQueueEndAction_
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r0 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r0 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.Clear
        La:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf getDisabledReason() {
            r0 = this;
            int r0 = r0.disabledReason_
            com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf r0 = com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf r0 = com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf.Unknown
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean getEnabled() {
            r0 = this;
            boolean r0 = r0.enabled_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.lang.String getLocalizedShortTitle() {
            r2 = this;
            java.lang.Object r0 = r2.localizedShortTitle_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.localizedShortTitle_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getLocalizedShortTitleBytes() {
            r2 = this;
            java.lang.Object r0 = r2.localizedShortTitle_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.localizedShortTitle_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.lang.String getLocalizedTitle() {
            r2 = this;
            java.lang.Object r0 = r2.localizedTitle_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.localizedTitle_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getLocalizedTitleBytes() {
            r2 = this;
            java.lang.Object r0 = r2.localizedTitle_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.localizedTitle_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getMaximumRating() {
            r0 = this;
            float r0 = r0.maximumRating_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getMinimumRating() {
            r0 = this;
            float r0 = r0.minimumRating_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getNumAvailableSkips() {
            r0 = this;
            int r0 = r0.numAvailableSkips_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.lang.String getPlaybackSessionIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.playbackSessionIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.playbackSessionIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getPlaybackSessionIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.playbackSessionIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.playbackSessionIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public double getPreferredInterval(int r1) {
            r0 = this;
            com.google.protobuf.K$b r0 = r0.preferredInterval_
            com.google.protobuf.r r0 = (com.google.protobuf.r) r0
            r0.f(r1)
            double[] r0 = r0.f56453b
            r0 = r0[r1]
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getPreferredIntervalCount() {
            r0 = this;
            com.google.protobuf.K$b r0 = r0.preferredInterval_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.util.List<java.lang.Double> getPreferredIntervalList() {
            r0 = this;
            com.google.protobuf.K$b r0 = r0.preferredInterval_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getPreferredPlaybackRate() {
            r0 = this;
            float r0 = r0.preferredPlaybackRate_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getPresentationStyle() {
            r0 = this;
            int r0 = r0.presentationStyle_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf getProactiveCommandOptions() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r0.proactiveCommandOptions_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder getProactiveCommandOptionsOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r0.proactiveCommandOptions_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.RepeatModeProtobuf getRepeatMode() {
            r0 = this;
            int r0 = r0.repeatMode_
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_Unknown
        La:
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r7 = this;
            int r0 = r7.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r7.bitField0_
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 == 0) goto L14
            int r0 = r7.command_
            int r0 = com.google.protobuf.AbstractC4896k.f(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r1 = r7.bitField0_
            r3 = 2
            r1 = r1 & r3
            if (r1 == 0) goto L20
            int r1 = com.google.protobuf.AbstractC4896k.b(r3)
            int r0 = r0 + r1
        L20:
            int r1 = r7.bitField0_
            r1 = r1 & 4
            if (r1 == 0) goto L2c
            r1 = 3
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L2c:
            java.util.List r1 = r7.getPreferredIntervalList()
            int r1 = r1.size()
            int r1 = r1 * 8
            int r1 = r1 + r0
            java.util.List r0 = r7.getPreferredIntervalList()
            int r0 = r0.size()
            int r0 = r0 + r1
            int r1 = r7.bitField0_
            r1 = r1 & 8
            if (r1 == 0) goto L4e
            r1 = 5
            java.lang.Object r4 = r7.localizedTitle_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r4)
            int r0 = r0 + r1
        L4e:
            int r1 = r7.bitField0_
            r4 = 32
            r1 = r1 & r4
            if (r1 == 0) goto L5b
            r1 = 6
            int r1 = com.google.protobuf.AbstractC4896k.i(r1)
            int r0 = r0 + r1
        L5b:
            int r1 = r7.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto L67
            r1 = 7
            int r1 = com.google.protobuf.AbstractC4896k.i(r1)
            int r0 = r0 + r1
        L67:
            java.util.List r1 = r7.getSupportedRateList()
            int r1 = r1.size()
            int r1 = r1 * 4
            int r1 = r1 + r0
            java.util.List r0 = r7.getSupportedRateList()
            int r0 = r0.size()
            int r0 = r0 + r1
            int r1 = r7.bitField0_
            r5 = 16
            r1 = r1 & r5
            if (r1 == 0) goto L8b
            r1 = 9
            java.lang.Object r6 = r7.localizedShortTitle_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r6)
            int r0 = r0 + r1
        L8b:
            int r1 = r7.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L9a
            r1 = 10
            int r6 = r7.repeatMode_
            int r1 = com.google.protobuf.AbstractC4896k.f(r1, r6)
            int r0 = r0 + r1
        L9a:
            int r1 = r7.bitField0_
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto La9
            r1 = 11
            int r6 = r7.shuffleMode_
            int r1 = com.google.protobuf.AbstractC4896k.f(r1, r6)
            int r0 = r0 + r1
        La9:
            int r1 = r7.bitField0_
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto Lb8
            r1 = 12
            int r6 = r7.presentationStyle_
            int r1 = com.google.protobuf.AbstractC4896k.k(r1, r6)
            int r0 = r0 + r1
        Lb8:
            int r1 = r7.bitField0_
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto Lc7
            r1 = 13
            int r6 = r7.skipInterval_
            int r1 = com.google.protobuf.AbstractC4896k.k(r1, r6)
            int r0 = r0 + r1
        Lc7:
            int r1 = r7.bitField0_
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto Ld6
            r1 = 14
            int r6 = r7.numAvailableSkips_
            int r1 = com.google.protobuf.AbstractC4896k.k(r1, r6)
            int r0 = r0 + r1
        Ld6:
            int r1 = r7.bitField0_
            r1 = r1 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto Le5
            r1 = 15
            int r6 = r7.skipFrequency_
            int r1 = com.google.protobuf.AbstractC4896k.k(r1, r6)
            int r0 = r0 + r1
        Le5:
            int r1 = r7.bitField0_
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto Lf2
            int r1 = r7.canScrub_
            int r1 = com.google.protobuf.AbstractC4896k.k(r5, r1)
            int r0 = r0 + r1
        Lf2:
            r1 = r2
            r5 = r1
        Lf4:
            com.google.protobuf.K$g r6 = r7.supportedPlaybackQueueTypes_
            int r6 = r6.size()
            if (r1 >= r6) goto L10c
            com.google.protobuf.K$g r6 = r7.supportedPlaybackQueueTypes_
            com.google.protobuf.J r6 = (com.google.protobuf.J) r6
            int r6 = r6.g(r1)
            int r6 = com.google.protobuf.AbstractC4896k.l(r6)
            int r5 = r5 + r6
            int r1 = r1 + 1
            goto Lf4
        L10c:
            int r0 = r0 + r5
            java.util.List r1 = r7.getSupportedPlaybackQueueTypesList()
            int r1 = r1.size()
            int r1 = r1 * r3
            int r1 = r1 + r0
            r0 = r2
            r5 = r0
        L119:
            com.google.protobuf.Q r6 = r7.supportedCustomQueueIdentifier_
            int r6 = r6.size()
            if (r0 >= r6) goto L12f
            com.google.protobuf.Q r6 = r7.supportedCustomQueueIdentifier_
            java.lang.Object r6 = r6.C(r0)
            int r6 = com.google.protobuf.I.computeStringSizeNoTag(r6)
            int r5 = r5 + r6
            int r0 = r0 + 1
            goto L119
        L12f:
            int r1 = r1 + r5
            com.google.protobuf.w0 r0 = r7.getSupportedCustomQueueIdentifierList()
            int r0 = r0.size()
            int r0 = r0 * r3
            int r0 = r0 + r1
            r1 = r2
            r5 = r1
        L13c:
            com.google.protobuf.K$g r6 = r7.supportedInsertionPositions_
            int r6 = r6.size()
            if (r1 >= r6) goto L154
            com.google.protobuf.K$g r6 = r7.supportedInsertionPositions_
            com.google.protobuf.J r6 = (com.google.protobuf.J) r6
            int r6 = r6.g(r1)
            int r6 = com.google.protobuf.AbstractC4896k.l(r6)
            int r5 = r5 + r6
            int r1 = r1 + 1
            goto L13c
        L154:
            int r0 = r0 + r5
            java.util.List r1 = r7.getSupportedInsertionPositionsList()
            int r1 = r1.size()
            int r1 = r1 * r3
            int r1 = r1 + r0
            int r0 = r7.bitField0_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L16e
            r0 = 21
            int r5 = r7.upNextItemCount_
            int r0 = com.google.protobuf.AbstractC4896k.k(r0, r5)
            int r1 = r1 + r0
        L16e:
            int r0 = r7.bitField0_
            r5 = 32768(0x8000, float:4.5918E-41)
            r0 = r0 & r5
            if (r0 == 0) goto L17d
            r0 = 22
            int r0 = com.google.protobuf.AbstractC4896k.i(r0)
            int r1 = r1 + r0
        L17d:
            r0 = r2
            r5 = r0
        L17f:
            com.google.protobuf.Q r6 = r7.supportedPlaybackSessionTypes_
            int r6 = r6.size()
            if (r0 >= r6) goto L195
            com.google.protobuf.Q r6 = r7.supportedPlaybackSessionTypes_
            java.lang.Object r6 = r6.C(r0)
            int r6 = com.google.protobuf.I.computeStringSizeNoTag(r6)
            int r5 = r5 + r6
            int r0 = r0 + 1
            goto L17f
        L195:
            int r1 = r1 + r5
            com.google.protobuf.w0 r0 = r7.getSupportedPlaybackSessionTypesList()
            int r0 = r0.size()
            int r0 = r0 * r3
            int r0 = r0 + r1
            r1 = r2
            r5 = r1
        L1a2:
            com.google.protobuf.Q r6 = r7.currentPlaybackSessionTypes_
            int r6 = r6.size()
            if (r1 >= r6) goto L1b8
            com.google.protobuf.Q r6 = r7.currentPlaybackSessionTypes_
            java.lang.Object r6 = r6.C(r1)
            int r6 = com.google.protobuf.I.computeStringSizeNoTag(r6)
            int r5 = r5 + r6
            int r1 = r1 + 1
            goto L1a2
        L1b8:
            int r0 = r0 + r5
            com.google.protobuf.w0 r1 = r7.getCurrentPlaybackSessionTypesList()
            int r1 = r1.size()
            int r1 = r1 * r3
            int r1 = r1 + r0
            int r0 = r7.bitField0_
            r5 = 65536(0x10000, float:9.1835E-41)
            r0 = r0 & r5
            if (r0 == 0) goto L1d3
            r0 = 25
            java.lang.Object r5 = r7.playbackSessionIdentifier_
            int r0 = com.google.protobuf.I.computeStringSize(r0, r5)
            int r1 = r1 + r0
        L1d3:
            int r0 = r7.bitField0_
            r5 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r5
            if (r0 == 0) goto L1e3
            r0 = 26
            int r5 = r7.currentQueueEndAction_
            int r0 = com.google.protobuf.AbstractC4896k.f(r0, r5)
            int r1 = r1 + r0
        L1e3:
            r0 = r2
            r5 = r0
        L1e5:
            java.util.List<java.lang.Integer> r6 = r7.supportedQueueEndActions_
            int r6 = r6.size()
            if (r0 >= r6) goto L201
            java.util.List<java.lang.Integer> r6 = r7.supportedQueueEndActions_
            java.lang.Object r6 = r6.get(r0)
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int r6 = com.google.protobuf.AbstractC4896k.l(r6)
            int r5 = r5 + r6
            int r0 = r0 + 1
            goto L1e5
        L201:
            int r1 = r1 + r5
            java.util.List<java.lang.Integer> r0 = r7.supportedQueueEndActions_
            int r0 = r0.size()
            int r0 = r0 * r3
            int r0 = r0 + r1
            int r1 = r7.bitField0_
            r3 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r3
            if (r1 == 0) goto L21a
            r1 = 28
            int r3 = r7.disabledReason_
            int r1 = com.google.protobuf.AbstractC4896k.f(r1, r3)
            int r0 = r0 + r1
        L21a:
            java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r1 = r7.supportedPlaybackSessionIdentifiers_
            int r1 = r1.size()
            if (r2 >= r1) goto L234
            java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r1 = r7.supportedPlaybackSessionIdentifiers_
            java.lang.Object r1 = r1.get(r2)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r3 = 29
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r0 = r0 + r1
            int r2 = r2 + 1
            goto L21a
        L234:
            int r1 = r7.bitField0_
            r2 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r2
            if (r1 == 0) goto L246
            r1 = 30
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r2 = r7.getProactiveCommandOptions()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r2)
            int r0 = r0 + r1
        L246:
            int r1 = r7.bitField0_
            r2 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r2
            if (r1 == 0) goto L254
            r1 = 31
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L254:
            int r1 = r7.bitField0_
            r2 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r2
            if (r1 == 0) goto L260
            int r1 = com.google.protobuf.AbstractC4896k.i(r4)
            int r0 = r0 + r1
        L260:
            int r1 = r7.bitField0_
            r2 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r2
            if (r1 == 0) goto L26e
            r1 = 33
            int r1 = com.google.protobuf.AbstractC4896k.i(r1)
            int r0 = r0 + r1
        L26e:
            int r1 = r7.bitField0_
            r2 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r2
            if (r1 == 0) goto L27c
            r1 = 34
            int r1 = com.google.protobuf.AbstractC4896k.i(r1)
            int r0 = r0 + r1
        L27c:
            int r1 = r7.bitField0_
            r2 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r2
            if (r1 == 0) goto L28a
            r1 = 35
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L28a:
            int r1 = r7.bitField0_
            r2 = 33554432(0x2000000, float:9.403955E-38)
            r1 = r1 & r2
            if (r1 == 0) goto L298
            r1 = 36
            int r1 = com.google.protobuf.AbstractC4896k.e(r1)
            int r0 = r0 + r1
        L298:
            int r1 = r7.bitField0_
            r2 = 67108864(0x4000000, float:1.5046328E-36)
            r1 = r1 & r2
            if (r1 == 0) goto L2a8
            r1 = 38
            int r2 = r7.sleepTimerStopMode_
            int r1 = com.google.protobuf.AbstractC4896k.f(r1, r2)
            int r0 = r0 + r1
        L2a8:
            int r1 = r7.bitField0_
            r2 = 134217728(0x8000000, float:3.85186E-34)
            r1 = r1 & r2
            if (r1 == 0) goto L2b6
            r1 = 39
            int r1 = com.google.protobuf.AbstractC4896k.e(r1)
            int r0 = r0 + r1
        L2b6:
            int r1 = r7.bitField0_
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r1 = r1 & r2
            if (r1 == 0) goto L2c6
            r1 = 40
            java.lang.Object r2 = r7.tailInsertionContentItemID_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r2)
            int r0 = r0 + r1
        L2c6:
            com.google.protobuf.M0 r1 = r7.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r7.memoizedSize = r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf getShuffleMode() {
            r0 = this;
            int r0 = r0.shuffleMode_
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSkipFrequency() {
            r0 = this;
            int r0 = r0.skipFrequency_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSkipInterval() {
            r0 = this;
            int r0 = r0.skipInterval_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public double getSleepTimerFireDate() {
            r2 = this;
            double r0 = r2.sleepTimerFireDate_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf getSleepTimerStopMode() {
            r0 = this;
            int r0 = r0.sleepTimerStopMode_
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_Off
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public double getSleepTimerTime() {
            r2 = this;
            double r0 = r2.sleepTimerTime_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.lang.String getSupportedCustomQueueIdentifier(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.supportedCustomQueueIdentifier_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSupportedCustomQueueIdentifierBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.supportedCustomQueueIdentifier_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedCustomQueueIdentifierCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.supportedCustomQueueIdentifier_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.google.protobuf.w0 getSupportedCustomQueueIdentifierList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.supportedCustomQueueIdentifier_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getSupportedCustomQueueIdentifierList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getSupportedCustomQueueIdentifierList()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedInsertionPositions(int r1) {
            r0 = this;
            com.google.protobuf.K$g r0 = r0.supportedInsertionPositions_
            com.google.protobuf.J r0 = (com.google.protobuf.J) r0
            int r0 = r0.g(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedInsertionPositionsCount() {
            r0 = this;
            com.google.protobuf.K$g r0 = r0.supportedInsertionPositions_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.util.List<java.lang.Integer> getSupportedInsertionPositionsList() {
            r0 = this;
            com.google.protobuf.K$g r0 = r0.supportedInsertionPositions_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedPlaybackQueueTypes(int r1) {
            r0 = this;
            com.google.protobuf.K$g r0 = r0.supportedPlaybackQueueTypes_
            com.google.protobuf.J r0 = (com.google.protobuf.J) r0
            int r0 = r0.g(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedPlaybackQueueTypesCount() {
            r0 = this;
            com.google.protobuf.K$g r0 = r0.supportedPlaybackQueueTypes_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.util.List<java.lang.Integer> getSupportedPlaybackQueueTypesList() {
            r0 = this;
            com.google.protobuf.K$g r0 = r0.supportedPlaybackQueueTypes_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo getSupportedPlaybackSessionIdentifiers(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r0.supportedPlaybackSessionIdentifiers_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo r0 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedPlaybackSessionIdentifiersCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r0.supportedPlaybackSessionIdentifiers_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> getSupportedPlaybackSessionIdentifiersList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r0.supportedPlaybackSessionIdentifiers_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder getSupportedPlaybackSessionIdentifiersOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r0.supportedPlaybackSessionIdentifiers_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder r0 = (com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> getSupportedPlaybackSessionIdentifiersOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r0 = r0.supportedPlaybackSessionIdentifiers_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.lang.String getSupportedPlaybackSessionTypes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.supportedPlaybackSessionTypes_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSupportedPlaybackSessionTypesBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.supportedPlaybackSessionTypes_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedPlaybackSessionTypesCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.supportedPlaybackSessionTypes_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.google.protobuf.w0 getSupportedPlaybackSessionTypesList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.supportedPlaybackSessionTypes_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getSupportedPlaybackSessionTypesList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getSupportedPlaybackSessionTypesList()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf getSupportedQueueEndActions(int r2) {
            r1 = this;
            com.google.protobuf.K$h$a<java.lang.Integer, com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.supportedQueueEndActions_converter_
            java.util.List<java.lang.Integer> r1 = r1.supportedQueueEndActions_
            java.lang.Object r1 = r1.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r1 = r0.convert(r1)
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r1 = (com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf) r1
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedQueueEndActionsCount() {
            r0 = this;
            java.util.List<java.lang.Integer> r0 = r0.supportedQueueEndActions_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf> getSupportedQueueEndActionsList() {
            r2 = this;
            com.google.protobuf.K$h r0 = new com.google.protobuf.K$h
            java.util.List<java.lang.Integer> r2 = r2.supportedQueueEndActions_
            com.google.protobuf.K$h$a<java.lang.Integer, com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf> r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.supportedQueueEndActions_converter_
            r0.<init>(r2, r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getSupportedRate(int r1) {
            r0 = this;
            com.google.protobuf.K$f r0 = r0.supportedRate_
            com.google.protobuf.F r0 = (com.google.protobuf.F) r0
            r0.f(r1)
            float[] r0 = r0.f55672b
            r0 = r0[r1]
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getSupportedRateCount() {
            r0 = this;
            com.google.protobuf.K$f r0 = r0.supportedRate_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.util.List<java.lang.Float> getSupportedRateList() {
            r0 = this;
            com.google.protobuf.K$f r0 = r0.supportedRate_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public java.lang.String getTailInsertionContentItemID() {
            r2 = this;
            java.lang.Object r0 = r2.tailInsertionContentItemID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.tailInsertionContentItemID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getTailInsertionContentItemIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.tailInsertionContentItemID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.tailInsertionContentItemID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public int getUpNextItemCount() {
            r0 = this;
            int r0 = r0.upNextItemCount_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean getVocalsControlActive() {
            r0 = this;
            boolean r0 = r0.vocalsControlActive_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean getVocalsControlContinuous() {
            r0 = this;
            boolean r0 = r0.vocalsControlContinuous_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getVocalsControlLevel() {
            r0 = this;
            float r0 = r0.vocalsControlLevel_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getVocalsControlMaxLevel() {
            r0 = this;
            float r0 = r0.vocalsControlMaxLevel_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public float getVocalsControlMinLevel() {
            r0 = this;
            float r0 = r0.vocalsControlMinLevel_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasActive() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasCanScrub() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasCommand() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 1
            r1 = r1 & r0
            if (r1 == 0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasCurrentQueueEndAction() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasDisabledReason() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasEnabled() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasLocalizedShortTitle() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasLocalizedTitle() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasMaximumRating() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 64
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasMinimumRating() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasNumAvailableSkips() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasPlaybackSessionIdentifier() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasPreferredPlaybackRate() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasPresentationStyle() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasProactiveCommandOptions() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasRepeatMode() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasShuffleMode() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasSkipFrequency() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasSkipInterval() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasSleepTimerFireDate() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 134217728(0x8000000, float:3.85186E-34)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasSleepTimerStopMode() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasSleepTimerTime() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 33554432(0x2000000, float:9.403955E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasTailInsertionContentItemID() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 268435456(0x10000000, float:2.524355E-29)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasUpNextItemCount() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasVocalsControlActive() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasVocalsControlContinuous() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasVocalsControlLevel() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasVocalsControlMaxLevel() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandInfoProtobufOrBuilder
    public boolean hasVocalsControlMinLevel() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
            r6 = this;
            int r0 = r6.memoizedHashCode
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.protobuf.q$b r0 = getDescriptor()
            int r0 = r0.hashCode()
            int r0 = r0 + 779
            boolean r1 = r6.hasCommand()
            r2 = 53
            if (r1 == 0) goto L21
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.command_
            int r0 = r0 + r1
        L21:
            boolean r1 = r6.hasEnabled()
            if (r1 == 0) goto L37
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r6.getEnabled()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L37:
            boolean r1 = r6.hasActive()
            if (r1 == 0) goto L4d
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r6.getActive()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L4d:
            int r1 = r6.getPreferredIntervalCount()
            if (r1 <= 0) goto L63
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r6.getPreferredIntervalList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L63:
            boolean r1 = r6.hasLocalizedTitle()
            if (r1 == 0) goto L79
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r6.getLocalizedTitle()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L79:
            boolean r1 = r6.hasLocalizedShortTitle()
            if (r1 == 0) goto L90
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r6.getLocalizedShortTitle()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L90:
            boolean r1 = r6.hasMinimumRating()
            if (r1 == 0) goto La6
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            float r1 = r6.getMinimumRating()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        La6:
            boolean r1 = r6.hasMaximumRating()
            if (r1 == 0) goto Lbc
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            float r1 = r6.getMaximumRating()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        Lbc:
            int r1 = r6.getSupportedRateCount()
            if (r1 <= 0) goto Ld3
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r6.getSupportedRateList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Ld3:
            boolean r1 = r6.hasRepeatMode()
            if (r1 == 0) goto Le4
            r1 = 37
            r3 = 10
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.repeatMode_
            int r0 = r0 + r1
        Le4:
            boolean r1 = r6.hasShuffleMode()
            if (r1 == 0) goto Lf5
            r1 = 37
            r3 = 11
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.shuffleMode_
            int r0 = r0 + r1
        Lf5:
            boolean r1 = r6.hasPresentationStyle()
            if (r1 == 0) goto L108
            r1 = 37
            r3 = 12
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.getPresentationStyle()
            int r0 = r0 + r1
        L108:
            boolean r1 = r6.hasSkipInterval()
            if (r1 == 0) goto L11b
            r1 = 37
            r3 = 13
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.getSkipInterval()
            int r0 = r0 + r1
        L11b:
            boolean r1 = r6.hasNumAvailableSkips()
            if (r1 == 0) goto L12e
            r1 = 37
            r3 = 14
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.getNumAvailableSkips()
            int r0 = r0 + r1
        L12e:
            boolean r1 = r6.hasSkipFrequency()
            if (r1 == 0) goto L141
            r1 = 37
            r3 = 15
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.getSkipFrequency()
            int r0 = r0 + r1
        L141:
            boolean r1 = r6.hasCanScrub()
            if (r1 == 0) goto L154
            r1 = 37
            r3 = 16
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.getCanScrub()
            int r0 = r0 + r1
        L154:
            int r1 = r6.getSupportedPlaybackQueueTypesCount()
            if (r1 <= 0) goto L16b
            r1 = 37
            r3 = 17
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r6.getSupportedPlaybackQueueTypesList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L16b:
            int r1 = r6.getSupportedCustomQueueIdentifierCount()
            if (r1 <= 0) goto L182
            r1 = 37
            r3 = 18
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r6.getSupportedCustomQueueIdentifierList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L182:
            int r1 = r6.getSupportedInsertionPositionsCount()
            if (r1 <= 0) goto L199
            r1 = 37
            r3 = 19
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r6.getSupportedInsertionPositionsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L199:
            boolean r1 = r6.hasUpNextItemCount()
            if (r1 == 0) goto L1ac
            r1 = 37
            r3 = 21
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.getUpNextItemCount()
            int r0 = r0 + r1
        L1ac:
            boolean r1 = r6.hasPreferredPlaybackRate()
            if (r1 == 0) goto L1c3
            r1 = 37
            r3 = 22
            int r0 = H4.b.a(r0, r1, r3, r2)
            float r1 = r6.getPreferredPlaybackRate()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L1c3:
            int r1 = r6.getSupportedPlaybackSessionTypesCount()
            if (r1 <= 0) goto L1da
            r1 = 37
            r3 = 23
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r6.getSupportedPlaybackSessionTypesList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1da:
            int r1 = r6.getCurrentPlaybackSessionTypesCount()
            if (r1 <= 0) goto L1f1
            r1 = 37
            r3 = 24
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r6.getCurrentPlaybackSessionTypesList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1f1:
            boolean r1 = r6.hasPlaybackSessionIdentifier()
            if (r1 == 0) goto L208
            r1 = 37
            r3 = 25
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r6.getPlaybackSessionIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L208:
            boolean r1 = r6.hasCurrentQueueEndAction()
            if (r1 == 0) goto L219
            r1 = 37
            r3 = 26
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.currentQueueEndAction_
            int r0 = r0 + r1
        L219:
            int r1 = r6.getSupportedQueueEndActionsCount()
            if (r1 <= 0) goto L22e
            r1 = 37
            r3 = 27
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List<java.lang.Integer> r1 = r6.supportedQueueEndActions_
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L22e:
            boolean r1 = r6.hasDisabledReason()
            if (r1 == 0) goto L23f
            r1 = 37
            r3 = 28
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.disabledReason_
            int r0 = r0 + r1
        L23f:
            int r1 = r6.getSupportedPlaybackSessionIdentifiersCount()
            r3 = 29
            if (r1 <= 0) goto L256
            r1 = 37
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r6.getSupportedPlaybackSessionIdentifiersList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L256:
            boolean r1 = r6.hasProactiveCommandOptions()
            if (r1 == 0) goto L26d
            r1 = 37
            r4 = 30
            int r0 = H4.b.a(r0, r1, r4, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = r6.getProactiveCommandOptions()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L26d:
            boolean r1 = r6.hasVocalsControlActive()
            if (r1 == 0) goto L284
            r1 = 37
            r4 = 31
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getVocalsControlActive()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L284:
            boolean r1 = r6.hasVocalsControlLevel()
            if (r1 == 0) goto L29b
            r1 = 37
            r4 = 32
            int r0 = H4.b.a(r0, r1, r4, r2)
            float r1 = r6.getVocalsControlLevel()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L29b:
            boolean r1 = r6.hasVocalsControlMaxLevel()
            if (r1 == 0) goto L2b2
            r1 = 37
            r4 = 33
            int r0 = H4.b.a(r0, r1, r4, r2)
            float r1 = r6.getVocalsControlMaxLevel()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L2b2:
            boolean r1 = r6.hasVocalsControlMinLevel()
            if (r1 == 0) goto L2c9
            r1 = 37
            r4 = 34
            int r0 = H4.b.a(r0, r1, r4, r2)
            float r1 = r6.getVocalsControlMinLevel()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L2c9:
            boolean r1 = r6.hasVocalsControlContinuous()
            if (r1 == 0) goto L2e0
            r1 = 37
            r4 = 35
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getVocalsControlContinuous()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L2e0:
            boolean r1 = r6.hasSleepTimerTime()
            if (r1 == 0) goto L2fb
            r1 = 37
            r4 = 36
            int r0 = H4.b.a(r0, r1, r4, r2)
            double r4 = r6.getSleepTimerTime()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = com.google.protobuf.K.c(r4)
            int r0 = r0 + r1
        L2fb:
            boolean r1 = r6.hasSleepTimerStopMode()
            if (r1 == 0) goto L30c
            r1 = 37
            r4 = 38
            int r0 = H4.b.a(r0, r1, r4, r2)
            int r1 = r6.sleepTimerStopMode_
            int r0 = r0 + r1
        L30c:
            boolean r1 = r6.hasSleepTimerFireDate()
            if (r1 == 0) goto L327
            r1 = 37
            r4 = 39
            int r0 = H4.b.a(r0, r1, r4, r2)
            double r4 = r6.getSleepTimerFireDate()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = com.google.protobuf.K.c(r4)
            int r0 = r0 + r1
        L327:
            boolean r1 = r6.hasTailInsertionContentItemID()
            if (r1 == 0) goto L33e
            r1 = 37
            r4 = 40
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getTailInsertionContentItemID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L33e:
            int r0 = r0 * r3
            com.google.protobuf.M0 r1 = r6.getUnknownFields()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r6.memoizedHashCode = r1
            return r1
    }

    @Override // com.google.protobuf.I
    public com.google.protobuf.I.f internalGetFieldAccessorTable() {
            r2 = this;
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRCommandInfoProto.internal_static_CommandInfoProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder.class
            r2.c(r0, r1)
            return r2
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r3 = this;
            byte r0 = r3.memoizedIsInitialized
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            r2 = 0
            if (r0 != 0) goto La
            return r2
        La:
            boolean r0 = r3.hasProactiveCommandOptions()
            if (r0 == 0) goto L1d
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r3.getProactiveCommandOptions()
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L1d
            r3.memoizedIsInitialized = r2
            return r2
        L1d:
            r3.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = new com.apple.android.music.remoteclient.generated.CommandInfoProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandInfoProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandInfoProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r6) throws java.io.IOException {
            r5 = this;
            int r0 = r5.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r5.command_
            r6.H(r1, r0)
        Lb:
            int r0 = r5.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L16
            boolean r0 = r5.enabled_
            r6.x(r1, r0)
        L16:
            int r0 = r5.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L22
            r0 = 3
            boolean r2 = r5.active_
            r6.x(r0, r2)
        L22:
            r0 = 0
            r2 = r0
        L24:
            com.google.protobuf.K$b r3 = r5.preferredInterval_
            int r3 = r3.size()
            if (r2 >= r3) goto L3d
            com.google.protobuf.K$b r3 = r5.preferredInterval_
            com.google.protobuf.r r3 = (com.google.protobuf.r) r3
            r3.f(r2)
            double[] r3 = r3.f56453b
            r3 = r3[r2]
            r6.B(r1, r3)
            int r2 = r2 + 1
            goto L24
        L3d:
            int r1 = r5.bitField0_
            r2 = 8
            r1 = r1 & r2
            if (r1 == 0) goto L4a
            r1 = 5
            java.lang.Object r3 = r5.localizedTitle_
            com.google.protobuf.I.writeString(r6, r1, r3)
        L4a:
            int r1 = r5.bitField0_
            r3 = 32
            r1 = r1 & r3
            if (r1 == 0) goto L57
            r1 = 6
            float r4 = r5.minimumRating_
            r6.G(r4, r1)
        L57:
            int r1 = r5.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto L63
            r1 = 7
            float r4 = r5.maximumRating_
            r6.G(r4, r1)
        L63:
            r1 = r0
        L64:
            com.google.protobuf.K$f r4 = r5.supportedRate_
            int r4 = r4.size()
            if (r1 >= r4) goto L7d
            com.google.protobuf.K$f r4 = r5.supportedRate_
            com.google.protobuf.F r4 = (com.google.protobuf.F) r4
            r4.f(r1)
            float[] r4 = r4.f55672b
            r4 = r4[r1]
            r6.G(r4, r2)
            int r1 = r1 + 1
            goto L64
        L7d:
            int r1 = r5.bitField0_
            r2 = 16
            r1 = r1 & r2
            if (r1 == 0) goto L8b
            r1 = 9
            java.lang.Object r4 = r5.localizedShortTitle_
            com.google.protobuf.I.writeString(r6, r1, r4)
        L8b:
            int r1 = r5.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L98
            int r1 = r5.repeatMode_
            r4 = 10
            r6.H(r4, r1)
        L98:
            int r1 = r5.bitField0_
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto La5
            int r1 = r5.shuffleMode_
            r4 = 11
            r6.H(r4, r1)
        La5:
            int r1 = r5.bitField0_
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto Lb2
            r1 = 12
            int r4 = r5.presentationStyle_
            r6.H(r1, r4)
        Lb2:
            int r1 = r5.bitField0_
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto Lbf
            r1 = 13
            int r4 = r5.skipInterval_
            r6.H(r1, r4)
        Lbf:
            int r1 = r5.bitField0_
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto Lcc
            r1 = 14
            int r4 = r5.numAvailableSkips_
            r6.H(r1, r4)
        Lcc:
            int r1 = r5.bitField0_
            r1 = r1 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto Ld9
            r1 = 15
            int r4 = r5.skipFrequency_
            r6.H(r1, r4)
        Ld9:
            int r1 = r5.bitField0_
            r1 = r1 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto Le4
            int r1 = r5.canScrub_
            r6.H(r2, r1)
        Le4:
            r1 = r0
        Le5:
            com.google.protobuf.K$g r2 = r5.supportedPlaybackQueueTypes_
            int r2 = r2.size()
            if (r1 >= r2) goto Lfd
            com.google.protobuf.K$g r2 = r5.supportedPlaybackQueueTypes_
            com.google.protobuf.J r2 = (com.google.protobuf.J) r2
            int r2 = r2.g(r1)
            r4 = 17
            r6.H(r4, r2)
            int r1 = r1 + 1
            goto Le5
        Lfd:
            r1 = r0
        Lfe:
            com.google.protobuf.Q r2 = r5.supportedCustomQueueIdentifier_
            int r2 = r2.size()
            if (r1 >= r2) goto L114
            com.google.protobuf.Q r2 = r5.supportedCustomQueueIdentifier_
            java.lang.Object r2 = r2.C(r1)
            r4 = 18
            com.google.protobuf.I.writeString(r6, r4, r2)
            int r1 = r1 + 1
            goto Lfe
        L114:
            r1 = r0
        L115:
            com.google.protobuf.K$g r2 = r5.supportedInsertionPositions_
            int r2 = r2.size()
            if (r1 >= r2) goto L12d
            com.google.protobuf.K$g r2 = r5.supportedInsertionPositions_
            com.google.protobuf.J r2 = (com.google.protobuf.J) r2
            int r2 = r2.g(r1)
            r4 = 19
            r6.H(r4, r2)
            int r1 = r1 + 1
            goto L115
        L12d:
            int r1 = r5.bitField0_
            r1 = r1 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L13a
            r1 = 21
            int r2 = r5.upNextItemCount_
            r6.H(r1, r2)
        L13a:
            int r1 = r5.bitField0_
            r2 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r2
            if (r1 == 0) goto L149
            r1 = 22
            float r2 = r5.preferredPlaybackRate_
            r6.G(r2, r1)
        L149:
            r1 = r0
        L14a:
            com.google.protobuf.Q r2 = r5.supportedPlaybackSessionTypes_
            int r2 = r2.size()
            if (r1 >= r2) goto L160
            com.google.protobuf.Q r2 = r5.supportedPlaybackSessionTypes_
            java.lang.Object r2 = r2.C(r1)
            r4 = 23
            com.google.protobuf.I.writeString(r6, r4, r2)
            int r1 = r1 + 1
            goto L14a
        L160:
            r1 = r0
        L161:
            com.google.protobuf.Q r2 = r5.currentPlaybackSessionTypes_
            int r2 = r2.size()
            if (r1 >= r2) goto L177
            com.google.protobuf.Q r2 = r5.currentPlaybackSessionTypes_
            java.lang.Object r2 = r2.C(r1)
            r4 = 24
            com.google.protobuf.I.writeString(r6, r4, r2)
            int r1 = r1 + 1
            goto L161
        L177:
            int r1 = r5.bitField0_
            r2 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r2
            if (r1 == 0) goto L185
            r1 = 25
            java.lang.Object r2 = r5.playbackSessionIdentifier_
            com.google.protobuf.I.writeString(r6, r1, r2)
        L185:
            int r1 = r5.bitField0_
            r2 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r2
            if (r1 == 0) goto L193
            int r1 = r5.currentQueueEndAction_
            r2 = 26
            r6.H(r2, r1)
        L193:
            r1 = r0
        L194:
            java.util.List<java.lang.Integer> r2 = r5.supportedQueueEndActions_
            int r2 = r2.size()
            if (r1 >= r2) goto L1b0
            java.util.List<java.lang.Integer> r2 = r5.supportedQueueEndActions_
            java.lang.Object r2 = r2.get(r1)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4 = 27
            r6.H(r4, r2)
            int r1 = r1 + 1
            goto L194
        L1b0:
            int r1 = r5.bitField0_
            r2 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r2
            if (r1 == 0) goto L1be
            int r1 = r5.disabledReason_
            r2 = 28
            r6.H(r2, r1)
        L1be:
            java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r1 = r5.supportedPlaybackSessionIdentifiers_
            int r1 = r1.size()
            if (r0 >= r1) goto L1d6
            java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> r1 = r5.supportedPlaybackSessionIdentifiers_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r2 = 29
            r6.J(r2, r1)
            int r0 = r0 + 1
            goto L1be
        L1d6:
            int r0 = r5.bitField0_
            r1 = 524288(0x80000, float:7.34684E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L1e6
            r0 = 30
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = r5.getProactiveCommandOptions()
            r6.J(r0, r1)
        L1e6:
            int r0 = r5.bitField0_
            r1 = 1048576(0x100000, float:1.469368E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L1f4
            r0 = 31
            boolean r1 = r5.vocalsControlActive_
            r6.x(r0, r1)
        L1f4:
            int r0 = r5.bitField0_
            r1 = 2097152(0x200000, float:2.938736E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L200
            float r0 = r5.vocalsControlLevel_
            r6.G(r0, r3)
        L200:
            int r0 = r5.bitField0_
            r1 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L20e
            r0 = 33
            float r1 = r5.vocalsControlMaxLevel_
            r6.G(r1, r0)
        L20e:
            int r0 = r5.bitField0_
            r1 = 8388608(0x800000, float:1.1754944E-38)
            r0 = r0 & r1
            if (r0 == 0) goto L21c
            r0 = 34
            float r1 = r5.vocalsControlMinLevel_
            r6.G(r1, r0)
        L21c:
            int r0 = r5.bitField0_
            r1 = 16777216(0x1000000, float:2.3509887E-38)
            r0 = r0 & r1
            if (r0 == 0) goto L22a
            r0 = 35
            boolean r1 = r5.vocalsControlContinuous_
            r6.x(r0, r1)
        L22a:
            int r0 = r5.bitField0_
            r1 = 33554432(0x2000000, float:9.403955E-38)
            r0 = r0 & r1
            if (r0 == 0) goto L238
            r0 = 36
            double r1 = r5.sleepTimerTime_
            r6.B(r0, r1)
        L238:
            int r0 = r5.bitField0_
            r1 = 67108864(0x4000000, float:1.5046328E-36)
            r0 = r0 & r1
            if (r0 == 0) goto L246
            int r0 = r5.sleepTimerStopMode_
            r1 = 38
            r6.H(r1, r0)
        L246:
            int r0 = r5.bitField0_
            r1 = 134217728(0x8000000, float:3.85186E-34)
            r0 = r0 & r1
            if (r0 == 0) goto L254
            r0 = 39
            double r1 = r5.sleepTimerFireDate_
            r6.B(r0, r1)
        L254:
            int r0 = r5.bitField0_
            r1 = 268435456(0x10000000, float:2.524355E-29)
            r0 = r0 & r1
            if (r0 == 0) goto L262
            r0 = 40
            java.lang.Object r1 = r5.tailInsertionContentItemID_
            com.google.protobuf.I.writeString(r6, r0, r1)
        L262:
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            r5.writeTo(r6)
            return
    }
}
