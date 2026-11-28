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
public interface CommandInfoProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    boolean getActive();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    int getCanScrub();

    CommandProtobuf getCommand();

    String getCurrentPlaybackSessionTypes(int i10);

    AbstractC4890h getCurrentPlaybackSessionTypesBytes(int i10);

    int getCurrentPlaybackSessionTypesCount();

    List<String> getCurrentPlaybackSessionTypesList();

    QueueEndActionProtobuf getCurrentQueueEndAction();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    DisabledReasonProtobuf getDisabledReason();

    boolean getEnabled();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    String getLocalizedShortTitle();

    AbstractC4890h getLocalizedShortTitleBytes();

    String getLocalizedTitle();

    AbstractC4890h getLocalizedTitleBytes();

    float getMaximumRating();

    float getMinimumRating();

    int getNumAvailableSkips();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    String getPlaybackSessionIdentifier();

    AbstractC4890h getPlaybackSessionIdentifierBytes();

    double getPreferredInterval(int i10);

    int getPreferredIntervalCount();

    List<Double> getPreferredIntervalList();

    float getPreferredPlaybackRate();

    int getPresentationStyle();

    CommandOptionsProtobuf getProactiveCommandOptions();

    CommandOptionsProtobufOrBuilder getProactiveCommandOptionsOrBuilder();

    RepeatModeProtobuf getRepeatMode();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    ShuffleModeProtobuf getShuffleMode();

    int getSkipFrequency();

    int getSkipInterval();

    double getSleepTimerFireDate();

    SleepTimerStopModeProtobuf getSleepTimerStopMode();

    double getSleepTimerTime();

    String getSupportedCustomQueueIdentifier(int i10);

    AbstractC4890h getSupportedCustomQueueIdentifierBytes(int i10);

    int getSupportedCustomQueueIdentifierCount();

    List<String> getSupportedCustomQueueIdentifierList();

    int getSupportedInsertionPositions(int i10);

    int getSupportedInsertionPositionsCount();

    List<Integer> getSupportedInsertionPositionsList();

    int getSupportedPlaybackQueueTypes(int i10);

    int getSupportedPlaybackQueueTypesCount();

    List<Integer> getSupportedPlaybackQueueTypesList();

    PreloadedPlaybackSessionInfo getSupportedPlaybackSessionIdentifiers(int i10);

    int getSupportedPlaybackSessionIdentifiersCount();

    List<PreloadedPlaybackSessionInfo> getSupportedPlaybackSessionIdentifiersList();

    PreloadedPlaybackSessionInfoOrBuilder getSupportedPlaybackSessionIdentifiersOrBuilder(int i10);

    List<? extends PreloadedPlaybackSessionInfoOrBuilder> getSupportedPlaybackSessionIdentifiersOrBuilderList();

    String getSupportedPlaybackSessionTypes(int i10);

    AbstractC4890h getSupportedPlaybackSessionTypesBytes(int i10);

    int getSupportedPlaybackSessionTypesCount();

    List<String> getSupportedPlaybackSessionTypesList();

    QueueEndActionProtobuf getSupportedQueueEndActions(int i10);

    int getSupportedQueueEndActionsCount();

    List<QueueEndActionProtobuf> getSupportedQueueEndActionsList();

    float getSupportedRate(int i10);

    int getSupportedRateCount();

    List<Float> getSupportedRateList();

    String getTailInsertionContentItemID();

    AbstractC4890h getTailInsertionContentItemIDBytes();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    int getUpNextItemCount();

    boolean getVocalsControlActive();

    boolean getVocalsControlContinuous();

    float getVocalsControlLevel();

    float getVocalsControlMaxLevel();

    float getVocalsControlMinLevel();

    boolean hasActive();

    boolean hasCanScrub();

    boolean hasCommand();

    boolean hasCurrentQueueEndAction();

    boolean hasDisabledReason();

    boolean hasEnabled();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasLocalizedShortTitle();

    boolean hasLocalizedTitle();

    boolean hasMaximumRating();

    boolean hasMinimumRating();

    boolean hasNumAvailableSkips();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasPlaybackSessionIdentifier();

    boolean hasPreferredPlaybackRate();

    boolean hasPresentationStyle();

    boolean hasProactiveCommandOptions();

    boolean hasRepeatMode();

    boolean hasShuffleMode();

    boolean hasSkipFrequency();

    boolean hasSkipInterval();

    boolean hasSleepTimerFireDate();

    boolean hasSleepTimerStopMode();

    boolean hasSleepTimerTime();

    boolean hasTailInsertionContentItemID();

    boolean hasUpNextItemCount();

    boolean hasVocalsControlActive();

    boolean hasVocalsControlContinuous();

    boolean hasVocalsControlLevel();

    boolean hasVocalsControlMaxLevel();

    boolean hasVocalsControlMinLevel();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
