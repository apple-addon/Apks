package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ItemIdentifierSet extends AbstractC17945I implements ItemIdentifierSetOrBuilder {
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
    public static final InterfaceC18012s0<ItemIdentifierSet> PARSER = new AbstractC17979c<ItemIdentifierSet>() { // from class: com.apple.android.music.remoteclient.generated.ItemIdentifierSet.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public ItemIdentifierSet parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = ItemIdentifierSet.newBuilder();
            try {
                builderNewBuilder.mergeFrom(abstractC17991i, c18021x);
                return builderNewBuilder.buildPartial();
            } catch (C17950K0 e10) {
                C17951L c17951lM23282a = e10.m23282a();
                c17951lM23282a.f57255a = builderNewBuilder.buildPartial();
                throw c17951lM23282a;
            } catch (C17951L e11) {
                e11.f57255a = builderNewBuilder.buildPartial();
                throw e11;
            } catch (IOException e12) {
                C17951L c17951l = new C17951L(e12);
                c17951l.f57255a = builderNewBuilder.buildPartial();
                throw c17951l;
            }
        }
    };

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends AbstractC17945I.b<Builder> implements ItemIdentifierSetOrBuilder {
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

        public static final C18007q.b getDescriptor() {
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
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.cloudUniversalLibraryID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public AbstractC17989h getCloudUniversalLibraryIDBytes() {
            Object obj = this.cloudUniversalLibraryID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.cloudUniversalLibraryID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public String getContentItemID() {
            Object obj = this.contentItemID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.contentItemID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public AbstractC17989h getContentItemIDBytes() {
            Object obj = this.contentItemID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.contentItemID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public long getDelegateInfoID() {
            return this.delegateInfoID_;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_ItemIdentifierSet_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public String getPlaybackAuthorizationToken() {
            Object obj = this.playbackAuthorizationToken_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.playbackAuthorizationToken_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
        public AbstractC17989h getPlaybackAuthorizationTokenBytes() {
            Object obj = this.playbackAuthorizationToken_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.playbackAuthorizationToken_ = hVarM23436g;
            return hVarM23436g;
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = PlaybackQueueProto.f49678x3047febe;
            fVar.m23256c(ItemIdentifierSet.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public Builder setCloudUniversalLibraryIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.cloudUniversalLibraryID_ = abstractC17989h;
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

        public Builder setContentItemIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.contentItemID_ = abstractC17989h;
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

        public Builder setPlaybackAuthorizationTokenBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.playbackAuthorizationToken_ = abstractC17989h;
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

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.contentItemID_ = "";
            this.cloudUniversalLibraryID_ = "";
            this.playbackAuthorizationToken_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ItemIdentifierSet build() {
            ItemIdentifierSet itemIdentifierSetBuildPartial = buildPartial();
            if (itemIdentifierSetBuildPartial.isInitialized()) {
                return itemIdentifierSetBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) itemIdentifierSetBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ItemIdentifierSet buildPartial() {
            ItemIdentifierSet itemIdentifierSet = new ItemIdentifierSet(this);
            if (this.bitField0_ != 0) {
                buildPartial0(itemIdentifierSet);
            }
            onBuilt();
            return itemIdentifierSet;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ItemIdentifierSet getDefaultInstanceForType() {
            return ItemIdentifierSet.getDefaultInstance();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder setField(C18007q.g gVar, Object obj) {
            return (Builder) super.setField(gVar, obj);
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public Builder mo32336setRepeatedField(C18007q.g gVar, int i10, Object obj) {
            return (Builder) super.mo32336setRepeatedField(gVar, i10, obj);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public final Builder setUnknownFields(C17954M0 c17954m0) {
            return (Builder) super.setUnknownFields(c17954m0);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clearOneof */
        public Builder mo32333clearOneof(C18007q.k kVar) {
            return (Builder) super.mo32333clearOneof(kVar);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public final Builder mo32335mergeUnknownFields(C17954M0 c17954m0) {
            return (Builder) super.mo32335mergeUnknownFields(c17954m0);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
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

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.contentItemID_ = "";
            this.cloudUniversalLibraryID_ = "";
            this.playbackAuthorizationToken_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof ItemIdentifierSet) {
                return mergeFrom((ItemIdentifierSet) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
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
            mo32335mergeUnknownFields(itemIdentifierSet.getUnknownFields());
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a, com.google.protobuf.InterfaceC17988g0.a
        public Builder mergeFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            c18021x.getClass();
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iMo23461F = abstractC17991i.mo23461F();
                        if (iMo23461F != 0) {
                            if (iMo23461F == 8) {
                                this.delegateInfoID_ = abstractC17991i.mo23481u();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 18) {
                                this.contentItemID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F == 24) {
                                this.storeAdamID_ = abstractC17991i.mo23481u();
                                this.bitField0_ |= 4;
                            } else if (iMo23461F == 32) {
                                this.storeSubscriptionAdamID_ = abstractC17991i.mo23481u();
                                this.bitField0_ |= 8;
                            } else if (iMo23461F == 40) {
                                this.cloudID_ = abstractC17991i.mo23481u();
                                this.bitField0_ |= 16;
                            } else if (iMo23461F == 48) {
                                this.purchaseHistoryID_ = abstractC17991i.mo23481u();
                                this.bitField0_ |= 32;
                            } else if (iMo23461F == 58) {
                                this.cloudUniversalLibraryID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 64;
                            } else if (iMo23461F != 66) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.playbackAuthorizationToken_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 128;
                            }
                        }
                        z10 = true;
                    } catch (C17951L e10) {
                        throw e10.m23291i();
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
        this((AbstractC17945I.b<?>) builder);
    }

    public static ItemIdentifierSet getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_ItemIdentifierSet_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ItemIdentifierSet parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ItemIdentifierSet) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ItemIdentifierSet parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<ItemIdentifierSet> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.cloudUniversalLibraryID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public AbstractC17989h getCloudUniversalLibraryIDBytes() {
        Object obj = this.cloudUniversalLibraryID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.cloudUniversalLibraryID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public String getContentItemID() {
        Object obj = this.contentItemID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.contentItemID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public AbstractC17989h getContentItemIDBytes() {
        Object obj = this.contentItemID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.contentItemID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public long getDelegateInfoID() {
        return this.delegateInfoID_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<ItemIdentifierSet> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public String getPlaybackAuthorizationToken() {
        Object obj = this.playbackAuthorizationToken_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.playbackAuthorizationToken_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public AbstractC17989h getPlaybackAuthorizationTokenBytes() {
        Object obj = this.playbackAuthorizationToken_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.playbackAuthorizationToken_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ItemIdentifierSetOrBuilder
    public long getPurchaseHistoryID() {
        return this.purchaseHistoryID_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23570m = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23570m(1, this.delegateInfoID_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(2, this.contentItemID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23570m += AbstractC17995k.m23570m(3, this.storeAdamID_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23570m += AbstractC17995k.m23570m(4, this.storeSubscriptionAdamID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23570m += AbstractC17995k.m23570m(5, this.cloudID_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM23570m += AbstractC17995k.m23570m(6, this.purchaseHistoryID_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(7, this.cloudUniversalLibraryID_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(8, this.playbackAuthorizationToken_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23570m;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasDelegateInfoID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + C17949K.m23278c(getDelegateInfoID());
        }
        if (hasContentItemID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getContentItemID().hashCode();
        }
        if (hasStoreAdamID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + C17949K.m23278c(getStoreAdamID());
        }
        if (hasStoreSubscriptionAdamID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + C17949K.m23278c(getStoreSubscriptionAdamID());
        }
        if (hasCloudID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + C17949K.m23278c(getCloudID());
        }
        if (hasPurchaseHistoryID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + C17949K.m23278c(getPurchaseHistoryID());
        }
        if (hasCloudUniversalLibraryID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + getCloudUniversalLibraryID().hashCode();
        }
        if (hasPlaybackAuthorizationToken()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getPlaybackAuthorizationToken().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = PlaybackQueueProto.f49678x3047febe;
        fVar.m23256c(ItemIdentifierSet.class, Builder.class);
        return fVar;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

    @Override // com.google.protobuf.AbstractC17945I
    public Object newInstance(AbstractC17945I.g gVar) {
        return new ItemIdentifierSet();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23598T(1, this.delegateInfoID_);
        }
        if ((this.bitField0_ & 2) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 2, this.contentItemID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23598T(3, this.storeAdamID_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23598T(4, this.storeSubscriptionAdamID_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23598T(5, this.cloudID_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC17995k.mo23598T(6, this.purchaseHistoryID_);
        }
        if ((this.bitField0_ & 64) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 7, this.cloudUniversalLibraryID_);
        }
        if ((this.bitField0_ & 128) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 8, this.playbackAuthorizationToken_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private ItemIdentifierSet(AbstractC17945I.b<?> bVar) {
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

    public static ItemIdentifierSet parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static ItemIdentifierSet parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ItemIdentifierSet) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static ItemIdentifierSet parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ItemIdentifierSet getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ItemIdentifierSet parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ItemIdentifierSet parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ItemIdentifierSet parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static ItemIdentifierSet parseFrom(InputStream inputStream) throws IOException {
        return (ItemIdentifierSet) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static ItemIdentifierSet parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ItemIdentifierSet) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static ItemIdentifierSet parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (ItemIdentifierSet) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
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

    public static ItemIdentifierSet parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (ItemIdentifierSet) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
