package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface NowPlayingClientProtobufOrBuilder extends com.google.protobuf.InterfaceC4895j0 {
    /* synthetic */ java.util.List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.util.Map getAllFields();

    java.lang.String getBundleIdentifier();

    com.google.protobuf.AbstractC4890h getBundleIdentifierBytes();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.C4908q.b getDescriptorForType();

    java.lang.String getDisplayName();

    com.google.protobuf.AbstractC4890h getDisplayNameBytes();

    java.lang.String getExtendedBundleIdentifierHierarchy(int r1);

    com.google.protobuf.AbstractC4890h getExtendedBundleIdentifierHierarchyBytes(int r1);

    int getExtendedBundleIdentifierHierarchyCount();

    java.util.List<java.lang.String> getExtendedBundleIdentifierHierarchyList();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ java.lang.Object getField(com.google.protobuf.C4908q.g r1);

    java.lang.String getIconURL();

    com.google.protobuf.AbstractC4890h getIconURLBytes();

    /* synthetic */ java.lang.String getInitializationErrorString();

    boolean getIsEmptyDeprecated();

    com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility getNowPlayingVisibility();

    /* synthetic */ com.google.protobuf.C4908q.g getOneofFieldDescriptor(com.google.protobuf.C4908q.k r1);

    java.lang.String getParentApplicationBundleIdentifier();

    com.google.protobuf.AbstractC4890h getParentApplicationBundleIdentifierBytes();

    int getProcessIdentifier();

    int getProcessUserIdentifier();

    /* synthetic */ java.lang.Object getRepeatedField(com.google.protobuf.C4908q.g r1, int r2);

    /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.C4908q.g r1);

    com.apple.android.music.remoteclient.generated.ColorProtobuf getTintColor();

    com.apple.android.music.remoteclient.generated.ColorProtobufOrBuilder getTintColorOrBuilder();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ com.google.protobuf.M0 getUnknownFields();

    boolean hasBundleIdentifier();

    boolean hasDisplayName();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(com.google.protobuf.C4908q.g r1);

    boolean hasIconURL();

    boolean hasIsEmptyDeprecated();

    boolean hasNowPlayingVisibility();

    /* synthetic */ boolean hasOneof(com.google.protobuf.C4908q.k r1);

    boolean hasParentApplicationBundleIdentifier();

    boolean hasProcessIdentifier();

    boolean hasProcessUserIdentifier();

    boolean hasTintColor();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
