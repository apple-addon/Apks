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
public interface NowPlayingInfoProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    String getAlbum();

    AbstractC4890h getAlbumBytes();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    String getArtist();

    AbstractC4890h getArtistBytes();

    AbstractC4890h getArtworkDataDigest();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    double getDuration();

    double getElapsedTime();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    boolean getIsAdvertisement();

    boolean getIsAlwaysLive();

    boolean getIsExplicitTrack();

    boolean getIsMusicApp();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    float getPlaybackRate();

    String getRadioStationHash();

    AbstractC4890h getRadioStationHashBytes();

    long getRadioStationIdentifier();

    String getRadioStationName();

    AbstractC4890h getRadioStationNameBytes();

    RepeatModeProtobuf getRepeatMode();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    ShuffleModeProtobuf getShuffleMode();

    double getTimestamp();

    String getTitle();

    AbstractC4890h getTitleBytes();

    long getUniqueIdentifier();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    boolean hasAlbum();

    boolean hasArtist();

    boolean hasArtworkDataDigest();

    boolean hasDuration();

    boolean hasElapsedTime();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasIsAdvertisement();

    boolean hasIsAlwaysLive();

    boolean hasIsExplicitTrack();

    boolean hasIsMusicApp();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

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
