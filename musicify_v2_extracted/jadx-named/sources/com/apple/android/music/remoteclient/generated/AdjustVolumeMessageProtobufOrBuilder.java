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
public interface AdjustVolumeMessageProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    AdjustVolumeMessageProtobuf.VolumeAdjustment getAdjustment();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    /* synthetic */ C18007q.b getDescriptorForType();

    RequestDetailsProtobuf getDetails();

    RequestDetailsProtobufOrBuilder getDetailsOrBuilder();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    String getOutputDeviceUID();

    AbstractC17989h getOutputDeviceUIDBytes();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    /* synthetic */ C17954M0 getUnknownFields();

    boolean hasAdjustment();

    boolean hasDetails();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasOutputDeviceUID();

    /* synthetic */ boolean isInitialized();
}
