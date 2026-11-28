package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C4908q;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ItemIdentifierSet extends I implements ItemIdentifierSetOrBuilder {
    public static final int CLOUDID_FIELD_NUMBER = 5;
    public static final int CLOUDUNIVERSALLIBRARYID_FIELD_NUMBER = 7;
    public static final int CONTENTITEMID_FIELD_NUMBER = 2;
    public static final int DELEGATEINFOID_FIELD_NUMBER = 1;
    public static final int PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER = 8;
    public static final int PURCHASEHISTORYID_FIELD_NUMBER = 6;
    public static final int STOREADAMID_FIELD_NUMBER = 3;
    public static final int STORESUBSCRIPTIONADAMID_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private long cloudID_;
    private volatile Object cloudUniversalLibraryID_;
    private volatile Object contentItemID_;
    private long delegateInfoID_;
    private byte memoizedIsInitialized;
    private volatile Object playbackAuthorizationToken_;
    private long purchaseHistoryID_;
    private long storeAdamID_;
    private long storeSubscriptionAdamID_;
    private static final ItemIdentifierSet DEFAULT_INSTANCE = new ItemIdentifierSet();

    @Deprecated
    public static final InterfaceC4912s0<ItemIdentifierSet> PARSER = new AbstractC4880c<ItemIdentifierSet>() { // from class: com.apple.android.music.remoteclient.generated.ItemIdentifierSet.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public ItemIdentifierSet parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = ItemIdentifierSet.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC4892i, c4919x);
                return builderNewBuilder.buildPartial();
            } catch (K0 e10) {
                L lA = e10.a();
                lA.f55777a = builderNewBuilder.buildPartial();
                throw lA;
            } catch (L e11) {
                e11.f55777a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                L l = new L(e12);
                l.f55777a = builderNewBuilder.buildPartial();
                throw l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements ItemIdentifierSetOrBuilder {
        private int bitField0_;
        private long cloudID_;
        private Object cloudUniversalLibraryID_;
        private Object contentItemID_;
        private long delegateInfoID_;
        private Object playbackAuthorizationToken_;
        private long purchaseHistoryID_;
        private long storeAdamID_;
        private long storeSubscriptionAdamID_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(ItemIdentifierSet itemIdentifierSet) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                itemIdentifierSet.delegateInfoID_ = this.delegateInfoID_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                itemIdentifierSet.contentItemID_ = this.contentItemID_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                itemIdentifierSet.storeAdamID_ = this.storeAdamID_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                itemIdentifierSet.storeSubscriptionAdamID_ = this.storeSubscriptionAdamID_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                itemIdentifierSet.cloudID_ = this.cloudID_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                itemIdentifierSet.purchaseHistoryID_ = this.purchaseHistoryID_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                itemIdentifierSet.cloudUniversalLibraryID_ = this.cloudUniversalLibraryID_;
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                itemIdentifierSet.playbackAuthorizationToken_ = this.playbackAuthorizationToken_;
                i10 |= 128;
            }
            itemIdentifierSet.bitField0_ |= i10;
        }

        public static final C4908q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_ItemIdentifierSet_descriptor;
        }

        public Builder clearCloudID() {
            this.bitField0_ &= -17;
            this.cloudID_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearCloudUniversalLibraryID() {
            this.cloudUniversalLibraryID_ = ItemIdentifierSet.getDefaultInstance().getCloudUniversalLibraryID();
            this.bitField0_ &= -65;
            onChanged();
            return this;
        }

        public Builder clearContentItemID() {
            this.contentItemID_ = ItemIdentifierSet.getDefaultInstance().getContentItemID();
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearDelegateInfoID() {
            this.bitField0_ &= -2;
            this.delegateInfoID_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearPlaybackAuthorizationToken() {
            this.playbackAuthorizationToken_ = ItemIdentifierSet.getDefaultInstance().getPlaybackAuthorizationToken();
            this.bitField0_ &= -129;
            onChanged();
            return this;
        }

        public Builder clearPurchaseHistoryID() {
            this.bitField0_ &= -33;
            this.purchaseHistoryID_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearStoreAdamID() {
            this.bitField0_ &= -5;
            this.storeAdamID_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearStoreSubscriptionAdamID() {
            this.bitField0_ &= -9;
            this.storeSubscriptionAdamID_ = 0L;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public long getCloudID() {
            return this.cloudID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public String getCloudUniversalLibraryID() {
            Object obj = this.cloudUniversalLibraryID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.cloudUniversalLibraryID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public AbstractC4890h getCloudUniversalLibraryIDBytes() {
            Object obj = this.cloudUniversalLibraryID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.cloudUniversalLibraryID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public String getContentItemID() {
            Object obj = this.contentItemID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.contentItemID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public AbstractC4890h getContentItemIDBytes() {
            Object obj = this.contentItemID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.contentItemID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public long getDelegateInfoID() {
            return this.delegateInfoID_;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_ItemIdentifierSet_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public String getPlaybackAuthorizationToken() {
            Object obj = this.playbackAuthorizationToken_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.playbackAuthorizationToken_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public AbstractC4890h getPlaybackAuthorizationTokenBytes() {
            Object obj = this.playbackAuthorizationToken_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playbackAuthorizationToken_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public long getPurchaseHistoryID() {
            return this.purchaseHistoryID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public long getStoreAdamID() {
            return this.storeAdamID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public long getStoreSubscriptionAdamID() {
            return this.storeSubscriptionAdamID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public boolean hasCloudID() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public boolean hasCloudUniversalLibraryID() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public boolean hasContentItemID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public boolean hasDelegateInfoID() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public boolean hasPlaybackAuthorizationToken() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public boolean hasPurchaseHistoryID() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public boolean hasStoreAdamID() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public boolean hasStoreSubscriptionAdamID() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_ItemIdentifierSet_fieldAccessorTable;
            fVar.c(ItemIdentifierSet.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setCloudID(long j10) {
            this.cloudID_ = j10;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setCloudUniversalLibraryID(String str) {
            str.getClass();
            this.cloudUniversalLibraryID_ = str;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setCloudUniversalLibraryIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.cloudUniversalLibraryID_ = abstractC4890h;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setContentItemID(String str) {
            str.getClass();
            this.contentItemID_ = str;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setContentItemIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.contentItemID_ = abstractC4890h;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setDelegateInfoID(long j10) {
            this.delegateInfoID_ = j10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setPlaybackAuthorizationToken(String str) {
            str.getClass();
            this.playbackAuthorizationToken_ = str;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setPlaybackAuthorizationTokenBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.playbackAuthorizationToken_ = abstractC4890h;
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setPurchaseHistoryID(long j10) {
            this.purchaseHistoryID_ = j10;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setStoreAdamID(long j10) {
            this.storeAdamID_ = j10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setStoreSubscriptionAdamID(long j10) {
            this.storeSubscriptionAdamID_ = j10;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.contentItemID_ = "";
            this.cloudUniversalLibraryID_ = "";
            this.playbackAuthorizationToken_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public ItemIdentifierSet build() {
            ItemIdentifierSet itemIdentifierSetBuildPartial = buildPartial();
            if (itemIdentifierSetBuildPartial.isInitialized()) {
                return itemIdentifierSetBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) itemIdentifierSetBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public ItemIdentifierSet buildPartial() {
            ItemIdentifierSet itemIdentifierSet = new ItemIdentifierSet(this);
            if (this.bitField0_ != 0) {
                buildPartial0(itemIdentifierSet);
            }
            onBuilt();
            return itemIdentifierSet;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ItemIdentifierSet getDefaultInstanceForType() {
            return ItemIdentifierSet.getDefaultInstance();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder setField(C4908q.g gVar, Object obj) {
            return (Builder) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo31setRepeatedField(C4908q.g gVar, int i10, Object obj) {
            return (Builder) super.mo31setRepeatedField(gVar, i10, obj);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final Builder setUnknownFields(M0 m10) {
            return (Builder) super.setUnknownFields(m10);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo28clearOneof(C4908q.k kVar) {
            return (Builder) super.mo28clearOneof(kVar);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo30mergeUnknownFields(M0 m10) {
            return (Builder) super.mo30mergeUnknownFields(m10);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.delegateInfoID_ = 0L;
            this.contentItemID_ = "";
            this.storeAdamID_ = 0L;
            this.storeSubscriptionAdamID_ = 0L;
            this.cloudID_ = 0L;
            this.purchaseHistoryID_ = 0L;
            this.cloudUniversalLibraryID_ = "";
            this.playbackAuthorizationToken_ = "";
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.contentItemID_ = "";
            this.cloudUniversalLibraryID_ = "";
            this.playbackAuthorizationToken_ = "";
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof ItemIdentifierSet) {
                return mergeFrom((ItemIdentifierSet) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder mergeFrom(ItemIdentifierSet itemIdentifierSet) {
            if (itemIdentifierSet == ItemIdentifierSet.getDefaultInstance()) {
                return this;
            }
            if (itemIdentifierSet.hasDelegateInfoID()) {
                setDelegateInfoID(itemIdentifierSet.getDelegateInfoID());
            }
            if (itemIdentifierSet.hasContentItemID()) {
                this.contentItemID_ = itemIdentifierSet.contentItemID_;
                this.bitField0_ |= 2;
                onChanged();
            }
            if (itemIdentifierSet.hasStoreAdamID()) {
                setStoreAdamID(itemIdentifierSet.getStoreAdamID());
            }
            if (itemIdentifierSet.hasStoreSubscriptionAdamID()) {
                setStoreSubscriptionAdamID(itemIdentifierSet.getStoreSubscriptionAdamID());
            }
            if (itemIdentifierSet.hasCloudID()) {
                setCloudID(itemIdentifierSet.getCloudID());
            }
            if (itemIdentifierSet.hasPurchaseHistoryID()) {
                setPurchaseHistoryID(itemIdentifierSet.getPurchaseHistoryID());
            }
            if (itemIdentifierSet.hasCloudUniversalLibraryID()) {
                this.cloudUniversalLibraryID_ = itemIdentifierSet.cloudUniversalLibraryID_;
                this.bitField0_ |= 64;
                onChanged();
            }
            if (itemIdentifierSet.hasPlaybackAuthorizationToken()) {
                this.playbackAuthorizationToken_ = itemIdentifierSet.playbackAuthorizationToken_;
                this.bitField0_ |= 128;
                onChanged();
            }
            mo30mergeUnknownFields(itemIdentifierSet.getUnknownFields());
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public Builder mergeFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            c4919x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iF = abstractC4892i.F();
                        if (iF != 0) {
                            if (iF == 8) {
                                this.delegateInfoID_ = abstractC4892i.u();
                                this.bitField0_ |= 1;
                            } else if (iF == 18) {
                                this.contentItemID_ = abstractC4892i.m();
                                this.bitField0_ |= 2;
                            } else if (iF == 24) {
                                this.storeAdamID_ = abstractC4892i.u();
                                this.bitField0_ |= 4;
                            } else if (iF == 32) {
                                this.storeSubscriptionAdamID_ = abstractC4892i.u();
                                this.bitField0_ |= 8;
                            } else if (iF == 40) {
                                this.cloudID_ = abstractC4892i.u();
                                this.bitField0_ |= 16;
                            } else if (iF == 48) {
                                this.purchaseHistoryID_ = abstractC4892i.u();
                                this.bitField0_ |= 32;
                            } else if (iF == 58) {
                                this.cloudUniversalLibraryID_ = abstractC4892i.m();
                                this.bitField0_ |= 64;
                            } else if (iF != 66) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.playbackAuthorizationToken_ = abstractC4892i.m();
                                this.bitField0_ |= 128;
                            }
                        }
                        z10 = true;
                    } catch (L e10) {
                        throw e10.i();
                    }
                } catch (Throwable th2) {
                    onChanged();
                    throw th2;
                }
            }
            onChanged();
            return this;
        }
    }

    public /* synthetic */ ItemIdentifierSet(Builder builder) {
        this((I.b<?>) builder);
    }

    public static ItemIdentifierSet getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_ItemIdentifierSet_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ItemIdentifierSet parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ItemIdentifierSet) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ItemIdentifierSet parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<ItemIdentifierSet> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemIdentifierSet)) {
            return super.equals(obj);
        }
        ItemIdentifierSet itemIdentifierSet = (ItemIdentifierSet) obj;
        if (hasDelegateInfoID() != itemIdentifierSet.hasDelegateInfoID()) {
            return false;
        }
        if ((hasDelegateInfoID() && getDelegateInfoID() != itemIdentifierSet.getDelegateInfoID()) || hasContentItemID() != itemIdentifierSet.hasContentItemID()) {
            return false;
        }
        if ((hasContentItemID() && !getContentItemID().equals(itemIdentifierSet.getContentItemID())) || hasStoreAdamID() != itemIdentifierSet.hasStoreAdamID()) {
            return false;
        }
        if ((hasStoreAdamID() && getStoreAdamID() != itemIdentifierSet.getStoreAdamID()) || hasStoreSubscriptionAdamID() != itemIdentifierSet.hasStoreSubscriptionAdamID()) {
            return false;
        }
        if ((hasStoreSubscriptionAdamID() && getStoreSubscriptionAdamID() != itemIdentifierSet.getStoreSubscriptionAdamID()) || hasCloudID() != itemIdentifierSet.hasCloudID()) {
            return false;
        }
        if ((hasCloudID() && getCloudID() != itemIdentifierSet.getCloudID()) || hasPurchaseHistoryID() != itemIdentifierSet.hasPurchaseHistoryID()) {
            return false;
        }
        if ((hasPurchaseHistoryID() && getPurchaseHistoryID() != itemIdentifierSet.getPurchaseHistoryID()) || hasCloudUniversalLibraryID() != itemIdentifierSet.hasCloudUniversalLibraryID()) {
            return false;
        }
        if ((!hasCloudUniversalLibraryID() || getCloudUniversalLibraryID().equals(itemIdentifierSet.getCloudUniversalLibraryID())) && hasPlaybackAuthorizationToken() == itemIdentifierSet.hasPlaybackAuthorizationToken()) {
            return (!hasPlaybackAuthorizationToken() || getPlaybackAuthorizationToken().equals(itemIdentifierSet.getPlaybackAuthorizationToken())) && getUnknownFields().equals(itemIdentifierSet.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public long getCloudID() {
        return this.cloudID_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public String getCloudUniversalLibraryID() {
        Object obj = this.cloudUniversalLibraryID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.cloudUniversalLibraryID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public AbstractC4890h getCloudUniversalLibraryIDBytes() {
        Object obj = this.cloudUniversalLibraryID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.cloudUniversalLibraryID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public String getContentItemID() {
        Object obj = this.contentItemID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.contentItemID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public AbstractC4890h getContentItemIDBytes() {
        Object obj = this.contentItemID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.contentItemID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public long getDelegateInfoID() {
        return this.delegateInfoID_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<ItemIdentifierSet> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public String getPlaybackAuthorizationToken() {
        Object obj = this.playbackAuthorizationToken_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.playbackAuthorizationToken_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public AbstractC4890h getPlaybackAuthorizationTokenBytes() {
        Object obj = this.playbackAuthorizationToken_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.playbackAuthorizationToken_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public long getPurchaseHistoryID() {
        return this.purchaseHistoryID_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM = (this.bitField0_ & 1) != 0 ? AbstractC4896k.m(1, this.delegateInfoID_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM += I.computeStringSize(2, this.contentItemID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM += AbstractC4896k.m(3, this.storeAdamID_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM += AbstractC4896k.m(4, this.storeSubscriptionAdamID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM += AbstractC4896k.m(5, this.cloudID_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM += AbstractC4896k.m(6, this.purchaseHistoryID_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iM += I.computeStringSize(7, this.cloudUniversalLibraryID_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iM += I.computeStringSize(8, this.playbackAuthorizationToken_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public long getStoreAdamID() {
        return this.storeAdamID_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public long getStoreSubscriptionAdamID() {
        return this.storeSubscriptionAdamID_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public boolean hasCloudID() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public boolean hasCloudUniversalLibraryID() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public boolean hasContentItemID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public boolean hasDelegateInfoID() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public boolean hasPlaybackAuthorizationToken() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public boolean hasPurchaseHistoryID() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public boolean hasStoreAdamID() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public boolean hasStoreSubscriptionAdamID() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasDelegateInfoID()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + K.c(getDelegateInfoID());
        }
        if (hasContentItemID()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getContentItemID().hashCode();
        }
        if (hasStoreAdamID()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + K.c(getStoreAdamID());
        }
        if (hasStoreSubscriptionAdamID()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + K.c(getStoreSubscriptionAdamID());
        }
        if (hasCloudID()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + K.c(getCloudID());
        }
        if (hasPurchaseHistoryID()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + K.c(getPurchaseHistoryID());
        }
        if (hasCloudUniversalLibraryID()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + getCloudUniversalLibraryID().hashCode();
        }
        if (hasPlaybackAuthorizationToken()) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getPlaybackAuthorizationToken().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_ItemIdentifierSet_fieldAccessorTable;
        fVar.c(ItemIdentifierSet.class, Builder.class);
        return fVar;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
        byte b10 = this.memoizedIsInitialized;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.memoizedIsInitialized = (byte) 1;
        return true;
    }

    @Override // com.google.protobuf.I
    public Object newInstance(I.g gVar) {
        return new ItemIdentifierSet();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.T(1, this.delegateInfoID_);
        }
        if ((this.bitField0_ & 2) != 0) {
            I.writeString(abstractC4896k, 2, this.contentItemID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.T(3, this.storeAdamID_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.T(4, this.storeSubscriptionAdamID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.T(5, this.cloudID_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC4896k.T(6, this.purchaseHistoryID_);
        }
        if ((this.bitField0_ & 64) != 0) {
            I.writeString(abstractC4896k, 7, this.cloudUniversalLibraryID_);
        }
        if ((this.bitField0_ & 128) != 0) {
            I.writeString(abstractC4896k, 8, this.playbackAuthorizationToken_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private ItemIdentifierSet(I.b<?> bVar) {
        super(bVar);
        this.delegateInfoID_ = 0L;
        this.contentItemID_ = "";
        this.storeAdamID_ = 0L;
        this.storeSubscriptionAdamID_ = 0L;
        this.cloudID_ = 0L;
        this.purchaseHistoryID_ = 0L;
        this.cloudUniversalLibraryID_ = "";
        this.playbackAuthorizationToken_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ItemIdentifierSet itemIdentifierSet) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(itemIdentifierSet);
    }

    public static ItemIdentifierSet parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static ItemIdentifierSet parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (ItemIdentifierSet) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static ItemIdentifierSet parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ItemIdentifierSet getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ItemIdentifierSet parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ItemIdentifierSet parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ItemIdentifierSet parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static ItemIdentifierSet parseFrom(InputStream inputStream) throws IOException {
        return (ItemIdentifierSet) I.parseWithIOException(PARSER, inputStream);
    }

    public static ItemIdentifierSet parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (ItemIdentifierSet) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static ItemIdentifierSet parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (ItemIdentifierSet) I.parseWithIOException(PARSER, abstractC4892i);
    }

    private ItemIdentifierSet() {
        this.delegateInfoID_ = 0L;
        this.contentItemID_ = "";
        this.storeAdamID_ = 0L;
        this.storeSubscriptionAdamID_ = 0L;
        this.cloudID_ = 0L;
        this.purchaseHistoryID_ = 0L;
        this.cloudUniversalLibraryID_ = "";
        this.playbackAuthorizationToken_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.contentItemID_ = "";
        this.cloudUniversalLibraryID_ = "";
        this.playbackAuthorizationToken_ = "";
    }

    public static ItemIdentifierSet parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (ItemIdentifierSet) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
