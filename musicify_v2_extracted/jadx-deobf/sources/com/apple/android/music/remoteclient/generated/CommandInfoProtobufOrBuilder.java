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
public interface CommandInfoProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    boolean getActive();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    int getCanScrub();

    CommandProtobuf getCommand();

    String getCurrentPlaybackSessionTypes(int i10);

    AbstractC17989h getCurrentPlaybackSessionTypesBytes(int i10);

    int getCurrentPlaybackSessionTypesCount();

    List<String> getCurrentPlaybackSessionTypesList();

    QueueEndActionProtobuf getCurrentQueueEndAction();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    DisabledReasonProtobuf getDisabledReason();

    boolean getEnabled();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    String getLocalizedShortTitle();

    AbstractC17989h getLocalizedShortTitleBytes();

    String getLocalizedTitle();

    AbstractC17989h getLocalizedTitleBytes();

    float getMaximumRating();

    float getMinimumRating();

    int getNumAvailableSkips();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    String getPlaybackSessionIdentifier();

    AbstractC17989h getPlaybackSessionIdentifierBytes();

    double getPreferredInterval(int i10);

    int getPreferredIntervalCount();

    List<Double> getPreferredIntervalList();

    float getPreferredPlaybackRate();

    int getPresentationStyle();

    CommandOptionsProtobuf getProactiveCommandOptions();

    CommandOptionsProtobufOrBuilder getProactiveCommandOptionsOrBuilder();

    RepeatModeProtobuf getRepeatMode();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    ShuffleModeProtobuf getShuffleMode();

    int getSkipFrequency();

    int getSkipInterval();

    double getSleepTimerFireDate();

    SleepTimerStopModeProtobuf getSleepTimerStopMode();

    double getSleepTimerTime();

    String getSupportedCustomQueueIdentifier(int i10);

    AbstractC17989h getSupportedCustomQueueIdentifierBytes(int i10);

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

    AbstractC17989h getSupportedPlaybackSessionTypesBytes(int i10);

    int getSupportedPlaybackSessionTypesCount();

    List<String> getSupportedPlaybackSessionTypesList();

    QueueEndActionProtobuf getSupportedQueueEndActions(int i10);

    int getSupportedQueueEndActionsCount();

    List<QueueEndActionProtobuf> getSupportedQueueEndActionsList();

    float getSupportedRate(int i10);

    int getSupportedRateCount();

    List<Float> getSupportedRateList();

    String getTailInsertionContentItemID();

    AbstractC17989h getTailInsertionContentItemIDBytes();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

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

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasLocalizedShortTitle();

    boolean hasLocalizedTitle();

    boolean hasMaximumRating();

    boolean hasMinimumRating();

    boolean hasNumAvailableSkips();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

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

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
