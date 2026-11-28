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
public interface NowPlayingClientProtobufOrBuilder extends InterfaceC17994j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Map getAllFields();

    String getBundleIdentifier();

    AbstractC17989h getBundleIdentifierBytes();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C18007q.b getDescriptorForType();

    String getDisplayName();

    AbstractC17989h getDisplayNameBytes();

    String getExtendedBundleIdentifierHierarchy(int i10);

    AbstractC17989h getExtendedBundleIdentifierHierarchyBytes(int i10);

    int getExtendedBundleIdentifierHierarchyCount();

    List<String> getExtendedBundleIdentifierHierarchyList();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ Object getField(C18007q.g gVar);

    String getIconURL();

    AbstractC17989h getIconURLBytes();

    /* synthetic */ String getInitializationErrorString();

    boolean getIsEmptyDeprecated();

    NowPlayingClientVisibility getNowPlayingVisibility();

    /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

    String getParentApplicationBundleIdentifier();

    AbstractC17989h getParentApplicationBundleIdentifierBytes();

    int getProcessIdentifier();

    int getProcessUserIdentifier();

    /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

    ColorProtobuf getTintColor();

    ColorProtobufOrBuilder getTintColorOrBuilder();

    @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C17954M0 getUnknownFields();

    boolean hasBundleIdentifier();

    boolean hasDisplayName();

    @Override // com.google.protobuf.InterfaceC17994j0
    /* synthetic */ boolean hasField(C18007q.g gVar);

    boolean hasIconURL();

    boolean hasIsEmptyDeprecated();

    boolean hasNowPlayingVisibility();

    /* synthetic */ boolean hasOneof(C18007q.k kVar);

    boolean hasParentApplicationBundleIdentifier();

    boolean hasProcessIdentifier();

    boolean hasProcessUserIdentifier();

    boolean hasTintColor();

    @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
