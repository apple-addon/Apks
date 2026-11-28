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
public interface ItemIdentifierSetOrBuilder extends InterfaceC4895j0 {
    /* synthetic */ List findInitializationErrors();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Map getAllFields();

    long getCloudID();

    String getCloudUniversalLibraryID();

    AbstractC4890h getCloudUniversalLibraryIDBytes();

    String getContentItemID();

    AbstractC4890h getContentItemIDBytes();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

    long getDelegateInfoID();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ C4908q.b getDescriptorForType();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ Object getField(C4908q.g gVar);

    /* synthetic */ String getInitializationErrorString();

    /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

    String getPlaybackAuthorizationToken();

    AbstractC4890h getPlaybackAuthorizationTokenBytes();

    long getPurchaseHistoryID();

    /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

    /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

    long getStoreAdamID();

    long getStoreSubscriptionAdamID();

    @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ M0 getUnknownFields();

    boolean hasCloudID();

    boolean hasCloudUniversalLibraryID();

    boolean hasContentItemID();

    boolean hasDelegateInfoID();

    @Override // com.google.protobuf.InterfaceC4895j0
    /* synthetic */ boolean hasField(C4908q.g gVar);

    /* synthetic */ boolean hasOneof(C4908q.k kVar);

    boolean hasPlaybackAuthorizationToken();

    boolean hasPurchaseHistoryID();

    boolean hasStoreAdamID();

    boolean hasStoreSubscriptionAdamID();

    @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    /* synthetic */ boolean isInitialized();
}
