package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class CommandOptionsProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder {
    public static final int ALWAYSIGNOREDURINGCALL_FIELD_NUMBER = 68;
    public static final int ALWAYSIGNOREDURINGSHAREPLAY_FIELD_NUMBER = 69;
    public static final int APPLICATIONUSERIDENTITY_FIELD_NUMBER = 77;
    public static final int ASSISTANTCOMMANDSENDTIMESTAMP_FIELD_NUMBER = 64;
    public static final int ASSISTANTTTSENDTIMESTAMP_FIELD_NUMBER = 63;
    public static final int ASSOCIATEDPARTICIPANTIDENTIFIER_FIELD_NUMBER = 84;
    public static final int BEGINSEEK_FIELD_NUMBER = 40;
    public static final int COMMANDID_FIELD_NUMBER = 32;
    public static final int COMMANDSEQUENCEUUID_FIELD_NUMBER = 70;
    public static final int COMMANDTIMEOUT_FIELD_NUMBER = 62;
    public static final int CONTENTITEMID_FIELD_NUMBER = 24;
    public static final int CONTEXTID_FIELD_NUMBER = 19;
    private static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf DEFAULT_INSTANCE = null;
    public static final int DESIREDSESSIONID_FIELD_NUMBER = 67;
    public static final int DESTINATIONAPPDISPLAYID_FIELD_NUMBER = 16;
    public static final int DESTINATIONDEVICEUIDS_FIELD_NUMBER = 66;
    public static final int ENDSEEK_FIELD_NUMBER = 41;
    public static final int EVENTNOTICEIDENTIFIER_FIELD_NUMBER = 60;
    public static final int EVENTNOTICETYPE_FIELD_NUMBER = 59;
    public static final int EXTERNALPLAYERCOMMAND_FIELD_NUMBER = 4;
    public static final int HOMEKITUSERIDENTIFIER_FIELD_NUMBER = 49;
    public static final int INSERTAFTERCONTENTITEMID_FIELD_NUMBER = 29;
    public static final int INSERTBEFORECONTENTITEMID_FIELD_NUMBER = 44;
    public static final int LANGUAGEOPTION_FIELD_NUMBER = 27;
    public static final int MEDIATYPE_FIELD_NUMBER = 3;
    public static final int NEGATIVE_FIELD_NUMBER = 8;
    public static final int NOWPLAYINGCONTENTITEMID_FIELD_NUMBER = 30;
    public static final int ORIGINATEDFROMREMOTEDEVICE_FIELD_NUMBER = 71;
    public static final int ORIGINATINGDEVICEUID_FIELD_NUMBER = 65;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> PARSER = null;
    public static final int PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER = 58;
    public static final int PLAYBACKPOSITION_FIELD_NUMBER = 9;
    public static final int PLAYBACKQUEUECONTEXT_FIELD_NUMBER = 28;
    public static final int PLAYBACKQUEUEDESTINATIONOFFSET_FIELD_NUMBER = 26;
    public static final int PLAYBACKQUEUEINSERTIONPOSITION_FIELD_NUMBER = 23;
    public static final int PLAYBACKQUEUEOFFSET_FIELD_NUMBER = 25;
    public static final int PLAYBACKRATE_FIELD_NUMBER = 6;
    public static final int PLAYBACKSESSIONFILEPATH_FIELD_NUMBER = 53;
    public static final int PLAYBACKSESSIONIDENTIFIER_FIELD_NUMBER = 51;
    public static final int PLAYBACKSESSIONMETADATA_FIELD_NUMBER = 55;
    public static final int PLAYBACKSESSIONPRIORITY_FIELD_NUMBER = 52;
    public static final int PLAYBACKSESSIONREVISION_FIELD_NUMBER = 54;
    public static final int PLAYBACKSESSIONTYPE_FIELD_NUMBER = 56;
    public static final int PLAYBACKSESSION_FIELD_NUMBER = 42;
    public static final int PREPAREFORSETQUEUEISPROACTIVE_FIELD_NUMBER = 74;
    public static final int PREPAREFORSETQUEUEPROACTIVEREASONTYPE_FIELD_NUMBER = 76;
    public static final int PREPAREFORSETQUEUEPROACTIVEREASON_FIELD_NUMBER = 75;
    public static final int PRESERVESQUEUEENDACTION_FIELD_NUMBER = 48;
    public static final int PRESERVESREPEATMODE_FIELD_NUMBER = 46;
    public static final int PRESERVESSHUFFLEMODE_FIELD_NUMBER = 47;
    public static final int QUEUEENDACTION_FIELD_NUMBER = 45;
    public static final int RADIOSTATIONHASH_FIELD_NUMBER = 14;
    public static final int RADIOSTATIONID_FIELD_NUMBER = 13;
    public static final int RATING_FIELD_NUMBER = 7;
    public static final int REMOTECONTROLINTERFACE_FIELD_NUMBER = 34;
    public static final int REPEATMODE_FIELD_NUMBER = 10;
    public static final int REPLACEINTENT_FIELD_NUMBER = 31;
    public static final int REQUESTDEFERMENTTOPLAYBACKQUEUEPOSITION_FIELD_NUMBER = 18;
    public static final int SENDERID_FIELD_NUMBER = 33;
    public static final int SENDOPTIONS_FIELD_NUMBER = 17;
    public static final int SHAREDPLAYBACKSESSIONIDENTIFIER_FIELD_NUMBER = 61;
    public static final int SHOULDBEGINRADIOPLAYBACK_FIELD_NUMBER = 22;
    public static final int SHOULDOVERRIDEMANUALLYCURATEDQUEUE_FIELD_NUMBER = 20;
    public static final int SHUFFLEMODE_FIELD_NUMBER = 11;
    public static final int SIRISEARCHDATASETIDENTIFIER_FIELD_NUMBER = 73;
    public static final int SIRITURNIDENTIFIER_FIELD_NUMBER = 72;
    public static final int SKIPINTERVAL_FIELD_NUMBER = 5;
    public static final int SLEEPTIMERSTOPMODE_FIELD_NUMBER = 86;
    public static final int SLEEPTIMERTIME_FIELD_NUMBER = 85;
    public static final int SOURCEID_FIELD_NUMBER = 2;
    public static final int STATIONURL_FIELD_NUMBER = 21;
    public static final int SYSTEMAPPPLAYBACKQUEUEDATA_FIELD_NUMBER = 15;
    public static final int SYSTEMAPPPLAYBACKQUEUE_FIELD_NUMBER = 78;
    public static final int TRACKID_FIELD_NUMBER = 12;
    public static final int TRUECOMPLETION_FIELD_NUMBER = 57;
    public static final int USERIDENTITYDATA_FIELD_NUMBER = 43;
    public static final int VERIFYSUPPORTEDCOMMANDS_FIELD_NUMBER = 50;
    public static final int VOCALSCONTROLACTIVE_FIELD_NUMBER = 79;
    public static final int VOCALSCONTROLCONTINUOUS_FIELD_NUMBER = 83;
    public static final int VOCALSCONTROLLEVEL_FIELD_NUMBER = 80;
    public static final int VOCALSCONTROLMAXLEVEL_FIELD_NUMBER = 82;
    public static final int VOCALSCONTROLMINLEVEL_FIELD_NUMBER = 81;
    private static final long serialVersionUID = 0;
    private boolean alwaysIgnoreDuringCall_;
    private boolean alwaysIgnoreDuringSharePlay_;
    private com.google.protobuf.AbstractC4890h applicationUserIdentity_;
    private double assistantCommandSendTimestamp_;
    private double assistantTTSEndTimestamp_;
    private volatile java.lang.Object associatedParticipantIdentifier_;
    private boolean beginSeek_;
    private int bitField0_;
    private int bitField1_;
    private int bitField2_;
    private volatile java.lang.Object commandID_;
    private volatile java.lang.Object commandSequenceUUID_;
    private double commandTimeout_;
    private volatile java.lang.Object contentItemID_;
    private volatile java.lang.Object contextID_;
    private volatile java.lang.Object desiredSessionID_;
    private volatile java.lang.Object destinationAppDisplayID_;
    private com.google.protobuf.AbstractC4890h destinationDeviceUIDs_;
    private boolean endSeek_;
    private volatile java.lang.Object eventNoticeIdentifier_;
    private volatile java.lang.Object eventNoticeType_;
    private boolean externalPlayerCommand_;
    private volatile java.lang.Object homeKitUserIdentifier_;
    private volatile java.lang.Object insertAfterContentItemID_;
    private volatile java.lang.Object insertBeforeContentItemID_;
    private com.google.protobuf.AbstractC4890h languageOption_;
    private volatile java.lang.Object mediaType_;
    private byte memoizedIsInitialized;
    private boolean negative_;
    private volatile java.lang.Object nowPlayingContentItemID_;
    private boolean originatedFromRemoteDevice_;
    private volatile java.lang.Object originatingDeviceUID_;
    private volatile java.lang.Object playbackAuthorizationToken_;
    private double playbackPosition_;
    private com.google.protobuf.AbstractC4890h playbackQueueContext_;
    private int playbackQueueDestinationOffset_;
    private int playbackQueueInsertionPosition_;
    private int playbackQueueOffset_;
    private float playbackRate_;
    private volatile java.lang.Object playbackSessionFilePath_;
    private volatile java.lang.Object playbackSessionIdentifier_;
    private com.google.protobuf.AbstractC4890h playbackSessionMetadata_;
    private int playbackSessionPriority_;
    private volatile java.lang.Object playbackSessionRevision_;
    private volatile java.lang.Object playbackSessionType_;
    private com.google.protobuf.AbstractC4890h playbackSession_;
    private boolean prepareForSetQueueIsProactive_;
    private int prepareForSetQueueProactiveReasonType_;
    private volatile java.lang.Object prepareForSetQueueProactiveReason_;
    private boolean preservesQueueEndAction_;
    private boolean preservesRepeatMode_;
    private boolean preservesShuffleMode_;
    private int queueEndAction_;
    private volatile java.lang.Object radioStationHash_;
    private long radioStationID_;
    private float rating_;
    private volatile java.lang.Object remoteControlInterface_;
    private int repeatMode_;
    private int replaceIntent_;
    private boolean requestDefermentToPlaybackQueuePosition_;
    private int sendOptions_;
    private volatile java.lang.Object senderID_;
    private volatile java.lang.Object sharedPlaybackSessionIdentifier_;
    private boolean shouldBeginRadioPlayback_;
    private boolean shouldOverrideManuallyCuratedQueue_;
    private int shuffleMode_;
    private volatile java.lang.Object siriSearchDataSetIdentifier_;
    private volatile java.lang.Object siriTurnIdentifier_;
    private float skipInterval_;
    private int sleepTimerStopMode_;
    private double sleepTimerTime_;
    private volatile java.lang.Object sourceID_;
    private volatile java.lang.Object stationURL_;
    private com.google.protobuf.AbstractC4890h systemAppPlaybackQueueData_;
    private com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf systemAppPlaybackQueue_;
    private long trackID_;
    private boolean trueCompletion_;
    private com.google.protobuf.AbstractC4890h userIdentityData_;
    private boolean verifySupportedCommands_;
    private boolean vocalsControlActive_;
    private boolean vocalsControlContinuous_;
    private float vocalsControlLevel_;
    private float vocalsControlMaxLevel_;
    private float vocalsControlMinLevel_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder {
        private boolean alwaysIgnoreDuringCall_;
        private boolean alwaysIgnoreDuringSharePlay_;
        private com.google.protobuf.AbstractC4890h applicationUserIdentity_;
        private double assistantCommandSendTimestamp_;
        private double assistantTTSEndTimestamp_;
        private java.lang.Object associatedParticipantIdentifier_;
        private boolean beginSeek_;
        private int bitField0_;
        private int bitField1_;
        private int bitField2_;
        private java.lang.Object commandID_;
        private java.lang.Object commandSequenceUUID_;
        private double commandTimeout_;
        private java.lang.Object contentItemID_;
        private java.lang.Object contextID_;
        private java.lang.Object desiredSessionID_;
        private java.lang.Object destinationAppDisplayID_;
        private com.google.protobuf.AbstractC4890h destinationDeviceUIDs_;
        private boolean endSeek_;
        private java.lang.Object eventNoticeIdentifier_;
        private java.lang.Object eventNoticeType_;
        private boolean externalPlayerCommand_;
        private java.lang.Object homeKitUserIdentifier_;
        private java.lang.Object insertAfterContentItemID_;
        private java.lang.Object insertBeforeContentItemID_;
        private com.google.protobuf.AbstractC4890h languageOption_;
        private java.lang.Object mediaType_;
        private boolean negative_;
        private java.lang.Object nowPlayingContentItemID_;
        private boolean originatedFromRemoteDevice_;
        private java.lang.Object originatingDeviceUID_;
        private java.lang.Object playbackAuthorizationToken_;
        private double playbackPosition_;
        private com.google.protobuf.AbstractC4890h playbackQueueContext_;
        private int playbackQueueDestinationOffset_;
        private int playbackQueueInsertionPosition_;
        private int playbackQueueOffset_;
        private float playbackRate_;
        private java.lang.Object playbackSessionFilePath_;
        private java.lang.Object playbackSessionIdentifier_;
        private com.google.protobuf.AbstractC4890h playbackSessionMetadata_;
        private int playbackSessionPriority_;
        private java.lang.Object playbackSessionRevision_;
        private java.lang.Object playbackSessionType_;
        private com.google.protobuf.AbstractC4890h playbackSession_;
        private boolean prepareForSetQueueIsProactive_;
        private int prepareForSetQueueProactiveReasonType_;
        private java.lang.Object prepareForSetQueueProactiveReason_;
        private boolean preservesQueueEndAction_;
        private boolean preservesRepeatMode_;
        private boolean preservesShuffleMode_;
        private int queueEndAction_;
        private java.lang.Object radioStationHash_;
        private long radioStationID_;
        private float rating_;
        private java.lang.Object remoteControlInterface_;
        private int repeatMode_;
        private int replaceIntent_;
        private boolean requestDefermentToPlaybackQueuePosition_;
        private int sendOptions_;
        private java.lang.Object senderID_;
        private java.lang.Object sharedPlaybackSessionIdentifier_;
        private boolean shouldBeginRadioPlayback_;
        private boolean shouldOverrideManuallyCuratedQueue_;
        private int shuffleMode_;
        private java.lang.Object siriSearchDataSetIdentifier_;
        private java.lang.Object siriTurnIdentifier_;
        private float skipInterval_;
        private int sleepTimerStopMode_;
        private double sleepTimerTime_;
        private java.lang.Object sourceID_;
        private java.lang.Object stationURL_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder> systemAppPlaybackQueueBuilder_;
        private com.google.protobuf.AbstractC4890h systemAppPlaybackQueueData_;
        private com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf systemAppPlaybackQueue_;
        private long trackID_;
        private boolean trueCompletion_;
        private com.google.protobuf.AbstractC4890h userIdentityData_;
        private boolean verifySupportedCommands_;
        private boolean vocalsControlActive_;
        private boolean vocalsControlContinuous_;
        private float vocalsControlLevel_;
        private float vocalsControlMaxLevel_;
        private float vocalsControlMinLevel_;

        private Builder() {
                r3 = this;
                r3.<init>()
                java.lang.String r0 = ""
                r3.sourceID_ = r0
                r3.mediaType_ = r0
                r1 = 0
                r3.repeatMode_ = r1
                r3.shuffleMode_ = r1
                r3.contextID_ = r0
                r3.radioStationHash_ = r0
                com.google.protobuf.h$h r2 = com.google.protobuf.AbstractC4890h.f55854b
                r3.systemAppPlaybackQueueData_ = r2
                r3.destinationAppDisplayID_ = r0
                r3.sendOptions_ = r1
                r3.stationURL_ = r0
                r3.contentItemID_ = r0
                r3.languageOption_ = r2
                r3.playbackQueueContext_ = r2
                r3.insertAfterContentItemID_ = r0
                r3.nowPlayingContentItemID_ = r0
                r3.replaceIntent_ = r1
                r3.commandID_ = r0
                r3.senderID_ = r0
                r3.remoteControlInterface_ = r0
                r3.playbackSession_ = r2
                r3.userIdentityData_ = r2
                r3.insertBeforeContentItemID_ = r0
                r3.queueEndAction_ = r1
                r3.homeKitUserIdentifier_ = r0
                r3.playbackSessionIdentifier_ = r0
                r3.playbackSessionPriority_ = r1
                r3.playbackSessionFilePath_ = r0
                r3.playbackSessionRevision_ = r0
                r3.playbackSessionMetadata_ = r2
                r3.playbackSessionType_ = r0
                r3.playbackAuthorizationToken_ = r0
                r3.eventNoticeType_ = r0
                r3.eventNoticeIdentifier_ = r0
                r3.sharedPlaybackSessionIdentifier_ = r0
                r3.originatingDeviceUID_ = r0
                r3.destinationDeviceUIDs_ = r2
                r3.desiredSessionID_ = r0
                r3.commandSequenceUUID_ = r0
                r3.siriTurnIdentifier_ = r0
                r3.siriSearchDataSetIdentifier_ = r0
                r3.prepareForSetQueueProactiveReason_ = r0
                r3.prepareForSetQueueProactiveReasonType_ = r1
                r3.applicationUserIdentity_ = r2
                r3.associatedParticipantIdentifier_ = r0
                r3.sleepTimerStopMode_ = r1
                r3.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private Builder(com.google.protobuf.I.c r3) {
                r2 = this;
                r2.<init>(r3)
                java.lang.String r3 = ""
                r2.sourceID_ = r3
                r2.mediaType_ = r3
                r0 = 0
                r2.repeatMode_ = r0
                r2.shuffleMode_ = r0
                r2.contextID_ = r3
                r2.radioStationHash_ = r3
                com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                r2.systemAppPlaybackQueueData_ = r1
                r2.destinationAppDisplayID_ = r3
                r2.sendOptions_ = r0
                r2.stationURL_ = r3
                r2.contentItemID_ = r3
                r2.languageOption_ = r1
                r2.playbackQueueContext_ = r1
                r2.insertAfterContentItemID_ = r3
                r2.nowPlayingContentItemID_ = r3
                r2.replaceIntent_ = r0
                r2.commandID_ = r3
                r2.senderID_ = r3
                r2.remoteControlInterface_ = r3
                r2.playbackSession_ = r1
                r2.userIdentityData_ = r1
                r2.insertBeforeContentItemID_ = r3
                r2.queueEndAction_ = r0
                r2.homeKitUserIdentifier_ = r3
                r2.playbackSessionIdentifier_ = r3
                r2.playbackSessionPriority_ = r0
                r2.playbackSessionFilePath_ = r3
                r2.playbackSessionRevision_ = r3
                r2.playbackSessionMetadata_ = r1
                r2.playbackSessionType_ = r3
                r2.playbackAuthorizationToken_ = r3
                r2.eventNoticeType_ = r3
                r2.eventNoticeIdentifier_ = r3
                r2.sharedPlaybackSessionIdentifier_ = r3
                r2.originatingDeviceUID_ = r3
                r2.destinationDeviceUIDs_ = r1
                r2.desiredSessionID_ = r3
                r2.commandSequenceUUID_ = r3
                r2.siriTurnIdentifier_ = r3
                r2.siriSearchDataSetIdentifier_ = r3
                r2.prepareForSetQueueProactiveReason_ = r3
                r2.prepareForSetQueueProactiveReasonType_ = r0
                r2.applicationUserIdentity_ = r1
                r2.associatedParticipantIdentifier_ = r3
                r2.sleepTimerStopMode_ = r0
                r2.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r5) {
                r4 = this;
                int r0 = r4.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r4.sourceID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Y0(r5, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r4.mediaType_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.g0(r5, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                boolean r2 = r4.externalPlayerCommand_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.b0(r5, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                float r2 = r4.skipInterval_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.V0(r5, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                float r2 = r4.playbackRate_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.r0(r5, r2)
                r1 = r1 | 16
            L3a:
                r2 = r0 & 32
                if (r2 == 0) goto L45
                float r2 = r4.rating_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.I0(r5, r2)
                r1 = r1 | 32
            L45:
                r2 = r0 & 64
                if (r2 == 0) goto L50
                boolean r2 = r4.negative_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.h0(r5, r2)
                r1 = r1 | 64
            L50:
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L5b
                double r2 = r4.playbackPosition_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.m0(r5, r2)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L5b:
                r2 = r0 & 256(0x100, float:3.59E-43)
                if (r2 == 0) goto L66
                int r2 = r4.repeatMode_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.K0(r5, r2)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L66:
                r2 = r0 & 512(0x200, float:7.17E-43)
                if (r2 == 0) goto L71
                int r2 = r4.shuffleMode_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.S0(r5, r2)
                r1 = r1 | 512(0x200, float:7.17E-43)
            L71:
                r2 = r0 & 1024(0x400, float:1.435E-42)
                if (r2 == 0) goto L7c
                java.lang.Object r2 = r4.contextID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.U(r5, r2)
                r1 = r1 | 1024(0x400, float:1.435E-42)
            L7c:
                r2 = r0 & 2048(0x800, float:2.87E-42)
                if (r2 == 0) goto L87
                long r2 = r4.trackID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.c1(r5, r2)
                r1 = r1 | 2048(0x800, float:2.87E-42)
            L87:
                r2 = r0 & 4096(0x1000, float:5.74E-42)
                if (r2 == 0) goto L92
                long r2 = r4.radioStationID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.H0(r5, r2)
                r1 = r1 | 4096(0x1000, float:5.74E-42)
            L92:
                r2 = r0 & 8192(0x2000, float:1.148E-41)
                if (r2 == 0) goto L9d
                java.lang.Object r2 = r4.radioStationHash_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.G0(r5, r2)
                r1 = r1 | 8192(0x2000, float:1.148E-41)
            L9d:
                r2 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r2 == 0) goto La8
                com.google.protobuf.h r2 = r4.systemAppPlaybackQueueData_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.a1(r5, r2)
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
            La8:
                r2 = 32768(0x8000, float:4.5918E-41)
                r3 = r0 & r2
                if (r3 == 0) goto Lb5
                java.lang.Object r3 = r4.destinationAppDisplayID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.W(r5, r3)
                r1 = r1 | r2
            Lb5:
                r2 = 65536(0x10000, float:9.1835E-41)
                r3 = r0 & r2
                if (r3 == 0) goto Lc1
                int r3 = r4.sendOptions_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.N0(r5, r3)
                r1 = r1 | r2
            Lc1:
                r2 = 131072(0x20000, float:1.83671E-40)
                r3 = r0 & r2
                if (r3 == 0) goto Lcd
                boolean r3 = r4.requestDefermentToPlaybackQueuePosition_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.M0(r5, r3)
                r1 = r1 | r2
            Lcd:
                r2 = 262144(0x40000, float:3.67342E-40)
                r3 = r0 & r2
                if (r3 == 0) goto Ld9
                boolean r3 = r4.shouldOverrideManuallyCuratedQueue_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.R0(r5, r3)
                r1 = r1 | r2
            Ld9:
                r2 = 524288(0x80000, float:7.34684E-40)
                r3 = r0 & r2
                if (r3 == 0) goto Le5
                java.lang.Object r3 = r4.stationURL_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Z0(r5, r3)
                r1 = r1 | r2
            Le5:
                r2 = 1048576(0x100000, float:1.469368E-39)
                r3 = r0 & r2
                if (r3 == 0) goto Lf1
                boolean r3 = r4.shouldBeginRadioPlayback_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Q0(r5, r3)
                r1 = r1 | r2
            Lf1:
                r2 = 2097152(0x200000, float:2.938736E-39)
                r3 = r0 & r2
                if (r3 == 0) goto Lfd
                int r3 = r4.playbackQueueInsertionPosition_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.p0(r5, r3)
                r1 = r1 | r2
            Lfd:
                r2 = 4194304(0x400000, float:5.877472E-39)
                r3 = r0 & r2
                if (r3 == 0) goto L109
                java.lang.Object r3 = r4.contentItemID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.T(r5, r3)
                r1 = r1 | r2
            L109:
                r2 = 8388608(0x800000, float:1.1754944E-38)
                r3 = r0 & r2
                if (r3 == 0) goto L115
                int r3 = r4.playbackQueueOffset_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.q0(r5, r3)
                r1 = r1 | r2
            L115:
                r2 = 16777216(0x1000000, float:2.3509887E-38)
                r3 = r0 & r2
                if (r3 == 0) goto L121
                int r3 = r4.playbackQueueDestinationOffset_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.o0(r5, r3)
                r1 = r1 | r2
            L121:
                r2 = 33554432(0x2000000, float:9.403955E-38)
                r3 = r0 & r2
                if (r3 == 0) goto L12d
                com.google.protobuf.h r3 = r4.languageOption_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.f0(r5, r3)
                r1 = r1 | r2
            L12d:
                r2 = 67108864(0x4000000, float:1.5046328E-36)
                r3 = r0 & r2
                if (r3 == 0) goto L139
                com.google.protobuf.h r3 = r4.playbackQueueContext_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.n0(r5, r3)
                r1 = r1 | r2
            L139:
                r2 = 134217728(0x8000000, float:3.85186E-34)
                r3 = r0 & r2
                if (r3 == 0) goto L145
                java.lang.Object r3 = r4.insertAfterContentItemID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.d0(r5, r3)
                r1 = r1 | r2
            L145:
                r2 = 268435456(0x10000000, float:2.524355E-29)
                r3 = r0 & r2
                if (r3 == 0) goto L151
                java.lang.Object r3 = r4.nowPlayingContentItemID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.i0(r5, r3)
                r1 = r1 | r2
            L151:
                r2 = 536870912(0x20000000, float:1.0842022E-19)
                r2 = r2 & r0
                if (r2 == 0) goto L15e
                int r2 = r4.replaceIntent_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.L0(r5, r2)
                r2 = 536870912(0x20000000, float:1.0842022E-19)
                r1 = r1 | r2
            L15e:
                r2 = 1073741824(0x40000000, float:2.0)
                r2 = r2 & r0
                if (r2 == 0) goto L16b
                java.lang.Object r2 = r4.commandID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Q(r5, r2)
                r2 = 1073741824(0x40000000, float:2.0)
                r1 = r1 | r2
            L16b:
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r0 & r2
                if (r0 == 0) goto L178
                java.lang.Object r4 = r4.senderID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.O0(r5, r4)
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 | r4
            L178:
                int r4 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.b(r5)
                r4 = r4 | r1
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.N(r5, r4)
                return
        }

        private void buildPartial1(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r6) {
                r5 = this;
                int r0 = r5.bitField1_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r5.remoteControlInterface_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.J0(r6, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                boolean r2 = r5.beginSeek_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.M(r6, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                boolean r2 = r5.endSeek_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Y(r6, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                com.google.protobuf.h r2 = r5.playbackSession_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.y0(r6, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                com.google.protobuf.h r2 = r5.userIdentityData_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.e1(r6, r2)
                r1 = r1 | 16
            L3a:
                r2 = r0 & 32
                if (r2 == 0) goto L45
                java.lang.Object r2 = r5.insertBeforeContentItemID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.e0(r6, r2)
                r1 = r1 | 32
            L45:
                r2 = r0 & 64
                if (r2 == 0) goto L50
                int r2 = r5.queueEndAction_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.F0(r6, r2)
                r1 = r1 | 64
            L50:
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L5b
                boolean r2 = r5.preservesRepeatMode_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.D0(r6, r2)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L5b:
                r2 = r0 & 256(0x100, float:3.59E-43)
                if (r2 == 0) goto L66
                boolean r2 = r5.preservesShuffleMode_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.E0(r6, r2)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L66:
                r2 = r0 & 512(0x200, float:7.17E-43)
                if (r2 == 0) goto L71
                boolean r2 = r5.preservesQueueEndAction_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.C0(r6, r2)
                r1 = r1 | 512(0x200, float:7.17E-43)
            L71:
                r2 = r0 & 1024(0x400, float:1.435E-42)
                if (r2 == 0) goto L7c
                java.lang.Object r2 = r5.homeKitUserIdentifier_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.c0(r6, r2)
                r1 = r1 | 1024(0x400, float:1.435E-42)
            L7c:
                r2 = r0 & 2048(0x800, float:2.87E-42)
                if (r2 == 0) goto L87
                boolean r2 = r5.verifySupportedCommands_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.f1(r6, r2)
                r1 = r1 | 2048(0x800, float:2.87E-42)
            L87:
                r2 = r0 & 4096(0x1000, float:5.74E-42)
                if (r2 == 0) goto L92
                java.lang.Object r2 = r5.playbackSessionIdentifier_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.t0(r6, r2)
                r1 = r1 | 4096(0x1000, float:5.74E-42)
            L92:
                r2 = r0 & 8192(0x2000, float:1.148E-41)
                if (r2 == 0) goto L9d
                int r2 = r5.playbackSessionPriority_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.v0(r6, r2)
                r1 = r1 | 8192(0x2000, float:1.148E-41)
            L9d:
                r2 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r2 == 0) goto La8
                java.lang.Object r2 = r5.playbackSessionFilePath_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.s0(r6, r2)
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
            La8:
                r2 = 32768(0x8000, float:4.5918E-41)
                r3 = r0 & r2
                if (r3 == 0) goto Lb5
                java.lang.Object r3 = r5.playbackSessionRevision_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.w0(r6, r3)
                r1 = r1 | r2
            Lb5:
                r2 = 65536(0x10000, float:9.1835E-41)
                r3 = r0 & r2
                if (r3 == 0) goto Lc1
                com.google.protobuf.h r3 = r5.playbackSessionMetadata_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.u0(r6, r3)
                r1 = r1 | r2
            Lc1:
                r2 = 131072(0x20000, float:1.83671E-40)
                r3 = r0 & r2
                if (r3 == 0) goto Lcd
                java.lang.Object r3 = r5.playbackSessionType_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.x0(r6, r3)
                r1 = r1 | r2
            Lcd:
                r2 = 262144(0x40000, float:3.67342E-40)
                r3 = r0 & r2
                if (r3 == 0) goto Ld9
                boolean r3 = r5.trueCompletion_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.d1(r6, r3)
                r1 = r1 | r2
            Ld9:
                r2 = 524288(0x80000, float:7.34684E-40)
                r3 = r0 & r2
                if (r3 == 0) goto Le5
                java.lang.Object r3 = r5.playbackAuthorizationToken_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.l0(r6, r3)
                r1 = r1 | r2
            Le5:
                r2 = 1048576(0x100000, float:1.469368E-39)
                r3 = r0 & r2
                if (r3 == 0) goto Lf1
                java.lang.Object r3 = r5.eventNoticeType_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.a0(r6, r3)
                r1 = r1 | r2
            Lf1:
                r2 = 2097152(0x200000, float:2.938736E-39)
                r3 = r0 & r2
                if (r3 == 0) goto Lfd
                java.lang.Object r3 = r5.eventNoticeIdentifier_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Z(r6, r3)
                r1 = r1 | r2
            Lfd:
                r2 = 4194304(0x400000, float:5.877472E-39)
                r3 = r0 & r2
                if (r3 == 0) goto L109
                java.lang.Object r3 = r5.sharedPlaybackSessionIdentifier_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.P0(r6, r3)
                r1 = r1 | r2
            L109:
                r2 = 8388608(0x800000, float:1.1754944E-38)
                r3 = r0 & r2
                if (r3 == 0) goto L115
                double r3 = r5.commandTimeout_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.S(r6, r3)
                r1 = r1 | r2
            L115:
                r2 = 16777216(0x1000000, float:2.3509887E-38)
                r3 = r0 & r2
                if (r3 == 0) goto L121
                double r3 = r5.assistantTTSEndTimestamp_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.K(r6, r3)
                r1 = r1 | r2
            L121:
                r2 = 33554432(0x2000000, float:9.403955E-38)
                r3 = r0 & r2
                if (r3 == 0) goto L12d
                double r3 = r5.assistantCommandSendTimestamp_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.J(r6, r3)
                r1 = r1 | r2
            L12d:
                r2 = 67108864(0x4000000, float:1.5046328E-36)
                r3 = r0 & r2
                if (r3 == 0) goto L139
                java.lang.Object r3 = r5.originatingDeviceUID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.k0(r6, r3)
                r1 = r1 | r2
            L139:
                r2 = 134217728(0x8000000, float:3.85186E-34)
                r3 = r0 & r2
                if (r3 == 0) goto L145
                com.google.protobuf.h r3 = r5.destinationDeviceUIDs_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.X(r6, r3)
                r1 = r1 | r2
            L145:
                r2 = 268435456(0x10000000, float:2.524355E-29)
                r3 = r0 & r2
                if (r3 == 0) goto L151
                java.lang.Object r3 = r5.desiredSessionID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.V(r6, r3)
                r1 = r1 | r2
            L151:
                r2 = 536870912(0x20000000, float:1.0842022E-19)
                r2 = r2 & r0
                if (r2 == 0) goto L15e
                boolean r2 = r5.alwaysIgnoreDuringCall_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.G(r6, r2)
                r2 = 536870912(0x20000000, float:1.0842022E-19)
                r1 = r1 | r2
            L15e:
                r2 = 1073741824(0x40000000, float:2.0)
                r2 = r2 & r0
                if (r2 == 0) goto L16b
                boolean r2 = r5.alwaysIgnoreDuringSharePlay_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.H(r6, r2)
                r2 = 1073741824(0x40000000, float:2.0)
                r1 = r1 | r2
            L16b:
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r0 & r2
                if (r0 == 0) goto L178
                java.lang.Object r5 = r5.commandSequenceUUID_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.R(r6, r5)
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 | r5
            L178:
                int r5 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.c(r6)
                r5 = r5 | r1
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.O(r6, r5)
                return
        }

        private void buildPartial2(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r5) {
                r4 = this;
                int r0 = r4.bitField2_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                boolean r1 = r4.originatedFromRemoteDevice_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.j0(r5, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L19
                java.lang.Object r2 = r4.siriTurnIdentifier_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.U0(r5, r2)
                r1 = r1 | 2
            L19:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                java.lang.Object r2 = r4.siriSearchDataSetIdentifier_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.T0(r5, r2)
                r1 = r1 | 4
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                boolean r2 = r4.prepareForSetQueueIsProactive_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.z0(r5, r2)
                r1 = r1 | 8
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L3a
                java.lang.Object r2 = r4.prepareForSetQueueProactiveReason_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.B0(r5, r2)
                r1 = r1 | 16
            L3a:
                r2 = r0 & 32
                if (r2 == 0) goto L45
                int r2 = r4.prepareForSetQueueProactiveReasonType_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.A0(r5, r2)
                r1 = r1 | 32
            L45:
                r2 = r0 & 64
                if (r2 == 0) goto L50
                com.google.protobuf.h r2 = r4.applicationUserIdentity_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.I(r5, r2)
                r1 = r1 | 64
            L50:
                r2 = r0 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L66
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder> r2 = r4.systemAppPlaybackQueueBuilder_
                if (r2 != 0) goto L5b
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r2 = r4.systemAppPlaybackQueue_
                goto L61
            L5b:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r2 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r2
            L61:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.b1(r5, r2)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L66:
                r2 = r0 & 256(0x100, float:3.59E-43)
                if (r2 == 0) goto L71
                boolean r2 = r4.vocalsControlActive_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.g1(r5, r2)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L71:
                r2 = r0 & 512(0x200, float:7.17E-43)
                if (r2 == 0) goto L7c
                float r2 = r4.vocalsControlLevel_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.i1(r5, r2)
                r1 = r1 | 512(0x200, float:7.17E-43)
            L7c:
                r2 = r0 & 1024(0x400, float:1.435E-42)
                if (r2 == 0) goto L87
                float r2 = r4.vocalsControlMinLevel_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.k1(r5, r2)
                r1 = r1 | 1024(0x400, float:1.435E-42)
            L87:
                r2 = r0 & 2048(0x800, float:2.87E-42)
                if (r2 == 0) goto L92
                float r2 = r4.vocalsControlMaxLevel_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.j1(r5, r2)
                r1 = r1 | 2048(0x800, float:2.87E-42)
            L92:
                r2 = r0 & 4096(0x1000, float:5.74E-42)
                if (r2 == 0) goto L9d
                boolean r2 = r4.vocalsControlContinuous_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.h1(r5, r2)
                r1 = r1 | 4096(0x1000, float:5.74E-42)
            L9d:
                r2 = r0 & 8192(0x2000, float:1.148E-41)
                if (r2 == 0) goto La8
                java.lang.Object r2 = r4.associatedParticipantIdentifier_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.L(r5, r2)
                r1 = r1 | 8192(0x2000, float:1.148E-41)
            La8:
                r2 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r2 == 0) goto Lb3
                double r2 = r4.sleepTimerTime_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.X0(r5, r2)
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
            Lb3:
                r2 = 32768(0x8000, float:4.5918E-41)
                r0 = r0 & r2
                if (r0 == 0) goto Lbf
                int r4 = r4.sleepTimerStopMode_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.W0(r5, r4)
                r1 = r1 | r2
            Lbf:
                int r4 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.d(r5)
                r4 = r4 | r1
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.P(r5, r4)
                return
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRCommandOptionsProto.internal_static_CommandOptionsProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder> getSystemAppPlaybackQueueFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder> r0 = r4.systemAppPlaybackQueueBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = r4.getSystemAppPlaybackQueue()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.systemAppPlaybackQueueBuilder_ = r0
                r0 = 0
                r4.systemAppPlaybackQueue_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder> r4 = r4.systemAppPlaybackQueueBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.access$000()
                if (r0 == 0) goto L9
                r1.getSystemAppPlaybackQueueFieldBuilder()
            L9:
                return
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf
                r0.<init>(r2)
                int r1 = r2.bitField0_
                if (r1 == 0) goto Lc
                r2.buildPartial0(r0)
            Lc:
                int r1 = r2.bitField1_
                if (r1 == 0) goto L13
                r2.buildPartial1(r0)
            L13:
                int r1 = r2.bitField2_
                if (r1 == 0) goto L1a
                r2.buildPartial2(r0)
            L1a:
                r2.onBuilt()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clear() {
                r7 = this;
                super.clear()
                r0 = 0
                r7.bitField0_ = r0
                r7.bitField1_ = r0
                r7.bitField2_ = r0
                java.lang.String r1 = ""
                r7.sourceID_ = r1
                r7.mediaType_ = r1
                r7.externalPlayerCommand_ = r0
                r2 = 0
                r7.skipInterval_ = r2
                r7.playbackRate_ = r2
                r7.rating_ = r2
                r7.negative_ = r0
                r3 = 0
                r7.playbackPosition_ = r3
                r7.repeatMode_ = r0
                r7.shuffleMode_ = r0
                r7.contextID_ = r1
                r5 = 0
                r7.trackID_ = r5
                r7.radioStationID_ = r5
                r7.radioStationHash_ = r1
                com.google.protobuf.h$h r5 = com.google.protobuf.AbstractC4890h.f55854b
                r7.systemAppPlaybackQueueData_ = r5
                r7.destinationAppDisplayID_ = r1
                r7.sendOptions_ = r0
                r7.requestDefermentToPlaybackQueuePosition_ = r0
                r7.shouldOverrideManuallyCuratedQueue_ = r0
                r7.stationURL_ = r1
                r7.shouldBeginRadioPlayback_ = r0
                r7.playbackQueueInsertionPosition_ = r0
                r7.contentItemID_ = r1
                r7.playbackQueueOffset_ = r0
                r7.playbackQueueDestinationOffset_ = r0
                r7.languageOption_ = r5
                r7.playbackQueueContext_ = r5
                r7.insertAfterContentItemID_ = r1
                r7.nowPlayingContentItemID_ = r1
                r7.replaceIntent_ = r0
                r7.commandID_ = r1
                r7.senderID_ = r1
                r7.remoteControlInterface_ = r1
                r7.beginSeek_ = r0
                r7.endSeek_ = r0
                r7.playbackSession_ = r5
                r7.userIdentityData_ = r5
                r7.insertBeforeContentItemID_ = r1
                r7.queueEndAction_ = r0
                r7.preservesRepeatMode_ = r0
                r7.preservesShuffleMode_ = r0
                r7.preservesQueueEndAction_ = r0
                r7.homeKitUserIdentifier_ = r1
                r7.verifySupportedCommands_ = r0
                r7.playbackSessionIdentifier_ = r1
                r7.playbackSessionPriority_ = r0
                r7.playbackSessionFilePath_ = r1
                r7.playbackSessionRevision_ = r1
                r7.playbackSessionMetadata_ = r5
                r7.playbackSessionType_ = r1
                r7.trueCompletion_ = r0
                r7.playbackAuthorizationToken_ = r1
                r7.eventNoticeType_ = r1
                r7.eventNoticeIdentifier_ = r1
                r7.sharedPlaybackSessionIdentifier_ = r1
                r7.commandTimeout_ = r3
                r7.assistantTTSEndTimestamp_ = r3
                r7.assistantCommandSendTimestamp_ = r3
                r7.originatingDeviceUID_ = r1
                r7.destinationDeviceUIDs_ = r5
                r7.desiredSessionID_ = r1
                r7.alwaysIgnoreDuringCall_ = r0
                r7.alwaysIgnoreDuringSharePlay_ = r0
                r7.commandSequenceUUID_ = r1
                r7.originatedFromRemoteDevice_ = r0
                r7.siriTurnIdentifier_ = r1
                r7.siriSearchDataSetIdentifier_ = r1
                r7.prepareForSetQueueIsProactive_ = r0
                r7.prepareForSetQueueProactiveReason_ = r1
                r7.prepareForSetQueueProactiveReasonType_ = r0
                r7.applicationUserIdentity_ = r5
                r5 = 0
                r7.systemAppPlaybackQueue_ = r5
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder> r6 = r7.systemAppPlaybackQueueBuilder_
                if (r6 == 0) goto Lac
                r6.f55632a = r5
                r7.systemAppPlaybackQueueBuilder_ = r5
            Lac:
                r7.vocalsControlActive_ = r0
                r7.vocalsControlLevel_ = r2
                r7.vocalsControlMinLevel_ = r2
                r7.vocalsControlMaxLevel_ = r2
                r7.vocalsControlContinuous_ = r0
                r7.associatedParticipantIdentifier_ = r1
                r7.sleepTimerTime_ = r3
                r7.sleepTimerStopMode_ = r0
                return r7
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearAlwaysIgnoreDuringCall() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -536870913(0xffffffffdfffffff, float:-3.6893486E19)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r0 = 0
                r2.alwaysIgnoreDuringCall_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearAlwaysIgnoreDuringSharePlay() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -1073741825(0xffffffffbfffffff, float:-1.9999999)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r0 = 0
                r2.alwaysIgnoreDuringSharePlay_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearApplicationUserIdentity() {
                r1 = this;
                int r0 = r1.bitField2_
                r0 = r0 & (-65)
                r1.bitField2_ = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getApplicationUserIdentity()
                r1.applicationUserIdentity_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearAssistantCommandSendTimestamp() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -33554433(0xfffffffffdffffff, float:-4.2535293E37)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r0 = 0
                r2.assistantCommandSendTimestamp_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearAssistantTTSEndTimestamp() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -16777217(0xfffffffffeffffff, float:-1.7014117E38)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r0 = 0
                r2.assistantTTSEndTimestamp_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearAssociatedParticipantIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getAssociatedParticipantIdentifier()
                r1.associatedParticipantIdentifier_ = r0
                int r0 = r1.bitField2_
                r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
                r1.bitField2_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearBeginSeek() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-3)
                r1.bitField1_ = r0
                r0 = 0
                r1.beginSeek_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearCommandID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getCommandID()
                r2.commandID_ = r0
                int r0 = r2.bitField0_
                r1 = -1073741825(0xffffffffbfffffff, float:-1.9999999)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearCommandSequenceUUID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getCommandSequenceUUID()
                r2.commandSequenceUUID_ = r0
                int r0 = r2.bitField1_
                r1 = 2147483647(0x7fffffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearCommandTimeout() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r0 = 0
                r2.commandTimeout_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearContentItemID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getContentItemID()
                r2.contentItemID_ = r0
                int r0 = r2.bitField0_
                r1 = -4194305(0xffffffffffbfffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearContextID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getContextID()
                r1.contextID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearDesiredSessionID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getDesiredSessionID()
                r2.desiredSessionID_ = r0
                int r0 = r2.bitField1_
                r1 = -268435457(0xffffffffefffffff, float:-1.5845632E29)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearDestinationAppDisplayID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getDestinationAppDisplayID()
                r2.destinationAppDisplayID_ = r0
                int r0 = r2.bitField0_
                r1 = -32769(0xffffffffffff7fff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearDestinationDeviceUIDs() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -134217729(0xfffffffff7ffffff, float:-1.0384593E34)
                r0 = r0 & r1
                r2.bitField1_ = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getDestinationDeviceUIDs()
                r2.destinationDeviceUIDs_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearEndSeek() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-5)
                r1.bitField1_ = r0
                r0 = 0
                r1.endSeek_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearEventNoticeIdentifier() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getEventNoticeIdentifier()
                r2.eventNoticeIdentifier_ = r0
                int r0 = r2.bitField1_
                r1 = -2097153(0xffffffffffdfffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearEventNoticeType() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getEventNoticeType()
                r2.eventNoticeType_ = r0
                int r0 = r2.bitField1_
                r1 = -1048577(0xffffffffffefffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearExternalPlayerCommand() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                r0 = 0
                r1.externalPlayerCommand_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearHomeKitUserIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getHomeKitUserIdentifier()
                r1.homeKitUserIdentifier_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearInsertAfterContentItemID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getInsertAfterContentItemID()
                r2.insertAfterContentItemID_ = r0
                int r0 = r2.bitField0_
                r1 = -134217729(0xfffffffff7ffffff, float:-1.0384593E34)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearInsertBeforeContentItemID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getInsertBeforeContentItemID()
                r1.insertBeforeContentItemID_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-33)
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearLanguageOption() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -33554433(0xfffffffffdffffff, float:-4.2535293E37)
                r0 = r0 & r1
                r2.bitField0_ = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getLanguageOption()
                r2.languageOption_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearMediaType() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getMediaType()
                r1.mediaType_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearNegative() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                r0 = 0
                r1.negative_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearNowPlayingContentItemID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getNowPlayingContentItemID()
                r2.nowPlayingContentItemID_ = r0
                int r0 = r2.bitField0_
                r1 = -268435457(0xffffffffefffffff, float:-1.5845632E29)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearOriginatedFromRemoteDevice() {
                r1 = this;
                int r0 = r1.bitField2_
                r0 = r0 & (-2)
                r1.bitField2_ = r0
                r0 = 0
                r1.originatedFromRemoteDevice_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearOriginatingDeviceUID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getOriginatingDeviceUID()
                r2.originatingDeviceUID_ = r0
                int r0 = r2.bitField1_
                r1 = -67108865(0xfffffffffbffffff, float:-2.6584558E36)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackAuthorizationToken() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getPlaybackAuthorizationToken()
                r2.playbackAuthorizationToken_ = r0
                int r0 = r2.bitField1_
                r1 = -524289(0xfffffffffff7ffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackPosition() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.playbackPosition_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackQueueContext() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -67108865(0xfffffffffbffffff, float:-2.6584558E36)
                r0 = r0 & r1
                r2.bitField0_ = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getPlaybackQueueContext()
                r2.playbackQueueContext_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackQueueDestinationOffset() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -16777217(0xfffffffffeffffff, float:-1.7014117E38)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.playbackQueueDestinationOffset_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackQueueInsertionPosition() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -2097153(0xffffffffffdfffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.playbackQueueInsertionPosition_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackQueueOffset() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.playbackQueueOffset_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackRate() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r0 = 0
                r1.playbackRate_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackSession() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-9)
                r1.bitField1_ = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getPlaybackSession()
                r1.playbackSession_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackSessionFilePath() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getPlaybackSessionFilePath()
                r1.playbackSessionFilePath_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackSessionIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getPlaybackSessionIdentifier()
                r1.playbackSessionIdentifier_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-4097(0xffffffffffffefff, float:NaN))
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackSessionMetadata() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getPlaybackSessionMetadata()
                r2.playbackSessionMetadata_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackSessionPriority() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
                r1.bitField1_ = r0
                r0 = 0
                r1.playbackSessionPriority_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackSessionRevision() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getPlaybackSessionRevision()
                r2.playbackSessionRevision_ = r0
                int r0 = r2.bitField1_
                r1 = -32769(0xffffffffffff7fff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPlaybackSessionType() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getPlaybackSessionType()
                r2.playbackSessionType_ = r0
                int r0 = r2.bitField1_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPrepareForSetQueueIsProactive() {
                r1 = this;
                int r0 = r1.bitField2_
                r0 = r0 & (-9)
                r1.bitField2_ = r0
                r0 = 0
                r1.prepareForSetQueueIsProactive_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPrepareForSetQueueProactiveReason() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getPrepareForSetQueueProactiveReason()
                r1.prepareForSetQueueProactiveReason_ = r0
                int r0 = r1.bitField2_
                r0 = r0 & (-17)
                r1.bitField2_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPrepareForSetQueueProactiveReasonType() {
                r1 = this;
                int r0 = r1.bitField2_
                r0 = r0 & (-33)
                r1.bitField2_ = r0
                r0 = 0
                r1.prepareForSetQueueProactiveReasonType_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPreservesQueueEndAction() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r1.bitField1_ = r0
                r0 = 0
                r1.preservesQueueEndAction_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPreservesRepeatMode() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField1_ = r0
                r0 = 0
                r1.preservesRepeatMode_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearPreservesShuffleMode() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField1_ = r0
                r0 = 0
                r1.preservesShuffleMode_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearQueueEndAction() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-65)
                r1.bitField1_ = r0
                r0 = 0
                r1.queueEndAction_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearRadioStationHash() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getRadioStationHash()
                r1.radioStationHash_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearRadioStationID() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-4097(0xffffffffffffefff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.radioStationID_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearRating() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r0 = 0
                r1.rating_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearRemoteControlInterface() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getRemoteControlInterface()
                r1.remoteControlInterface_ = r0
                int r0 = r1.bitField1_
                r0 = r0 & (-2)
                r1.bitField1_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearRepeatMode() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.repeatMode_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearReplaceIntent() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -536870913(0xffffffffdfffffff, float:-3.6893486E19)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.replaceIntent_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearRequestDefermentToPlaybackQueuePosition() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.requestDefermentToPlaybackQueuePosition_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearSendOptions() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.sendOptions_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearSenderID() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getSenderID()
                r2.senderID_ = r0
                int r0 = r2.bitField0_
                r1 = 2147483647(0x7fffffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearSharedPlaybackSessionIdentifier() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getSharedPlaybackSessionIdentifier()
                r2.sharedPlaybackSessionIdentifier_ = r0
                int r0 = r2.bitField1_
                r1 = -4194305(0xffffffffffbfffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearShouldBeginRadioPlayback() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -1048577(0xffffffffffefffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.shouldBeginRadioPlayback_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearShouldOverrideManuallyCuratedQueue() {
                r2 = this;
                int r0 = r2.bitField0_
                r1 = -262145(0xfffffffffffbffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r0 = 0
                r2.shouldOverrideManuallyCuratedQueue_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearShuffleMode() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.shuffleMode_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearSiriSearchDataSetIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getSiriSearchDataSetIdentifier()
                r1.siriSearchDataSetIdentifier_ = r0
                int r0 = r1.bitField2_
                r0 = r0 & (-5)
                r1.bitField2_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearSiriTurnIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getSiriTurnIdentifier()
                r1.siriTurnIdentifier_ = r0
                int r0 = r1.bitField2_
                r0 = r0 & (-3)
                r1.bitField2_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearSkipInterval() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r0 = 0
                r1.skipInterval_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearSleepTimerStopMode() {
                r2 = this;
                int r0 = r2.bitField2_
                r1 = -32769(0xffffffffffff7fff, float:NaN)
                r0 = r0 & r1
                r2.bitField2_ = r0
                r0 = 0
                r2.sleepTimerStopMode_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearSleepTimerTime() {
                r2 = this;
                int r0 = r2.bitField2_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r2.bitField2_ = r0
                r0 = 0
                r2.sleepTimerTime_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearSourceID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getSourceID()
                r1.sourceID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearStationURL() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getStationURL()
                r2.stationURL_ = r0
                int r0 = r2.bitField0_
                r1 = -524289(0xfffffffffff7ffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearSystemAppPlaybackQueue() {
                r2 = this;
                int r0 = r2.bitField2_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r2.bitField2_ = r0
                r0 = 0
                r2.systemAppPlaybackQueue_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder> r1 = r2.systemAppPlaybackQueueBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.systemAppPlaybackQueueBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearSystemAppPlaybackQueueData() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r1.bitField0_ = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getSystemAppPlaybackQueueData()
                r1.systemAppPlaybackQueueData_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearTrackID() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r2.bitField0_ = r0
                r0 = 0
                r2.trackID_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearTrueCompletion() {
                r2 = this;
                int r0 = r2.bitField1_
                r1 = -262145(0xfffffffffffbffff, float:NaN)
                r0 = r0 & r1
                r2.bitField1_ = r0
                r0 = 0
                r2.trueCompletion_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearUserIdentityData() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-17)
                r1.bitField1_ = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getUserIdentityData()
                r1.userIdentityData_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearVerifySupportedCommands() {
                r1 = this;
                int r0 = r1.bitField1_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r1.bitField1_ = r0
                r0 = 0
                r1.verifySupportedCommands_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearVocalsControlActive() {
                r1 = this;
                int r0 = r1.bitField2_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField2_ = r0
                r0 = 0
                r1.vocalsControlActive_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearVocalsControlContinuous() {
                r1 = this;
                int r0 = r1.bitField2_
                r0 = r0 & (-4097(0xffffffffffffefff, float:NaN))
                r1.bitField2_ = r0
                r0 = 0
                r1.vocalsControlContinuous_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearVocalsControlLevel() {
                r1 = this;
                int r0 = r1.bitField2_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r1.bitField2_ = r0
                r0 = 0
                r1.vocalsControlLevel_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearVocalsControlMaxLevel() {
                r1 = this;
                int r0 = r1.bitField2_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r1.bitField2_ = r0
                r0 = 0
                r1.vocalsControlMaxLevel_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clearVocalsControlMinLevel() {
                r1 = this;
                int r0 = r1.bitField2_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r1.bitField2_ = r0
                r0 = 0
                r1.vocalsControlMinLevel_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getAlwaysIgnoreDuringCall() {
                r0 = this;
                boolean r0 = r0.alwaysIgnoreDuringCall_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getAlwaysIgnoreDuringSharePlay() {
                r0 = this;
                boolean r0 = r0.alwaysIgnoreDuringSharePlay_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getApplicationUserIdentity() {
                r0 = this;
                com.google.protobuf.h r0 = r0.applicationUserIdentity_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public double getAssistantCommandSendTimestamp() {
                r2 = this;
                double r0 = r2.assistantCommandSendTimestamp_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public double getAssistantTTSEndTimestamp() {
                r2 = this;
                double r0 = r2.assistantTTSEndTimestamp_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getAssociatedParticipantIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.associatedParticipantIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.associatedParticipantIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getAssociatedParticipantIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.associatedParticipantIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.associatedParticipantIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getBeginSeek() {
                r0 = this;
                boolean r0 = r0.beginSeek_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getCommandID() {
                r2 = this;
                java.lang.Object r0 = r2.commandID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.commandID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getCommandIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.commandID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.commandID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getCommandSequenceUUID() {
                r2 = this;
                java.lang.Object r0 = r2.commandSequenceUUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.commandSequenceUUID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getCommandSequenceUUIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.commandSequenceUUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.commandSequenceUUID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public double getCommandTimeout() {
                r2 = this;
                double r0 = r2.commandTimeout_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getContentItemID() {
                r2 = this;
                java.lang.Object r0 = r2.contentItemID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.contentItemID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getContentItemIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.contentItemID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.contentItemID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getContextID() {
                r2 = this;
                java.lang.Object r0 = r2.contextID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.contextID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getContextIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.contextID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.contextID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRCommandOptionsProto.internal_static_CommandOptionsProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getDesiredSessionID() {
                r2 = this;
                java.lang.Object r0 = r2.desiredSessionID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.desiredSessionID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getDesiredSessionIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.desiredSessionID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.desiredSessionID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getDestinationAppDisplayID() {
                r2 = this;
                java.lang.Object r0 = r2.destinationAppDisplayID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.destinationAppDisplayID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getDestinationAppDisplayIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.destinationAppDisplayID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.destinationAppDisplayID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getDestinationDeviceUIDs() {
                r0 = this;
                com.google.protobuf.h r0 = r0.destinationDeviceUIDs_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getEndSeek() {
                r0 = this;
                boolean r0 = r0.endSeek_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getEventNoticeIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.eventNoticeIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.eventNoticeIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getEventNoticeIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.eventNoticeIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.eventNoticeIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getEventNoticeType() {
                r2 = this;
                java.lang.Object r0 = r2.eventNoticeType_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.eventNoticeType_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getEventNoticeTypeBytes() {
                r2 = this;
                java.lang.Object r0 = r2.eventNoticeType_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.eventNoticeType_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getExternalPlayerCommand() {
                r0 = this;
                boolean r0 = r0.externalPlayerCommand_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getHomeKitUserIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.homeKitUserIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.homeKitUserIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getHomeKitUserIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.homeKitUserIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.homeKitUserIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getInsertAfterContentItemID() {
                r2 = this;
                java.lang.Object r0 = r2.insertAfterContentItemID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.insertAfterContentItemID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getInsertAfterContentItemIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.insertAfterContentItemID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.insertAfterContentItemID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getInsertBeforeContentItemID() {
                r2 = this;
                java.lang.Object r0 = r2.insertBeforeContentItemID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.insertBeforeContentItemID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getInsertBeforeContentItemIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.insertBeforeContentItemID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.insertBeforeContentItemID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getLanguageOption() {
                r0 = this;
                com.google.protobuf.h r0 = r0.languageOption_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getMediaType() {
                r2 = this;
                java.lang.Object r0 = r2.mediaType_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.mediaType_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getMediaTypeBytes() {
                r2 = this;
                java.lang.Object r0 = r2.mediaType_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.mediaType_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getNegative() {
                r0 = this;
                boolean r0 = r0.negative_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getNowPlayingContentItemID() {
                r2 = this;
                java.lang.Object r0 = r2.nowPlayingContentItemID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.nowPlayingContentItemID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getNowPlayingContentItemIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.nowPlayingContentItemID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.nowPlayingContentItemID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getOriginatedFromRemoteDevice() {
                r0 = this;
                boolean r0 = r0.originatedFromRemoteDevice_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getOriginatingDeviceUID() {
                r2 = this;
                java.lang.Object r0 = r2.originatingDeviceUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.originatingDeviceUID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getOriginatingDeviceUIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.originatingDeviceUID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.originatingDeviceUID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getPlaybackAuthorizationToken() {
                r2 = this;
                java.lang.Object r0 = r2.playbackAuthorizationToken_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.playbackAuthorizationToken_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playbackAuthorizationToken_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playbackAuthorizationToken_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public double getPlaybackPosition() {
                r2 = this;
                double r0 = r2.playbackPosition_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackQueueContext() {
                r0 = this;
                com.google.protobuf.h r0 = r0.playbackQueueContext_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public int getPlaybackQueueDestinationOffset() {
                r0 = this;
                int r0 = r0.playbackQueueDestinationOffset_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public int getPlaybackQueueInsertionPosition() {
                r0 = this;
                int r0 = r0.playbackQueueInsertionPosition_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public int getPlaybackQueueOffset() {
                r0 = this;
                int r0 = r0.playbackQueueOffset_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public float getPlaybackRate() {
                r0 = this;
                float r0 = r0.playbackRate_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackSession() {
                r0 = this;
                com.google.protobuf.h r0 = r0.playbackSession_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getPlaybackSessionFilePath() {
                r2 = this;
                java.lang.Object r0 = r2.playbackSessionFilePath_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.playbackSessionFilePath_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackSessionFilePathBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playbackSessionFilePath_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playbackSessionFilePath_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackSessionMetadata() {
                r0 = this;
                com.google.protobuf.h r0 = r0.playbackSessionMetadata_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority getPlaybackSessionPriority() {
                r0 = this;
                int r0 = r0.playbackSessionPriority_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.Low
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getPlaybackSessionRevision() {
                r2 = this;
                java.lang.Object r0 = r2.playbackSessionRevision_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.playbackSessionRevision_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackSessionRevisionBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playbackSessionRevision_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playbackSessionRevision_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getPlaybackSessionType() {
                r2 = this;
                java.lang.Object r0 = r2.playbackSessionType_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.playbackSessionType_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getPlaybackSessionTypeBytes() {
                r2 = this;
                java.lang.Object r0 = r2.playbackSessionType_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.playbackSessionType_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getPrepareForSetQueueIsProactive() {
                r0 = this;
                boolean r0 = r0.prepareForSetQueueIsProactive_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getPrepareForSetQueueProactiveReason() {
                r2 = this;
                java.lang.Object r0 = r2.prepareForSetQueueProactiveReason_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.prepareForSetQueueProactiveReason_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getPrepareForSetQueueProactiveReasonBytes() {
                r2 = this;
                java.lang.Object r0 = r2.prepareForSetQueueProactiveReason_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.prepareForSetQueueProactiveReason_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType getPrepareForSetQueueProactiveReasonType() {
                r0 = this;
                int r0 = r0.prepareForSetQueueProactiveReasonType_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getPreservesQueueEndAction() {
                r0 = this;
                boolean r0 = r0.preservesQueueEndAction_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getPreservesRepeatMode() {
                r0 = this;
                boolean r0 = r0.preservesRepeatMode_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getPreservesShuffleMode() {
                r0 = this;
                boolean r0 = r0.preservesShuffleMode_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf getQueueEndAction() {
                r0 = this;
                int r0 = r0.queueEndAction_
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r0 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r0 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.Clear
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getRadioStationHash() {
                r2 = this;
                java.lang.Object r0 = r2.radioStationHash_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.radioStationHash_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getRadioStationHashBytes() {
                r2 = this;
                java.lang.Object r0 = r2.radioStationHash_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.radioStationHash_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public long getRadioStationID() {
                r2 = this;
                long r0 = r2.radioStationID_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public float getRating() {
                r0 = this;
                float r0 = r0.rating_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getRemoteControlInterface() {
                r2 = this;
                java.lang.Object r0 = r2.remoteControlInterface_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.remoteControlInterface_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getRemoteControlInterfaceBytes() {
                r2 = this;
                java.lang.Object r0 = r2.remoteControlInterface_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.remoteControlInterface_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RepeatModeProtobuf getRepeatMode() {
                r0 = this;
                int r0 = r0.repeatMode_
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent getReplaceIntent() {
                r0 = this;
                int r0 = r0.replaceIntent_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.NonDestructive
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getRequestDefermentToPlaybackQueuePosition() {
                r0 = this;
                boolean r0 = r0.requestDefermentToPlaybackQueuePosition_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions getSendOptions() {
                r0 = this;
                int r0 = r0.sendOptions_
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.None
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getSenderID() {
                r2 = this;
                java.lang.Object r0 = r2.senderID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.senderID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSenderIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.senderID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.senderID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getSharedPlaybackSessionIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.sharedPlaybackSessionIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.sharedPlaybackSessionIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSharedPlaybackSessionIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.sharedPlaybackSessionIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.sharedPlaybackSessionIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getShouldBeginRadioPlayback() {
                r0 = this;
                boolean r0 = r0.shouldBeginRadioPlayback_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getShouldOverrideManuallyCuratedQueue() {
                r0 = this;
                boolean r0 = r0.shouldOverrideManuallyCuratedQueue_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf getShuffleMode() {
                r0 = this;
                int r0 = r0.shuffleMode_
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getSiriSearchDataSetIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.siriSearchDataSetIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.siriSearchDataSetIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSiriSearchDataSetIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.siriSearchDataSetIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.siriSearchDataSetIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getSiriTurnIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.siriTurnIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.siriTurnIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSiriTurnIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.siriTurnIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.siriTurnIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public float getSkipInterval() {
                r0 = this;
                float r0 = r0.skipInterval_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf getSleepTimerStopMode() {
                r0 = this;
                int r0 = r0.sleepTimerStopMode_
                com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.forNumber(r0)
                if (r0 != 0) goto La
                com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_Off
            La:
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public double getSleepTimerTime() {
                r2 = this;
                double r0 = r2.sleepTimerTime_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getSourceID() {
                r2 = this;
                java.lang.Object r0 = r2.sourceID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.sourceID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSourceIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.sourceID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.sourceID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public java.lang.String getStationURL() {
                r2 = this;
                java.lang.Object r0 = r2.stationURL_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.stationURL_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getStationURLBytes() {
                r2 = this;
                java.lang.Object r0 = r2.stationURL_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.stationURL_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf getSystemAppPlaybackQueue() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder> r0 = r1.systemAppPlaybackQueueBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = r1.systemAppPlaybackQueue_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder getSystemAppPlaybackQueueBuilder() {
                r1 = this;
                int r0 = r1.bitField2_
                r0 = r0 | 128(0x80, float:1.8E-43)
                r1.bitField2_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getSystemAppPlaybackQueueFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getSystemAppPlaybackQueueData() {
                r0 = this;
                com.google.protobuf.h r0 = r0.systemAppPlaybackQueueData_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder getSystemAppPlaybackQueueOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder> r0 = r1.systemAppPlaybackQueueBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = r1.systemAppPlaybackQueue_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public long getTrackID() {
                r2 = this;
                long r0 = r2.trackID_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getTrueCompletion() {
                r0 = this;
                boolean r0 = r0.trueCompletion_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getUserIdentityData() {
                r0 = this;
                com.google.protobuf.h r0 = r0.userIdentityData_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getVerifySupportedCommands() {
                r0 = this;
                boolean r0 = r0.verifySupportedCommands_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getVocalsControlActive() {
                r0 = this;
                boolean r0 = r0.vocalsControlActive_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean getVocalsControlContinuous() {
                r0 = this;
                boolean r0 = r0.vocalsControlContinuous_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public float getVocalsControlLevel() {
                r0 = this;
                float r0 = r0.vocalsControlLevel_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public float getVocalsControlMaxLevel() {
                r0 = this;
                float r0 = r0.vocalsControlMaxLevel_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public float getVocalsControlMinLevel() {
                r0 = this;
                float r0 = r0.vocalsControlMinLevel_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasAlwaysIgnoreDuringCall() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 536870912(0x20000000, float:1.0842022E-19)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasAlwaysIgnoreDuringSharePlay() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 1073741824(0x40000000, float:2.0)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasApplicationUserIdentity() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 64
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasAssistantCommandSendTimestamp() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 33554432(0x2000000, float:9.403955E-38)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasAssistantTTSEndTimestamp() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 16777216(0x1000000, float:2.3509887E-38)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasAssociatedParticipantIdentifier() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 8192(0x2000, float:1.148E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasBeginSeek() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasCommandID() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasCommandSequenceUUID() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasCommandTimeout() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 8388608(0x800000, float:1.1754944E-38)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasContentItemID() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasContextID() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasDesiredSessionID() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 268435456(0x10000000, float:2.524355E-29)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasDestinationAppDisplayID() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasDestinationDeviceUIDs() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 134217728(0x8000000, float:3.85186E-34)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasEndSeek() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasEventNoticeIdentifier() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 2097152(0x200000, float:2.938736E-39)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasEventNoticeType() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasExternalPlayerCommand() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasHomeKitUserIdentifier() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasInsertAfterContentItemID() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasInsertBeforeContentItemID() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasLanguageOption() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasMediaType() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasNegative() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasNowPlayingContentItemID() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasOriginatedFromRemoteDevice() {
                r1 = this;
                int r1 = r1.bitField2_
                r0 = 1
                r1 = r1 & r0
                if (r1 == 0) goto L7
                return r0
            L7:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasOriginatingDeviceUID() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 67108864(0x4000000, float:1.5046328E-36)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackAuthorizationToken() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 524288(0x80000, float:7.34684E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackPosition() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackQueueContext() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackQueueDestinationOffset() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackQueueInsertionPosition() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackQueueOffset() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackRate() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackSession() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackSessionFilePath() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackSessionIdentifier() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackSessionMetadata() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 65536(0x10000, float:9.1835E-41)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackSessionPriority() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 8192(0x2000, float:1.148E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackSessionRevision() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 & r0
                if (r1 == 0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPlaybackSessionType() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 131072(0x20000, float:1.83671E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPrepareForSetQueueIsProactive() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 8
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPrepareForSetQueueProactiveReason() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 16
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPrepareForSetQueueProactiveReasonType() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 32
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPreservesQueueEndAction() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPreservesRepeatMode() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasPreservesShuffleMode() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasQueueEndAction() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 64
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasRadioStationHash() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasRadioStationID() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasRating() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasRemoteControlInterface() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasRepeatMode() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasReplaceIntent() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasRequestDefermentToPlaybackQueuePosition() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasSendOptions() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasSenderID() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasSharedPlaybackSessionIdentifier() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 4194304(0x400000, float:5.877472E-39)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasShouldBeginRadioPlayback() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasShouldOverrideManuallyCuratedQueue() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasShuffleMode() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasSiriSearchDataSetIdentifier() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 4
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasSiriTurnIdentifier() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 2
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasSkipInterval() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasSleepTimerStopMode() {
                r1 = this;
                int r1 = r1.bitField2_
                r0 = 32768(0x8000, float:4.5918E-41)
                r1 = r1 & r0
                if (r1 == 0) goto La
                r1 = 1
                return r1
            La:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasSleepTimerTime() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasSourceID() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasStationURL() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasSystemAppPlaybackQueue() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasSystemAppPlaybackQueueData() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasTrackID() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasTrueCompletion() {
                r1 = this;
                int r1 = r1.bitField1_
                r0 = 262144(0x40000, float:3.67342E-40)
                r1 = r1 & r0
                if (r1 == 0) goto L9
                r1 = 1
                return r1
            L9:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasUserIdentityData() {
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

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasVerifySupportedCommands() {
                r0 = this;
                int r0 = r0.bitField1_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasVocalsControlActive() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasVocalsControlContinuous() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasVocalsControlLevel() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasVocalsControlMaxLevel() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 2048(0x800, float:2.87E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
        public boolean hasVocalsControlMinLevel() {
                r0 = this;
                int r0 = r0.bitField2_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRCommandOptionsProto.internal_static_CommandOptionsProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r1 = this;
                boolean r0 = r1.hasSystemAppPlaybackQueue()
                if (r0 == 0) goto L12
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = r1.getSystemAppPlaybackQueue()
                boolean r1 = r1.isInitialized()
                if (r1 != 0) goto L12
                r1 = 0
                return r1
            L12:
                r1 = 1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r7) {
                r6 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDefaultInstance()
                if (r7 != r0) goto L7
                return r6
            L7:
                boolean r0 = r7.hasSourceID()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.E(r7)
                r6.sourceID_ = r0
                int r0 = r6.bitField0_
                r0 = r0 | 1
                r6.bitField0_ = r0
                r6.onChanged()
            L1c:
                boolean r0 = r7.hasMediaType()
                if (r0 == 0) goto L31
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.p(r7)
                r6.mediaType_ = r0
                int r0 = r6.bitField0_
                r0 = r0 | 2
                r6.bitField0_ = r0
                r6.onChanged()
            L31:
                boolean r0 = r7.hasExternalPlayerCommand()
                if (r0 == 0) goto L3e
                boolean r0 = r7.getExternalPlayerCommand()
                r6.setExternalPlayerCommand(r0)
            L3e:
                boolean r0 = r7.hasSkipInterval()
                if (r0 == 0) goto L4b
                float r0 = r7.getSkipInterval()
                r6.setSkipInterval(r0)
            L4b:
                boolean r0 = r7.hasPlaybackRate()
                if (r0 == 0) goto L58
                float r0 = r7.getPlaybackRate()
                r6.setPlaybackRate(r0)
            L58:
                boolean r0 = r7.hasRating()
                if (r0 == 0) goto L65
                float r0 = r7.getRating()
                r6.setRating(r0)
            L65:
                boolean r0 = r7.hasNegative()
                if (r0 == 0) goto L72
                boolean r0 = r7.getNegative()
                r6.setNegative(r0)
            L72:
                boolean r0 = r7.hasPlaybackPosition()
                if (r0 == 0) goto L7f
                double r0 = r7.getPlaybackPosition()
                r6.setPlaybackPosition(r0)
            L7f:
                boolean r0 = r7.hasRepeatMode()
                if (r0 == 0) goto L8c
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = r7.getRepeatMode()
                r6.setRepeatMode(r0)
            L8c:
                boolean r0 = r7.hasShuffleMode()
                if (r0 == 0) goto L99
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = r7.getShuffleMode()
                r6.setShuffleMode(r0)
            L99:
                boolean r0 = r7.hasContextID()
                if (r0 == 0) goto Lae
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.h(r7)
                r6.contextID_ = r0
                int r0 = r6.bitField0_
                r0 = r0 | 1024(0x400, float:1.435E-42)
                r6.bitField0_ = r0
                r6.onChanged()
            Lae:
                boolean r0 = r7.hasTrackID()
                if (r0 == 0) goto Lbb
                long r0 = r7.getTrackID()
                r6.setTrackID(r0)
            Lbb:
                boolean r0 = r7.hasRadioStationID()
                if (r0 == 0) goto Lc8
                long r0 = r7.getRadioStationID()
                r6.setRadioStationID(r0)
            Lc8:
                boolean r0 = r7.hasRadioStationHash()
                if (r0 == 0) goto Ldd
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.y(r7)
                r6.radioStationHash_ = r0
                int r0 = r6.bitField0_
                r0 = r0 | 8192(0x2000, float:1.148E-41)
                r6.bitField0_ = r0
                r6.onChanged()
            Ldd:
                boolean r0 = r7.hasSystemAppPlaybackQueueData()
                if (r0 == 0) goto Lea
                com.google.protobuf.h r0 = r7.getSystemAppPlaybackQueueData()
                r6.setSystemAppPlaybackQueueData(r0)
            Lea:
                boolean r0 = r7.hasDestinationAppDisplayID()
                r1 = 32768(0x8000, float:4.5918E-41)
                if (r0 == 0) goto L101
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.j(r7)
                r6.destinationAppDisplayID_ = r0
                int r0 = r6.bitField0_
                r0 = r0 | r1
                r6.bitField0_ = r0
                r6.onChanged()
            L101:
                boolean r0 = r7.hasSendOptions()
                if (r0 == 0) goto L10e
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r0 = r7.getSendOptions()
                r6.setSendOptions(r0)
            L10e:
                boolean r0 = r7.hasRequestDefermentToPlaybackQueuePosition()
                if (r0 == 0) goto L11b
                boolean r0 = r7.getRequestDefermentToPlaybackQueuePosition()
                r6.setRequestDefermentToPlaybackQueuePosition(r0)
            L11b:
                boolean r0 = r7.hasShouldOverrideManuallyCuratedQueue()
                if (r0 == 0) goto L128
                boolean r0 = r7.getShouldOverrideManuallyCuratedQueue()
                r6.setShouldOverrideManuallyCuratedQueue(r0)
            L128:
                boolean r0 = r7.hasStationURL()
                r2 = 524288(0x80000, float:7.34684E-40)
                if (r0 == 0) goto L13e
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.F(r7)
                r6.stationURL_ = r0
                int r0 = r6.bitField0_
                r0 = r0 | r2
                r6.bitField0_ = r0
                r6.onChanged()
            L13e:
                boolean r0 = r7.hasShouldBeginRadioPlayback()
                if (r0 == 0) goto L14b
                boolean r0 = r7.getShouldBeginRadioPlayback()
                r6.setShouldBeginRadioPlayback(r0)
            L14b:
                boolean r0 = r7.hasPlaybackQueueInsertionPosition()
                if (r0 == 0) goto L158
                int r0 = r7.getPlaybackQueueInsertionPosition()
                r6.setPlaybackQueueInsertionPosition(r0)
            L158:
                boolean r0 = r7.hasContentItemID()
                r3 = 4194304(0x400000, float:5.877472E-39)
                if (r0 == 0) goto L16e
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.g(r7)
                r6.contentItemID_ = r0
                int r0 = r6.bitField0_
                r0 = r0 | r3
                r6.bitField0_ = r0
                r6.onChanged()
            L16e:
                boolean r0 = r7.hasPlaybackQueueOffset()
                if (r0 == 0) goto L17b
                int r0 = r7.getPlaybackQueueOffset()
                r6.setPlaybackQueueOffset(r0)
            L17b:
                boolean r0 = r7.hasPlaybackQueueDestinationOffset()
                if (r0 == 0) goto L188
                int r0 = r7.getPlaybackQueueDestinationOffset()
                r6.setPlaybackQueueDestinationOffset(r0)
            L188:
                boolean r0 = r7.hasLanguageOption()
                if (r0 == 0) goto L195
                com.google.protobuf.h r0 = r7.getLanguageOption()
                r6.setLanguageOption(r0)
            L195:
                boolean r0 = r7.hasPlaybackQueueContext()
                if (r0 == 0) goto L1a2
                com.google.protobuf.h r0 = r7.getPlaybackQueueContext()
                r6.setPlaybackQueueContext(r0)
            L1a2:
                boolean r0 = r7.hasInsertAfterContentItemID()
                if (r0 == 0) goto L1b8
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.n(r7)
                r6.insertAfterContentItemID_ = r0
                int r0 = r6.bitField0_
                r4 = 134217728(0x8000000, float:3.85186E-34)
                r0 = r0 | r4
                r6.bitField0_ = r0
                r6.onChanged()
            L1b8:
                boolean r0 = r7.hasNowPlayingContentItemID()
                r4 = 268435456(0x10000000, float:2.524355E-29)
                if (r0 == 0) goto L1ce
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.q(r7)
                r6.nowPlayingContentItemID_ = r0
                int r0 = r6.bitField0_
                r0 = r0 | r4
                r6.bitField0_ = r0
                r6.onChanged()
            L1ce:
                boolean r0 = r7.hasReplaceIntent()
                if (r0 == 0) goto L1db
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r0 = r7.getReplaceIntent()
                r6.setReplaceIntent(r0)
            L1db:
                boolean r0 = r7.hasCommandID()
                if (r0 == 0) goto L1f1
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.e(r7)
                r6.commandID_ = r0
                int r0 = r6.bitField0_
                r5 = 1073741824(0x40000000, float:2.0)
                r0 = r0 | r5
                r6.bitField0_ = r0
                r6.onChanged()
            L1f1:
                boolean r0 = r7.hasSenderID()
                r5 = -2147483648(0xffffffff80000000, float:-0.0)
                if (r0 == 0) goto L207
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.A(r7)
                r6.senderID_ = r0
                int r0 = r6.bitField0_
                r0 = r0 | r5
                r6.bitField0_ = r0
                r6.onChanged()
            L207:
                boolean r0 = r7.hasRemoteControlInterface()
                if (r0 == 0) goto L21c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.z(r7)
                r6.remoteControlInterface_ = r0
                int r0 = r6.bitField1_
                r0 = r0 | 1
                r6.bitField1_ = r0
                r6.onChanged()
            L21c:
                boolean r0 = r7.hasBeginSeek()
                if (r0 == 0) goto L229
                boolean r0 = r7.getBeginSeek()
                r6.setBeginSeek(r0)
            L229:
                boolean r0 = r7.hasEndSeek()
                if (r0 == 0) goto L236
                boolean r0 = r7.getEndSeek()
                r6.setEndSeek(r0)
            L236:
                boolean r0 = r7.hasPlaybackSession()
                if (r0 == 0) goto L243
                com.google.protobuf.h r0 = r7.getPlaybackSession()
                r6.setPlaybackSession(r0)
            L243:
                boolean r0 = r7.hasUserIdentityData()
                if (r0 == 0) goto L250
                com.google.protobuf.h r0 = r7.getUserIdentityData()
                r6.setUserIdentityData(r0)
            L250:
                boolean r0 = r7.hasInsertBeforeContentItemID()
                if (r0 == 0) goto L265
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.o(r7)
                r6.insertBeforeContentItemID_ = r0
                int r0 = r6.bitField1_
                r0 = r0 | 32
                r6.bitField1_ = r0
                r6.onChanged()
            L265:
                boolean r0 = r7.hasQueueEndAction()
                if (r0 == 0) goto L272
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r0 = r7.getQueueEndAction()
                r6.setQueueEndAction(r0)
            L272:
                boolean r0 = r7.hasPreservesRepeatMode()
                if (r0 == 0) goto L27f
                boolean r0 = r7.getPreservesRepeatMode()
                r6.setPreservesRepeatMode(r0)
            L27f:
                boolean r0 = r7.hasPreservesShuffleMode()
                if (r0 == 0) goto L28c
                boolean r0 = r7.getPreservesShuffleMode()
                r6.setPreservesShuffleMode(r0)
            L28c:
                boolean r0 = r7.hasPreservesQueueEndAction()
                if (r0 == 0) goto L299
                boolean r0 = r7.getPreservesQueueEndAction()
                r6.setPreservesQueueEndAction(r0)
            L299:
                boolean r0 = r7.hasHomeKitUserIdentifier()
                if (r0 == 0) goto L2ae
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.m(r7)
                r6.homeKitUserIdentifier_ = r0
                int r0 = r6.bitField1_
                r0 = r0 | 1024(0x400, float:1.435E-42)
                r6.bitField1_ = r0
                r6.onChanged()
            L2ae:
                boolean r0 = r7.hasVerifySupportedCommands()
                if (r0 == 0) goto L2bb
                boolean r0 = r7.getVerifySupportedCommands()
                r6.setVerifySupportedCommands(r0)
            L2bb:
                boolean r0 = r7.hasPlaybackSessionIdentifier()
                if (r0 == 0) goto L2d0
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.u(r7)
                r6.playbackSessionIdentifier_ = r0
                int r0 = r6.bitField1_
                r0 = r0 | 4096(0x1000, float:5.74E-42)
                r6.bitField1_ = r0
                r6.onChanged()
            L2d0:
                boolean r0 = r7.hasPlaybackSessionPriority()
                if (r0 == 0) goto L2dd
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r0 = r7.getPlaybackSessionPriority()
                r6.setPlaybackSessionPriority(r0)
            L2dd:
                boolean r0 = r7.hasPlaybackSessionFilePath()
                if (r0 == 0) goto L2f2
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.t(r7)
                r6.playbackSessionFilePath_ = r0
                int r0 = r6.bitField1_
                r0 = r0 | 16384(0x4000, float:2.2959E-41)
                r6.bitField1_ = r0
                r6.onChanged()
            L2f2:
                boolean r0 = r7.hasPlaybackSessionRevision()
                if (r0 == 0) goto L306
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.v(r7)
                r6.playbackSessionRevision_ = r0
                int r0 = r6.bitField1_
                r0 = r0 | r1
                r6.bitField1_ = r0
                r6.onChanged()
            L306:
                boolean r0 = r7.hasPlaybackSessionMetadata()
                if (r0 == 0) goto L313
                com.google.protobuf.h r0 = r7.getPlaybackSessionMetadata()
                r6.setPlaybackSessionMetadata(r0)
            L313:
                boolean r0 = r7.hasPlaybackSessionType()
                if (r0 == 0) goto L329
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.w(r7)
                r6.playbackSessionType_ = r0
                int r0 = r6.bitField1_
                r1 = 131072(0x20000, float:1.83671E-40)
                r0 = r0 | r1
                r6.bitField1_ = r0
                r6.onChanged()
            L329:
                boolean r0 = r7.hasTrueCompletion()
                if (r0 == 0) goto L336
                boolean r0 = r7.getTrueCompletion()
                r6.setTrueCompletion(r0)
            L336:
                boolean r0 = r7.hasPlaybackAuthorizationToken()
                if (r0 == 0) goto L34a
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.s(r7)
                r6.playbackAuthorizationToken_ = r0
                int r0 = r6.bitField1_
                r0 = r0 | r2
                r6.bitField1_ = r0
                r6.onChanged()
            L34a:
                boolean r0 = r7.hasEventNoticeType()
                if (r0 == 0) goto L360
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.l(r7)
                r6.eventNoticeType_ = r0
                int r0 = r6.bitField1_
                r1 = 1048576(0x100000, float:1.469368E-39)
                r0 = r0 | r1
                r6.bitField1_ = r0
                r6.onChanged()
            L360:
                boolean r0 = r7.hasEventNoticeIdentifier()
                if (r0 == 0) goto L376
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.k(r7)
                r6.eventNoticeIdentifier_ = r0
                int r0 = r6.bitField1_
                r1 = 2097152(0x200000, float:2.938736E-39)
                r0 = r0 | r1
                r6.bitField1_ = r0
                r6.onChanged()
            L376:
                boolean r0 = r7.hasSharedPlaybackSessionIdentifier()
                if (r0 == 0) goto L38a
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.B(r7)
                r6.sharedPlaybackSessionIdentifier_ = r0
                int r0 = r6.bitField1_
                r0 = r0 | r3
                r6.bitField1_ = r0
                r6.onChanged()
            L38a:
                boolean r0 = r7.hasCommandTimeout()
                if (r0 == 0) goto L397
                double r0 = r7.getCommandTimeout()
                r6.setCommandTimeout(r0)
            L397:
                boolean r0 = r7.hasAssistantTTSEndTimestamp()
                if (r0 == 0) goto L3a4
                double r0 = r7.getAssistantTTSEndTimestamp()
                r6.setAssistantTTSEndTimestamp(r0)
            L3a4:
                boolean r0 = r7.hasAssistantCommandSendTimestamp()
                if (r0 == 0) goto L3b1
                double r0 = r7.getAssistantCommandSendTimestamp()
                r6.setAssistantCommandSendTimestamp(r0)
            L3b1:
                boolean r0 = r7.hasOriginatingDeviceUID()
                if (r0 == 0) goto L3c7
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.r(r7)
                r6.originatingDeviceUID_ = r0
                int r0 = r6.bitField1_
                r1 = 67108864(0x4000000, float:1.5046328E-36)
                r0 = r0 | r1
                r6.bitField1_ = r0
                r6.onChanged()
            L3c7:
                boolean r0 = r7.hasDestinationDeviceUIDs()
                if (r0 == 0) goto L3d4
                com.google.protobuf.h r0 = r7.getDestinationDeviceUIDs()
                r6.setDestinationDeviceUIDs(r0)
            L3d4:
                boolean r0 = r7.hasDesiredSessionID()
                if (r0 == 0) goto L3e8
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.i(r7)
                r6.desiredSessionID_ = r0
                int r0 = r6.bitField1_
                r0 = r0 | r4
                r6.bitField1_ = r0
                r6.onChanged()
            L3e8:
                boolean r0 = r7.hasAlwaysIgnoreDuringCall()
                if (r0 == 0) goto L3f5
                boolean r0 = r7.getAlwaysIgnoreDuringCall()
                r6.setAlwaysIgnoreDuringCall(r0)
            L3f5:
                boolean r0 = r7.hasAlwaysIgnoreDuringSharePlay()
                if (r0 == 0) goto L402
                boolean r0 = r7.getAlwaysIgnoreDuringSharePlay()
                r6.setAlwaysIgnoreDuringSharePlay(r0)
            L402:
                boolean r0 = r7.hasCommandSequenceUUID()
                if (r0 == 0) goto L416
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.f(r7)
                r6.commandSequenceUUID_ = r0
                int r0 = r6.bitField1_
                r0 = r0 | r5
                r6.bitField1_ = r0
                r6.onChanged()
            L416:
                boolean r0 = r7.hasOriginatedFromRemoteDevice()
                if (r0 == 0) goto L423
                boolean r0 = r7.getOriginatedFromRemoteDevice()
                r6.setOriginatedFromRemoteDevice(r0)
            L423:
                boolean r0 = r7.hasSiriTurnIdentifier()
                if (r0 == 0) goto L438
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.D(r7)
                r6.siriTurnIdentifier_ = r0
                int r0 = r6.bitField2_
                r0 = r0 | 2
                r6.bitField2_ = r0
                r6.onChanged()
            L438:
                boolean r0 = r7.hasSiriSearchDataSetIdentifier()
                if (r0 == 0) goto L44d
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.C(r7)
                r6.siriSearchDataSetIdentifier_ = r0
                int r0 = r6.bitField2_
                r0 = r0 | 4
                r6.bitField2_ = r0
                r6.onChanged()
            L44d:
                boolean r0 = r7.hasPrepareForSetQueueIsProactive()
                if (r0 == 0) goto L45a
                boolean r0 = r7.getPrepareForSetQueueIsProactive()
                r6.setPrepareForSetQueueIsProactive(r0)
            L45a:
                boolean r0 = r7.hasPrepareForSetQueueProactiveReason()
                if (r0 == 0) goto L46f
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.x(r7)
                r6.prepareForSetQueueProactiveReason_ = r0
                int r0 = r6.bitField2_
                r0 = r0 | 16
                r6.bitField2_ = r0
                r6.onChanged()
            L46f:
                boolean r0 = r7.hasPrepareForSetQueueProactiveReasonType()
                if (r0 == 0) goto L47c
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r0 = r7.getPrepareForSetQueueProactiveReasonType()
                r6.setPrepareForSetQueueProactiveReasonType(r0)
            L47c:
                boolean r0 = r7.hasApplicationUserIdentity()
                if (r0 == 0) goto L489
                com.google.protobuf.h r0 = r7.getApplicationUserIdentity()
                r6.setApplicationUserIdentity(r0)
            L489:
                boolean r0 = r7.hasSystemAppPlaybackQueue()
                if (r0 == 0) goto L496
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r7.getSystemAppPlaybackQueue()
                r6.mergeSystemAppPlaybackQueue(r0)
            L496:
                boolean r0 = r7.hasVocalsControlActive()
                if (r0 == 0) goto L4a3
                boolean r0 = r7.getVocalsControlActive()
                r6.setVocalsControlActive(r0)
            L4a3:
                boolean r0 = r7.hasVocalsControlLevel()
                if (r0 == 0) goto L4b0
                float r0 = r7.getVocalsControlLevel()
                r6.setVocalsControlLevel(r0)
            L4b0:
                boolean r0 = r7.hasVocalsControlMinLevel()
                if (r0 == 0) goto L4bd
                float r0 = r7.getVocalsControlMinLevel()
                r6.setVocalsControlMinLevel(r0)
            L4bd:
                boolean r0 = r7.hasVocalsControlMaxLevel()
                if (r0 == 0) goto L4ca
                float r0 = r7.getVocalsControlMaxLevel()
                r6.setVocalsControlMaxLevel(r0)
            L4ca:
                boolean r0 = r7.hasVocalsControlContinuous()
                if (r0 == 0) goto L4d7
                boolean r0 = r7.getVocalsControlContinuous()
                r6.setVocalsControlContinuous(r0)
            L4d7:
                boolean r0 = r7.hasAssociatedParticipantIdentifier()
                if (r0 == 0) goto L4ec
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.a(r7)
                r6.associatedParticipantIdentifier_ = r0
                int r0 = r6.bitField2_
                r0 = r0 | 8192(0x2000, float:1.148E-41)
                r6.bitField2_ = r0
                r6.onChanged()
            L4ec:
                boolean r0 = r7.hasSleepTimerTime()
                if (r0 == 0) goto L4f9
                double r0 = r7.getSleepTimerTime()
                r6.setSleepTimerTime(r0)
            L4f9:
                boolean r0 = r7.hasSleepTimerStopMode()
                if (r0 == 0) goto L506
                com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = r7.getSleepTimerStopMode()
                r6.setSleepTimerStopMode(r0)
            L506:
                com.google.protobuf.M0 r7 = r7.getUnknownFields()
                r6.mergeUnknownFields(r7)
                r6.onChanged()
                return r6
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r2 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r2
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r24, com.google.protobuf.C4919x r25) throws java.io.IOException {
                r23 = this;
                r1 = r23
                r0 = r24
                r2 = r25
                r2.getClass()
                r3 = 0
            La:
                if (r3 != 0) goto L502
                int r4 = r0.F()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r5 = 65536(0x10000, float:9.1835E-41)
                r6 = 131072(0x20000, float:1.83671E-40)
                r7 = 262144(0x40000, float:3.67342E-40)
                r8 = 524288(0x80000, float:7.34684E-40)
                r9 = 1048576(0x100000, float:1.469368E-39)
                r10 = 2097152(0x200000, float:2.938736E-39)
                r11 = 4194304(0x400000, float:5.877472E-39)
                r12 = 8388608(0x800000, float:1.1754944E-38)
                r13 = 16777216(0x1000000, float:2.3509887E-38)
                r14 = 33554432(0x2000000, float:9.403955E-38)
                r15 = 67108864(0x4000000, float:1.5046328E-36)
                r16 = 134217728(0x8000000, float:3.85186E-34)
                r17 = 268435456(0x10000000, float:2.524355E-29)
                r18 = 536870912(0x20000000, float:1.0842022E-19)
                r19 = 1073741824(0x40000000, float:2.0)
                r20 = -2147483648(0xffffffff80000000, float:-0.0)
                r21 = 32768(0x8000, float:4.5918E-41)
                r22 = 1
                switch(r4) {
                    case 0: goto L3e;
                    case 18: goto L4eb;
                    case 26: goto L4dd;
                    case 32: goto L4cf;
                    case 45: goto L4c1;
                    case 53: goto L4b3;
                    case 61: goto L4a5;
                    case 64: goto L497;
                    case 73: goto L489;
                    case 80: goto L46e;
                    case 88: goto L453;
                    case 96: goto L445;
                    case 104: goto L437;
                    case 114: goto L429;
                    case 122: goto L41b;
                    case 130: goto L40d;
                    case 136: goto L3f3;
                    case 144: goto L3e6;
                    case 154: goto L3d8;
                    case 160: goto L3cb;
                    case 170: goto L3be;
                    case 176: goto L3b1;
                    case 184: goto L3a4;
                    case 194: goto L397;
                    case 200: goto L38a;
                    case 208: goto L37d;
                    case 218: goto L370;
                    case 226: goto L363;
                    case 234: goto L355;
                    case 242: goto L347;
                    case 248: goto L32c;
                    case 258: goto L31e;
                    case 266: goto L310;
                    case 274: goto L302;
                    case 320: goto L2f4;
                    case 328: goto L2e6;
                    case 338: goto L2d8;
                    case 346: goto L2ca;
                    case 354: goto L2bc;
                    case 360: goto L2a1;
                    case 368: goto L293;
                    case 376: goto L285;
                    case 384: goto L277;
                    case 394: goto L269;
                    case 400: goto L25b;
                    case 410: goto L24d;
                    case 416: goto L232;
                    case 426: goto L224;
                    case 434: goto L216;
                    case 442: goto L209;
                    case 450: goto L1fc;
                    case 456: goto L1ef;
                    case 466: goto L1e2;
                    case 474: goto L1d5;
                    case 482: goto L1c8;
                    case 490: goto L1bb;
                    case 497: goto L1ae;
                    case 505: goto L1a1;
                    case 513: goto L194;
                    case 522: goto L187;
                    case 530: goto L179;
                    case 538: goto L16b;
                    case 544: goto L15d;
                    case 552: goto L14f;
                    case 562: goto L141;
                    case 568: goto L133;
                    case 578: goto L125;
                    case 586: goto L117;
                    case 592: goto L109;
                    case 602: goto Lfb;
                    case 608: goto Le0;
                    case 618: goto Ld2;
                    case 626: goto Lbf;
                    case 632: goto Lb1;
                    case 645: goto La3;
                    case 653: goto L95;
                    case 661: goto L87;
                    case 664: goto L7a;
                    case 674: goto L6d;
                    case 681: goto L60;
                    case 688: goto L47;
                    default: goto L38;
                }     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
            L38:
                boolean r4 = super.parseUnknownField(r0, r2, r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                if (r4 != 0) goto La
            L3e:
                r3 = r22
                goto La
            L41:
                r0 = move-exception
                goto L4fe
            L44:
                r0 = move-exception
                goto L4f9
            L47:
                int r4 = r0.o()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r5 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.forNumber(r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                if (r5 != 0) goto L57
                r5 = 86
                r1.mergeUnknownVarintField(r5, r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L57:
                r1.sleepTimerStopMode_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r21
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L60:
                double r4 = r0.n()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.sleepTimerTime_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 16384(0x4000, float:2.2959E-41)
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L6d:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.associatedParticipantIdentifier_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 8192(0x2000, float:1.148E-41)
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L7a:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.vocalsControlContinuous_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 4096(0x1000, float:5.74E-42)
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L87:
                float r4 = r0.r()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.vocalsControlMaxLevel_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 2048(0x800, float:2.87E-42)
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L95:
                float r4 = r0.r()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.vocalsControlMinLevel_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 1024(0x400, float:1.435E-42)
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            La3:
                float r4 = r0.r()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.vocalsControlLevel_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 512(0x200, float:7.17E-43)
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            Lb1:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.vocalsControlActive_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 256(0x100, float:3.59E-43)
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            Lbf:
                com.google.protobuf.C0 r4 = r1.getSystemAppPlaybackQueueFieldBuilder()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                com.google.protobuf.a$a r4 = r4.d()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r0.w(r4, r2)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 128(0x80, float:1.8E-43)
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            Ld2:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.applicationUserIdentity_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 64
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            Le0:
                int r4 = r0.o()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r5 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.forNumber(r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                if (r5 != 0) goto Lf1
                r5 = 76
                r1.mergeUnknownVarintField(r5, r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            Lf1:
                r1.prepareForSetQueueProactiveReasonType_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 32
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            Lfb:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.prepareForSetQueueProactiveReason_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 16
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L109:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.prepareForSetQueueIsProactive_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 8
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L117:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.siriSearchDataSetIdentifier_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 4
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L125:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.siriTurnIdentifier_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 2
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L133:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.originatedFromRemoteDevice_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField2_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 1
                r1.bitField2_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L141:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.commandSequenceUUID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r20
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L14f:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.alwaysIgnoreDuringSharePlay_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r19
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L15d:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.alwaysIgnoreDuringCall_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r18
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L16b:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.desiredSessionID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r17
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L179:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.destinationDeviceUIDs_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r16
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L187:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.originatingDeviceUID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r15
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L194:
                double r4 = r0.n()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.assistantCommandSendTimestamp_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r14
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L1a1:
                double r4 = r0.n()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.assistantTTSEndTimestamp_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r13
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L1ae:
                double r4 = r0.n()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.commandTimeout_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r12
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L1bb:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.sharedPlaybackSessionIdentifier_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r11
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L1c8:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.eventNoticeIdentifier_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r10
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L1d5:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.eventNoticeType_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r9
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L1e2:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackAuthorizationToken_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r8
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L1ef:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.trueCompletion_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r7
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L1fc:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackSessionType_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r6
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L209:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackSessionMetadata_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r5
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L216:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackSessionRevision_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r21
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L224:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackSessionFilePath_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 16384(0x4000, float:2.2959E-41)
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L232:
                int r4 = r0.o()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r5 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.forNumber(r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                if (r5 != 0) goto L243
                r5 = 52
                r1.mergeUnknownVarintField(r5, r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L243:
                r1.playbackSessionPriority_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 8192(0x2000, float:1.148E-41)
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L24d:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackSessionIdentifier_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 4096(0x1000, float:5.74E-42)
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L25b:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.verifySupportedCommands_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 2048(0x800, float:2.87E-42)
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L269:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.homeKitUserIdentifier_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 1024(0x400, float:1.435E-42)
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L277:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.preservesQueueEndAction_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 512(0x200, float:7.17E-43)
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L285:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.preservesShuffleMode_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 256(0x100, float:3.59E-43)
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L293:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.preservesRepeatMode_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 128(0x80, float:1.8E-43)
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L2a1:
                int r4 = r0.o()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r5 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.forNumber(r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                if (r5 != 0) goto L2b2
                r5 = 45
                r1.mergeUnknownVarintField(r5, r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L2b2:
                r1.queueEndAction_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 64
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L2bc:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.insertBeforeContentItemID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 32
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L2ca:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.userIdentityData_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 16
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L2d8:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackSession_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 8
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L2e6:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.endSeek_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 4
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L2f4:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.beginSeek_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 2
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L302:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.remoteControlInterface_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField1_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 1
                r1.bitField1_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L310:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.senderID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r20
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L31e:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.commandID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r19
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L32c:
                int r4 = r0.o()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r5 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.forNumber(r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                if (r5 != 0) goto L33d
                r5 = 31
                r1.mergeUnknownVarintField(r5, r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L33d:
                r1.replaceIntent_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r18
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L347:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.nowPlayingContentItemID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r17
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L355:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.insertAfterContentItemID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r16
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L363:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackQueueContext_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r15
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L370:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.languageOption_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r14
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L37d:
                int r4 = r0.t()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackQueueDestinationOffset_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r13
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L38a:
                int r4 = r0.t()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackQueueOffset_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r12
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L397:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.contentItemID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r11
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L3a4:
                int r4 = r0.t()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackQueueInsertionPosition_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r10
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L3b1:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.shouldBeginRadioPlayback_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r9
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L3be:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.stationURL_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r8
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L3cb:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.shouldOverrideManuallyCuratedQueue_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r7
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L3d8:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.contextID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 1024(0x400, float:1.435E-42)
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L3e6:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.requestDefermentToPlaybackQueuePosition_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r6
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L3f3:
                int r4 = r0.o()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r6 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.forNumber(r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                if (r6 != 0) goto L404
                r5 = 17
                r1.mergeUnknownVarintField(r5, r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L404:
                r1.sendOptions_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r5
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L40d:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.destinationAppDisplayID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | r21
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L41b:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.systemAppPlaybackQueueData_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 16384(0x4000, float:2.2959E-41)
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L429:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.radioStationHash_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 8192(0x2000, float:1.148E-41)
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L437:
                long r4 = r0.u()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.radioStationID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 4096(0x1000, float:5.74E-42)
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L445:
                long r4 = r0.H()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.trackID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 2048(0x800, float:2.87E-42)
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L453:
                int r4 = r0.o()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r5 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.forNumber(r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                if (r5 != 0) goto L464
                r5 = 11
                r1.mergeUnknownVarintField(r5, r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L464:
                r1.shuffleMode_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 512(0x200, float:7.17E-43)
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L46e:
                int r4 = r0.o()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r5 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.forNumber(r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                if (r5 != 0) goto L47f
                r5 = 10
                r1.mergeUnknownVarintField(r5, r4)     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L47f:
                r1.repeatMode_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 256(0x100, float:3.59E-43)
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L489:
                double r4 = r0.n()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackPosition_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 128(0x80, float:1.8E-43)
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L497:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.negative_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 64
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L4a5:
                float r4 = r0.r()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.rating_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 32
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L4b3:
                float r4 = r0.r()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.playbackRate_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 16
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L4c1:
                float r4 = r0.r()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.skipInterval_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 8
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L4cf:
                boolean r4 = r0.l()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.externalPlayerCommand_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 4
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L4dd:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.mediaType_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 2
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L4eb:
                com.google.protobuf.h$h r4 = r0.m()     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r1.sourceID_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                int r4 = r1.bitField0_     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                r4 = r4 | 1
                r1.bitField0_ = r4     // Catch: java.lang.Throwable -> L41 com.google.protobuf.L -> L44
                goto La
            L4f9:
                java.io.IOException r0 = r0.i()     // Catch: java.lang.Throwable -> L41
                throw r0     // Catch: java.lang.Throwable -> L41
            L4fe:
                r1.onChanged()
                throw r0
            L502:
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder mergeSystemAppPlaybackQueue(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder> r0 = r2.systemAppPlaybackQueueBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField2_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r2.systemAppPlaybackQueue_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder r0 = r2.getSystemAppPlaybackQueueBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.systemAppPlaybackQueue_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField2_
                r3 = r3 | 128(0x80, float:1.8E-43)
                r2.bitField2_ = r3
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setAlwaysIgnoreDuringCall(boolean r2) {
                r1 = this;
                r1.alwaysIgnoreDuringCall_ = r2
                int r2 = r1.bitField1_
                r0 = 536870912(0x20000000, float:1.0842022E-19)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setAlwaysIgnoreDuringSharePlay(boolean r2) {
                r1 = this;
                r1.alwaysIgnoreDuringSharePlay_ = r2
                int r2 = r1.bitField1_
                r0 = 1073741824(0x40000000, float:2.0)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setApplicationUserIdentity(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.applicationUserIdentity_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 64
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setAssistantCommandSendTimestamp(double r1) {
                r0 = this;
                r0.assistantCommandSendTimestamp_ = r1
                int r1 = r0.bitField1_
                r2 = 33554432(0x2000000, float:9.403955E-38)
                r1 = r1 | r2
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setAssistantTTSEndTimestamp(double r1) {
                r0 = this;
                r0.assistantTTSEndTimestamp_ = r1
                int r1 = r0.bitField1_
                r2 = 16777216(0x1000000, float:2.3509887E-38)
                r1 = r1 | r2
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setAssociatedParticipantIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.associatedParticipantIdentifier_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setAssociatedParticipantIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.associatedParticipantIdentifier_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setBeginSeek(boolean r1) {
                r0 = this;
                r0.beginSeek_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 2
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setCommandID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.commandID_ = r2
                int r2 = r1.bitField0_
                r0 = 1073741824(0x40000000, float:2.0)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setCommandIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.commandID_ = r2
                int r2 = r1.bitField0_
                r0 = 1073741824(0x40000000, float:2.0)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setCommandSequenceUUID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.commandSequenceUUID_ = r2
                int r2 = r1.bitField1_
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setCommandSequenceUUIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.commandSequenceUUID_ = r2
                int r2 = r1.bitField1_
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setCommandTimeout(double r1) {
                r0 = this;
                r0.commandTimeout_ = r1
                int r1 = r0.bitField1_
                r2 = 8388608(0x800000, float:1.1754944E-38)
                r1 = r1 | r2
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setContentItemID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.contentItemID_ = r2
                int r2 = r1.bitField0_
                r0 = 4194304(0x400000, float:5.877472E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setContentItemIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.contentItemID_ = r2
                int r2 = r1.bitField0_
                r0 = 4194304(0x400000, float:5.877472E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setContextID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.contextID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setContextIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.contextID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setDesiredSessionID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.desiredSessionID_ = r2
                int r2 = r1.bitField1_
                r0 = 268435456(0x10000000, float:2.524355E-29)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setDesiredSessionIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.desiredSessionID_ = r2
                int r2 = r1.bitField1_
                r0 = 268435456(0x10000000, float:2.524355E-29)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setDestinationAppDisplayID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.destinationAppDisplayID_ = r2
                int r2 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setDestinationAppDisplayIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.destinationAppDisplayID_ = r2
                int r2 = r1.bitField0_
                r0 = 32768(0x8000, float:4.5918E-41)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setDestinationDeviceUIDs(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.destinationDeviceUIDs_ = r2
                int r2 = r1.bitField1_
                r0 = 134217728(0x8000000, float:3.85186E-34)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setEndSeek(boolean r1) {
                r0 = this;
                r0.endSeek_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 4
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setEventNoticeIdentifier(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.eventNoticeIdentifier_ = r2
                int r2 = r1.bitField1_
                r0 = 2097152(0x200000, float:2.938736E-39)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setEventNoticeIdentifierBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.eventNoticeIdentifier_ = r2
                int r2 = r1.bitField1_
                r0 = 2097152(0x200000, float:2.938736E-39)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setEventNoticeType(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.eventNoticeType_ = r2
                int r2 = r1.bitField1_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setEventNoticeTypeBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.eventNoticeType_ = r2
                int r2 = r1.bitField1_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setExternalPlayerCommand(boolean r1) {
                r0 = this;
                r0.externalPlayerCommand_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setHomeKitUserIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.homeKitUserIdentifier_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setHomeKitUserIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.homeKitUserIdentifier_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setInsertAfterContentItemID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.insertAfterContentItemID_ = r2
                int r2 = r1.bitField0_
                r0 = 134217728(0x8000000, float:3.85186E-34)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setInsertAfterContentItemIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.insertAfterContentItemID_ = r2
                int r2 = r1.bitField0_
                r0 = 134217728(0x8000000, float:3.85186E-34)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setInsertBeforeContentItemID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.insertBeforeContentItemID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 32
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setInsertBeforeContentItemIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.insertBeforeContentItemID_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 32
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setLanguageOption(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.languageOption_ = r2
                int r2 = r1.bitField0_
                r0 = 33554432(0x2000000, float:9.403955E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setMediaType(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.mediaType_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setMediaTypeBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.mediaType_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setNegative(boolean r1) {
                r0 = this;
                r0.negative_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setNowPlayingContentItemID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.nowPlayingContentItemID_ = r2
                int r2 = r1.bitField0_
                r0 = 268435456(0x10000000, float:2.524355E-29)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setNowPlayingContentItemIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.nowPlayingContentItemID_ = r2
                int r2 = r1.bitField0_
                r0 = 268435456(0x10000000, float:2.524355E-29)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setOriginatedFromRemoteDevice(boolean r1) {
                r0 = this;
                r0.originatedFromRemoteDevice_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 1
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setOriginatingDeviceUID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.originatingDeviceUID_ = r2
                int r2 = r1.bitField1_
                r0 = 67108864(0x4000000, float:1.5046328E-36)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setOriginatingDeviceUIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.originatingDeviceUID_ = r2
                int r2 = r1.bitField1_
                r0 = 67108864(0x4000000, float:1.5046328E-36)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackAuthorizationToken(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.playbackAuthorizationToken_ = r2
                int r2 = r1.bitField1_
                r0 = 524288(0x80000, float:7.34684E-40)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackAuthorizationTokenBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.playbackAuthorizationToken_ = r2
                int r2 = r1.bitField1_
                r0 = 524288(0x80000, float:7.34684E-40)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackPosition(double r1) {
                r0 = this;
                r0.playbackPosition_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackQueueContext(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.playbackQueueContext_ = r2
                int r2 = r1.bitField0_
                r0 = 67108864(0x4000000, float:1.5046328E-36)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackQueueDestinationOffset(int r2) {
                r1 = this;
                r1.playbackQueueDestinationOffset_ = r2
                int r2 = r1.bitField0_
                r0 = 16777216(0x1000000, float:2.3509887E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackQueueInsertionPosition(int r2) {
                r1 = this;
                r1.playbackQueueInsertionPosition_ = r2
                int r2 = r1.bitField0_
                r0 = 2097152(0x200000, float:2.938736E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackQueueOffset(int r2) {
                r1 = this;
                r1.playbackQueueOffset_ = r2
                int r2 = r1.bitField0_
                r0 = 8388608(0x800000, float:1.1754944E-38)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackRate(float r1) {
                r0 = this;
                r0.playbackRate_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackSession(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.playbackSession_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 8
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackSessionFilePath(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.playbackSessionFilePath_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackSessionFilePathBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.playbackSessionFilePath_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackSessionIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.playbackSessionIdentifier_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackSessionIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.playbackSessionIdentifier_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackSessionMetadata(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.playbackSessionMetadata_ = r2
                int r2 = r1.bitField1_
                r0 = 65536(0x10000, float:9.1835E-41)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackSessionPriority(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField1_
                r0 = r0 | 8192(0x2000, float:1.148E-41)
                r1.bitField1_ = r0
                int r2 = r2.getNumber()
                r1.playbackSessionPriority_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackSessionRevision(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.playbackSessionRevision_ = r2
                int r2 = r1.bitField1_
                r0 = 32768(0x8000, float:4.5918E-41)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackSessionRevisionBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.playbackSessionRevision_ = r2
                int r2 = r1.bitField1_
                r0 = 32768(0x8000, float:4.5918E-41)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackSessionType(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.playbackSessionType_ = r2
                int r2 = r1.bitField1_
                r0 = 131072(0x20000, float:1.83671E-40)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPlaybackSessionTypeBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.playbackSessionType_ = r2
                int r2 = r1.bitField1_
                r0 = 131072(0x20000, float:1.83671E-40)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPrepareForSetQueueIsProactive(boolean r1) {
                r0 = this;
                r0.prepareForSetQueueIsProactive_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 8
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPrepareForSetQueueProactiveReason(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.prepareForSetQueueProactiveReason_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 16
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPrepareForSetQueueProactiveReasonBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.prepareForSetQueueProactiveReason_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 16
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPrepareForSetQueueProactiveReasonType(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField2_
                r0 = r0 | 32
                r1.bitField2_ = r0
                int r2 = r2.getNumber()
                r1.prepareForSetQueueProactiveReasonType_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPreservesQueueEndAction(boolean r1) {
                r0 = this;
                r0.preservesQueueEndAction_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPreservesRepeatMode(boolean r1) {
                r0 = this;
                r0.preservesRepeatMode_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 128(0x80, float:1.8E-43)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setPreservesShuffleMode(boolean r1) {
                r0 = this;
                r0.preservesShuffleMode_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setQueueEndAction(com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField1_
                r0 = r0 | 64
                r1.bitField1_ = r0
                int r2 = r2.getNumber()
                r1.queueEndAction_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setRadioStationHash(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.radioStationHash_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setRadioStationHashBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.radioStationHash_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setRadioStationID(long r1) {
                r0 = this;
                r0.radioStationID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setRating(float r1) {
                r0 = this;
                r0.rating_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setRemoteControlInterface(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.remoteControlInterface_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 1
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setRemoteControlInterfaceBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.remoteControlInterface_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 1
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setRepeatMode(com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 256(0x100, float:3.59E-43)
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.repeatMode_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setReplaceIntent(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent r3) {
                r2 = this;
                r3.getClass()
                int r0 = r2.bitField0_
                r1 = 536870912(0x20000000, float:1.0842022E-19)
                r0 = r0 | r1
                r2.bitField0_ = r0
                int r3 = r3.getNumber()
                r2.replaceIntent_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setRequestDefermentToPlaybackQueuePosition(boolean r2) {
                r1 = this;
                r1.requestDefermentToPlaybackQueuePosition_ = r2
                int r2 = r1.bitField0_
                r0 = 131072(0x20000, float:1.83671E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSendOptions(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions r3) {
                r2 = this;
                r3.getClass()
                int r0 = r2.bitField0_
                r1 = 65536(0x10000, float:9.1835E-41)
                r0 = r0 | r1
                r2.bitField0_ = r0
                int r3 = r3.getNumber()
                r2.sendOptions_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSenderID(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.senderID_ = r2
                int r2 = r1.bitField0_
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSenderIDBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.senderID_ = r2
                int r2 = r1.bitField0_
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSharedPlaybackSessionIdentifier(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.sharedPlaybackSessionIdentifier_ = r2
                int r2 = r1.bitField1_
                r0 = 4194304(0x400000, float:5.877472E-39)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSharedPlaybackSessionIdentifierBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.sharedPlaybackSessionIdentifier_ = r2
                int r2 = r1.bitField1_
                r0 = 4194304(0x400000, float:5.877472E-39)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setShouldBeginRadioPlayback(boolean r2) {
                r1 = this;
                r1.shouldBeginRadioPlayback_ = r2
                int r2 = r1.bitField0_
                r0 = 1048576(0x100000, float:1.469368E-39)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setShouldOverrideManuallyCuratedQueue(boolean r2) {
                r1 = this;
                r1.shouldOverrideManuallyCuratedQueue_ = r2
                int r2 = r1.bitField0_
                r0 = 262144(0x40000, float:3.67342E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setShuffleMode(com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r2) {
                r1 = this;
                r2.getClass()
                int r0 = r1.bitField0_
                r0 = r0 | 512(0x200, float:7.17E-43)
                r1.bitField0_ = r0
                int r2 = r2.getNumber()
                r1.shuffleMode_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSiriSearchDataSetIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.siriSearchDataSetIdentifier_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 4
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSiriSearchDataSetIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.siriSearchDataSetIdentifier_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 4
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSiriTurnIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.siriTurnIdentifier_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 2
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSiriTurnIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.siriTurnIdentifier_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 2
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSkipInterval(float r1) {
                r0 = this;
                r0.skipInterval_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSleepTimerStopMode(com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r3) {
                r2 = this;
                r3.getClass()
                int r0 = r2.bitField2_
                r1 = 32768(0x8000, float:4.5918E-41)
                r0 = r0 | r1
                r2.bitField2_ = r0
                int r3 = r3.getNumber()
                r2.sleepTimerStopMode_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSleepTimerTime(double r1) {
                r0 = this;
                r0.sleepTimerTime_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSourceID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.sourceID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSourceIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.sourceID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setStationURL(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.stationURL_ = r2
                int r2 = r1.bitField0_
                r0 = 524288(0x80000, float:7.34684E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setStationURLBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.stationURL_ = r2
                int r2 = r1.bitField0_
                r0 = 524288(0x80000, float:7.34684E-40)
                r2 = r2 | r0
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSystemAppPlaybackQueue(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder> r0 = r1.systemAppPlaybackQueueBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r2 = r2.build()
                r1.systemAppPlaybackQueue_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField2_
                r2 = r2 | 128(0x80, float:1.8E-43)
                r1.bitField2_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSystemAppPlaybackQueue(com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf$Builder, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder> r0 = r1.systemAppPlaybackQueueBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.systemAppPlaybackQueue_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField2_
                r2 = r2 | 128(0x80, float:1.8E-43)
                r1.bitField2_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setSystemAppPlaybackQueueData(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.systemAppPlaybackQueueData_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setTrackID(long r1) {
                r0 = this;
                r0.trackID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setTrueCompletion(boolean r2) {
                r1 = this;
                r1.trueCompletion_ = r2
                int r2 = r1.bitField1_
                r0 = 262144(0x40000, float:3.67342E-40)
                r2 = r2 | r0
                r1.bitField1_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setUserIdentityData(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.userIdentityData_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 16
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setVerifySupportedCommands(boolean r1) {
                r0 = this;
                r0.verifySupportedCommands_ = r1
                int r1 = r0.bitField1_
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r0.bitField1_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setVocalsControlActive(boolean r1) {
                r0 = this;
                r0.vocalsControlActive_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setVocalsControlContinuous(boolean r1) {
                r0 = this;
                r0.vocalsControlContinuous_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setVocalsControlLevel(float r1) {
                r0 = this;
                r0.vocalsControlLevel_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setVocalsControlMaxLevel(float r1) {
                r0 = this;
                r0.vocalsControlMaxLevel_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder setVocalsControlMinLevel(float r1) {
                r0 = this;
                r0.vocalsControlMinLevel_ = r1
                int r1 = r0.bitField2_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField2_ = r1
                r0.onChanged()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum PrepareForSetQueueProactiveReasonType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType ASE = null;
        public static final int ASE_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType Boot = null;
        public static final int Boot_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType SiriActivation = null;
        public static final int SiriActivation_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType Unknown = null;
        public static final int Unknown_VALUE = 0;
        private static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType[] $values() {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.Unknown
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.Boot
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r2 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.ASE
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r3 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.SiriActivation
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType[] r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType
                java.lang.String r1 = "Unknown"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.Unknown = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType
                java.lang.String r1 = "Boot"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.Boot = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType
                java.lang.String r1 = "ASE"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.ASE = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType
                java.lang.String r1 = "SiriActivation"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.SiriActivation = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType[] r0 = $values()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.$VALUES = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType$1 r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType[] r0 = values()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.VALUES = r0
                return
        }

        private PrepareForSetQueueProactiveReasonType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType forNumber(int r1) {
                if (r1 == 0) goto L16
                r0 = 1
                if (r1 == r0) goto L13
                r0 = 2
                if (r1 == r0) goto L10
                r0 = 3
                if (r1 == r0) goto Ld
                r1 = 0
                return r1
            Ld:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.SiriActivation
                return r1
            L10:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.ASE
                return r1
            L13:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.Boot
                return r1
            L16:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.Unknown
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 3
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType[] r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType[] values() {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType[] r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType[] r0 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType[]) r0
                return r0
        }

        public final com.google.protobuf.C4908q.e getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                return r0
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }

        public final com.google.protobuf.C4908q.f getValueDescriptor() {
                r1 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                java.util.List r0 = r0.q()
                int r1 = r1.ordinal()
                java.lang.Object r1 = r0.get(r1)
                com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum ReplaceIntent extends java.lang.Enum<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent ClearUpNext = null;
        public static final int ClearUpNext_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent KeepUpNext = null;
        public static final int KeepUpNext_VALUE = 2;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent LeaveSharedSession = null;
        public static final int LeaveSharedSession_VALUE = 3;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent NonDestructive = null;
        public static final int NonDestructive_VALUE = 0;
        private static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent[] $values() {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.NonDestructive
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.ClearUpNext
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r2 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.KeepUpNext
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r3 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.LeaveSharedSession
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent[] r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent
                java.lang.String r1 = "NonDestructive"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.NonDestructive = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent
                java.lang.String r1 = "ClearUpNext"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.ClearUpNext = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent
                java.lang.String r1 = "KeepUpNext"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.KeepUpNext = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent
                java.lang.String r1 = "LeaveSharedSession"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.LeaveSharedSession = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent[] r0 = $values()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.$VALUES = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent$1 r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent[] r0 = values()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.VALUES = r0
                return
        }

        private ReplaceIntent(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent forNumber(int r1) {
                if (r1 == 0) goto L16
                r0 = 1
                if (r1 == r0) goto L13
                r0 = 2
                if (r1 == r0) goto L10
                r0 = 3
                if (r1 == r0) goto Ld
                r1 = 0
                return r1
            Ld:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.LeaveSharedSession
                return r1
            L10:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.KeepUpNext
                return r1
            L13:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.ClearUpNext
                return r1
            L16:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.NonDestructive
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 1
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent[] r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent[] values() {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent[] r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent[] r0 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent[]) r0
                return r0
        }

        public final com.google.protobuf.C4908q.e getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                return r0
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }

        public final com.google.protobuf.C4908q.f getValueDescriptor() {
                r1 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                java.util.List r0 = r0.q()
                int r1 = r1.ordinal()
                java.lang.Object r1 = r0.get(r1)
                com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum SendOptions extends java.lang.Enum<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions LaunchApplication = null;
        public static final int LaunchApplication_VALUE = 1;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions None = null;
        public static final int None_VALUE = 0;
        private static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions[] $values() {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.None
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.LaunchApplication
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions[] r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions[]{r0, r1}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions
                java.lang.String r1 = "None"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.None = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions
                java.lang.String r1 = "LaunchApplication"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.LaunchApplication = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions[] r0 = $values()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.$VALUES = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions$1 r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions[] r0 = values()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.VALUES = r0
                return
        }

        private SendOptions(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions forNumber(int r1) {
                if (r1 == 0) goto La
                r0 = 1
                if (r1 == r0) goto L7
                r1 = 0
                return r1
            L7:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.LaunchApplication
                return r1
            La:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.None
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 0
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions[] r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions[] values() {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions[] r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions[] r0 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions[]) r0
                return r0
        }

        public final com.google.protobuf.C4908q.e getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                return r0
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }

        public final com.google.protobuf.C4908q.f getValueDescriptor() {
                r1 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                java.util.List r0 = r0.q()
                int r1 = r1.ordinal()
                java.lang.Object r1 = r0.get(r1)
                com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final enum SessionPriority extends java.lang.Enum<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority> implements com.google.protobuf.K.c {
        private static final /* synthetic */ com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority[] $VALUES = null;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority High = null;
        public static final int High_VALUE = 512;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority Immediate = null;
        public static final int Immediate_VALUE = 1024;
        public static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority Low = null;
        public static final int Low_VALUE = 0;
        private static final com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority[] VALUES = null;
        private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority> internalValueMap = null;
        private final int value;


        private static /* synthetic */ com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority[] $values() {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.Low
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.High
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r2 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.Immediate
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority[] r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority
                java.lang.String r1 = "Low"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.Low = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority
                r1 = 1
                r2 = 512(0x200, float:7.17E-43)
                java.lang.String r3 = "High"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.High = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority
                r1 = 2
                r2 = 1024(0x400, float:1.435E-42)
                java.lang.String r3 = "Immediate"
                r0.<init>(r3, r1, r2)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.Immediate = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority[] r0 = $values()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.$VALUES = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority$1 r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority$1
                r0.<init>()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.internalValueMap = r0
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority[] r0 = values()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.VALUES = r0
                return
        }

        private SessionPriority(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority forNumber(int r1) {
                if (r1 == 0) goto L12
                r0 = 512(0x200, float:7.17E-43)
                if (r1 == r0) goto Lf
                r0 = 1024(0x400, float:1.435E-42)
                if (r1 == r0) goto Lc
                r1 = 0
                return r1
            Lc:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.Immediate
                return r1
            Lf:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.High
                return r1
            L12:
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.Low
                return r1
        }

        public static final com.google.protobuf.C4908q.e getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.getDescriptor()
                java.util.List r0 = r0.r()
                r1 = 2
                java.lang.Object r0 = r0.get(r1)
                com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
                return r0
        }

        public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority> internalGetValueMap() {
                com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.internalValueMap
                return r0
        }

        @java.lang.Deprecated
        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority valueOf(int r0) {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r0 = forNumber(r0)
                return r0
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority valueOf(com.google.protobuf.C4908q.f r2) {
                com.google.protobuf.q$e r0 = r2.f56416d
                com.google.protobuf.q$e r1 = getDescriptor()
                if (r0 != r1) goto Lf
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority[] r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.VALUES
                int r2 = r2.f56413a
                r2 = r0[r2]
                return r2
            Lf:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "EnumValueDescriptor is not for this type."
                r2.<init>(r0)
                throw r2
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority) r1
                return r1
        }

        public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority[] values() {
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority[] r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority[] r0 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority[]) r0
                return r0
        }

        public final com.google.protobuf.C4908q.e getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                return r0
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
                r0 = this;
                int r0 = r0.value
                return r0
        }

        public final com.google.protobuf.C4908q.f getValueDescriptor() {
                r1 = this;
                com.google.protobuf.q$e r0 = getDescriptor()
                java.util.List r0 = r0.q()
                int r1 = r1.ordinal()
                java.lang.Object r1 = r0.get(r1)
                com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
                return r1
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER = r0
            return
    }

    private CommandOptionsProtobuf() {
            r7 = this;
            r7.<init>()
            java.lang.String r0 = ""
            r7.sourceID_ = r0
            r7.mediaType_ = r0
            r1 = 0
            r7.externalPlayerCommand_ = r1
            r2 = 0
            r7.skipInterval_ = r2
            r7.playbackRate_ = r2
            r7.rating_ = r2
            r7.negative_ = r1
            r3 = 0
            r7.playbackPosition_ = r3
            r7.repeatMode_ = r1
            r7.shuffleMode_ = r1
            r7.contextID_ = r0
            r5 = 0
            r7.trackID_ = r5
            r7.radioStationID_ = r5
            r7.radioStationHash_ = r0
            com.google.protobuf.h$h r5 = com.google.protobuf.AbstractC4890h.f55854b
            r7.systemAppPlaybackQueueData_ = r5
            r7.destinationAppDisplayID_ = r0
            r7.sendOptions_ = r1
            r7.requestDefermentToPlaybackQueuePosition_ = r1
            r7.shouldOverrideManuallyCuratedQueue_ = r1
            r7.stationURL_ = r0
            r7.shouldBeginRadioPlayback_ = r1
            r7.playbackQueueInsertionPosition_ = r1
            r7.contentItemID_ = r0
            r7.playbackQueueOffset_ = r1
            r7.playbackQueueDestinationOffset_ = r1
            r7.languageOption_ = r5
            r7.playbackQueueContext_ = r5
            r7.insertAfterContentItemID_ = r0
            r7.nowPlayingContentItemID_ = r0
            r7.replaceIntent_ = r1
            r7.commandID_ = r0
            r7.senderID_ = r0
            r7.remoteControlInterface_ = r0
            r7.beginSeek_ = r1
            r7.endSeek_ = r1
            r7.playbackSession_ = r5
            r7.userIdentityData_ = r5
            r7.insertBeforeContentItemID_ = r0
            r7.queueEndAction_ = r1
            r7.preservesRepeatMode_ = r1
            r7.preservesShuffleMode_ = r1
            r7.preservesQueueEndAction_ = r1
            r7.homeKitUserIdentifier_ = r0
            r7.verifySupportedCommands_ = r1
            r7.playbackSessionIdentifier_ = r0
            r7.playbackSessionPriority_ = r1
            r7.playbackSessionFilePath_ = r0
            r7.playbackSessionRevision_ = r0
            r7.playbackSessionMetadata_ = r5
            r7.playbackSessionType_ = r0
            r7.trueCompletion_ = r1
            r7.playbackAuthorizationToken_ = r0
            r7.eventNoticeType_ = r0
            r7.eventNoticeIdentifier_ = r0
            r7.sharedPlaybackSessionIdentifier_ = r0
            r7.commandTimeout_ = r3
            r7.assistantTTSEndTimestamp_ = r3
            r7.assistantCommandSendTimestamp_ = r3
            r7.originatingDeviceUID_ = r0
            r7.destinationDeviceUIDs_ = r5
            r7.desiredSessionID_ = r0
            r7.alwaysIgnoreDuringCall_ = r1
            r7.alwaysIgnoreDuringSharePlay_ = r1
            r7.commandSequenceUUID_ = r0
            r7.originatedFromRemoteDevice_ = r1
            r7.siriTurnIdentifier_ = r0
            r7.siriSearchDataSetIdentifier_ = r0
            r7.prepareForSetQueueIsProactive_ = r1
            r7.prepareForSetQueueProactiveReason_ = r0
            r7.prepareForSetQueueProactiveReasonType_ = r1
            r7.applicationUserIdentity_ = r5
            r7.vocalsControlActive_ = r1
            r7.vocalsControlLevel_ = r2
            r7.vocalsControlMinLevel_ = r2
            r7.vocalsControlMaxLevel_ = r2
            r7.vocalsControlContinuous_ = r1
            r7.associatedParticipantIdentifier_ = r0
            r7.sleepTimerTime_ = r3
            r7.sleepTimerStopMode_ = r1
            r2 = -1
            r7.memoizedIsInitialized = r2
            r7.sourceID_ = r0
            r7.mediaType_ = r0
            r7.repeatMode_ = r1
            r7.shuffleMode_ = r1
            r7.contextID_ = r0
            r7.radioStationHash_ = r0
            r7.systemAppPlaybackQueueData_ = r5
            r7.destinationAppDisplayID_ = r0
            r7.sendOptions_ = r1
            r7.stationURL_ = r0
            r7.contentItemID_ = r0
            r7.languageOption_ = r5
            r7.playbackQueueContext_ = r5
            r7.insertAfterContentItemID_ = r0
            r7.nowPlayingContentItemID_ = r0
            r7.replaceIntent_ = r1
            r7.commandID_ = r0
            r7.senderID_ = r0
            r7.remoteControlInterface_ = r0
            r7.playbackSession_ = r5
            r7.userIdentityData_ = r5
            r7.insertBeforeContentItemID_ = r0
            r7.queueEndAction_ = r1
            r7.homeKitUserIdentifier_ = r0
            r7.playbackSessionIdentifier_ = r0
            r7.playbackSessionPriority_ = r1
            r7.playbackSessionFilePath_ = r0
            r7.playbackSessionRevision_ = r0
            r7.playbackSessionMetadata_ = r5
            r7.playbackSessionType_ = r0
            r7.playbackAuthorizationToken_ = r0
            r7.eventNoticeType_ = r0
            r7.eventNoticeIdentifier_ = r0
            r7.sharedPlaybackSessionIdentifier_ = r0
            r7.originatingDeviceUID_ = r0
            r7.destinationDeviceUIDs_ = r5
            r7.desiredSessionID_ = r0
            r7.commandSequenceUUID_ = r0
            r7.siriTurnIdentifier_ = r0
            r7.siriSearchDataSetIdentifier_ = r0
            r7.prepareForSetQueueProactiveReason_ = r0
            r7.prepareForSetQueueProactiveReasonType_ = r1
            r7.applicationUserIdentity_ = r5
            r7.associatedParticipantIdentifier_ = r0
            r7.sleepTimerStopMode_ = r1
            return
    }

    public /* synthetic */ CommandOptionsProtobuf(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private CommandOptionsProtobuf(com.google.protobuf.I.b<?> r7) {
            r6 = this;
            r6.<init>(r7)
            java.lang.String r7 = ""
            r6.sourceID_ = r7
            r6.mediaType_ = r7
            r0 = 0
            r6.externalPlayerCommand_ = r0
            r1 = 0
            r6.skipInterval_ = r1
            r6.playbackRate_ = r1
            r6.rating_ = r1
            r6.negative_ = r0
            r2 = 0
            r6.playbackPosition_ = r2
            r6.repeatMode_ = r0
            r6.shuffleMode_ = r0
            r6.contextID_ = r7
            r4 = 0
            r6.trackID_ = r4
            r6.radioStationID_ = r4
            r6.radioStationHash_ = r7
            com.google.protobuf.h$h r4 = com.google.protobuf.AbstractC4890h.f55854b
            r6.systemAppPlaybackQueueData_ = r4
            r6.destinationAppDisplayID_ = r7
            r6.sendOptions_ = r0
            r6.requestDefermentToPlaybackQueuePosition_ = r0
            r6.shouldOverrideManuallyCuratedQueue_ = r0
            r6.stationURL_ = r7
            r6.shouldBeginRadioPlayback_ = r0
            r6.playbackQueueInsertionPosition_ = r0
            r6.contentItemID_ = r7
            r6.playbackQueueOffset_ = r0
            r6.playbackQueueDestinationOffset_ = r0
            r6.languageOption_ = r4
            r6.playbackQueueContext_ = r4
            r6.insertAfterContentItemID_ = r7
            r6.nowPlayingContentItemID_ = r7
            r6.replaceIntent_ = r0
            r6.commandID_ = r7
            r6.senderID_ = r7
            r6.remoteControlInterface_ = r7
            r6.beginSeek_ = r0
            r6.endSeek_ = r0
            r6.playbackSession_ = r4
            r6.userIdentityData_ = r4
            r6.insertBeforeContentItemID_ = r7
            r6.queueEndAction_ = r0
            r6.preservesRepeatMode_ = r0
            r6.preservesShuffleMode_ = r0
            r6.preservesQueueEndAction_ = r0
            r6.homeKitUserIdentifier_ = r7
            r6.verifySupportedCommands_ = r0
            r6.playbackSessionIdentifier_ = r7
            r6.playbackSessionPriority_ = r0
            r6.playbackSessionFilePath_ = r7
            r6.playbackSessionRevision_ = r7
            r6.playbackSessionMetadata_ = r4
            r6.playbackSessionType_ = r7
            r6.trueCompletion_ = r0
            r6.playbackAuthorizationToken_ = r7
            r6.eventNoticeType_ = r7
            r6.eventNoticeIdentifier_ = r7
            r6.sharedPlaybackSessionIdentifier_ = r7
            r6.commandTimeout_ = r2
            r6.assistantTTSEndTimestamp_ = r2
            r6.assistantCommandSendTimestamp_ = r2
            r6.originatingDeviceUID_ = r7
            r6.destinationDeviceUIDs_ = r4
            r6.desiredSessionID_ = r7
            r6.alwaysIgnoreDuringCall_ = r0
            r6.alwaysIgnoreDuringSharePlay_ = r0
            r6.commandSequenceUUID_ = r7
            r6.originatedFromRemoteDevice_ = r0
            r6.siriTurnIdentifier_ = r7
            r6.siriSearchDataSetIdentifier_ = r7
            r6.prepareForSetQueueIsProactive_ = r0
            r6.prepareForSetQueueProactiveReason_ = r7
            r6.prepareForSetQueueProactiveReasonType_ = r0
            r6.applicationUserIdentity_ = r4
            r6.vocalsControlActive_ = r0
            r6.vocalsControlLevel_ = r1
            r6.vocalsControlMinLevel_ = r1
            r6.vocalsControlMaxLevel_ = r1
            r6.vocalsControlContinuous_ = r0
            r6.associatedParticipantIdentifier_ = r7
            r6.sleepTimerTime_ = r2
            r6.sleepTimerStopMode_ = r0
            r7 = -1
            r6.memoizedIsInitialized = r7
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object A(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.senderID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void A0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.prepareForSetQueueProactiveReasonType_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object B(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.sharedPlaybackSessionIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ void B0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.prepareForSetQueueProactiveReason_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object C(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.siriSearchDataSetIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ void C0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.preservesQueueEndAction_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object D(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.siriTurnIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ void D0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.preservesRepeatMode_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object E(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.sourceID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void E0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.preservesShuffleMode_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object F(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.stationURL_
            return r0
    }

    public static /* bridge */ /* synthetic */ void F0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.queueEndAction_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void G(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.alwaysIgnoreDuringCall_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void G0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.radioStationHash_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void H(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.alwaysIgnoreDuringSharePlay_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void H0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, long r1) {
            r0.radioStationID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void I(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.applicationUserIdentity_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void I0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, float r1) {
            r0.rating_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void J(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, double r1) {
            r0.assistantCommandSendTimestamp_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void J0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.remoteControlInterface_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void K(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, double r1) {
            r0.assistantTTSEndTimestamp_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void K0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.repeatMode_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void L(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.associatedParticipantIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void L0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.replaceIntent_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void M(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.beginSeek_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void M0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.requestDefermentToPlaybackQueuePosition_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void N(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void N0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.sendOptions_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void O(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.bitField1_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void O0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.senderID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void P(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.bitField2_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void P0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.sharedPlaybackSessionIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void Q(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.commandID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void Q0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.shouldBeginRadioPlayback_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void R(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.commandSequenceUUID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void R0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.shouldOverrideManuallyCuratedQueue_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void S(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, double r1) {
            r0.commandTimeout_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void S0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.shuffleMode_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void T(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.contentItemID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void T0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.siriSearchDataSetIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void U(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.contextID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void U0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.siriTurnIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void V(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.desiredSessionID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void V0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, float r1) {
            r0.skipInterval_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void W(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.destinationAppDisplayID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void W0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.sleepTimerStopMode_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void X(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.destinationDeviceUIDs_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void X0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, double r1) {
            r0.sleepTimerTime_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void Y(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.endSeek_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void Y0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.sourceID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void Z(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.eventNoticeIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void Z0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.stationURL_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object a(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.associatedParticipantIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ void a0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.eventNoticeType_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void a1(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.systemAppPlaybackQueueData_ = r1
            return
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ int b(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ void b0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.externalPlayerCommand_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void b1(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1) {
            r0.systemAppPlaybackQueue_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ int c(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            int r0 = r0.bitField1_
            return r0
    }

    public static /* bridge */ /* synthetic */ void c0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.homeKitUserIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void c1(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, long r1) {
            r0.trackID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ int d(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            int r0 = r0.bitField2_
            return r0
    }

    public static /* bridge */ /* synthetic */ void d0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.insertAfterContentItemID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void d1(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.trueCompletion_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object e(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.commandID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void e0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.insertBeforeContentItemID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void e1(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.userIdentityData_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object f(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.commandSequenceUUID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void f0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.languageOption_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void f1(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.verifySupportedCommands_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object g(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.contentItemID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void g0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.mediaType_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void g1(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.vocalsControlActive_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRCommandOptionsProto.internal_static_CommandOptionsProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object h(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.contextID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void h0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.negative_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void h1(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.vocalsControlContinuous_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object i(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.desiredSessionID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void i0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.nowPlayingContentItemID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i1(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, float r1) {
            r0.vocalsControlLevel_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object j(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.destinationAppDisplayID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void j0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.originatedFromRemoteDevice_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j1(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, float r1) {
            r0.vocalsControlMaxLevel_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object k(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.eventNoticeIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ void k0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.originatingDeviceUID_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k1(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, float r1) {
            r0.vocalsControlMinLevel_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object l(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.eventNoticeType_
            return r0
    }

    public static /* bridge */ /* synthetic */ void l0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.playbackAuthorizationToken_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object m(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.homeKitUserIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ void m0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, double r1) {
            r0.playbackPosition_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object n(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.insertAfterContentItemID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void n0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.playbackQueueContext_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1) {
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ java.lang.Object o(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.insertBeforeContentItemID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void o0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.playbackQueueDestinationOffset_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object p(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.mediaType_
            return r0
    }

    public static /* bridge */ /* synthetic */ void p0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.playbackQueueInsertionPosition_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r1 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object q(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.nowPlayingContentItemID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void q0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.playbackQueueOffset_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object r(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.originatingDeviceUID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void r0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, float r1) {
            r0.playbackRate_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object s(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.playbackAuthorizationToken_
            return r0
    }

    public static /* bridge */ /* synthetic */ void s0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.playbackSessionFilePath_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object t(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.playbackSessionFilePath_
            return r0
    }

    public static /* bridge */ /* synthetic */ void t0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.playbackSessionIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object u(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.playbackSessionIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ void u0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.playbackSessionMetadata_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object v(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.playbackSessionRevision_
            return r0
    }

    public static /* bridge */ /* synthetic */ void v0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, int r1) {
            r0.playbackSessionPriority_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object w(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.playbackSessionType_
            return r0
    }

    public static /* bridge */ /* synthetic */ void w0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.playbackSessionRevision_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object x(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.prepareForSetQueueProactiveReason_
            return r0
    }

    public static /* bridge */ /* synthetic */ void x0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, java.lang.Object r1) {
            r0.playbackSessionType_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object y(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.radioStationHash_
            return r0
    }

    public static /* bridge */ /* synthetic */ void y0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.playbackSession_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object z(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0) {
            java.lang.Object r0 = r0.remoteControlInterface_
            return r0
    }

    public static /* bridge */ /* synthetic */ void z0(com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0, boolean r1) {
            r0.prepareForSetQueueIsProactive_ = r1
            return
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r7) {
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L4
            return r0
        L4:
            boolean r1 = r7 instanceof com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf
            if (r1 != 0) goto Ld
            boolean r6 = super.equals(r7)
            return r6
        Ld:
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r7 = (com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf) r7
            boolean r1 = r6.hasSourceID()
            boolean r2 = r7.hasSourceID()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r6.hasSourceID()
            if (r1 == 0) goto L30
            java.lang.String r1 = r6.getSourceID()
            java.lang.String r2 = r7.getSourceID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r6.hasMediaType()
            boolean r2 = r7.hasMediaType()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r6.hasMediaType()
            if (r1 == 0) goto L50
            java.lang.String r1 = r6.getMediaType()
            java.lang.String r2 = r7.getMediaType()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r6.hasExternalPlayerCommand()
            boolean r2 = r7.hasExternalPlayerCommand()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r6.hasExternalPlayerCommand()
            if (r1 == 0) goto L6c
            boolean r1 = r6.getExternalPlayerCommand()
            boolean r2 = r7.getExternalPlayerCommand()
            if (r1 == r2) goto L6c
            return r3
        L6c:
            boolean r1 = r6.hasSkipInterval()
            boolean r2 = r7.hasSkipInterval()
            if (r1 == r2) goto L77
            return r3
        L77:
            boolean r1 = r6.hasSkipInterval()
            if (r1 == 0) goto L90
            float r1 = r6.getSkipInterval()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getSkipInterval()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto L90
            return r3
        L90:
            boolean r1 = r6.hasPlaybackRate()
            boolean r2 = r7.hasPlaybackRate()
            if (r1 == r2) goto L9b
            return r3
        L9b:
            boolean r1 = r6.hasPlaybackRate()
            if (r1 == 0) goto Lb4
            float r1 = r6.getPlaybackRate()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getPlaybackRate()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto Lb4
            return r3
        Lb4:
            boolean r1 = r6.hasRating()
            boolean r2 = r7.hasRating()
            if (r1 == r2) goto Lbf
            return r3
        Lbf:
            boolean r1 = r6.hasRating()
            if (r1 == 0) goto Ld8
            float r1 = r6.getRating()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getRating()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto Ld8
            return r3
        Ld8:
            boolean r1 = r6.hasNegative()
            boolean r2 = r7.hasNegative()
            if (r1 == r2) goto Le3
            return r3
        Le3:
            boolean r1 = r6.hasNegative()
            if (r1 == 0) goto Lf4
            boolean r1 = r6.getNegative()
            boolean r2 = r7.getNegative()
            if (r1 == r2) goto Lf4
            return r3
        Lf4:
            boolean r1 = r6.hasPlaybackPosition()
            boolean r2 = r7.hasPlaybackPosition()
            if (r1 == r2) goto Lff
            return r3
        Lff:
            boolean r1 = r6.hasPlaybackPosition()
            if (r1 == 0) goto L11a
            double r1 = r6.getPlaybackPosition()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getPlaybackPosition()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L11a
            return r3
        L11a:
            boolean r1 = r6.hasRepeatMode()
            boolean r2 = r7.hasRepeatMode()
            if (r1 == r2) goto L125
            return r3
        L125:
            boolean r1 = r6.hasRepeatMode()
            if (r1 == 0) goto L132
            int r1 = r6.repeatMode_
            int r2 = r7.repeatMode_
            if (r1 == r2) goto L132
            return r3
        L132:
            boolean r1 = r6.hasShuffleMode()
            boolean r2 = r7.hasShuffleMode()
            if (r1 == r2) goto L13d
            return r3
        L13d:
            boolean r1 = r6.hasShuffleMode()
            if (r1 == 0) goto L14a
            int r1 = r6.shuffleMode_
            int r2 = r7.shuffleMode_
            if (r1 == r2) goto L14a
            return r3
        L14a:
            boolean r1 = r6.hasContextID()
            boolean r2 = r7.hasContextID()
            if (r1 == r2) goto L155
            return r3
        L155:
            boolean r1 = r6.hasContextID()
            if (r1 == 0) goto L16a
            java.lang.String r1 = r6.getContextID()
            java.lang.String r2 = r7.getContextID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L16a
            return r3
        L16a:
            boolean r1 = r6.hasTrackID()
            boolean r2 = r7.hasTrackID()
            if (r1 == r2) goto L175
            return r3
        L175:
            boolean r1 = r6.hasTrackID()
            if (r1 == 0) goto L188
            long r1 = r6.getTrackID()
            long r4 = r7.getTrackID()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L188
            return r3
        L188:
            boolean r1 = r6.hasRadioStationID()
            boolean r2 = r7.hasRadioStationID()
            if (r1 == r2) goto L193
            return r3
        L193:
            boolean r1 = r6.hasRadioStationID()
            if (r1 == 0) goto L1a6
            long r1 = r6.getRadioStationID()
            long r4 = r7.getRadioStationID()
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L1a6
            return r3
        L1a6:
            boolean r1 = r6.hasRadioStationHash()
            boolean r2 = r7.hasRadioStationHash()
            if (r1 == r2) goto L1b1
            return r3
        L1b1:
            boolean r1 = r6.hasRadioStationHash()
            if (r1 == 0) goto L1c6
            java.lang.String r1 = r6.getRadioStationHash()
            java.lang.String r2 = r7.getRadioStationHash()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1c6
            return r3
        L1c6:
            boolean r1 = r6.hasSystemAppPlaybackQueueData()
            boolean r2 = r7.hasSystemAppPlaybackQueueData()
            if (r1 == r2) goto L1d1
            return r3
        L1d1:
            boolean r1 = r6.hasSystemAppPlaybackQueueData()
            if (r1 == 0) goto L1e6
            com.google.protobuf.h r1 = r6.getSystemAppPlaybackQueueData()
            com.google.protobuf.h r2 = r7.getSystemAppPlaybackQueueData()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1e6
            return r3
        L1e6:
            boolean r1 = r6.hasDestinationAppDisplayID()
            boolean r2 = r7.hasDestinationAppDisplayID()
            if (r1 == r2) goto L1f1
            return r3
        L1f1:
            boolean r1 = r6.hasDestinationAppDisplayID()
            if (r1 == 0) goto L206
            java.lang.String r1 = r6.getDestinationAppDisplayID()
            java.lang.String r2 = r7.getDestinationAppDisplayID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L206
            return r3
        L206:
            boolean r1 = r6.hasSendOptions()
            boolean r2 = r7.hasSendOptions()
            if (r1 == r2) goto L211
            return r3
        L211:
            boolean r1 = r6.hasSendOptions()
            if (r1 == 0) goto L21e
            int r1 = r6.sendOptions_
            int r2 = r7.sendOptions_
            if (r1 == r2) goto L21e
            return r3
        L21e:
            boolean r1 = r6.hasRequestDefermentToPlaybackQueuePosition()
            boolean r2 = r7.hasRequestDefermentToPlaybackQueuePosition()
            if (r1 == r2) goto L229
            return r3
        L229:
            boolean r1 = r6.hasRequestDefermentToPlaybackQueuePosition()
            if (r1 == 0) goto L23a
            boolean r1 = r6.getRequestDefermentToPlaybackQueuePosition()
            boolean r2 = r7.getRequestDefermentToPlaybackQueuePosition()
            if (r1 == r2) goto L23a
            return r3
        L23a:
            boolean r1 = r6.hasShouldOverrideManuallyCuratedQueue()
            boolean r2 = r7.hasShouldOverrideManuallyCuratedQueue()
            if (r1 == r2) goto L245
            return r3
        L245:
            boolean r1 = r6.hasShouldOverrideManuallyCuratedQueue()
            if (r1 == 0) goto L256
            boolean r1 = r6.getShouldOverrideManuallyCuratedQueue()
            boolean r2 = r7.getShouldOverrideManuallyCuratedQueue()
            if (r1 == r2) goto L256
            return r3
        L256:
            boolean r1 = r6.hasStationURL()
            boolean r2 = r7.hasStationURL()
            if (r1 == r2) goto L261
            return r3
        L261:
            boolean r1 = r6.hasStationURL()
            if (r1 == 0) goto L276
            java.lang.String r1 = r6.getStationURL()
            java.lang.String r2 = r7.getStationURL()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L276
            return r3
        L276:
            boolean r1 = r6.hasShouldBeginRadioPlayback()
            boolean r2 = r7.hasShouldBeginRadioPlayback()
            if (r1 == r2) goto L281
            return r3
        L281:
            boolean r1 = r6.hasShouldBeginRadioPlayback()
            if (r1 == 0) goto L292
            boolean r1 = r6.getShouldBeginRadioPlayback()
            boolean r2 = r7.getShouldBeginRadioPlayback()
            if (r1 == r2) goto L292
            return r3
        L292:
            boolean r1 = r6.hasPlaybackQueueInsertionPosition()
            boolean r2 = r7.hasPlaybackQueueInsertionPosition()
            if (r1 == r2) goto L29d
            return r3
        L29d:
            boolean r1 = r6.hasPlaybackQueueInsertionPosition()
            if (r1 == 0) goto L2ae
            int r1 = r6.getPlaybackQueueInsertionPosition()
            int r2 = r7.getPlaybackQueueInsertionPosition()
            if (r1 == r2) goto L2ae
            return r3
        L2ae:
            boolean r1 = r6.hasContentItemID()
            boolean r2 = r7.hasContentItemID()
            if (r1 == r2) goto L2b9
            return r3
        L2b9:
            boolean r1 = r6.hasContentItemID()
            if (r1 == 0) goto L2ce
            java.lang.String r1 = r6.getContentItemID()
            java.lang.String r2 = r7.getContentItemID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L2ce
            return r3
        L2ce:
            boolean r1 = r6.hasPlaybackQueueOffset()
            boolean r2 = r7.hasPlaybackQueueOffset()
            if (r1 == r2) goto L2d9
            return r3
        L2d9:
            boolean r1 = r6.hasPlaybackQueueOffset()
            if (r1 == 0) goto L2ea
            int r1 = r6.getPlaybackQueueOffset()
            int r2 = r7.getPlaybackQueueOffset()
            if (r1 == r2) goto L2ea
            return r3
        L2ea:
            boolean r1 = r6.hasPlaybackQueueDestinationOffset()
            boolean r2 = r7.hasPlaybackQueueDestinationOffset()
            if (r1 == r2) goto L2f5
            return r3
        L2f5:
            boolean r1 = r6.hasPlaybackQueueDestinationOffset()
            if (r1 == 0) goto L306
            int r1 = r6.getPlaybackQueueDestinationOffset()
            int r2 = r7.getPlaybackQueueDestinationOffset()
            if (r1 == r2) goto L306
            return r3
        L306:
            boolean r1 = r6.hasLanguageOption()
            boolean r2 = r7.hasLanguageOption()
            if (r1 == r2) goto L311
            return r3
        L311:
            boolean r1 = r6.hasLanguageOption()
            if (r1 == 0) goto L326
            com.google.protobuf.h r1 = r6.getLanguageOption()
            com.google.protobuf.h r2 = r7.getLanguageOption()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L326
            return r3
        L326:
            boolean r1 = r6.hasPlaybackQueueContext()
            boolean r2 = r7.hasPlaybackQueueContext()
            if (r1 == r2) goto L331
            return r3
        L331:
            boolean r1 = r6.hasPlaybackQueueContext()
            if (r1 == 0) goto L346
            com.google.protobuf.h r1 = r6.getPlaybackQueueContext()
            com.google.protobuf.h r2 = r7.getPlaybackQueueContext()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L346
            return r3
        L346:
            boolean r1 = r6.hasInsertAfterContentItemID()
            boolean r2 = r7.hasInsertAfterContentItemID()
            if (r1 == r2) goto L351
            return r3
        L351:
            boolean r1 = r6.hasInsertAfterContentItemID()
            if (r1 == 0) goto L366
            java.lang.String r1 = r6.getInsertAfterContentItemID()
            java.lang.String r2 = r7.getInsertAfterContentItemID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L366
            return r3
        L366:
            boolean r1 = r6.hasNowPlayingContentItemID()
            boolean r2 = r7.hasNowPlayingContentItemID()
            if (r1 == r2) goto L371
            return r3
        L371:
            boolean r1 = r6.hasNowPlayingContentItemID()
            if (r1 == 0) goto L386
            java.lang.String r1 = r6.getNowPlayingContentItemID()
            java.lang.String r2 = r7.getNowPlayingContentItemID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L386
            return r3
        L386:
            boolean r1 = r6.hasReplaceIntent()
            boolean r2 = r7.hasReplaceIntent()
            if (r1 == r2) goto L391
            return r3
        L391:
            boolean r1 = r6.hasReplaceIntent()
            if (r1 == 0) goto L39e
            int r1 = r6.replaceIntent_
            int r2 = r7.replaceIntent_
            if (r1 == r2) goto L39e
            return r3
        L39e:
            boolean r1 = r6.hasCommandID()
            boolean r2 = r7.hasCommandID()
            if (r1 == r2) goto L3a9
            return r3
        L3a9:
            boolean r1 = r6.hasCommandID()
            if (r1 == 0) goto L3be
            java.lang.String r1 = r6.getCommandID()
            java.lang.String r2 = r7.getCommandID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3be
            return r3
        L3be:
            boolean r1 = r6.hasSenderID()
            boolean r2 = r7.hasSenderID()
            if (r1 == r2) goto L3c9
            return r3
        L3c9:
            boolean r1 = r6.hasSenderID()
            if (r1 == 0) goto L3de
            java.lang.String r1 = r6.getSenderID()
            java.lang.String r2 = r7.getSenderID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3de
            return r3
        L3de:
            boolean r1 = r6.hasRemoteControlInterface()
            boolean r2 = r7.hasRemoteControlInterface()
            if (r1 == r2) goto L3e9
            return r3
        L3e9:
            boolean r1 = r6.hasRemoteControlInterface()
            if (r1 == 0) goto L3fe
            java.lang.String r1 = r6.getRemoteControlInterface()
            java.lang.String r2 = r7.getRemoteControlInterface()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3fe
            return r3
        L3fe:
            boolean r1 = r6.hasBeginSeek()
            boolean r2 = r7.hasBeginSeek()
            if (r1 == r2) goto L409
            return r3
        L409:
            boolean r1 = r6.hasBeginSeek()
            if (r1 == 0) goto L41a
            boolean r1 = r6.getBeginSeek()
            boolean r2 = r7.getBeginSeek()
            if (r1 == r2) goto L41a
            return r3
        L41a:
            boolean r1 = r6.hasEndSeek()
            boolean r2 = r7.hasEndSeek()
            if (r1 == r2) goto L425
            return r3
        L425:
            boolean r1 = r6.hasEndSeek()
            if (r1 == 0) goto L436
            boolean r1 = r6.getEndSeek()
            boolean r2 = r7.getEndSeek()
            if (r1 == r2) goto L436
            return r3
        L436:
            boolean r1 = r6.hasPlaybackSession()
            boolean r2 = r7.hasPlaybackSession()
            if (r1 == r2) goto L441
            return r3
        L441:
            boolean r1 = r6.hasPlaybackSession()
            if (r1 == 0) goto L456
            com.google.protobuf.h r1 = r6.getPlaybackSession()
            com.google.protobuf.h r2 = r7.getPlaybackSession()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L456
            return r3
        L456:
            boolean r1 = r6.hasUserIdentityData()
            boolean r2 = r7.hasUserIdentityData()
            if (r1 == r2) goto L461
            return r3
        L461:
            boolean r1 = r6.hasUserIdentityData()
            if (r1 == 0) goto L476
            com.google.protobuf.h r1 = r6.getUserIdentityData()
            com.google.protobuf.h r2 = r7.getUserIdentityData()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L476
            return r3
        L476:
            boolean r1 = r6.hasInsertBeforeContentItemID()
            boolean r2 = r7.hasInsertBeforeContentItemID()
            if (r1 == r2) goto L481
            return r3
        L481:
            boolean r1 = r6.hasInsertBeforeContentItemID()
            if (r1 == 0) goto L496
            java.lang.String r1 = r6.getInsertBeforeContentItemID()
            java.lang.String r2 = r7.getInsertBeforeContentItemID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L496
            return r3
        L496:
            boolean r1 = r6.hasQueueEndAction()
            boolean r2 = r7.hasQueueEndAction()
            if (r1 == r2) goto L4a1
            return r3
        L4a1:
            boolean r1 = r6.hasQueueEndAction()
            if (r1 == 0) goto L4ae
            int r1 = r6.queueEndAction_
            int r2 = r7.queueEndAction_
            if (r1 == r2) goto L4ae
            return r3
        L4ae:
            boolean r1 = r6.hasPreservesRepeatMode()
            boolean r2 = r7.hasPreservesRepeatMode()
            if (r1 == r2) goto L4b9
            return r3
        L4b9:
            boolean r1 = r6.hasPreservesRepeatMode()
            if (r1 == 0) goto L4ca
            boolean r1 = r6.getPreservesRepeatMode()
            boolean r2 = r7.getPreservesRepeatMode()
            if (r1 == r2) goto L4ca
            return r3
        L4ca:
            boolean r1 = r6.hasPreservesShuffleMode()
            boolean r2 = r7.hasPreservesShuffleMode()
            if (r1 == r2) goto L4d5
            return r3
        L4d5:
            boolean r1 = r6.hasPreservesShuffleMode()
            if (r1 == 0) goto L4e6
            boolean r1 = r6.getPreservesShuffleMode()
            boolean r2 = r7.getPreservesShuffleMode()
            if (r1 == r2) goto L4e6
            return r3
        L4e6:
            boolean r1 = r6.hasPreservesQueueEndAction()
            boolean r2 = r7.hasPreservesQueueEndAction()
            if (r1 == r2) goto L4f1
            return r3
        L4f1:
            boolean r1 = r6.hasPreservesQueueEndAction()
            if (r1 == 0) goto L502
            boolean r1 = r6.getPreservesQueueEndAction()
            boolean r2 = r7.getPreservesQueueEndAction()
            if (r1 == r2) goto L502
            return r3
        L502:
            boolean r1 = r6.hasHomeKitUserIdentifier()
            boolean r2 = r7.hasHomeKitUserIdentifier()
            if (r1 == r2) goto L50d
            return r3
        L50d:
            boolean r1 = r6.hasHomeKitUserIdentifier()
            if (r1 == 0) goto L522
            java.lang.String r1 = r6.getHomeKitUserIdentifier()
            java.lang.String r2 = r7.getHomeKitUserIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L522
            return r3
        L522:
            boolean r1 = r6.hasVerifySupportedCommands()
            boolean r2 = r7.hasVerifySupportedCommands()
            if (r1 == r2) goto L52d
            return r3
        L52d:
            boolean r1 = r6.hasVerifySupportedCommands()
            if (r1 == 0) goto L53e
            boolean r1 = r6.getVerifySupportedCommands()
            boolean r2 = r7.getVerifySupportedCommands()
            if (r1 == r2) goto L53e
            return r3
        L53e:
            boolean r1 = r6.hasPlaybackSessionIdentifier()
            boolean r2 = r7.hasPlaybackSessionIdentifier()
            if (r1 == r2) goto L549
            return r3
        L549:
            boolean r1 = r6.hasPlaybackSessionIdentifier()
            if (r1 == 0) goto L55e
            java.lang.String r1 = r6.getPlaybackSessionIdentifier()
            java.lang.String r2 = r7.getPlaybackSessionIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L55e
            return r3
        L55e:
            boolean r1 = r6.hasPlaybackSessionPriority()
            boolean r2 = r7.hasPlaybackSessionPriority()
            if (r1 == r2) goto L569
            return r3
        L569:
            boolean r1 = r6.hasPlaybackSessionPriority()
            if (r1 == 0) goto L576
            int r1 = r6.playbackSessionPriority_
            int r2 = r7.playbackSessionPriority_
            if (r1 == r2) goto L576
            return r3
        L576:
            boolean r1 = r6.hasPlaybackSessionFilePath()
            boolean r2 = r7.hasPlaybackSessionFilePath()
            if (r1 == r2) goto L581
            return r3
        L581:
            boolean r1 = r6.hasPlaybackSessionFilePath()
            if (r1 == 0) goto L596
            java.lang.String r1 = r6.getPlaybackSessionFilePath()
            java.lang.String r2 = r7.getPlaybackSessionFilePath()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L596
            return r3
        L596:
            boolean r1 = r6.hasPlaybackSessionRevision()
            boolean r2 = r7.hasPlaybackSessionRevision()
            if (r1 == r2) goto L5a1
            return r3
        L5a1:
            boolean r1 = r6.hasPlaybackSessionRevision()
            if (r1 == 0) goto L5b6
            java.lang.String r1 = r6.getPlaybackSessionRevision()
            java.lang.String r2 = r7.getPlaybackSessionRevision()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L5b6
            return r3
        L5b6:
            boolean r1 = r6.hasPlaybackSessionMetadata()
            boolean r2 = r7.hasPlaybackSessionMetadata()
            if (r1 == r2) goto L5c1
            return r3
        L5c1:
            boolean r1 = r6.hasPlaybackSessionMetadata()
            if (r1 == 0) goto L5d6
            com.google.protobuf.h r1 = r6.getPlaybackSessionMetadata()
            com.google.protobuf.h r2 = r7.getPlaybackSessionMetadata()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L5d6
            return r3
        L5d6:
            boolean r1 = r6.hasPlaybackSessionType()
            boolean r2 = r7.hasPlaybackSessionType()
            if (r1 == r2) goto L5e1
            return r3
        L5e1:
            boolean r1 = r6.hasPlaybackSessionType()
            if (r1 == 0) goto L5f6
            java.lang.String r1 = r6.getPlaybackSessionType()
            java.lang.String r2 = r7.getPlaybackSessionType()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L5f6
            return r3
        L5f6:
            boolean r1 = r6.hasTrueCompletion()
            boolean r2 = r7.hasTrueCompletion()
            if (r1 == r2) goto L601
            return r3
        L601:
            boolean r1 = r6.hasTrueCompletion()
            if (r1 == 0) goto L612
            boolean r1 = r6.getTrueCompletion()
            boolean r2 = r7.getTrueCompletion()
            if (r1 == r2) goto L612
            return r3
        L612:
            boolean r1 = r6.hasPlaybackAuthorizationToken()
            boolean r2 = r7.hasPlaybackAuthorizationToken()
            if (r1 == r2) goto L61d
            return r3
        L61d:
            boolean r1 = r6.hasPlaybackAuthorizationToken()
            if (r1 == 0) goto L632
            java.lang.String r1 = r6.getPlaybackAuthorizationToken()
            java.lang.String r2 = r7.getPlaybackAuthorizationToken()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L632
            return r3
        L632:
            boolean r1 = r6.hasEventNoticeType()
            boolean r2 = r7.hasEventNoticeType()
            if (r1 == r2) goto L63d
            return r3
        L63d:
            boolean r1 = r6.hasEventNoticeType()
            if (r1 == 0) goto L652
            java.lang.String r1 = r6.getEventNoticeType()
            java.lang.String r2 = r7.getEventNoticeType()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L652
            return r3
        L652:
            boolean r1 = r6.hasEventNoticeIdentifier()
            boolean r2 = r7.hasEventNoticeIdentifier()
            if (r1 == r2) goto L65d
            return r3
        L65d:
            boolean r1 = r6.hasEventNoticeIdentifier()
            if (r1 == 0) goto L672
            java.lang.String r1 = r6.getEventNoticeIdentifier()
            java.lang.String r2 = r7.getEventNoticeIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L672
            return r3
        L672:
            boolean r1 = r6.hasSharedPlaybackSessionIdentifier()
            boolean r2 = r7.hasSharedPlaybackSessionIdentifier()
            if (r1 == r2) goto L67d
            return r3
        L67d:
            boolean r1 = r6.hasSharedPlaybackSessionIdentifier()
            if (r1 == 0) goto L692
            java.lang.String r1 = r6.getSharedPlaybackSessionIdentifier()
            java.lang.String r2 = r7.getSharedPlaybackSessionIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L692
            return r3
        L692:
            boolean r1 = r6.hasCommandTimeout()
            boolean r2 = r7.hasCommandTimeout()
            if (r1 == r2) goto L69d
            return r3
        L69d:
            boolean r1 = r6.hasCommandTimeout()
            if (r1 == 0) goto L6b8
            double r1 = r6.getCommandTimeout()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getCommandTimeout()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L6b8
            return r3
        L6b8:
            boolean r1 = r6.hasAssistantTTSEndTimestamp()
            boolean r2 = r7.hasAssistantTTSEndTimestamp()
            if (r1 == r2) goto L6c3
            return r3
        L6c3:
            boolean r1 = r6.hasAssistantTTSEndTimestamp()
            if (r1 == 0) goto L6de
            double r1 = r6.getAssistantTTSEndTimestamp()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getAssistantTTSEndTimestamp()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L6de
            return r3
        L6de:
            boolean r1 = r6.hasAssistantCommandSendTimestamp()
            boolean r2 = r7.hasAssistantCommandSendTimestamp()
            if (r1 == r2) goto L6e9
            return r3
        L6e9:
            boolean r1 = r6.hasAssistantCommandSendTimestamp()
            if (r1 == 0) goto L704
            double r1 = r6.getAssistantCommandSendTimestamp()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getAssistantCommandSendTimestamp()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L704
            return r3
        L704:
            boolean r1 = r6.hasOriginatingDeviceUID()
            boolean r2 = r7.hasOriginatingDeviceUID()
            if (r1 == r2) goto L70f
            return r3
        L70f:
            boolean r1 = r6.hasOriginatingDeviceUID()
            if (r1 == 0) goto L724
            java.lang.String r1 = r6.getOriginatingDeviceUID()
            java.lang.String r2 = r7.getOriginatingDeviceUID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L724
            return r3
        L724:
            boolean r1 = r6.hasDestinationDeviceUIDs()
            boolean r2 = r7.hasDestinationDeviceUIDs()
            if (r1 == r2) goto L72f
            return r3
        L72f:
            boolean r1 = r6.hasDestinationDeviceUIDs()
            if (r1 == 0) goto L744
            com.google.protobuf.h r1 = r6.getDestinationDeviceUIDs()
            com.google.protobuf.h r2 = r7.getDestinationDeviceUIDs()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L744
            return r3
        L744:
            boolean r1 = r6.hasDesiredSessionID()
            boolean r2 = r7.hasDesiredSessionID()
            if (r1 == r2) goto L74f
            return r3
        L74f:
            boolean r1 = r6.hasDesiredSessionID()
            if (r1 == 0) goto L764
            java.lang.String r1 = r6.getDesiredSessionID()
            java.lang.String r2 = r7.getDesiredSessionID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L764
            return r3
        L764:
            boolean r1 = r6.hasAlwaysIgnoreDuringCall()
            boolean r2 = r7.hasAlwaysIgnoreDuringCall()
            if (r1 == r2) goto L76f
            return r3
        L76f:
            boolean r1 = r6.hasAlwaysIgnoreDuringCall()
            if (r1 == 0) goto L780
            boolean r1 = r6.getAlwaysIgnoreDuringCall()
            boolean r2 = r7.getAlwaysIgnoreDuringCall()
            if (r1 == r2) goto L780
            return r3
        L780:
            boolean r1 = r6.hasAlwaysIgnoreDuringSharePlay()
            boolean r2 = r7.hasAlwaysIgnoreDuringSharePlay()
            if (r1 == r2) goto L78b
            return r3
        L78b:
            boolean r1 = r6.hasAlwaysIgnoreDuringSharePlay()
            if (r1 == 0) goto L79c
            boolean r1 = r6.getAlwaysIgnoreDuringSharePlay()
            boolean r2 = r7.getAlwaysIgnoreDuringSharePlay()
            if (r1 == r2) goto L79c
            return r3
        L79c:
            boolean r1 = r6.hasCommandSequenceUUID()
            boolean r2 = r7.hasCommandSequenceUUID()
            if (r1 == r2) goto L7a7
            return r3
        L7a7:
            boolean r1 = r6.hasCommandSequenceUUID()
            if (r1 == 0) goto L7bc
            java.lang.String r1 = r6.getCommandSequenceUUID()
            java.lang.String r2 = r7.getCommandSequenceUUID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7bc
            return r3
        L7bc:
            boolean r1 = r6.hasOriginatedFromRemoteDevice()
            boolean r2 = r7.hasOriginatedFromRemoteDevice()
            if (r1 == r2) goto L7c7
            return r3
        L7c7:
            boolean r1 = r6.hasOriginatedFromRemoteDevice()
            if (r1 == 0) goto L7d8
            boolean r1 = r6.getOriginatedFromRemoteDevice()
            boolean r2 = r7.getOriginatedFromRemoteDevice()
            if (r1 == r2) goto L7d8
            return r3
        L7d8:
            boolean r1 = r6.hasSiriTurnIdentifier()
            boolean r2 = r7.hasSiriTurnIdentifier()
            if (r1 == r2) goto L7e3
            return r3
        L7e3:
            boolean r1 = r6.hasSiriTurnIdentifier()
            if (r1 == 0) goto L7f8
            java.lang.String r1 = r6.getSiriTurnIdentifier()
            java.lang.String r2 = r7.getSiriTurnIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7f8
            return r3
        L7f8:
            boolean r1 = r6.hasSiriSearchDataSetIdentifier()
            boolean r2 = r7.hasSiriSearchDataSetIdentifier()
            if (r1 == r2) goto L803
            return r3
        L803:
            boolean r1 = r6.hasSiriSearchDataSetIdentifier()
            if (r1 == 0) goto L818
            java.lang.String r1 = r6.getSiriSearchDataSetIdentifier()
            java.lang.String r2 = r7.getSiriSearchDataSetIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L818
            return r3
        L818:
            boolean r1 = r6.hasPrepareForSetQueueIsProactive()
            boolean r2 = r7.hasPrepareForSetQueueIsProactive()
            if (r1 == r2) goto L823
            return r3
        L823:
            boolean r1 = r6.hasPrepareForSetQueueIsProactive()
            if (r1 == 0) goto L834
            boolean r1 = r6.getPrepareForSetQueueIsProactive()
            boolean r2 = r7.getPrepareForSetQueueIsProactive()
            if (r1 == r2) goto L834
            return r3
        L834:
            boolean r1 = r6.hasPrepareForSetQueueProactiveReason()
            boolean r2 = r7.hasPrepareForSetQueueProactiveReason()
            if (r1 == r2) goto L83f
            return r3
        L83f:
            boolean r1 = r6.hasPrepareForSetQueueProactiveReason()
            if (r1 == 0) goto L854
            java.lang.String r1 = r6.getPrepareForSetQueueProactiveReason()
            java.lang.String r2 = r7.getPrepareForSetQueueProactiveReason()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L854
            return r3
        L854:
            boolean r1 = r6.hasPrepareForSetQueueProactiveReasonType()
            boolean r2 = r7.hasPrepareForSetQueueProactiveReasonType()
            if (r1 == r2) goto L85f
            return r3
        L85f:
            boolean r1 = r6.hasPrepareForSetQueueProactiveReasonType()
            if (r1 == 0) goto L86c
            int r1 = r6.prepareForSetQueueProactiveReasonType_
            int r2 = r7.prepareForSetQueueProactiveReasonType_
            if (r1 == r2) goto L86c
            return r3
        L86c:
            boolean r1 = r6.hasApplicationUserIdentity()
            boolean r2 = r7.hasApplicationUserIdentity()
            if (r1 == r2) goto L877
            return r3
        L877:
            boolean r1 = r6.hasApplicationUserIdentity()
            if (r1 == 0) goto L88c
            com.google.protobuf.h r1 = r6.getApplicationUserIdentity()
            com.google.protobuf.h r2 = r7.getApplicationUserIdentity()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L88c
            return r3
        L88c:
            boolean r1 = r6.hasSystemAppPlaybackQueue()
            boolean r2 = r7.hasSystemAppPlaybackQueue()
            if (r1 == r2) goto L897
            return r3
        L897:
            boolean r1 = r6.hasSystemAppPlaybackQueue()
            if (r1 == 0) goto L8ac
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = r6.getSystemAppPlaybackQueue()
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r2 = r7.getSystemAppPlaybackQueue()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L8ac
            return r3
        L8ac:
            boolean r1 = r6.hasVocalsControlActive()
            boolean r2 = r7.hasVocalsControlActive()
            if (r1 == r2) goto L8b7
            return r3
        L8b7:
            boolean r1 = r6.hasVocalsControlActive()
            if (r1 == 0) goto L8c8
            boolean r1 = r6.getVocalsControlActive()
            boolean r2 = r7.getVocalsControlActive()
            if (r1 == r2) goto L8c8
            return r3
        L8c8:
            boolean r1 = r6.hasVocalsControlLevel()
            boolean r2 = r7.hasVocalsControlLevel()
            if (r1 == r2) goto L8d3
            return r3
        L8d3:
            boolean r1 = r6.hasVocalsControlLevel()
            if (r1 == 0) goto L8ec
            float r1 = r6.getVocalsControlLevel()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getVocalsControlLevel()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto L8ec
            return r3
        L8ec:
            boolean r1 = r6.hasVocalsControlMinLevel()
            boolean r2 = r7.hasVocalsControlMinLevel()
            if (r1 == r2) goto L8f7
            return r3
        L8f7:
            boolean r1 = r6.hasVocalsControlMinLevel()
            if (r1 == 0) goto L910
            float r1 = r6.getVocalsControlMinLevel()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getVocalsControlMinLevel()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto L910
            return r3
        L910:
            boolean r1 = r6.hasVocalsControlMaxLevel()
            boolean r2 = r7.hasVocalsControlMaxLevel()
            if (r1 == r2) goto L91b
            return r3
        L91b:
            boolean r1 = r6.hasVocalsControlMaxLevel()
            if (r1 == 0) goto L934
            float r1 = r6.getVocalsControlMaxLevel()
            int r1 = java.lang.Float.floatToIntBits(r1)
            float r2 = r7.getVocalsControlMaxLevel()
            int r2 = java.lang.Float.floatToIntBits(r2)
            if (r1 == r2) goto L934
            return r3
        L934:
            boolean r1 = r6.hasVocalsControlContinuous()
            boolean r2 = r7.hasVocalsControlContinuous()
            if (r1 == r2) goto L93f
            return r3
        L93f:
            boolean r1 = r6.hasVocalsControlContinuous()
            if (r1 == 0) goto L950
            boolean r1 = r6.getVocalsControlContinuous()
            boolean r2 = r7.getVocalsControlContinuous()
            if (r1 == r2) goto L950
            return r3
        L950:
            boolean r1 = r6.hasAssociatedParticipantIdentifier()
            boolean r2 = r7.hasAssociatedParticipantIdentifier()
            if (r1 == r2) goto L95b
            return r3
        L95b:
            boolean r1 = r6.hasAssociatedParticipantIdentifier()
            if (r1 == 0) goto L970
            java.lang.String r1 = r6.getAssociatedParticipantIdentifier()
            java.lang.String r2 = r7.getAssociatedParticipantIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L970
            return r3
        L970:
            boolean r1 = r6.hasSleepTimerTime()
            boolean r2 = r7.hasSleepTimerTime()
            if (r1 == r2) goto L97b
            return r3
        L97b:
            boolean r1 = r6.hasSleepTimerTime()
            if (r1 == 0) goto L996
            double r1 = r6.getSleepTimerTime()
            long r1 = java.lang.Double.doubleToLongBits(r1)
            double r4 = r7.getSleepTimerTime()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 == 0) goto L996
            return r3
        L996:
            boolean r1 = r6.hasSleepTimerStopMode()
            boolean r2 = r7.hasSleepTimerStopMode()
            if (r1 == r2) goto L9a1
            return r3
        L9a1:
            boolean r1 = r6.hasSleepTimerStopMode()
            if (r1 == 0) goto L9ae
            int r1 = r6.sleepTimerStopMode_
            int r2 = r7.sleepTimerStopMode_
            if (r1 == r2) goto L9ae
            return r3
        L9ae:
            com.google.protobuf.M0 r6 = r6.getUnknownFields()
            com.google.protobuf.M0 r7 = r7.getUnknownFields()
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L9bd
            return r3
        L9bd:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getAlwaysIgnoreDuringCall() {
            r0 = this;
            boolean r0 = r0.alwaysIgnoreDuringCall_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getAlwaysIgnoreDuringSharePlay() {
            r0 = this;
            boolean r0 = r0.alwaysIgnoreDuringSharePlay_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getApplicationUserIdentity() {
            r0 = this;
            com.google.protobuf.h r0 = r0.applicationUserIdentity_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public double getAssistantCommandSendTimestamp() {
            r2 = this;
            double r0 = r2.assistantCommandSendTimestamp_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public double getAssistantTTSEndTimestamp() {
            r2 = this;
            double r0 = r2.assistantTTSEndTimestamp_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getAssociatedParticipantIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.associatedParticipantIdentifier_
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
            r2.associatedParticipantIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getAssociatedParticipantIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.associatedParticipantIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.associatedParticipantIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getBeginSeek() {
            r0 = this;
            boolean r0 = r0.beginSeek_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getCommandID() {
            r2 = this;
            java.lang.Object r0 = r2.commandID_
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
            r2.commandID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getCommandIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.commandID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.commandID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getCommandSequenceUUID() {
            r2 = this;
            java.lang.Object r0 = r2.commandSequenceUUID_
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
            r2.commandSequenceUUID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getCommandSequenceUUIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.commandSequenceUUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.commandSequenceUUID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public double getCommandTimeout() {
            r2 = this;
            double r0 = r2.commandTimeout_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getContentItemID() {
            r2 = this;
            java.lang.Object r0 = r2.contentItemID_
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
            r2.contentItemID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getContentItemIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.contentItemID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.contentItemID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getContextID() {
            r2 = this;
            java.lang.Object r0 = r2.contextID_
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
            r2.contextID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getContextIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.contextID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.contextID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getDesiredSessionID() {
            r2 = this;
            java.lang.Object r0 = r2.desiredSessionID_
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
            r2.desiredSessionID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getDesiredSessionIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.desiredSessionID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.desiredSessionID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getDestinationAppDisplayID() {
            r2 = this;
            java.lang.Object r0 = r2.destinationAppDisplayID_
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
            r2.destinationAppDisplayID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getDestinationAppDisplayIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.destinationAppDisplayID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.destinationAppDisplayID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getDestinationDeviceUIDs() {
            r0 = this;
            com.google.protobuf.h r0 = r0.destinationDeviceUIDs_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getEndSeek() {
            r0 = this;
            boolean r0 = r0.endSeek_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getEventNoticeIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.eventNoticeIdentifier_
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
            r2.eventNoticeIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getEventNoticeIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.eventNoticeIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.eventNoticeIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getEventNoticeType() {
            r2 = this;
            java.lang.Object r0 = r2.eventNoticeType_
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
            r2.eventNoticeType_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getEventNoticeTypeBytes() {
            r2 = this;
            java.lang.Object r0 = r2.eventNoticeType_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.eventNoticeType_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getExternalPlayerCommand() {
            r0 = this;
            boolean r0 = r0.externalPlayerCommand_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getHomeKitUserIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.homeKitUserIdentifier_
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
            r2.homeKitUserIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getHomeKitUserIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.homeKitUserIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.homeKitUserIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getInsertAfterContentItemID() {
            r2 = this;
            java.lang.Object r0 = r2.insertAfterContentItemID_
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
            r2.insertAfterContentItemID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getInsertAfterContentItemIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.insertAfterContentItemID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.insertAfterContentItemID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getInsertBeforeContentItemID() {
            r2 = this;
            java.lang.Object r0 = r2.insertBeforeContentItemID_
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
            r2.insertBeforeContentItemID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getInsertBeforeContentItemIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.insertBeforeContentItemID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.insertBeforeContentItemID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getLanguageOption() {
            r0 = this;
            com.google.protobuf.h r0 = r0.languageOption_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getMediaType() {
            r2 = this;
            java.lang.Object r0 = r2.mediaType_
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
            r2.mediaType_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getMediaTypeBytes() {
            r2 = this;
            java.lang.Object r0 = r2.mediaType_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.mediaType_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getNegative() {
            r0 = this;
            boolean r0 = r0.negative_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getNowPlayingContentItemID() {
            r2 = this;
            java.lang.Object r0 = r2.nowPlayingContentItemID_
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
            r2.nowPlayingContentItemID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getNowPlayingContentItemIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.nowPlayingContentItemID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.nowPlayingContentItemID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getOriginatedFromRemoteDevice() {
            r0 = this;
            boolean r0 = r0.originatedFromRemoteDevice_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getOriginatingDeviceUID() {
            r2 = this;
            java.lang.Object r0 = r2.originatingDeviceUID_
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
            r2.originatingDeviceUID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getOriginatingDeviceUIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.originatingDeviceUID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.originatingDeviceUID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getPlaybackAuthorizationToken() {
            r2 = this;
            java.lang.Object r0 = r2.playbackAuthorizationToken_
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
            r2.playbackAuthorizationToken_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getPlaybackAuthorizationTokenBytes() {
            r2 = this;
            java.lang.Object r0 = r2.playbackAuthorizationToken_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.playbackAuthorizationToken_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public double getPlaybackPosition() {
            r2 = this;
            double r0 = r2.playbackPosition_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getPlaybackQueueContext() {
            r0 = this;
            com.google.protobuf.h r0 = r0.playbackQueueContext_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public int getPlaybackQueueDestinationOffset() {
            r0 = this;
            int r0 = r0.playbackQueueDestinationOffset_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public int getPlaybackQueueInsertionPosition() {
            r0 = this;
            int r0 = r0.playbackQueueInsertionPosition_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public int getPlaybackQueueOffset() {
            r0 = this;
            int r0 = r0.playbackQueueOffset_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public float getPlaybackRate() {
            r0 = this;
            float r0 = r0.playbackRate_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getPlaybackSession() {
            r0 = this;
            com.google.protobuf.h r0 = r0.playbackSession_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getPlaybackSessionFilePath() {
            r2 = this;
            java.lang.Object r0 = r2.playbackSessionFilePath_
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
            r2.playbackSessionFilePath_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getPlaybackSessionFilePathBytes() {
            r2 = this;
            java.lang.Object r0 = r2.playbackSessionFilePath_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.playbackSessionFilePath_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getPlaybackSessionMetadata() {
            r0 = this;
            com.google.protobuf.h r0 = r0.playbackSessionMetadata_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority getPlaybackSessionPriority() {
            r0 = this;
            int r0 = r0.playbackSessionPriority_
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SessionPriority r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SessionPriority.Low
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getPlaybackSessionRevision() {
            r2 = this;
            java.lang.Object r0 = r2.playbackSessionRevision_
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
            r2.playbackSessionRevision_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getPlaybackSessionRevisionBytes() {
            r2 = this;
            java.lang.Object r0 = r2.playbackSessionRevision_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.playbackSessionRevision_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getPlaybackSessionType() {
            r2 = this;
            java.lang.Object r0 = r2.playbackSessionType_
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
            r2.playbackSessionType_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getPlaybackSessionTypeBytes() {
            r2 = this;
            java.lang.Object r0 = r2.playbackSessionType_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.playbackSessionType_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getPrepareForSetQueueIsProactive() {
            r0 = this;
            boolean r0 = r0.prepareForSetQueueIsProactive_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getPrepareForSetQueueProactiveReason() {
            r2 = this;
            java.lang.Object r0 = r2.prepareForSetQueueProactiveReason_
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
            r2.prepareForSetQueueProactiveReason_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getPrepareForSetQueueProactiveReasonBytes() {
            r2 = this;
            java.lang.Object r0 = r2.prepareForSetQueueProactiveReason_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.prepareForSetQueueProactiveReason_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType getPrepareForSetQueueProactiveReasonType() {
            r0 = this;
            int r0 = r0.prepareForSetQueueProactiveReasonType_
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$PrepareForSetQueueProactiveReasonType r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType.Unknown
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getPreservesQueueEndAction() {
            r0 = this;
            boolean r0 = r0.preservesQueueEndAction_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getPreservesRepeatMode() {
            r0 = this;
            boolean r0 = r0.preservesRepeatMode_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getPreservesShuffleMode() {
            r0 = this;
            boolean r0 = r0.preservesShuffleMode_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf getQueueEndAction() {
            r0 = this;
            int r0 = r0.queueEndAction_
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r0 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf r0 = com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf.Clear
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getRadioStationHash() {
            r2 = this;
            java.lang.Object r0 = r2.radioStationHash_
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
            r2.radioStationHash_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getRadioStationHashBytes() {
            r2 = this;
            java.lang.Object r0 = r2.radioStationHash_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.radioStationHash_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public long getRadioStationID() {
            r2 = this;
            long r0 = r2.radioStationID_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public float getRating() {
            r0 = this;
            float r0 = r0.rating_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getRemoteControlInterface() {
            r2 = this;
            java.lang.Object r0 = r2.remoteControlInterface_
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
            r2.remoteControlInterface_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getRemoteControlInterfaceBytes() {
            r2 = this;
            java.lang.Object r0 = r2.remoteControlInterface_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.remoteControlInterface_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.RepeatModeProtobuf getRepeatMode() {
            r0 = this;
            int r0 = r0.repeatMode_
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.RepeatModeProtobuf r0 = com.apple.android.music.remoteclient.generated.RepeatModeProtobuf.RepeatModeProtobuf_Unknown
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent getReplaceIntent() {
            r0 = this;
            int r0 = r0.replaceIntent_
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$ReplaceIntent r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.ReplaceIntent.NonDestructive
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getRequestDefermentToPlaybackQueuePosition() {
            r0 = this;
            boolean r0 = r0.requestDefermentToPlaybackQueuePosition_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions getSendOptions() {
            r0 = this;
            int r0 = r0.sendOptions_
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$SendOptions r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.SendOptions.None
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getSenderID() {
            r2 = this;
            java.lang.Object r0 = r2.senderID_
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
            r2.senderID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSenderIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.senderID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.senderID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r27 = this;
            r0 = r27
            int r1 = r0.memoizedSize
            r2 = -1
            if (r1 == r2) goto L8
            return r1
        L8:
            int r1 = r0.bitField0_
            r1 = r1 & 1
            r2 = 2
            if (r1 == 0) goto L16
            java.lang.Object r1 = r0.sourceID_
            int r1 = com.google.protobuf.I.computeStringSize(r2, r1)
            goto L17
        L16:
            r1 = 0
        L17:
            int r3 = r0.bitField0_
            r3 = r3 & r2
            if (r3 == 0) goto L24
            r3 = 3
            java.lang.Object r4 = r0.mediaType_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r4)
            int r1 = r1 + r3
        L24:
            int r3 = r0.bitField0_
            r4 = 4
            r3 = r3 & r4
            if (r3 == 0) goto L2f
            int r3 = com.google.protobuf.AbstractC4896k.b(r4)
            int r1 = r1 + r3
        L2f:
            int r3 = r0.bitField0_
            r5 = 8
            r3 = r3 & r5
            if (r3 == 0) goto L3c
            r3 = 5
            int r3 = com.google.protobuf.AbstractC4896k.i(r3)
            int r1 = r1 + r3
        L3c:
            int r3 = r0.bitField0_
            r6 = 16
            r3 = r3 & r6
            if (r3 == 0) goto L49
            r3 = 6
            int r3 = com.google.protobuf.AbstractC4896k.i(r3)
            int r1 = r1 + r3
        L49:
            int r3 = r0.bitField0_
            r7 = 32
            r3 = r3 & r7
            if (r3 == 0) goto L56
            r3 = 7
            int r3 = com.google.protobuf.AbstractC4896k.i(r3)
            int r1 = r1 + r3
        L56:
            int r3 = r0.bitField0_
            r8 = 64
            r3 = r3 & r8
            if (r3 == 0) goto L62
            int r3 = com.google.protobuf.AbstractC4896k.b(r5)
            int r1 = r1 + r3
        L62:
            int r3 = r0.bitField0_
            r3 = r3 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto L6f
            r3 = 9
            int r3 = com.google.protobuf.AbstractC4896k.e(r3)
            int r1 = r1 + r3
        L6f:
            int r3 = r0.bitField0_
            r3 = r3 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto L7e
            r3 = 10
            int r9 = r0.repeatMode_
            int r3 = com.google.protobuf.AbstractC4896k.f(r3, r9)
            int r1 = r1 + r3
        L7e:
            int r3 = r0.bitField0_
            r3 = r3 & 512(0x200, float:7.17E-43)
            if (r3 == 0) goto L8d
            r3 = 11
            int r9 = r0.shuffleMode_
            int r3 = com.google.protobuf.AbstractC4896k.f(r3, r9)
            int r1 = r1 + r3
        L8d:
            int r3 = r0.bitField0_
            r3 = r3 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L9c
            r3 = 12
            long r9 = r0.trackID_
            int r3 = com.google.protobuf.AbstractC4896k.t(r3, r9)
            int r1 = r1 + r3
        L9c:
            int r3 = r0.bitField0_
            r3 = r3 & 4096(0x1000, float:5.74E-42)
            if (r3 == 0) goto Lab
            r3 = 13
            long r9 = r0.radioStationID_
            int r3 = com.google.protobuf.AbstractC4896k.m(r3, r9)
            int r1 = r1 + r3
        Lab:
            int r3 = r0.bitField0_
            r3 = r3 & 8192(0x2000, float:1.148E-41)
            if (r3 == 0) goto Lba
            r3 = 14
            java.lang.Object r9 = r0.radioStationHash_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r9)
            int r1 = r1 + r3
        Lba:
            int r3 = r0.bitField0_
            r3 = r3 & 16384(0x4000, float:2.2959E-41)
            if (r3 == 0) goto Lc9
            r3 = 15
            com.google.protobuf.h r9 = r0.systemAppPlaybackQueueData_
            int r3 = com.google.protobuf.AbstractC4896k.c(r3, r9)
            int r1 = r1 + r3
        Lc9:
            int r3 = r0.bitField0_
            r9 = 32768(0x8000, float:4.5918E-41)
            r3 = r3 & r9
            if (r3 == 0) goto Ld8
            java.lang.Object r3 = r0.destinationAppDisplayID_
            int r3 = com.google.protobuf.I.computeStringSize(r6, r3)
            int r1 = r1 + r3
        Ld8:
            int r3 = r0.bitField0_
            r10 = 65536(0x10000, float:9.1835E-41)
            r3 = r3 & r10
            if (r3 == 0) goto Le8
            r3 = 17
            int r11 = r0.sendOptions_
            int r3 = com.google.protobuf.AbstractC4896k.f(r3, r11)
            int r1 = r1 + r3
        Le8:
            int r3 = r0.bitField0_
            r11 = 131072(0x20000, float:1.83671E-40)
            r3 = r3 & r11
            if (r3 == 0) goto Lf6
            r3 = 18
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r1 = r1 + r3
        Lf6:
            int r3 = r0.bitField0_
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L105
            r3 = 19
            java.lang.Object r12 = r0.contextID_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r12)
            int r1 = r1 + r3
        L105:
            int r3 = r0.bitField0_
            r12 = 262144(0x40000, float:3.67342E-40)
            r3 = r3 & r12
            if (r3 == 0) goto L113
            r3 = 20
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r1 = r1 + r3
        L113:
            int r3 = r0.bitField0_
            r13 = 524288(0x80000, float:7.34684E-40)
            r3 = r3 & r13
            if (r3 == 0) goto L123
            r3 = 21
            java.lang.Object r14 = r0.stationURL_
            int r3 = com.google.protobuf.I.computeStringSize(r3, r14)
            int r1 = r1 + r3
        L123:
            int r3 = r0.bitField0_
            r14 = 1048576(0x100000, float:1.469368E-39)
            r3 = r3 & r14
            if (r3 == 0) goto L131
            r3 = 22
            int r3 = com.google.protobuf.AbstractC4896k.b(r3)
            int r1 = r1 + r3
        L131:
            int r3 = r0.bitField0_
            r15 = 2097152(0x200000, float:2.938736E-39)
            r3 = r3 & r15
            if (r3 == 0) goto L144
            r3 = 23
            r16 = r2
            int r2 = r0.playbackQueueInsertionPosition_
            int r2 = com.google.protobuf.AbstractC4896k.k(r3, r2)
            int r1 = r1 + r2
            goto L146
        L144:
            r16 = r2
        L146:
            int r2 = r0.bitField0_
            r3 = 4194304(0x400000, float:5.877472E-39)
            r2 = r2 & r3
            if (r2 == 0) goto L159
            r2 = 24
            r17 = r3
            java.lang.Object r3 = r0.contentItemID_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
            goto L15b
        L159:
            r17 = r3
        L15b:
            int r2 = r0.bitField0_
            r3 = 8388608(0x800000, float:1.1754944E-38)
            r2 = r2 & r3
            if (r2 == 0) goto L16e
            r2 = 25
            r18 = r3
            int r3 = r0.playbackQueueOffset_
            int r2 = com.google.protobuf.AbstractC4896k.k(r2, r3)
            int r1 = r1 + r2
            goto L170
        L16e:
            r18 = r3
        L170:
            int r2 = r0.bitField0_
            r3 = 16777216(0x1000000, float:2.3509887E-38)
            r2 = r2 & r3
            if (r2 == 0) goto L183
            r2 = 26
            r19 = r3
            int r3 = r0.playbackQueueDestinationOffset_
            int r2 = com.google.protobuf.AbstractC4896k.k(r2, r3)
            int r1 = r1 + r2
            goto L185
        L183:
            r19 = r3
        L185:
            int r2 = r0.bitField0_
            r3 = 33554432(0x2000000, float:9.403955E-38)
            r2 = r2 & r3
            if (r2 == 0) goto L198
            r2 = 27
            r20 = r3
            com.google.protobuf.h r3 = r0.languageOption_
            int r2 = com.google.protobuf.AbstractC4896k.c(r2, r3)
            int r1 = r1 + r2
            goto L19a
        L198:
            r20 = r3
        L19a:
            int r2 = r0.bitField0_
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            r2 = r2 & r3
            if (r2 == 0) goto L1ad
            r2 = 28
            r21 = r3
            com.google.protobuf.h r3 = r0.playbackQueueContext_
            int r2 = com.google.protobuf.AbstractC4896k.c(r2, r3)
            int r1 = r1 + r2
            goto L1af
        L1ad:
            r21 = r3
        L1af:
            int r2 = r0.bitField0_
            r3 = 134217728(0x8000000, float:3.85186E-34)
            r2 = r2 & r3
            if (r2 == 0) goto L1c2
            r2 = 29
            r22 = r3
            java.lang.Object r3 = r0.insertAfterContentItemID_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
            goto L1c4
        L1c2:
            r22 = r3
        L1c4:
            int r2 = r0.bitField0_
            r3 = 268435456(0x10000000, float:2.524355E-29)
            r2 = r2 & r3
            if (r2 == 0) goto L1d7
            r2 = 30
            r23 = r3
            java.lang.Object r3 = r0.nowPlayingContentItemID_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
            goto L1d9
        L1d7:
            r23 = r3
        L1d9:
            int r2 = r0.bitField0_
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            r2 = r2 & r3
            if (r2 == 0) goto L1ec
            r2 = 31
            r24 = r3
            int r3 = r0.replaceIntent_
            int r2 = com.google.protobuf.AbstractC4896k.f(r2, r3)
            int r1 = r1 + r2
            goto L1ee
        L1ec:
            r24 = r3
        L1ee:
            int r2 = r0.bitField0_
            r3 = 1073741824(0x40000000, float:2.0)
            r2 = r2 & r3
            if (r2 == 0) goto L1fc
            java.lang.Object r2 = r0.commandID_
            int r2 = com.google.protobuf.I.computeStringSize(r7, r2)
            int r1 = r1 + r2
        L1fc:
            int r2 = r0.bitField0_
            r25 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r25
            if (r2 == 0) goto L210
            r2 = 33
            r26 = r3
            java.lang.Object r3 = r0.senderID_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
            goto L212
        L210:
            r26 = r3
        L212:
            int r2 = r0.bitField1_
            r2 = r2 & 1
            if (r2 == 0) goto L221
            r2 = 34
            java.lang.Object r3 = r0.remoteControlInterface_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L221:
            int r2 = r0.bitField1_
            r2 = r2 & 2
            if (r2 == 0) goto L22e
            r2 = 40
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L22e:
            int r2 = r0.bitField1_
            r2 = r2 & r4
            if (r2 == 0) goto L23a
            r2 = 41
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L23a:
            int r2 = r0.bitField1_
            r2 = r2 & r5
            if (r2 == 0) goto L248
            r2 = 42
            com.google.protobuf.h r3 = r0.playbackSession_
            int r2 = com.google.protobuf.AbstractC4896k.c(r2, r3)
            int r1 = r1 + r2
        L248:
            int r2 = r0.bitField1_
            r2 = r2 & r6
            if (r2 == 0) goto L256
            r2 = 43
            com.google.protobuf.h r3 = r0.userIdentityData_
            int r2 = com.google.protobuf.AbstractC4896k.c(r2, r3)
            int r1 = r1 + r2
        L256:
            int r2 = r0.bitField1_
            r2 = r2 & r7
            if (r2 == 0) goto L264
            r2 = 44
            java.lang.Object r3 = r0.insertBeforeContentItemID_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L264:
            int r2 = r0.bitField1_
            r2 = r2 & r8
            if (r2 == 0) goto L272
            r2 = 45
            int r3 = r0.queueEndAction_
            int r2 = com.google.protobuf.AbstractC4896k.f(r2, r3)
            int r1 = r1 + r2
        L272:
            int r2 = r0.bitField1_
            r2 = r2 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L27f
            r2 = 46
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L27f:
            int r2 = r0.bitField1_
            r2 = r2 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L28c
            r2 = 47
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L28c:
            int r2 = r0.bitField1_
            r2 = r2 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L299
            r2 = 48
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L299:
            int r2 = r0.bitField1_
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L2a8
            r2 = 49
            java.lang.Object r3 = r0.homeKitUserIdentifier_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L2a8:
            int r2 = r0.bitField1_
            r2 = r2 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L2b5
            r2 = 50
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L2b5:
            int r2 = r0.bitField1_
            r2 = r2 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L2c4
            r2 = 51
            java.lang.Object r3 = r0.playbackSessionIdentifier_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L2c4:
            int r2 = r0.bitField1_
            r2 = r2 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto L2d3
            r2 = 52
            int r3 = r0.playbackSessionPriority_
            int r2 = com.google.protobuf.AbstractC4896k.f(r2, r3)
            int r1 = r1 + r2
        L2d3:
            int r2 = r0.bitField1_
            r2 = r2 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L2e2
            r2 = 53
            java.lang.Object r3 = r0.playbackSessionFilePath_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L2e2:
            int r2 = r0.bitField1_
            r2 = r2 & r9
            if (r2 == 0) goto L2f0
            r2 = 54
            java.lang.Object r3 = r0.playbackSessionRevision_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L2f0:
            int r2 = r0.bitField1_
            r2 = r2 & r10
            if (r2 == 0) goto L2fe
            r2 = 55
            com.google.protobuf.h r3 = r0.playbackSessionMetadata_
            int r2 = com.google.protobuf.AbstractC4896k.c(r2, r3)
            int r1 = r1 + r2
        L2fe:
            int r2 = r0.bitField1_
            r2 = r2 & r11
            if (r2 == 0) goto L30c
            r2 = 56
            java.lang.Object r3 = r0.playbackSessionType_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L30c:
            int r2 = r0.bitField1_
            r2 = r2 & r12
            if (r2 == 0) goto L318
            r2 = 57
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L318:
            int r2 = r0.bitField1_
            r2 = r2 & r13
            if (r2 == 0) goto L326
            r2 = 58
            java.lang.Object r3 = r0.playbackAuthorizationToken_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L326:
            int r2 = r0.bitField1_
            r2 = r2 & r14
            if (r2 == 0) goto L334
            r2 = 59
            java.lang.Object r3 = r0.eventNoticeType_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L334:
            int r2 = r0.bitField1_
            r2 = r2 & r15
            if (r2 == 0) goto L342
            r2 = 60
            java.lang.Object r3 = r0.eventNoticeIdentifier_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L342:
            int r2 = r0.bitField1_
            r2 = r2 & r17
            if (r2 == 0) goto L351
            r2 = 61
            java.lang.Object r3 = r0.sharedPlaybackSessionIdentifier_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L351:
            int r2 = r0.bitField1_
            r2 = r2 & r18
            if (r2 == 0) goto L35e
            r2 = 62
            int r2 = com.google.protobuf.AbstractC4896k.e(r2)
            int r1 = r1 + r2
        L35e:
            int r2 = r0.bitField1_
            r2 = r2 & r19
            if (r2 == 0) goto L36b
            r2 = 63
            int r2 = com.google.protobuf.AbstractC4896k.e(r2)
            int r1 = r1 + r2
        L36b:
            int r2 = r0.bitField1_
            r2 = r2 & r20
            if (r2 == 0) goto L376
            int r2 = com.google.protobuf.AbstractC4896k.e(r8)
            int r1 = r1 + r2
        L376:
            int r2 = r0.bitField1_
            r2 = r2 & r21
            if (r2 == 0) goto L385
            r2 = 65
            java.lang.Object r3 = r0.originatingDeviceUID_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L385:
            int r2 = r0.bitField1_
            r2 = r2 & r22
            if (r2 == 0) goto L394
            r2 = 66
            com.google.protobuf.h r3 = r0.destinationDeviceUIDs_
            int r2 = com.google.protobuf.AbstractC4896k.c(r2, r3)
            int r1 = r1 + r2
        L394:
            int r2 = r0.bitField1_
            r2 = r2 & r23
            if (r2 == 0) goto L3a3
            r2 = 67
            java.lang.Object r3 = r0.desiredSessionID_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L3a3:
            int r2 = r0.bitField1_
            r2 = r2 & r24
            if (r2 == 0) goto L3b0
            r2 = 68
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L3b0:
            int r2 = r0.bitField1_
            r2 = r2 & r26
            if (r2 == 0) goto L3bd
            r2 = 69
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L3bd:
            int r2 = r0.bitField1_
            r2 = r2 & r25
            if (r2 == 0) goto L3cc
            r2 = 70
            java.lang.Object r3 = r0.commandSequenceUUID_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L3cc:
            int r2 = r0.bitField2_
            r2 = r2 & 1
            if (r2 == 0) goto L3d9
            r2 = 71
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L3d9:
            int r2 = r0.bitField2_
            r2 = r2 & 2
            if (r2 == 0) goto L3e8
            r2 = 72
            java.lang.Object r3 = r0.siriTurnIdentifier_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L3e8:
            int r2 = r0.bitField2_
            r2 = r2 & r4
            if (r2 == 0) goto L3f6
            r2 = 73
            java.lang.Object r3 = r0.siriSearchDataSetIdentifier_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L3f6:
            int r2 = r0.bitField2_
            r2 = r2 & r5
            if (r2 == 0) goto L402
            r2 = 74
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L402:
            int r2 = r0.bitField2_
            r2 = r2 & r6
            if (r2 == 0) goto L410
            r2 = 75
            java.lang.Object r3 = r0.prepareForSetQueueProactiveReason_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L410:
            int r2 = r0.bitField2_
            r2 = r2 & r7
            if (r2 == 0) goto L41e
            r2 = 76
            int r3 = r0.prepareForSetQueueProactiveReasonType_
            int r2 = com.google.protobuf.AbstractC4896k.f(r2, r3)
            int r1 = r1 + r2
        L41e:
            int r2 = r0.bitField2_
            r2 = r2 & r8
            if (r2 == 0) goto L42c
            r2 = 77
            com.google.protobuf.h r3 = r0.applicationUserIdentity_
            int r2 = com.google.protobuf.AbstractC4896k.c(r2, r3)
            int r1 = r1 + r2
        L42c:
            int r2 = r0.bitField2_
            r2 = r2 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L43d
            r2 = 78
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r3 = r0.getSystemAppPlaybackQueue()
            int r2 = com.google.protobuf.AbstractC4896k.o(r2, r3)
            int r1 = r1 + r2
        L43d:
            int r2 = r0.bitField2_
            r2 = r2 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L44a
            r2 = 79
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L44a:
            int r2 = r0.bitField2_
            r2 = r2 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L457
            r2 = 80
            int r2 = com.google.protobuf.AbstractC4896k.i(r2)
            int r1 = r1 + r2
        L457:
            int r2 = r0.bitField2_
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L464
            r2 = 81
            int r2 = com.google.protobuf.AbstractC4896k.i(r2)
            int r1 = r1 + r2
        L464:
            int r2 = r0.bitField2_
            r2 = r2 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L471
            r2 = 82
            int r2 = com.google.protobuf.AbstractC4896k.i(r2)
            int r1 = r1 + r2
        L471:
            int r2 = r0.bitField2_
            r2 = r2 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L47e
            r2 = 83
            int r2 = com.google.protobuf.AbstractC4896k.b(r2)
            int r1 = r1 + r2
        L47e:
            int r2 = r0.bitField2_
            r2 = r2 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto L48d
            r2 = 84
            java.lang.Object r3 = r0.associatedParticipantIdentifier_
            int r2 = com.google.protobuf.I.computeStringSize(r2, r3)
            int r1 = r1 + r2
        L48d:
            int r2 = r0.bitField2_
            r2 = r2 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L49a
            r2 = 85
            int r2 = com.google.protobuf.AbstractC4896k.e(r2)
            int r1 = r1 + r2
        L49a:
            int r2 = r0.bitField2_
            r2 = r2 & r9
            if (r2 == 0) goto L4a8
            r2 = 86
            int r3 = r0.sleepTimerStopMode_
            int r2 = com.google.protobuf.AbstractC4896k.f(r2, r3)
            int r1 = r1 + r2
        L4a8:
            com.google.protobuf.M0 r2 = r0.getUnknownFields()
            int r2 = r2.getSerializedSize()
            int r2 = r2 + r1
            r0.memoizedSize = r2
            return r2
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getSharedPlaybackSessionIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.sharedPlaybackSessionIdentifier_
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
            r2.sharedPlaybackSessionIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSharedPlaybackSessionIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.sharedPlaybackSessionIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.sharedPlaybackSessionIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getShouldBeginRadioPlayback() {
            r0 = this;
            boolean r0 = r0.shouldBeginRadioPlayback_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getShouldOverrideManuallyCuratedQueue() {
            r0 = this;
            boolean r0 = r0.shouldOverrideManuallyCuratedQueue_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf getShuffleMode() {
            r0 = this;
            int r0 = r0.shuffleMode_
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf r0 = com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf.ShuffleModeProtobuf_Unknown
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getSiriSearchDataSetIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.siriSearchDataSetIdentifier_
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
            r2.siriSearchDataSetIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSiriSearchDataSetIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.siriSearchDataSetIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.siriSearchDataSetIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getSiriTurnIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.siriTurnIdentifier_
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
            r2.siriTurnIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSiriTurnIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.siriTurnIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.siriTurnIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public float getSkipInterval() {
            r0 = this;
            float r0 = r0.skipInterval_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf getSleepTimerStopMode() {
            r0 = this;
            int r0 = r0.sleepTimerStopMode_
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.forNumber(r0)
            if (r0 != 0) goto La
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_Off
        La:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public double getSleepTimerTime() {
            r2 = this;
            double r0 = r2.sleepTimerTime_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getSourceID() {
            r2 = this;
            java.lang.Object r0 = r2.sourceID_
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
            r2.sourceID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSourceIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.sourceID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.sourceID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public java.lang.String getStationURL() {
            r2 = this;
            java.lang.Object r0 = r2.stationURL_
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
            r2.stationURL_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getStationURLBytes() {
            r2 = this;
            java.lang.Object r0 = r2.stationURL_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.stationURL_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf getSystemAppPlaybackQueue() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r0.systemAppPlaybackQueue_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getSystemAppPlaybackQueueData() {
            r0 = this;
            com.google.protobuf.h r0 = r0.systemAppPlaybackQueueData_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobufOrBuilder getSystemAppPlaybackQueueOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r0.systemAppPlaybackQueue_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public long getTrackID() {
            r2 = this;
            long r0 = r2.trackID_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getTrueCompletion() {
            r0 = this;
            boolean r0 = r0.trueCompletion_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getUserIdentityData() {
            r0 = this;
            com.google.protobuf.h r0 = r0.userIdentityData_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getVerifySupportedCommands() {
            r0 = this;
            boolean r0 = r0.verifySupportedCommands_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getVocalsControlActive() {
            r0 = this;
            boolean r0 = r0.vocalsControlActive_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean getVocalsControlContinuous() {
            r0 = this;
            boolean r0 = r0.vocalsControlContinuous_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public float getVocalsControlLevel() {
            r0 = this;
            float r0 = r0.vocalsControlLevel_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public float getVocalsControlMaxLevel() {
            r0 = this;
            float r0 = r0.vocalsControlMaxLevel_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public float getVocalsControlMinLevel() {
            r0 = this;
            float r0 = r0.vocalsControlMinLevel_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasAlwaysIgnoreDuringCall() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 536870912(0x20000000, float:1.0842022E-19)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasAlwaysIgnoreDuringSharePlay() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasApplicationUserIdentity() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 64
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasAssistantCommandSendTimestamp() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 33554432(0x2000000, float:9.403955E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasAssistantTTSEndTimestamp() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 16777216(0x1000000, float:2.3509887E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasAssociatedParticipantIdentifier() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasBeginSeek() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasCommandID() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasCommandSequenceUUID() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasCommandTimeout() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 8388608(0x800000, float:1.1754944E-38)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasContentItemID() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasContextID() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasDesiredSessionID() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 268435456(0x10000000, float:2.524355E-29)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasDestinationAppDisplayID() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasDestinationDeviceUIDs() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 134217728(0x8000000, float:3.85186E-34)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasEndSeek() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasEventNoticeIdentifier() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasEventNoticeType() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasExternalPlayerCommand() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasHomeKitUserIdentifier() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasInsertAfterContentItemID() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasInsertBeforeContentItemID() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasLanguageOption() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasMediaType() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasNegative() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasNowPlayingContentItemID() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasOriginatedFromRemoteDevice() {
            r1 = this;
            int r1 = r1.bitField2_
            r0 = 1
            r1 = r1 & r0
            if (r1 == 0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasOriginatingDeviceUID() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 67108864(0x4000000, float:1.5046328E-36)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackAuthorizationToken() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackPosition() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackQueueContext() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackQueueDestinationOffset() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackQueueInsertionPosition() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackQueueOffset() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackRate() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackSession() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackSessionFilePath() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackSessionIdentifier() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackSessionMetadata() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackSessionPriority() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackSessionRevision() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPlaybackSessionType() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPrepareForSetQueueIsProactive() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPrepareForSetQueueProactiveReason() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPrepareForSetQueueProactiveReasonType() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 32
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPreservesQueueEndAction() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPreservesRepeatMode() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasPreservesShuffleMode() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasQueueEndAction() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 64
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasRadioStationHash() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasRadioStationID() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasRating() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasRemoteControlInterface() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasRepeatMode() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasReplaceIntent() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasRequestDefermentToPlaybackQueuePosition() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasSendOptions() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasSenderID() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasSharedPlaybackSessionIdentifier() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasShouldBeginRadioPlayback() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasShouldOverrideManuallyCuratedQueue() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasShuffleMode() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasSiriSearchDataSetIdentifier() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasSiriTurnIdentifier() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasSkipInterval() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasSleepTimerStopMode() {
            r1 = this;
            int r1 = r1.bitField2_
            r0 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto La
            r1 = 1
            return r1
        La:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasSleepTimerTime() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasSourceID() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasStationURL() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasSystemAppPlaybackQueue() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasSystemAppPlaybackQueueData() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasTrackID() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasTrueCompletion() {
            r1 = this;
            int r1 = r1.bitField1_
            r0 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L9
            r1 = 1
            return r1
        L9:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasUserIdentityData() {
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

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasVerifySupportedCommands() {
            r0 = this;
            int r0 = r0.bitField1_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasVocalsControlActive() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasVocalsControlContinuous() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasVocalsControlLevel() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasVocalsControlMaxLevel() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder
    public boolean hasVocalsControlMinLevel() {
            r0 = this;
            int r0 = r0.bitField2_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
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
            boolean r1 = r6.hasSourceID()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r6.getSourceID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r6.hasMediaType()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r6.getMediaType()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r6.hasExternalPlayerCommand()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r6.getExternalPlayerCommand()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L53:
            boolean r1 = r6.hasSkipInterval()
            if (r1 == 0) goto L69
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            float r1 = r6.getSkipInterval()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L69:
            boolean r1 = r6.hasPlaybackRate()
            if (r1 == 0) goto L7f
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            float r1 = r6.getPlaybackRate()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L7f:
            boolean r1 = r6.hasRating()
            if (r1 == 0) goto L95
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            float r1 = r6.getRating()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L95:
            boolean r1 = r6.hasNegative()
            if (r1 == 0) goto Lac
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r6.getNegative()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        Lac:
            boolean r1 = r6.hasPlaybackPosition()
            if (r1 == 0) goto Lc7
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            double r3 = r6.getPlaybackPosition()
            long r3 = java.lang.Double.doubleToLongBits(r3)
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        Lc7:
            boolean r1 = r6.hasRepeatMode()
            if (r1 == 0) goto Ld8
            r1 = 37
            r3 = 10
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.repeatMode_
            int r0 = r0 + r1
        Ld8:
            boolean r1 = r6.hasShuffleMode()
            if (r1 == 0) goto Le9
            r1 = 37
            r3 = 11
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.shuffleMode_
            int r0 = r0 + r1
        Le9:
            boolean r1 = r6.hasContextID()
            if (r1 == 0) goto L100
            r1 = 37
            r3 = 19
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r6.getContextID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L100:
            boolean r1 = r6.hasTrackID()
            if (r1 == 0) goto L117
            r1 = 37
            r3 = 12
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r6.getTrackID()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L117:
            boolean r1 = r6.hasRadioStationID()
            if (r1 == 0) goto L12e
            r1 = 37
            r3 = 13
            int r0 = H4.b.a(r0, r1, r3, r2)
            long r3 = r6.getRadioStationID()
            int r1 = com.google.protobuf.K.c(r3)
            int r0 = r0 + r1
        L12e:
            boolean r1 = r6.hasRadioStationHash()
            if (r1 == 0) goto L145
            r1 = 37
            r3 = 14
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r6.getRadioStationHash()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L145:
            boolean r1 = r6.hasSystemAppPlaybackQueueData()
            if (r1 == 0) goto L15c
            r1 = 37
            r3 = 15
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.h r1 = r6.getSystemAppPlaybackQueueData()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L15c:
            boolean r1 = r6.hasDestinationAppDisplayID()
            if (r1 == 0) goto L173
            r1 = 37
            r3 = 16
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r6.getDestinationAppDisplayID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L173:
            boolean r1 = r6.hasSendOptions()
            if (r1 == 0) goto L184
            r1 = 37
            r3 = 17
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.sendOptions_
            int r0 = r0 + r1
        L184:
            boolean r1 = r6.hasRequestDefermentToPlaybackQueuePosition()
            if (r1 == 0) goto L19b
            r1 = 37
            r3 = 18
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r6.getRequestDefermentToPlaybackQueuePosition()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L19b:
            boolean r1 = r6.hasShouldOverrideManuallyCuratedQueue()
            if (r1 == 0) goto L1b2
            r1 = 37
            r3 = 20
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r6.getShouldOverrideManuallyCuratedQueue()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L1b2:
            boolean r1 = r6.hasStationURL()
            if (r1 == 0) goto L1c9
            r1 = 37
            r3 = 21
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r6.getStationURL()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1c9:
            boolean r1 = r6.hasShouldBeginRadioPlayback()
            if (r1 == 0) goto L1e0
            r1 = 37
            r3 = 22
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r6.getShouldBeginRadioPlayback()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L1e0:
            boolean r1 = r6.hasPlaybackQueueInsertionPosition()
            if (r1 == 0) goto L1f3
            r1 = 37
            r3 = 23
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.getPlaybackQueueInsertionPosition()
            int r0 = r0 + r1
        L1f3:
            boolean r1 = r6.hasContentItemID()
            if (r1 == 0) goto L20a
            r1 = 37
            r3 = 24
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r6.getContentItemID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L20a:
            boolean r1 = r6.hasPlaybackQueueOffset()
            if (r1 == 0) goto L21d
            r1 = 37
            r3 = 25
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.getPlaybackQueueOffset()
            int r0 = r0 + r1
        L21d:
            boolean r1 = r6.hasPlaybackQueueDestinationOffset()
            if (r1 == 0) goto L230
            r1 = 37
            r3 = 26
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r6.getPlaybackQueueDestinationOffset()
            int r0 = r0 + r1
        L230:
            boolean r1 = r6.hasLanguageOption()
            if (r1 == 0) goto L247
            r1 = 37
            r3 = 27
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.h r1 = r6.getLanguageOption()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L247:
            boolean r1 = r6.hasPlaybackQueueContext()
            if (r1 == 0) goto L25e
            r1 = 37
            r3 = 28
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.h r1 = r6.getPlaybackQueueContext()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L25e:
            boolean r1 = r6.hasInsertAfterContentItemID()
            r3 = 29
            if (r1 == 0) goto L275
            r1 = 37
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r6.getInsertAfterContentItemID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L275:
            boolean r1 = r6.hasNowPlayingContentItemID()
            if (r1 == 0) goto L28c
            r1 = 37
            r4 = 30
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getNowPlayingContentItemID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L28c:
            boolean r1 = r6.hasReplaceIntent()
            if (r1 == 0) goto L29d
            r1 = 37
            r4 = 31
            int r0 = H4.b.a(r0, r1, r4, r2)
            int r1 = r6.replaceIntent_
            int r0 = r0 + r1
        L29d:
            boolean r1 = r6.hasCommandID()
            if (r1 == 0) goto L2b4
            r1 = 37
            r4 = 32
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getCommandID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L2b4:
            boolean r1 = r6.hasSenderID()
            if (r1 == 0) goto L2cb
            r1 = 37
            r4 = 33
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getSenderID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L2cb:
            boolean r1 = r6.hasRemoteControlInterface()
            if (r1 == 0) goto L2e2
            r1 = 37
            r4 = 34
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getRemoteControlInterface()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L2e2:
            boolean r1 = r6.hasBeginSeek()
            if (r1 == 0) goto L2f9
            r1 = 37
            r4 = 40
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getBeginSeek()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L2f9:
            boolean r1 = r6.hasEndSeek()
            if (r1 == 0) goto L310
            r1 = 37
            r4 = 41
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getEndSeek()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L310:
            boolean r1 = r6.hasPlaybackSession()
            if (r1 == 0) goto L327
            r1 = 37
            r4 = 42
            int r0 = H4.b.a(r0, r1, r4, r2)
            com.google.protobuf.h r1 = r6.getPlaybackSession()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L327:
            boolean r1 = r6.hasUserIdentityData()
            if (r1 == 0) goto L33e
            r1 = 37
            r4 = 43
            int r0 = H4.b.a(r0, r1, r4, r2)
            com.google.protobuf.h r1 = r6.getUserIdentityData()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L33e:
            boolean r1 = r6.hasInsertBeforeContentItemID()
            if (r1 == 0) goto L355
            r1 = 37
            r4 = 44
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getInsertBeforeContentItemID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L355:
            boolean r1 = r6.hasQueueEndAction()
            if (r1 == 0) goto L366
            r1 = 37
            r4 = 45
            int r0 = H4.b.a(r0, r1, r4, r2)
            int r1 = r6.queueEndAction_
            int r0 = r0 + r1
        L366:
            boolean r1 = r6.hasPreservesRepeatMode()
            if (r1 == 0) goto L37d
            r1 = 37
            r4 = 46
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getPreservesRepeatMode()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L37d:
            boolean r1 = r6.hasPreservesShuffleMode()
            if (r1 == 0) goto L394
            r1 = 37
            r4 = 47
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getPreservesShuffleMode()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L394:
            boolean r1 = r6.hasPreservesQueueEndAction()
            if (r1 == 0) goto L3ab
            r1 = 37
            r4 = 48
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getPreservesQueueEndAction()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L3ab:
            boolean r1 = r6.hasHomeKitUserIdentifier()
            if (r1 == 0) goto L3c2
            r1 = 37
            r4 = 49
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getHomeKitUserIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3c2:
            boolean r1 = r6.hasVerifySupportedCommands()
            if (r1 == 0) goto L3d9
            r1 = 37
            r4 = 50
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getVerifySupportedCommands()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L3d9:
            boolean r1 = r6.hasPlaybackSessionIdentifier()
            if (r1 == 0) goto L3f0
            r1 = 37
            r4 = 51
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getPlaybackSessionIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3f0:
            boolean r1 = r6.hasPlaybackSessionPriority()
            if (r1 == 0) goto L401
            r1 = 37
            r4 = 52
            int r0 = H4.b.a(r0, r1, r4, r2)
            int r1 = r6.playbackSessionPriority_
            int r0 = r0 + r1
        L401:
            boolean r1 = r6.hasPlaybackSessionFilePath()
            if (r1 == 0) goto L416
            r1 = 37
            int r0 = H4.b.a(r0, r1, r2, r2)
            java.lang.String r1 = r6.getPlaybackSessionFilePath()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L416:
            boolean r1 = r6.hasPlaybackSessionRevision()
            if (r1 == 0) goto L42d
            r1 = 37
            r4 = 54
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getPlaybackSessionRevision()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L42d:
            boolean r1 = r6.hasPlaybackSessionMetadata()
            if (r1 == 0) goto L444
            r1 = 37
            r4 = 55
            int r0 = H4.b.a(r0, r1, r4, r2)
            com.google.protobuf.h r1 = r6.getPlaybackSessionMetadata()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L444:
            boolean r1 = r6.hasPlaybackSessionType()
            if (r1 == 0) goto L45b
            r1 = 37
            r4 = 56
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getPlaybackSessionType()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L45b:
            boolean r1 = r6.hasTrueCompletion()
            if (r1 == 0) goto L472
            r1 = 37
            r4 = 57
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getTrueCompletion()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L472:
            boolean r1 = r6.hasPlaybackAuthorizationToken()
            if (r1 == 0) goto L489
            r1 = 37
            r4 = 58
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getPlaybackAuthorizationToken()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L489:
            boolean r1 = r6.hasEventNoticeType()
            if (r1 == 0) goto L4a0
            r1 = 37
            r4 = 59
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getEventNoticeType()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4a0:
            boolean r1 = r6.hasEventNoticeIdentifier()
            if (r1 == 0) goto L4b7
            r1 = 37
            r4 = 60
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getEventNoticeIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4b7:
            boolean r1 = r6.hasSharedPlaybackSessionIdentifier()
            if (r1 == 0) goto L4ce
            r1 = 37
            r4 = 61
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getSharedPlaybackSessionIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4ce:
            boolean r1 = r6.hasCommandTimeout()
            if (r1 == 0) goto L4e9
            r1 = 37
            r4 = 62
            int r0 = H4.b.a(r0, r1, r4, r2)
            double r4 = r6.getCommandTimeout()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = com.google.protobuf.K.c(r4)
            int r0 = r0 + r1
        L4e9:
            boolean r1 = r6.hasAssistantTTSEndTimestamp()
            if (r1 == 0) goto L504
            r1 = 37
            r4 = 63
            int r0 = H4.b.a(r0, r1, r4, r2)
            double r4 = r6.getAssistantTTSEndTimestamp()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = com.google.protobuf.K.c(r4)
            int r0 = r0 + r1
        L504:
            boolean r1 = r6.hasAssistantCommandSendTimestamp()
            if (r1 == 0) goto L51f
            r1 = 37
            r4 = 64
            int r0 = H4.b.a(r0, r1, r4, r2)
            double r4 = r6.getAssistantCommandSendTimestamp()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = com.google.protobuf.K.c(r4)
            int r0 = r0 + r1
        L51f:
            boolean r1 = r6.hasOriginatingDeviceUID()
            if (r1 == 0) goto L536
            r1 = 37
            r4 = 65
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getOriginatingDeviceUID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L536:
            boolean r1 = r6.hasDestinationDeviceUIDs()
            if (r1 == 0) goto L54d
            r1 = 37
            r4 = 66
            int r0 = H4.b.a(r0, r1, r4, r2)
            com.google.protobuf.h r1 = r6.getDestinationDeviceUIDs()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L54d:
            boolean r1 = r6.hasDesiredSessionID()
            if (r1 == 0) goto L564
            r1 = 37
            r4 = 67
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getDesiredSessionID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L564:
            boolean r1 = r6.hasAlwaysIgnoreDuringCall()
            if (r1 == 0) goto L57b
            r1 = 37
            r4 = 68
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getAlwaysIgnoreDuringCall()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L57b:
            boolean r1 = r6.hasAlwaysIgnoreDuringSharePlay()
            if (r1 == 0) goto L592
            r1 = 37
            r4 = 69
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getAlwaysIgnoreDuringSharePlay()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L592:
            boolean r1 = r6.hasCommandSequenceUUID()
            if (r1 == 0) goto L5a9
            r1 = 37
            r4 = 70
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getCommandSequenceUUID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L5a9:
            boolean r1 = r6.hasOriginatedFromRemoteDevice()
            if (r1 == 0) goto L5c0
            r1 = 37
            r4 = 71
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getOriginatedFromRemoteDevice()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L5c0:
            boolean r1 = r6.hasSiriTurnIdentifier()
            if (r1 == 0) goto L5d7
            r1 = 37
            r4 = 72
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getSiriTurnIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L5d7:
            boolean r1 = r6.hasSiriSearchDataSetIdentifier()
            if (r1 == 0) goto L5ee
            r1 = 37
            r4 = 73
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getSiriSearchDataSetIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L5ee:
            boolean r1 = r6.hasPrepareForSetQueueIsProactive()
            if (r1 == 0) goto L605
            r1 = 37
            r4 = 74
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getPrepareForSetQueueIsProactive()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L605:
            boolean r1 = r6.hasPrepareForSetQueueProactiveReason()
            if (r1 == 0) goto L61c
            r1 = 37
            r4 = 75
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getPrepareForSetQueueProactiveReason()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L61c:
            boolean r1 = r6.hasPrepareForSetQueueProactiveReasonType()
            if (r1 == 0) goto L62d
            r1 = 37
            r4 = 76
            int r0 = H4.b.a(r0, r1, r4, r2)
            int r1 = r6.prepareForSetQueueProactiveReasonType_
            int r0 = r0 + r1
        L62d:
            boolean r1 = r6.hasApplicationUserIdentity()
            if (r1 == 0) goto L644
            r1 = 37
            r4 = 77
            int r0 = H4.b.a(r0, r1, r4, r2)
            com.google.protobuf.h r1 = r6.getApplicationUserIdentity()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L644:
            boolean r1 = r6.hasSystemAppPlaybackQueue()
            if (r1 == 0) goto L65b
            r1 = 37
            r4 = 78
            int r0 = H4.b.a(r0, r1, r4, r2)
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r1 = r6.getSystemAppPlaybackQueue()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L65b:
            boolean r1 = r6.hasVocalsControlActive()
            if (r1 == 0) goto L672
            r1 = 37
            r4 = 79
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getVocalsControlActive()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L672:
            boolean r1 = r6.hasVocalsControlLevel()
            if (r1 == 0) goto L689
            r1 = 37
            r4 = 80
            int r0 = H4.b.a(r0, r1, r4, r2)
            float r1 = r6.getVocalsControlLevel()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L689:
            boolean r1 = r6.hasVocalsControlMinLevel()
            if (r1 == 0) goto L6a0
            r1 = 37
            r4 = 81
            int r0 = H4.b.a(r0, r1, r4, r2)
            float r1 = r6.getVocalsControlMinLevel()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L6a0:
            boolean r1 = r6.hasVocalsControlMaxLevel()
            if (r1 == 0) goto L6b7
            r1 = 37
            r4 = 82
            int r0 = H4.b.a(r0, r1, r4, r2)
            float r1 = r6.getVocalsControlMaxLevel()
            int r1 = java.lang.Float.floatToIntBits(r1)
            int r0 = r0 + r1
        L6b7:
            boolean r1 = r6.hasVocalsControlContinuous()
            if (r1 == 0) goto L6ce
            r1 = 37
            r4 = 83
            int r0 = H4.b.a(r0, r1, r4, r2)
            boolean r1 = r6.getVocalsControlContinuous()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L6ce:
            boolean r1 = r6.hasAssociatedParticipantIdentifier()
            if (r1 == 0) goto L6e5
            r1 = 37
            r4 = 84
            int r0 = H4.b.a(r0, r1, r4, r2)
            java.lang.String r1 = r6.getAssociatedParticipantIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L6e5:
            boolean r1 = r6.hasSleepTimerTime()
            if (r1 == 0) goto L700
            r1 = 37
            r4 = 85
            int r0 = H4.b.a(r0, r1, r4, r2)
            double r4 = r6.getSleepTimerTime()
            long r4 = java.lang.Double.doubleToLongBits(r4)
            int r1 = com.google.protobuf.K.c(r4)
            int r0 = r0 + r1
        L700:
            boolean r1 = r6.hasSleepTimerStopMode()
            if (r1 == 0) goto L711
            r1 = 37
            r4 = 86
            int r0 = H4.b.a(r0, r1, r4, r2)
            int r1 = r6.sleepTimerStopMode_
            int r0 = r0 + r1
        L711:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRCommandOptionsProto.internal_static_CommandOptionsProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf> r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder.class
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
            boolean r0 = r3.hasSystemAppPlaybackQueue()
            if (r0 == 0) goto L1d
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r0 = r3.getSystemAppPlaybackQueue()
            boolean r0 = r0.isInitialized()
            if (r0 != 0) goto L1d
            r3.memoizedIsInitialized = r2
            return r2
        L1d:
            r3.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf r0 = com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r28) throws java.io.IOException {
            r27 = this;
            r0 = r27
            r1 = r28
            int r2 = r0.bitField0_
            r2 = r2 & 1
            r3 = 2
            if (r2 == 0) goto L10
            java.lang.Object r2 = r0.sourceID_
            com.google.protobuf.I.writeString(r1, r3, r2)
        L10:
            int r2 = r0.bitField0_
            r2 = r2 & r3
            if (r2 == 0) goto L1b
            r2 = 3
            java.lang.Object r4 = r0.mediaType_
            com.google.protobuf.I.writeString(r1, r2, r4)
        L1b:
            int r2 = r0.bitField0_
            r4 = 4
            r2 = r2 & r4
            if (r2 == 0) goto L26
            boolean r2 = r0.externalPlayerCommand_
            r1.x(r4, r2)
        L26:
            int r2 = r0.bitField0_
            r5 = 8
            r2 = r2 & r5
            if (r2 == 0) goto L33
            r2 = 5
            float r6 = r0.skipInterval_
            r1.G(r6, r2)
        L33:
            int r2 = r0.bitField0_
            r6 = 16
            r2 = r2 & r6
            if (r2 == 0) goto L40
            r2 = 6
            float r7 = r0.playbackRate_
            r1.G(r7, r2)
        L40:
            int r2 = r0.bitField0_
            r7 = 32
            r2 = r2 & r7
            if (r2 == 0) goto L4d
            r2 = 7
            float r8 = r0.rating_
            r1.G(r8, r2)
        L4d:
            int r2 = r0.bitField0_
            r8 = 64
            r2 = r2 & r8
            if (r2 == 0) goto L59
            boolean r2 = r0.negative_
            r1.x(r5, r2)
        L59:
            int r2 = r0.bitField0_
            r2 = r2 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L66
            r2 = 9
            double r9 = r0.playbackPosition_
            r1.B(r2, r9)
        L66:
            int r2 = r0.bitField0_
            r2 = r2 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L73
            int r2 = r0.repeatMode_
            r9 = 10
            r1.H(r9, r2)
        L73:
            int r2 = r0.bitField0_
            r2 = r2 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L80
            int r2 = r0.shuffleMode_
            r9 = 11
            r1.H(r9, r2)
        L80:
            int r2 = r0.bitField0_
            r2 = r2 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L8d
            r2 = 12
            long r9 = r0.trackID_
            r1.T(r2, r9)
        L8d:
            int r2 = r0.bitField0_
            r2 = r2 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L9a
            long r9 = r0.radioStationID_
            r2 = 13
            r1.T(r2, r9)
        L9a:
            int r2 = r0.bitField0_
            r2 = r2 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto La7
            r2 = 14
            java.lang.Object r9 = r0.radioStationHash_
            com.google.protobuf.I.writeString(r1, r2, r9)
        La7:
            int r2 = r0.bitField0_
            r2 = r2 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto Lb4
            r2 = 15
            com.google.protobuf.h r9 = r0.systemAppPlaybackQueueData_
            r1.z(r2, r9)
        Lb4:
            int r2 = r0.bitField0_
            r9 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 & r9
            if (r2 == 0) goto Lc1
            java.lang.Object r2 = r0.destinationAppDisplayID_
            com.google.protobuf.I.writeString(r1, r6, r2)
        Lc1:
            int r2 = r0.bitField0_
            r10 = 65536(0x10000, float:9.1835E-41)
            r2 = r2 & r10
            if (r2 == 0) goto Lcf
            int r2 = r0.sendOptions_
            r11 = 17
            r1.H(r11, r2)
        Lcf:
            int r2 = r0.bitField0_
            r11 = 131072(0x20000, float:1.83671E-40)
            r2 = r2 & r11
            if (r2 == 0) goto Ldd
            r2 = 18
            boolean r12 = r0.requestDefermentToPlaybackQueuePosition_
            r1.x(r2, r12)
        Ldd:
            int r2 = r0.bitField0_
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto Lea
            r2 = 19
            java.lang.Object r12 = r0.contextID_
            com.google.protobuf.I.writeString(r1, r2, r12)
        Lea:
            int r2 = r0.bitField0_
            r12 = 262144(0x40000, float:3.67342E-40)
            r2 = r2 & r12
            if (r2 == 0) goto Lf8
            r2 = 20
            boolean r13 = r0.shouldOverrideManuallyCuratedQueue_
            r1.x(r2, r13)
        Lf8:
            int r2 = r0.bitField0_
            r13 = 524288(0x80000, float:7.34684E-40)
            r2 = r2 & r13
            if (r2 == 0) goto L106
            r2 = 21
            java.lang.Object r14 = r0.stationURL_
            com.google.protobuf.I.writeString(r1, r2, r14)
        L106:
            int r2 = r0.bitField0_
            r14 = 1048576(0x100000, float:1.469368E-39)
            r2 = r2 & r14
            if (r2 == 0) goto L114
            r2 = 22
            boolean r15 = r0.shouldBeginRadioPlayback_
            r1.x(r2, r15)
        L114:
            int r2 = r0.bitField0_
            r15 = 2097152(0x200000, float:2.938736E-39)
            r2 = r2 & r15
            if (r2 == 0) goto L125
            r2 = 23
            r16 = r3
            int r3 = r0.playbackQueueInsertionPosition_
            r1.H(r2, r3)
            goto L127
        L125:
            r16 = r3
        L127:
            int r2 = r0.bitField0_
            r3 = 4194304(0x400000, float:5.877472E-39)
            r2 = r2 & r3
            if (r2 == 0) goto L138
            r2 = 24
            r17 = r3
            java.lang.Object r3 = r0.contentItemID_
            com.google.protobuf.I.writeString(r1, r2, r3)
            goto L13a
        L138:
            r17 = r3
        L13a:
            int r2 = r0.bitField0_
            r3 = 8388608(0x800000, float:1.1754944E-38)
            r2 = r2 & r3
            if (r2 == 0) goto L14b
            r2 = 25
            r18 = r3
            int r3 = r0.playbackQueueOffset_
            r1.H(r2, r3)
            goto L14d
        L14b:
            r18 = r3
        L14d:
            int r2 = r0.bitField0_
            r3 = 16777216(0x1000000, float:2.3509887E-38)
            r2 = r2 & r3
            if (r2 == 0) goto L15e
            r2 = 26
            r19 = r3
            int r3 = r0.playbackQueueDestinationOffset_
            r1.H(r2, r3)
            goto L160
        L15e:
            r19 = r3
        L160:
            int r2 = r0.bitField0_
            r3 = 33554432(0x2000000, float:9.403955E-38)
            r2 = r2 & r3
            if (r2 == 0) goto L171
            r2 = 27
            r20 = r3
            com.google.protobuf.h r3 = r0.languageOption_
            r1.z(r2, r3)
            goto L173
        L171:
            r20 = r3
        L173:
            int r2 = r0.bitField0_
            r3 = 67108864(0x4000000, float:1.5046328E-36)
            r2 = r2 & r3
            if (r2 == 0) goto L184
            r2 = 28
            r21 = r3
            com.google.protobuf.h r3 = r0.playbackQueueContext_
            r1.z(r2, r3)
            goto L186
        L184:
            r21 = r3
        L186:
            int r2 = r0.bitField0_
            r3 = 134217728(0x8000000, float:3.85186E-34)
            r2 = r2 & r3
            if (r2 == 0) goto L197
            r2 = 29
            r22 = r3
            java.lang.Object r3 = r0.insertAfterContentItemID_
            com.google.protobuf.I.writeString(r1, r2, r3)
            goto L199
        L197:
            r22 = r3
        L199:
            int r2 = r0.bitField0_
            r3 = 268435456(0x10000000, float:2.524355E-29)
            r2 = r2 & r3
            if (r2 == 0) goto L1aa
            r2 = 30
            r23 = r3
            java.lang.Object r3 = r0.nowPlayingContentItemID_
            com.google.protobuf.I.writeString(r1, r2, r3)
            goto L1ac
        L1aa:
            r23 = r3
        L1ac:
            int r2 = r0.bitField0_
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            r2 = r2 & r3
            if (r2 == 0) goto L1bd
            int r2 = r0.replaceIntent_
            r24 = r3
            r3 = 31
            r1.H(r3, r2)
            goto L1bf
        L1bd:
            r24 = r3
        L1bf:
            int r2 = r0.bitField0_
            r3 = 1073741824(0x40000000, float:2.0)
            r2 = r2 & r3
            if (r2 == 0) goto L1cb
            java.lang.Object r2 = r0.commandID_
            com.google.protobuf.I.writeString(r1, r7, r2)
        L1cb:
            int r2 = r0.bitField0_
            r25 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r25
            if (r2 == 0) goto L1dd
            r2 = 33
            r26 = r3
            java.lang.Object r3 = r0.senderID_
            com.google.protobuf.I.writeString(r1, r2, r3)
            goto L1df
        L1dd:
            r26 = r3
        L1df:
            int r2 = r0.bitField1_
            r2 = r2 & 1
            if (r2 == 0) goto L1ec
            r2 = 34
            java.lang.Object r3 = r0.remoteControlInterface_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L1ec:
            int r2 = r0.bitField1_
            r2 = r2 & 2
            if (r2 == 0) goto L1f9
            r2 = 40
            boolean r3 = r0.beginSeek_
            r1.x(r2, r3)
        L1f9:
            int r2 = r0.bitField1_
            r2 = r2 & r4
            if (r2 == 0) goto L205
            r2 = 41
            boolean r3 = r0.endSeek_
            r1.x(r2, r3)
        L205:
            int r2 = r0.bitField1_
            r2 = r2 & r5
            if (r2 == 0) goto L211
            r2 = 42
            com.google.protobuf.h r3 = r0.playbackSession_
            r1.z(r2, r3)
        L211:
            int r2 = r0.bitField1_
            r2 = r2 & r6
            if (r2 == 0) goto L21d
            r2 = 43
            com.google.protobuf.h r3 = r0.userIdentityData_
            r1.z(r2, r3)
        L21d:
            int r2 = r0.bitField1_
            r2 = r2 & r7
            if (r2 == 0) goto L229
            r2 = 44
            java.lang.Object r3 = r0.insertBeforeContentItemID_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L229:
            int r2 = r0.bitField1_
            r2 = r2 & r8
            if (r2 == 0) goto L235
            int r2 = r0.queueEndAction_
            r3 = 45
            r1.H(r3, r2)
        L235:
            int r2 = r0.bitField1_
            r2 = r2 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L242
            r2 = 46
            boolean r3 = r0.preservesRepeatMode_
            r1.x(r2, r3)
        L242:
            int r2 = r0.bitField1_
            r2 = r2 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L24f
            r2 = 47
            boolean r3 = r0.preservesShuffleMode_
            r1.x(r2, r3)
        L24f:
            int r2 = r0.bitField1_
            r2 = r2 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L25c
            r2 = 48
            boolean r3 = r0.preservesQueueEndAction_
            r1.x(r2, r3)
        L25c:
            int r2 = r0.bitField1_
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L269
            r2 = 49
            java.lang.Object r3 = r0.homeKitUserIdentifier_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L269:
            int r2 = r0.bitField1_
            r2 = r2 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L276
            r2 = 50
            boolean r3 = r0.verifySupportedCommands_
            r1.x(r2, r3)
        L276:
            int r2 = r0.bitField1_
            r2 = r2 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L283
            r2 = 51
            java.lang.Object r3 = r0.playbackSessionIdentifier_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L283:
            int r2 = r0.bitField1_
            r2 = r2 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto L290
            int r2 = r0.playbackSessionPriority_
            r3 = 52
            r1.H(r3, r2)
        L290:
            int r2 = r0.bitField1_
            r2 = r2 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L29d
            r2 = 53
            java.lang.Object r3 = r0.playbackSessionFilePath_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L29d:
            int r2 = r0.bitField1_
            r2 = r2 & r9
            if (r2 == 0) goto L2a9
            r2 = 54
            java.lang.Object r3 = r0.playbackSessionRevision_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L2a9:
            int r2 = r0.bitField1_
            r2 = r2 & r10
            if (r2 == 0) goto L2b5
            r2 = 55
            com.google.protobuf.h r3 = r0.playbackSessionMetadata_
            r1.z(r2, r3)
        L2b5:
            int r2 = r0.bitField1_
            r2 = r2 & r11
            if (r2 == 0) goto L2c1
            r2 = 56
            java.lang.Object r3 = r0.playbackSessionType_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L2c1:
            int r2 = r0.bitField1_
            r2 = r2 & r12
            if (r2 == 0) goto L2cd
            r2 = 57
            boolean r3 = r0.trueCompletion_
            r1.x(r2, r3)
        L2cd:
            int r2 = r0.bitField1_
            r2 = r2 & r13
            if (r2 == 0) goto L2d9
            r2 = 58
            java.lang.Object r3 = r0.playbackAuthorizationToken_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L2d9:
            int r2 = r0.bitField1_
            r2 = r2 & r14
            if (r2 == 0) goto L2e5
            r2 = 59
            java.lang.Object r3 = r0.eventNoticeType_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L2e5:
            int r2 = r0.bitField1_
            r2 = r2 & r15
            if (r2 == 0) goto L2f1
            r2 = 60
            java.lang.Object r3 = r0.eventNoticeIdentifier_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L2f1:
            int r2 = r0.bitField1_
            r2 = r2 & r17
            if (r2 == 0) goto L2fe
            r2 = 61
            java.lang.Object r3 = r0.sharedPlaybackSessionIdentifier_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L2fe:
            int r2 = r0.bitField1_
            r2 = r2 & r18
            if (r2 == 0) goto L30b
            r2 = 62
            double r10 = r0.commandTimeout_
            r1.B(r2, r10)
        L30b:
            int r2 = r0.bitField1_
            r2 = r2 & r19
            if (r2 == 0) goto L318
            r2 = 63
            double r10 = r0.assistantTTSEndTimestamp_
            r1.B(r2, r10)
        L318:
            int r2 = r0.bitField1_
            r2 = r2 & r20
            if (r2 == 0) goto L323
            double r2 = r0.assistantCommandSendTimestamp_
            r1.B(r8, r2)
        L323:
            int r2 = r0.bitField1_
            r2 = r2 & r21
            if (r2 == 0) goto L330
            r2 = 65
            java.lang.Object r3 = r0.originatingDeviceUID_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L330:
            int r2 = r0.bitField1_
            r2 = r2 & r22
            if (r2 == 0) goto L33d
            r2 = 66
            com.google.protobuf.h r3 = r0.destinationDeviceUIDs_
            r1.z(r2, r3)
        L33d:
            int r2 = r0.bitField1_
            r2 = r2 & r23
            if (r2 == 0) goto L34a
            r2 = 67
            java.lang.Object r3 = r0.desiredSessionID_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L34a:
            int r2 = r0.bitField1_
            r2 = r2 & r24
            if (r2 == 0) goto L357
            r2 = 68
            boolean r3 = r0.alwaysIgnoreDuringCall_
            r1.x(r2, r3)
        L357:
            int r2 = r0.bitField1_
            r2 = r2 & r26
            if (r2 == 0) goto L364
            r2 = 69
            boolean r3 = r0.alwaysIgnoreDuringSharePlay_
            r1.x(r2, r3)
        L364:
            int r2 = r0.bitField1_
            r2 = r2 & r25
            if (r2 == 0) goto L371
            r2 = 70
            java.lang.Object r3 = r0.commandSequenceUUID_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L371:
            int r2 = r0.bitField2_
            r2 = r2 & 1
            if (r2 == 0) goto L37e
            r2 = 71
            boolean r3 = r0.originatedFromRemoteDevice_
            r1.x(r2, r3)
        L37e:
            int r2 = r0.bitField2_
            r2 = r2 & 2
            if (r2 == 0) goto L38b
            r2 = 72
            java.lang.Object r3 = r0.siriTurnIdentifier_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L38b:
            int r2 = r0.bitField2_
            r2 = r2 & r4
            if (r2 == 0) goto L397
            r2 = 73
            java.lang.Object r3 = r0.siriSearchDataSetIdentifier_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L397:
            int r2 = r0.bitField2_
            r2 = r2 & r5
            if (r2 == 0) goto L3a3
            r2 = 74
            boolean r3 = r0.prepareForSetQueueIsProactive_
            r1.x(r2, r3)
        L3a3:
            int r2 = r0.bitField2_
            r2 = r2 & r6
            if (r2 == 0) goto L3af
            r2 = 75
            java.lang.Object r3 = r0.prepareForSetQueueProactiveReason_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L3af:
            int r2 = r0.bitField2_
            r2 = r2 & r7
            if (r2 == 0) goto L3bb
            int r2 = r0.prepareForSetQueueProactiveReasonType_
            r3 = 76
            r1.H(r3, r2)
        L3bb:
            int r2 = r0.bitField2_
            r2 = r2 & r8
            if (r2 == 0) goto L3c7
            r2 = 77
            com.google.protobuf.h r3 = r0.applicationUserIdentity_
            r1.z(r2, r3)
        L3c7:
            int r2 = r0.bitField2_
            r2 = r2 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L3d6
            r2 = 78
            com.apple.android.music.remoteclient.generated.SystemPlaybackQueueProtobuf r3 = r0.getSystemAppPlaybackQueue()
            r1.J(r2, r3)
        L3d6:
            int r2 = r0.bitField2_
            r2 = r2 & 256(0x100, float:3.59E-43)
            if (r2 == 0) goto L3e3
            r2 = 79
            boolean r3 = r0.vocalsControlActive_
            r1.x(r2, r3)
        L3e3:
            int r2 = r0.bitField2_
            r2 = r2 & 512(0x200, float:7.17E-43)
            if (r2 == 0) goto L3f0
            r2 = 80
            float r3 = r0.vocalsControlLevel_
            r1.G(r3, r2)
        L3f0:
            int r2 = r0.bitField2_
            r2 = r2 & 1024(0x400, float:1.435E-42)
            if (r2 == 0) goto L3fd
            r2 = 81
            float r3 = r0.vocalsControlMinLevel_
            r1.G(r3, r2)
        L3fd:
            int r2 = r0.bitField2_
            r2 = r2 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L40a
            r2 = 82
            float r3 = r0.vocalsControlMaxLevel_
            r1.G(r3, r2)
        L40a:
            int r2 = r0.bitField2_
            r2 = r2 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L417
            r2 = 83
            boolean r3 = r0.vocalsControlContinuous_
            r1.x(r2, r3)
        L417:
            int r2 = r0.bitField2_
            r2 = r2 & 8192(0x2000, float:1.148E-41)
            if (r2 == 0) goto L424
            r2 = 84
            java.lang.Object r3 = r0.associatedParticipantIdentifier_
            com.google.protobuf.I.writeString(r1, r2, r3)
        L424:
            int r2 = r0.bitField2_
            r2 = r2 & 16384(0x4000, float:2.2959E-41)
            if (r2 == 0) goto L431
            r2 = 85
            double r3 = r0.sleepTimerTime_
            r1.B(r2, r3)
        L431:
            int r2 = r0.bitField2_
            r2 = r2 & r9
            if (r2 == 0) goto L43d
            int r2 = r0.sleepTimerStopMode_
            r3 = 86
            r1.H(r3, r2)
        L43d:
            com.google.protobuf.M0 r0 = r0.getUnknownFields()
            r0.writeTo(r1)
            return
    }
}
