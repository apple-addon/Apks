package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.C4908q;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4889g0;
import com.google.protobuf.InterfaceC4895j0;
import com.google.protobuf.M0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface CommandOptionsProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    boolean getAlwaysIgnoreDuringCall();

    boolean getAlwaysIgnoreDuringSharePlay();

    AbstractC4890h getApplicationUserIdentity();

    double getAssistantCommandSendTimestamp();

    double getAssistantTTSEndTimestamp();

    String getAssociatedParticipantIdentifier();

    AbstractC4890h getAssociatedParticipantIdentifierBytes();

    boolean getBeginSeek();

    String getCommandID();

    AbstractC4890h getCommandIDBytes();

    String getCommandSequenceUUID();

    AbstractC4890h getCommandSequenceUUIDBytes();

    double getCommandTimeout();

    String getContentItemID();

    AbstractC4890h getContentItemIDBytes();

    String getContextID();

    AbstractC4890h getContextIDBytes();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    String getDesiredSessionID();

    AbstractC4890h getDesiredSessionIDBytes();

    String getDestinationAppDisplayID();

    AbstractC4890h getDestinationAppDisplayIDBytes();

    AbstractC4890h getDestinationDeviceUIDs();

    boolean getEndSeek();

    String getEventNoticeIdentifier();

    AbstractC4890h getEventNoticeIdentifierBytes();

    String getEventNoticeType();

    AbstractC4890h getEventNoticeTypeBytes();

    boolean getExternalPlayerCommand();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    String getHomeKitUserIdentifier();

    AbstractC4890h getHomeKitUserIdentifierBytes();

    /* synthetic */ String getInitializationErrorString();

    String getInsertAfterContentItemID();

    AbstractC4890h getInsertAfterContentItemIDBytes();

    String getInsertBeforeContentItemID();

    AbstractC4890h getInsertBeforeContentItemIDBytes();

    AbstractC4890h getLanguageOption();

    String getMediaType();

    AbstractC4890h getMediaTypeBytes();

    boolean getNegative();

    String getNowPlayingContentItemID();

    AbstractC4890h getNowPlayingContentItemIDBytes();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    boolean getOriginatedFromRemoteDevice();

    String getOriginatingDeviceUID();

    AbstractC4890h getOriginatingDeviceUIDBytes();

    String getPlaybackAuthorizationToken();

    AbstractC4890h getPlaybackAuthorizationTokenBytes();

    double getPlaybackPosition();

    AbstractC4890h getPlaybackQueueContext();

    int getPlaybackQueueDestinationOffset();

    int getPlaybackQueueInsertionPosition();

    int getPlaybackQueueOffset();

    float getPlaybackRate();

    AbstractC4890h getPlaybackSession();

    String getPlaybackSessionFilePath();

    AbstractC4890h getPlaybackSessionFilePathBytes();

    String getPlaybackSessionIdentifier();

    AbstractC4890h getPlaybackSessionIdentifierBytes();

    AbstractC4890h getPlaybackSessionMetadata();

    CommandOptionsProtobuf.SessionPriority getPlaybackSessionPriority();

    String getPlaybackSessionRevision();

    AbstractC4890h getPlaybackSessionRevisionBytes();

    String getPlaybackSessionType();

    AbstractC4890h getPlaybackSessionTypeBytes();

    boolean getPrepareForSetQueueIsProactive();

    String getPrepareForSetQueueProactiveReason();

    AbstractC4890h getPrepareForSetQueueProactiveReasonBytes();

    CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType getPrepareForSetQueueProactiveReasonType();

    boolean getPreservesQueueEndAction();

    boolean getPreservesRepeatMode();

    boolean getPreservesShuffleMode();

    QueueEndActionProtobuf getQueueEndAction();

    String getRadioStationHash();

    AbstractC4890h getRadioStationHashBytes();

    long getRadioStationID();

    float getRating();

    String getRemoteControlInterface();

    AbstractC4890h getRemoteControlInterfaceBytes();

    RepeatModeProtobuf getRepeatMode();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    CommandOptionsProtobuf.ReplaceIntent getReplaceIntent();

    boolean getRequestDefermentToPlaybackQueuePosition();

    CommandOptionsProtobuf.SendOptions getSendOptions();

    String getSenderID();

    AbstractC4890h getSenderIDBytes();

    String getSharedPlaybackSessionIdentifier();

    AbstractC4890h getSharedPlaybackSessionIdentifierBytes();

    boolean getShouldBeginRadioPlayback();

    boolean getShouldOverrideManuallyCuratedQueue();

    ShuffleModeProtobuf getShuffleMode();

    String getSiriSearchDataSetIdentifier();

    AbstractC4890h getSiriSearchDataSetIdentifierBytes();

    String getSiriTurnIdentifier();

    AbstractC4890h getSiriTurnIdentifierBytes();

    float getSkipInterval();

    SleepTimerStopModeProtobuf getSleepTimerStopMode();

    double getSleepTimerTime();

    String getSourceID();

    AbstractC4890h getSourceIDBytes();

    String getStationURL();

    AbstractC4890h getStationURLBytes();

    SystemPlaybackQueueProtobuf getSystemAppPlaybackQueue();

    AbstractC4890h getSystemAppPlaybackQueueData();

    SystemPlaybackQueueProtobufOrBuilder getSystemAppPlaybackQueueOrBuilder();

    long getTrackID();

    boolean getTrueCompletion();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    AbstractC4890h getUserIdentityData();

    boolean getVerifySupportedCommands();

    boolean getVocalsControlActive();

    boolean getVocalsControlContinuous();

    float getVocalsControlLevel();

    float getVocalsControlMaxLevel();

    float getVocalsControlMinLevel();

    boolean hasAlwaysIgnoreDuringCall();

    boolean hasAlwaysIgnoreDuringSharePlay();

    boolean hasApplicationUserIdentity();

    boolean hasAssistantCommandSendTimestamp();

    boolean hasAssistantTTSEndTimestamp();

    boolean hasAssociatedParticipantIdentifier();

    boolean hasBeginSeek();

    boolean hasCommandID();

    boolean hasCommandSequenceUUID();

    boolean hasCommandTimeout();

    boolean hasContentItemID();

    boolean hasContextID();

    boolean hasDesiredSessionID();

    boolean hasDestinationAppDisplayID();

    boolean hasDestinationDeviceUIDs();

    boolean hasEndSeek();

    boolean hasEventNoticeIdentifier();

    boolean hasEventNoticeType();

    boolean hasExternalPlayerCommand();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasHomeKitUserIdentifier();

    boolean hasInsertAfterContentItemID();

    boolean hasInsertBeforeContentItemID();

    boolean hasLanguageOption();

    boolean hasMediaType();

    boolean hasNegative();

    boolean hasNowPlayingContentItemID();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasOriginatedFromRemoteDevice();

    boolean hasOriginatingDeviceUID();

    boolean hasPlaybackAuthorizationToken();

    boolean hasPlaybackPosition();

    boolean hasPlaybackQueueContext();

    boolean hasPlaybackQueueDestinationOffset();

    boolean hasPlaybackQueueInsertionPosition();

    boolean hasPlaybackQueueOffset();

    boolean hasPlaybackRate();

    boolean hasPlaybackSession();

    boolean hasPlaybackSessionFilePath();

    boolean hasPlaybackSessionIdentifier();

    boolean hasPlaybackSessionMetadata();

    boolean hasPlaybackSessionPriority();

    boolean hasPlaybackSessionRevision();

    boolean hasPlaybackSessionType();

    boolean hasPrepareForSetQueueIsProactive();

    boolean hasPrepareForSetQueueProactiveReason();

    boolean hasPrepareForSetQueueProactiveReasonType();

    boolean hasPreservesQueueEndAction();

    boolean hasPreservesRepeatMode();

    boolean hasPreservesShuffleMode();

    boolean hasQueueEndAction();

    boolean hasRadioStationHash();

    boolean hasRadioStationID();

    boolean hasRating();

    boolean hasRemoteControlInterface();

    boolean hasRepeatMode();

    boolean hasReplaceIntent();

    boolean hasRequestDefermentToPlaybackQueuePosition();

    boolean hasSendOptions();

    boolean hasSenderID();

    boolean hasSharedPlaybackSessionIdentifier();

    boolean hasShouldBeginRadioPlayback();

    boolean hasShouldOverrideManuallyCuratedQueue();

    boolean hasShuffleMode();

    boolean hasSiriSearchDataSetIdentifier();

    boolean hasSiriTurnIdentifier();

    boolean hasSkipInterval();

    boolean hasSleepTimerStopMode();

    boolean hasSleepTimerTime();

    boolean hasSourceID();

    boolean hasStationURL();

    boolean hasSystemAppPlaybackQueue();

    boolean hasSystemAppPlaybackQueueData();

    boolean hasTrackID();

    boolean hasTrueCompletion();

    boolean hasUserIdentityData();

    boolean hasVerifySupportedCommands();

    boolean hasVocalsControlActive();

    boolean hasVocalsControlContinuous();

    boolean hasVocalsControlLevel();

    boolean hasVocalsControlMaxLevel();

    boolean hasVocalsControlMinLevel();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
