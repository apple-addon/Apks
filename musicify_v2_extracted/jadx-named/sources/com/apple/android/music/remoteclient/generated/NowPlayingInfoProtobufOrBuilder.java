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
public interface NowPlayingInfoProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    String getAlbum();

    AbstractC17989h getAlbumBytes();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    String getArtist();

    AbstractC17989h getArtistBytes();

    AbstractC17989h getArtworkDataDigest();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    double getDuration();

    double getElapsedTime();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    boolean getIsAdvertisement();

    boolean getIsAlwaysLive();

    boolean getIsExplicitTrack();

    boolean getIsMusicApp();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    float getPlaybackRate();

    String getRadioStationHash();

    AbstractC17989h getRadioStationHashBytes();

    long getRadioStationIdentifier();

    String getRadioStationName();

    AbstractC17989h getRadioStationNameBytes();

    RepeatModeProtobuf getRepeatMode();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    ShuffleModeProtobuf getShuffleMode();

    double getTimestamp();

    String getTitle();

    AbstractC17989h getTitleBytes();

    long getUniqueIdentifier();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    boolean hasAlbum();

    boolean hasArtist();

    boolean hasArtworkDataDigest();

    boolean hasDuration();

    boolean hasElapsedTime();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasIsAdvertisement();

    boolean hasIsAlwaysLive();

    boolean hasIsExplicitTrack();

    boolean hasIsMusicApp();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasPlaybackRate();

    boolean hasRadioStationHash();

    boolean hasRadioStationIdentifier();

    boolean hasRadioStationName();

    boolean hasRepeatMode();

    boolean hasShuffleMode();

    boolean hasTimestamp();

    boolean hasTitle();

    boolean hasUniqueIdentifier();

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
