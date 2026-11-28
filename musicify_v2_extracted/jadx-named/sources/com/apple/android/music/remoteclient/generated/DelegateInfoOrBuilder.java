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
public interface DelegateInfoOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    DelegateInfo.AccountCapabilities getAccountCapabilities(int i10);

    int getAccountCapabilitiesCount();

    List<DelegateInfo.AccountCapabilities> getAccountCapabilitiesList();

    long getAccountID();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    long getDelegateInfoID();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    String getDeviceGUID();

    AbstractC17989h getDeviceGUIDBytes();

    String getDeviceName();

    AbstractC17989h getDeviceNameBytes();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    boolean getPrivateListeningEnabled();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    String getRequestUserAgent();

    AbstractC17989h getRequestUserAgentBytes();

    DelegateInfo.SystemReleaseType getSystemReleaseType();

    String getTimeZoneName();

    AbstractC17989h getTimeZoneNameBytes();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    String getUuid();

    AbstractC17989h getUuidBytes();

    boolean hasAccountID();

    boolean hasDelegateInfoID();

    boolean hasDeviceGUID();

    boolean hasDeviceName();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasPrivateListeningEnabled();

    boolean hasRequestUserAgent();

    boolean hasSystemReleaseType();

    boolean hasTimeZoneName();

    boolean hasUuid();

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
