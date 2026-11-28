package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface CommandInfoProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    boolean getActive();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    int getCanScrub();

    com.apple.android.music.remoteclient.generated.CommandProtobuf getCommand();

    java.lang.String getCurrentPlaybackSessionTypes(int r1);

    com.google.protobuf.AbstractC4890h getCurrentPlaybackSessionTypesBytes(int r1);

    int getCurrentPlaybackSessionTypesCount();

    java.util.List<java.lang.String> getCurrentPlaybackSessionTypesList();

    com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf getCurrentQueueEndAction();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf getDisabledReason();

    boolean getEnabled();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    /* synthetic */ java.lang.String getInitializationErrorString();

    java.lang.String getLocalizedShortTitle();

    com.google.protobuf.AbstractC4890h getLocalizedShortTitleBytes();

    java.lang.String getLocalizedTitle();

    com.google.protobuf.AbstractC4890h getLocalizedTitleBytes();

    float getMaximumRating();

    float getMinimumRating();

    int getNumAvailableSkips();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    java.lang.String getPlaybackSessionIdentifier();

    com.google.protobuf.AbstractC4890h getPlaybackSessionIdentifierBytes();

    double getPreferredInterval(int r1);

    int getPreferredIntervalCount();

    java.util.List<java.lang.Double> getPreferredIntervalList();

    float getPreferredPlaybackRate();

    int getPresentationStyle();

    com.apple.android.music.remoteclient.generated.CommandOptionsProtobuf getProactiveCommandOptions();

    com.apple.android.music.remoteclient.generated.CommandOptionsProtobufOrBuilder getProactiveCommandOptionsOrBuilder();

    com.apple.android.music.remoteclient.generated.RepeatModeProtobuf getRepeatMode();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf getShuffleMode();

    int getSkipFrequency();

    int getSkipInterval();

    double getSleepTimerFireDate();

    com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf getSleepTimerStopMode();

    double getSleepTimerTime();

    java.lang.String getSupportedCustomQueueIdentifier(int r1);

    com.google.protobuf.AbstractC4890h getSupportedCustomQueueIdentifierBytes(int r1);

    int getSupportedCustomQueueIdentifierCount();

    java.util.List<java.lang.String> getSupportedCustomQueueIdentifierList();

    int getSupportedInsertionPositions(int r1);

    int getSupportedInsertionPositionsCount();

    java.util.List<java.lang.Integer> getSupportedInsertionPositionsList();

    int getSupportedPlaybackQueueTypes(int r1);

    int getSupportedPlaybackQueueTypesCount();

    java.util.List<java.lang.Integer> getSupportedPlaybackQueueTypesList();

    com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo getSupportedPlaybackSessionIdentifiers(int r1);

    int getSupportedPlaybackSessionIdentifiersCount();

    java.util.List<com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfo> getSupportedPlaybackSessionIdentifiersList();

    com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder getSupportedPlaybackSessionIdentifiersOrBuilder(int r1);

    java.util.List<? extends com.apple.android.music.remoteclient.generated.PreloadedPlaybackSessionInfoOrBuilder> getSupportedPlaybackSessionIdentifiersOrBuilderList();

    java.lang.String getSupportedPlaybackSessionTypes(int r1);

    com.google.protobuf.AbstractC4890h getSupportedPlaybackSessionTypesBytes(int r1);

    int getSupportedPlaybackSessionTypesCount();

    java.util.List<java.lang.String> getSupportedPlaybackSessionTypesList();

    com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf getSupportedQueueEndActions(int r1);

    int getSupportedQueueEndActionsCount();

    java.util.List<com.apple.android.music.remoteclient.generated.QueueEndActionProtobuf> getSupportedQueueEndActionsList();

    float getSupportedRate(int r1);

    int getSupportedRateCount();

    java.util.List<java.lang.Float> getSupportedRateList();

    java.lang.String getTailInsertionContentItemID();

    com.google.protobuf.AbstractC4890h getTailInsertionContentItemIDBytes();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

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
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    boolean hasLocalizedShortTitle();

    boolean hasLocalizedTitle();

    boolean hasMaximumRating();

    boolean hasMinimumRating();

    boolean hasNumAvailableSkips();

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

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
