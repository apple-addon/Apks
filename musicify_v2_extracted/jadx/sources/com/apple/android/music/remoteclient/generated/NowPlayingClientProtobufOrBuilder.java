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
public interface NowPlayingClientProtobufOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    String getBundleIdentifier();

    AbstractC4890h getBundleIdentifierBytes();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    String getDisplayName();

    AbstractC4890h getDisplayNameBytes();

    String getExtendedBundleIdentifierHierarchy(int i10);

    AbstractC4890h getExtendedBundleIdentifierHierarchyBytes(int i10);

    int getExtendedBundleIdentifierHierarchyCount();

    List<String> getExtendedBundleIdentifierHierarchyList();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    String getIconURL();

    AbstractC4890h getIconURLBytes();

    /* synthetic */ String getInitializationErrorString();

    boolean getIsEmptyDeprecated();

    NowPlayingClientVisibility getNowPlayingVisibility();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    String getParentApplicationBundleIdentifier();

    AbstractC4890h getParentApplicationBundleIdentifierBytes();

    int getProcessIdentifier();

    int getProcessUserIdentifier();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    ColorProtobuf getTintColor();

    ColorProtobufOrBuilder getTintColorOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    boolean hasBundleIdentifier();

    boolean hasDisplayName();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    boolean hasIconURL();

    boolean hasIsEmptyDeprecated();

    boolean hasNowPlayingVisibility();

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasParentApplicationBundleIdentifier();

    boolean hasProcessIdentifier();

    boolean hasProcessUserIdentifier();

    boolean hasTintColor();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
