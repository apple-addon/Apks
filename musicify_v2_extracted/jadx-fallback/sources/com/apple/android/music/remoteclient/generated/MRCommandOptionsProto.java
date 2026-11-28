package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class MRCommandOptionsProto {
    private static com.google.protobuf.C4908q.h descriptor;
    static final com.google.protobuf.C4908q.b internal_static_CommandOptionsProtobuf_descriptor = null;
    static final com.google.protobuf.I.f internal_static_CommandOptionsProtobuf_fieldAccessorTable = null;

    static {
            java.lang.String r0 = "\n\u0016MRCommandOptions.proto\u001a\u0012MRRepeatMode.proto\u001a\u0013MRShuffleMode.proto\u001a\u0016MRQueueEndAction.proto\u001a\u0015MRPlaybackQueue.proto\u001a\u001aMRSleepTimerStopMode.proto\"£\u0017\n\u0016CommandOptionsProtobuf\u0012\u0010\n\bsourceID\u0018\u0002 \u0001(\t\u0012\u0011\n\tmediaType\u0018\u0003 \u0001(\t\u0012\u001d\n\u0015externalPlayerCommand\u0018\u0004 \u0001(\b\u0012\u0014\n\fskipInterval\u0018\u0005 \u0001(\u0002\u0012\u0014\n\fplaybackRate\u0018\u0006 \u0001(\u0002\u0012\u000e\n\u0006rating\u0018\u0007 \u0001(\u0002\u0012\u0010\n\bnegative\u0018\b \u0001(\b\u0012\u0018\n\u0010playbackPosition\u0018\t \u0001(\u0001\u0012'\n\nrepeatMode\u0018\n \u0001(\u000e2\u0013.RepeatModeProtobuf\u0012)\n\u000bshuffleMode\u0018\u000b \u0001(\u000e2\u0014.ShuffleModeProtobuf\u0012\u0011\n\tcontextID\u0018\u0013 \u0001(\t\u0012\u000f\n\u0007trackID\u0018\f \u0001(\u0004\u0012\u0016\n\u000eradioStationID\u0018\r \u0001(\u0003\u0012\u0018\n\u0010radioStationHash\u0018\u000e \u0001(\t\u0012\"\n\u001asystemAppPlaybackQueueData\u0018\u000f \u0001(\f\u0012\u001f\n\u0017destinationAppDisplayID\u0018\u0010 \u0001(\t\u00128\n\u000bsendOptions\u0018\u0011 \u0001(\u000e2#.CommandOptionsProtobuf.SendOptions\u0012/\n'requestDefermentToPlaybackQueuePosition\u0018\u0012 \u0001(\b\u0012*\n\"shouldOverrideManuallyCuratedQueue\u0018\u0014 \u0001(\b\u0012\u0012\n\nstationURL\u0018\u0015 \u0001(\t\u0012 \n\u0018shouldBeginRadioPlayback\u0018\u0016 \u0001(\b\u0012&\n\u001eplaybackQueueInsertionPosition\u0018\u0017 \u0001(\u0005\u0012\u0015\n\rcontentItemID\u0018\u0018 \u0001(\t\u0012\u001b\n\u0013playbackQueueOffset\u0018\u0019 \u0001(\u0005\u0012&\n\u001eplaybackQueueDestinationOffset\u0018\u001a \u0001(\u0005\u0012\u0016\n\u000elanguageOption\u0018\u001b \u0001(\f\u0012\u001c\n\u0014playbackQueueContext\u0018\u001c \u0001(\f\u0012 \n\u0018insertAfterContentItemID\u0018\u001d \u0001(\t\u0012\u001f\n\u0017nowPlayingContentItemID\u0018\u001e \u0001(\t\u0012<\n\rreplaceIntent\u0018\u001f \u0001(\u000e2%.CommandOptionsProtobuf.ReplaceIntent\u0012\u0011\n\tcommandID\u0018  \u0001(\t\u0012\u0010\n\bsenderID\u0018! \u0001(\t\u0012\u001e\n\u0016remoteControlInterface\u0018\" \u0001(\t\u0012\u0011\n\tbeginSeek\u0018( \u0001(\b\u0012\u000f\n\u0007endSeek\u0018) \u0001(\b\u0012\u0017\n\u000fplaybackSession\u0018* \u0001(\f\u0012\u0018\n\u0010userIdentityData\u0018+ \u0001(\f\u0012!\n\u0019insertBeforeContentItemID\u0018, \u0001(\t\u0012/\n\u000equeueEndAction\u0018- \u0001(\u000e2\u0017.QueueEndActionProtobuf\u0012\u001b\n\u0013preservesRepeatMode\u0018. \u0001(\b\u0012\u001c\n\u0014preservesShuffleMode\u0018/ \u0001(\b\u0012\u001f\n\u0017preservesQueueEndAction\u00180 \u0001(\b\u0012\u001d\n\u0015homeKitUserIdentifier\u00181 \u0001(\t\u0012\u001f\n\u0017verifySupportedCommands\u00182 \u0001(\b\u0012!\n\u0019playbackSessionIdentifier\u00183 \u0001(\t\u0012H\n\u0017playbackSessionPriority\u00184 \u0001(\u000e2'.CommandOptionsProtobuf.SessionPriority\u0012\u001f\n\u0017playbackSessionFilePath\u00185 \u0001(\t\u0012\u001f\n\u0017playbackSessionRevision\u00186 \u0001(\t\u0012\u001f\n\u0017playbackSessionMetadata\u00187 \u0001(\f\u0012\u001b\n\u0013playbackSessionType\u00188 \u0001(\t\u0012\u0016\n\u000etrueCompletion\u00189 \u0001(\b\u0012\"\n\u001aplaybackAuthorizationToken\u0018: \u0001(\t\u0012\u0017\n\u000feventNoticeType\u0018; \u0001(\t\u0012\u001d\n\u0015eventNoticeIdentifier\u0018< \u0001(\t\u0012'\n\u001fsharedPlaybackSessionIdentifier\u0018= \u0001(\t\u0012\u0016\n\u000ecommandTimeout\u0018> \u0001(\u0001\u0012 \n\u0018assistantTTSEndTimestamp\u0018? \u0001(\u0001\u0012%\n\u001dassistantCommandSendTimestamp\u0018@ \u0001(\u0001\u0012\u001c\n\u0014originatingDeviceUID\u0018A \u0001(\t\u0012\u001d\n\u0015destinationDeviceUIDs\u0018B \u0001(\f\u0012\u0018\n\u0010desiredSessionID\u0018C \u0001(\t\u0012\u001e\n\u0016alwaysIgnoreDuringCall\u0018D \u0001(\b\u0012#\n\u001balwaysIgnoreDuringSharePlay\u0018E \u0001(\b\u0012\u001b\n\u0013commandSequenceUUID\u0018F \u0001(\t\u0012\"\n\u001aoriginatedFromRemoteDevice\u0018G \u0001(\b\u0012\u001a\n\u0012siriTurnIdentifier\u0018H \u0001(\t\u0012#\n\u001bsiriSearchDataSetIdentifier\u0018I \u0001(\t\u0012%\n\u001dprepareForSetQueueIsProactive\u0018J \u0001(\b\u0012)\n!prepareForSetQueueProactiveReason\u0018K \u0001(\t\u0012l\n%prepareForSetQueueProactiveReasonType\u0018L \u0001(\u000e2=.CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType\u0012\u001f\n\u0017applicationUserIdentity\u0018M \u0001(\f\u0012<\n\u0016systemAppPlaybackQueue\u0018N \u0001(\u000b2\u001c.SystemPlaybackQueueProtobuf\u0012\u001b\n\u0013vocalsControlActive\u0018O \u0001(\b\u0012\u001a\n\u0012vocalsControlLevel\u0018P \u0001(\u0002\u0012\u001d\n\u0015vocalsControlMinLevel\u0018Q \u0001(\u0002\u0012\u001d\n\u0015vocalsControlMaxLevel\u0018R \u0001(\u0002\u0012\u001f\n\u0017vocalsControlContinuous\u0018S \u0001(\b\u0012'\n\u001fassociatedParticipantIdentifier\u0018T \u0001(\t\u0012\u0016\n\u000esleepTimerTime\u0018U \u0001(\u0001\u00127\n\u0012sleepTimerStopMode\u0018V \u0001(\u000e2\u001b.SleepTimerStopModeProtobuf\".\n\u000bSendOptions\u0012\b\n\u0004None\u0010\u0000\u0012\u0015\n\u0011LaunchApplication\u0010\u0001\"\\\n\rReplaceIntent\u0012\u0012\n\u000eNonDestructive\u0010\u0000\u0012\u000f\n\u000bClearUpNext\u0010\u0001\u0012\u000e\n\nKeepUpNext\u0010\u0002\u0012\u0016\n\u0012LeaveSharedSession\u0010\u0003\"5\n\u000fSessionPriority\u0012\u0007\n\u0003Low\u0010\u0000\u0012\t\n\u0004High\u0010\u0080\u0004\u0012\u000e\n\tImmediate\u0010\u0080\b\"[\n%PrepareForSetQueueProactiveReasonType\u0012\u000b\n\u0007Unknown\u0010\u0000\u0012\b\n\u0004Boot\u0010\u0001\u0012\u0007\n\u0003ASE\u0010\u0002\u0012\u0012\n\u000eSiriActivation\u0010\u0003BI\n.com.apple.android.music.remoteclient.generatedB\u0015MRCommandOptionsProtoP\u0001"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            com.google.protobuf.q$h r1 = com.apple.android.music.remoteclient.generated.MRRepeatModeProto.getDescriptor()
            com.google.protobuf.q$h r2 = com.apple.android.music.remoteclient.generated.MRShuffleModeProto.getDescriptor()
            com.google.protobuf.q$h r3 = com.apple.android.music.remoteclient.generated.MRQueueEndActionProto.getDescriptor()
            com.google.protobuf.q$h r4 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.getDescriptor()
            com.google.protobuf.q$h r5 = com.apple.android.music.remoteclient.generated.MRSleepTimerStopModeProto.getDescriptor()
            com.google.protobuf.q$h[] r1 = new com.google.protobuf.C4908q.h[]{r1, r2, r3, r4, r5}
            com.google.protobuf.q$h r0 = com.google.protobuf.C4908q.h.s(r0, r1)
            com.apple.android.music.remoteclient.generated.MRCommandOptionsProto.descriptor = r0
            com.google.protobuf.q$h r0 = getDescriptor()
            java.util.List r0 = r0.q()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$b r0 = (com.google.protobuf.C4908q.b) r0
            com.apple.android.music.remoteclient.generated.MRCommandOptionsProto.internal_static_CommandOptionsProtobuf_descriptor = r0
            com.google.protobuf.I$f r1 = new com.google.protobuf.I$f
            java.lang.String r80 = "SleepTimerTime"
            java.lang.String r81 = "SleepTimerStopMode"
            java.lang.String r2 = "SourceID"
            java.lang.String r3 = "MediaType"
            java.lang.String r4 = "ExternalPlayerCommand"
            java.lang.String r5 = "SkipInterval"
            java.lang.String r6 = "PlaybackRate"
            java.lang.String r7 = "Rating"
            java.lang.String r8 = "Negative"
            java.lang.String r9 = "PlaybackPosition"
            java.lang.String r10 = "RepeatMode"
            java.lang.String r11 = "ShuffleMode"
            java.lang.String r12 = "ContextID"
            java.lang.String r13 = "TrackID"
            java.lang.String r14 = "RadioStationID"
            java.lang.String r15 = "RadioStationHash"
            java.lang.String r16 = "SystemAppPlaybackQueueData"
            java.lang.String r17 = "DestinationAppDisplayID"
            java.lang.String r18 = "SendOptions"
            java.lang.String r19 = "RequestDefermentToPlaybackQueuePosition"
            java.lang.String r20 = "ShouldOverrideManuallyCuratedQueue"
            java.lang.String r21 = "StationURL"
            java.lang.String r22 = "ShouldBeginRadioPlayback"
            java.lang.String r23 = "PlaybackQueueInsertionPosition"
            java.lang.String r24 = "ContentItemID"
            java.lang.String r25 = "PlaybackQueueOffset"
            java.lang.String r26 = "PlaybackQueueDestinationOffset"
            java.lang.String r27 = "LanguageOption"
            java.lang.String r28 = "PlaybackQueueContext"
            java.lang.String r29 = "InsertAfterContentItemID"
            java.lang.String r30 = "NowPlayingContentItemID"
            java.lang.String r31 = "ReplaceIntent"
            java.lang.String r32 = "CommandID"
            java.lang.String r33 = "SenderID"
            java.lang.String r34 = "RemoteControlInterface"
            java.lang.String r35 = "BeginSeek"
            java.lang.String r36 = "EndSeek"
            java.lang.String r37 = "PlaybackSession"
            java.lang.String r38 = "UserIdentityData"
            java.lang.String r39 = "InsertBeforeContentItemID"
            java.lang.String r40 = "QueueEndAction"
            java.lang.String r41 = "PreservesRepeatMode"
            java.lang.String r42 = "PreservesShuffleMode"
            java.lang.String r43 = "PreservesQueueEndAction"
            java.lang.String r44 = "HomeKitUserIdentifier"
            java.lang.String r45 = "VerifySupportedCommands"
            java.lang.String r46 = "PlaybackSessionIdentifier"
            java.lang.String r47 = "PlaybackSessionPriority"
            java.lang.String r48 = "PlaybackSessionFilePath"
            java.lang.String r49 = "PlaybackSessionRevision"
            java.lang.String r50 = "PlaybackSessionMetadata"
            java.lang.String r51 = "PlaybackSessionType"
            java.lang.String r52 = "TrueCompletion"
            java.lang.String r53 = "PlaybackAuthorizationToken"
            java.lang.String r54 = "EventNoticeType"
            java.lang.String r55 = "EventNoticeIdentifier"
            java.lang.String r56 = "SharedPlaybackSessionIdentifier"
            java.lang.String r57 = "CommandTimeout"
            java.lang.String r58 = "AssistantTTSEndTimestamp"
            java.lang.String r59 = "AssistantCommandSendTimestamp"
            java.lang.String r60 = "OriginatingDeviceUID"
            java.lang.String r61 = "DestinationDeviceUIDs"
            java.lang.String r62 = "DesiredSessionID"
            java.lang.String r63 = "AlwaysIgnoreDuringCall"
            java.lang.String r64 = "AlwaysIgnoreDuringSharePlay"
            java.lang.String r65 = "CommandSequenceUUID"
            java.lang.String r66 = "OriginatedFromRemoteDevice"
            java.lang.String r67 = "SiriTurnIdentifier"
            java.lang.String r68 = "SiriSearchDataSetIdentifier"
            java.lang.String r69 = "PrepareForSetQueueIsProactive"
            java.lang.String r70 = "PrepareForSetQueueProactiveReason"
            java.lang.String r71 = "PrepareForSetQueueProactiveReasonType"
            java.lang.String r72 = "ApplicationUserIdentity"
            java.lang.String r73 = "SystemAppPlaybackQueue"
            java.lang.String r74 = "VocalsControlActive"
            java.lang.String r75 = "VocalsControlLevel"
            java.lang.String r76 = "VocalsControlMinLevel"
            java.lang.String r77 = "VocalsControlMaxLevel"
            java.lang.String r78 = "VocalsControlContinuous"
            java.lang.String r79 = "AssociatedParticipantIdentifier"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81}
            r1.<init>(r0, r2)
            com.apple.android.music.remoteclient.generated.MRCommandOptionsProto.internal_static_CommandOptionsProtobuf_fieldAccessorTable = r1
            com.apple.android.music.remoteclient.generated.MRRepeatModeProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRShuffleModeProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRQueueEndActionProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.getDescriptor()
            com.apple.android.music.remoteclient.generated.MRSleepTimerStopModeProto.getDescriptor()
            return
    }

    private MRCommandOptionsProto() {
            r0 = this;
            r0.<init>()
            return
    }

    public static com.google.protobuf.C4908q.h getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRCommandOptionsProto.descriptor
            return r0
    }

    public static void registerAllExtensions(com.google.protobuf.C4917v r0) {
            registerAllExtensions(r0)
            return
    }

    public static void registerAllExtensions(com.google.protobuf.C4919x r0) {
            return
    }
}
