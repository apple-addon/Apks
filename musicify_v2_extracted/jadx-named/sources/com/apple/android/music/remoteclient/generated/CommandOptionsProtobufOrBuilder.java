package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC17988g0;
import com.google.protobuf.InterfaceC17994j0;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface CommandOptionsProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    boolean getAlwaysIgnoreDuringCall();

    boolean getAlwaysIgnoreDuringSharePlay();

    AbstractC17989h getApplicationUserIdentity();

    double getAssistantCommandSendTimestamp();

    double getAssistantTTSEndTimestamp();

    String getAssociatedParticipantIdentifier();

    AbstractC17989h getAssociatedParticipantIdentifierBytes();

    boolean getBeginSeek();

    String getCommandID();

    AbstractC17989h getCommandIDBytes();

    String getCommandSequenceUUID();

    AbstractC17989h getCommandSequenceUUIDBytes();

    double getCommandTimeout();

    String getContentItemID();

    AbstractC17989h getContentItemIDBytes();

    String getContextID();

    AbstractC17989h getContextIDBytes();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    String getDesiredSessionID();

    AbstractC17989h getDesiredSessionIDBytes();

    String getDestinationAppDisplayID();

    AbstractC17989h getDestinationAppDisplayIDBytes();

    AbstractC17989h getDestinationDeviceUIDs();

    boolean getEndSeek();

    String getEventNoticeIdentifier();

    AbstractC17989h getEventNoticeIdentifierBytes();

    String getEventNoticeType();

    AbstractC17989h getEventNoticeTypeBytes();

    boolean getExternalPlayerCommand();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    String getHomeKitUserIdentifier();

    AbstractC17989h getHomeKitUserIdentifierBytes();

    /* synthetic */ String getInitializationErrorString();

    String getInsertAfterContentItemID();

    AbstractC17989h getInsertAfterContentItemIDBytes();

    String getInsertBeforeContentItemID();

    AbstractC17989h getInsertBeforeContentItemIDBytes();

    AbstractC17989h getLanguageOption();

    String getMediaType();

    AbstractC17989h getMediaTypeBytes();

    boolean getNegative();

    String getNowPlayingContentItemID();

    AbstractC17989h getNowPlayingContentItemIDBytes();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    boolean getOriginatedFromRemoteDevice();

    String getOriginatingDeviceUID();

    AbstractC17989h getOriginatingDeviceUIDBytes();

    String getPlaybackAuthorizationToken();

    AbstractC17989h getPlaybackAuthorizationTokenBytes();

    double getPlaybackPosition();

    AbstractC17989h getPlaybackQueueContext();

    int getPlaybackQueueDestinationOffset();

    int getPlaybackQueueInsertionPosition();

    int getPlaybackQueueOffset();

    float getPlaybackRate();

    AbstractC17989h getPlaybackSession();

    String getPlaybackSessionFilePath();

    AbstractC17989h getPlaybackSessionFilePathBytes();

    String getPlaybackSessionIdentifier();

    AbstractC17989h getPlaybackSessionIdentifierBytes();

    AbstractC17989h getPlaybackSessionMetadata();

    CommandOptionsProtobuf.SessionPriority getPlaybackSessionPriority();

    String getPlaybackSessionRevision();

    AbstractC17989h getPlaybackSessionRevisionBytes();

    String getPlaybackSessionType();

    AbstractC17989h getPlaybackSessionTypeBytes();

    boolean getPrepareForSetQueueIsProactive();

    String getPrepareForSetQueueProactiveReason();

    AbstractC17989h getPrepareForSetQueueProactiveReasonBytes();

    CommandOptionsProtobuf.PrepareForSetQueueProactiveReasonType getPrepareForSetQueueProactiveReasonType();

    boolean getPreservesQueueEndAction();

    boolean getPreservesRepeatMode();

    boolean getPreservesShuffleMode();

    QueueEndActionProtobuf getQueueEndAction();

    String getRadioStationHash();

    AbstractC17989h getRadioStationHashBytes();

    long getRadioStationID();

    float getRating();

    String getRemoteControlInterface();

    AbstractC17989h getRemoteControlInterfaceBytes();

    RepeatModeProtobuf getRepeatMode();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    CommandOptionsProtobuf.ReplaceIntent getReplaceIntent();

    boolean getRequestDefermentToPlaybackQueuePosition();

    CommandOptionsProtobuf.SendOptions getSendOptions();

    String getSenderID();

    AbstractC17989h getSenderIDBytes();

    String getSharedPlaybackSessionIdentifier();

    AbstractC17989h getSharedPlaybackSessionIdentifierBytes();

    boolean getShouldBeginRadioPlayback();

    boolean getShouldOverrideManuallyCuratedQueue();

    ShuffleModeProtobuf getShuffleMode();

    String getSiriSearchDataSetIdentifier();

    AbstractC17989h getSiriSearchDataSetIdentifierBytes();

    String getSiriTurnIdentifier();

    AbstractC17989h getSiriTurnIdentifierBytes();

    float getSkipInterval();

    SleepTimerStopModeProtobuf getSleepTimerStopMode();

    double getSleepTimerTime();

    String getSourceID();

    AbstractC17989h getSourceIDBytes();

    String getStationURL();

    AbstractC17989h getStationURLBytes();

    SystemPlaybackQueueProtobuf getSystemAppPlaybackQueue();

    AbstractC17989h getSystemAppPlaybackQueueData();

    SystemPlaybackQueueProtobufOrBuilder getSystemAppPlaybackQueueOrBuilder();

    long getTrackID();

    boolean getTrueCompletion();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    AbstractC17989h getUserIdentityData();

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

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasHomeKitUserIdentifier();

    boolean hasInsertAfterContentItemID();

    boolean hasInsertBeforeContentItemID();

    boolean hasLanguageOption();

    boolean hasMediaType();

    boolean hasNegative();

    boolean hasNowPlayingContentItemID();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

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

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
