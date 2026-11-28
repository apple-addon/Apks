package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface NowPlayingInfoProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    java.lang.String getAlbum();

    com.google.protobuf.AbstractC4890h getAlbumBytes();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    java.lang.String getArtist();

    com.google.protobuf.AbstractC4890h getArtistBytes();

    com.google.protobuf.AbstractC4890h getArtworkDataDigest();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    double getDuration();

    double getElapsedTime();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    /* synthetic */ java.lang.String getInitializationErrorString();

    boolean getIsAdvertisement();

    boolean getIsAlwaysLive();

    boolean getIsExplicitTrack();

    boolean getIsMusicApp();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    float getPlaybackRate();

    java.lang.String getRadioStationHash();

    com.google.protobuf.AbstractC4890h getRadioStationHashBytes();

    long getRadioStationIdentifier();

    java.lang.String getRadioStationName();

    com.google.protobuf.AbstractC4890h getRadioStationNameBytes();

    com.apple.android.music.remoteclient.generated.RepeatModeProtobuf getRepeatMode();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    com.apple.android.music.remoteclient.generated.ShuffleModeProtobuf getShuffleMode();

    double getTimestamp();

    java.lang.String getTitle();

    com.google.protobuf.AbstractC4890h getTitleBytes();

    long getUniqueIdentifier();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    boolean hasAlbum();

    boolean hasArtist();

    boolean hasArtworkDataDigest();

    boolean hasDuration();

    boolean hasElapsedTime();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    boolean hasIsAdvertisement();

    boolean hasIsAlwaysLive();

    boolean hasIsExplicitTrack();

    boolean hasIsMusicApp();

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasPlaybackRate();

    boolean hasRadioStationHash();

    boolean hasRadioStationIdentifier();

    boolean hasRadioStationName();

    boolean hasRepeatMode();

    boolean hasShuffleMode();

    boolean hasTimestamp();

    boolean hasTitle();

    boolean hasUniqueIdentifier();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
