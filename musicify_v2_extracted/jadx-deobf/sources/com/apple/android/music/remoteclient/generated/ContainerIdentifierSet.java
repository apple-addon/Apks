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
public final class ContainerIdentifierSet extends AbstractC17945I implements ContainerIdentifierSetOrBuilder {
    public static final int CLOUDCOLLECTIONID_FIELD_NUMBER = 6;
    public static final int CLOUDID_FIELD_NUMBER = 5;
    public static final int CLOUDUNIVERSALLIBRARYID_FIELD_NUMBER = 8;
    public static final int DELEGATEINFOID_FIELD_NUMBER = 1;
    public static final int PLAYBACKAUTHORIZATIONTOKEN_FIELD_NUMBER = 9;
    public static final int RADIOSTATIONID_FIELD_NUMBER = 7;
    public static final int STOREADAMID_FIELD_NUMBER = 2;
    public static final int STOREPLAYLISTGLOBALID_FIELD_NUMBER = 3;
    public static final int STOREPLAYLISTVERSIONHASH_FIELD_NUMBER = 4;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private volatile Object cloudCollectionID_;
    private long cloudID_;
    private volatile Object cloudUniversalLibraryID_;
    private long delegateInfoID_;
    private byte memoizedIsInitialized;
    private volatile Object playbackAuthorizationToken_;
    private volatile Object radioStationID_;
    private long storeAdamID_;
    private volatile Object storePlaylistGlobalID_;
    private volatile Object storePlaylistVersionHash_;
    private static final ContainerIdentifierSet DEFAULT_INSTANCE = new ContainerIdentifierSet();

    @Deprecated
    public static final InterfaceC18012s0<ContainerIdentifierSet> PARSER = new AbstractC17979c<ContainerIdentifierSet>() { // from class: com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public ContainerIdentifierSet parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = ContainerIdentifierSet.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements ContainerIdentifierSetOrBuilder {
        private int bitField0_;
        private Object cloudCollectionID_;
        private long cloudID_;
        private Object cloudUniversalLibraryID_;
        private long delegateInfoID_;
        private Object playbackAuthorizationToken_;
        private Object radioStationID_;
        private long storeAdamID_;
        private Object storePlaylistGlobalID_;
        private Object storePlaylistVersionHash_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(ContainerIdentifierSet containerIdentifierSet) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                containerIdentifierSet.delegateInfoID_ = this.delegateInfoID_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                containerIdentifierSet.storeAdamID_ = this.storeAdamID_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                containerIdentifierSet.storePlaylistGlobalID_ = this.storePlaylistGlobalID_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                containerIdentifierSet.storePlaylistVersionHash_ = this.storePlaylistVersionHash_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                containerIdentifierSet.cloudID_ = this.cloudID_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                containerIdentifierSet.cloudCollectionID_ = this.cloudCollectionID_;
                i10 |= 32;
            }
            if ((i11 & 64) != 0) {
                containerIdentifierSet.radioStationID_ = this.radioStationID_;
                i10 |= 64;
            }
            if ((i11 & 128) != 0) {
                containerIdentifierSet.cloudUniversalLibraryID_ = this.cloudUniversalLibraryID_;
                i10 |= 128;
            }
            if ((i11 & 256) != 0) {
                containerIdentifierSet.playbackAuthorizationToken_ = this.playbackAuthorizationToken_;
                i10 |= 256;
            }
            containerIdentifierSet.bitField0_ |= i10;
        }

        public static final C18007q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor;
        }

        public Builder clearCloudCollectionID() {
            this.cloudCollectionID_ = ContainerIdentifierSet.getDefaultInstance().getCloudCollectionID();
            this.bitField0_ &= -33;
            onChanged();
            return this;
        }

        public Builder clearCloudID() {
            this.bitField0_ &= -17;
            this.cloudID_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearCloudUniversalLibraryID() {
            this.cloudUniversalLibraryID_ = ContainerIdentifierSet.getDefaultInstance().getCloudUniversalLibraryID();
            this.bitField0_ &= -129;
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
            this.playbackAuthorizationToken_ = ContainerIdentifierSet.getDefaultInstance().getPlaybackAuthorizationToken();
            this.bitField0_ &= -257;
            onChanged();
            return this;
        }

        public Builder clearRadioStationID() {
            this.radioStationID_ = ContainerIdentifierSet.getDefaultInstance().getRadioStationID();
            this.bitField0_ &= -65;
            onChanged();
            return this;
        }

        public Builder clearStoreAdamID() {
            this.bitField0_ &= -3;
            this.storeAdamID_ = 0L;
            onChanged();
            return this;
        }

        public Builder clearStorePlaylistGlobalID() {
            this.storePlaylistGlobalID_ = ContainerIdentifierSet.getDefaultInstance().getStorePlaylistGlobalID();
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearStorePlaylistVersionHash() {
            this.storePlaylistVersionHash_ = ContainerIdentifierSet.getDefaultInstance().getStorePlaylistVersionHash();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public String getCloudCollectionID() {
            Object obj = this.cloudCollectionID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.cloudCollectionID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public AbstractC17989h getCloudCollectionIDBytes() {
            Object obj = this.cloudCollectionID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.cloudCollectionID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public long getCloudID() {
            return this.cloudID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public AbstractC17989h getCloudUniversalLibraryIDBytes() {
            Object obj = this.cloudUniversalLibraryID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.cloudUniversalLibraryID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public long getDelegateInfoID() {
            return this.delegateInfoID_;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public AbstractC17989h getPlaybackAuthorizationTokenBytes() {
            Object obj = this.playbackAuthorizationToken_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.playbackAuthorizationToken_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public String getRadioStationID() {
            Object obj = this.radioStationID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.radioStationID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public AbstractC17989h getRadioStationIDBytes() {
            Object obj = this.radioStationID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.radioStationID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public long getStoreAdamID() {
            return this.storeAdamID_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public String getStorePlaylistGlobalID() {
            Object obj = this.storePlaylistGlobalID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.storePlaylistGlobalID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public AbstractC17989h getStorePlaylistGlobalIDBytes() {
            Object obj = this.storePlaylistGlobalID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.storePlaylistGlobalID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public String getStorePlaylistVersionHash() {
            Object obj = this.storePlaylistVersionHash_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.storePlaylistVersionHash_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public AbstractC17989h getStorePlaylistVersionHashBytes() {
            Object obj = this.storePlaylistVersionHash_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.storePlaylistVersionHash_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasCloudCollectionID() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasCloudID() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasCloudUniversalLibraryID() {
            return (this.bitField0_ & 128) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasDelegateInfoID() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasPlaybackAuthorizationToken() {
            return (this.bitField0_ & 256) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasRadioStationID() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasStoreAdamID() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasStorePlaylistGlobalID() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public boolean hasStorePlaylistVersionHash() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = PlaybackQueueProto.f49677x3d7033fc;
            fVar.m23256c(ContainerIdentifierSet.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder setCloudCollectionID(String str) {
            str.getClass();
            this.cloudCollectionID_ = str;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setCloudCollectionIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.cloudCollectionID_ = abstractC17989h;
            this.bitField0_ |= 32;
            onChanged();
            return this;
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
            this.bitField0_ |= 128;
            onChanged();
            return this;
        }

        public Builder setCloudUniversalLibraryIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.cloudUniversalLibraryID_ = abstractC17989h;
            this.bitField0_ |= 128;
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
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setPlaybackAuthorizationTokenBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.playbackAuthorizationToken_ = abstractC17989h;
            this.bitField0_ |= 256;
            onChanged();
            return this;
        }

        public Builder setRadioStationID(String str) {
            str.getClass();
            this.radioStationID_ = str;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setRadioStationIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.radioStationID_ = abstractC17989h;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setStoreAdamID(long j10) {
            this.storeAdamID_ = j10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setStorePlaylistGlobalID(String str) {
            str.getClass();
            this.storePlaylistGlobalID_ = str;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setStorePlaylistGlobalIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.storePlaylistGlobalID_ = abstractC17989h;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setStorePlaylistVersionHash(String str) {
            str.getClass();
            this.storePlaylistVersionHash_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setStorePlaylistVersionHashBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.storePlaylistVersionHash_ = abstractC17989h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.storePlaylistGlobalID_ = "";
            this.storePlaylistVersionHash_ = "";
            this.cloudCollectionID_ = "";
            this.radioStationID_ = "";
            this.cloudUniversalLibraryID_ = "";
            this.playbackAuthorizationToken_ = "";
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ContainerIdentifierSet build() {
            ContainerIdentifierSet containerIdentifierSetBuildPartial = buildPartial();
            if (containerIdentifierSetBuildPartial.isInitialized()) {
                return containerIdentifierSetBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) containerIdentifierSetBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ContainerIdentifierSet buildPartial() {
            ContainerIdentifierSet containerIdentifierSet = new ContainerIdentifierSet(this);
            if (this.bitField0_ != 0) {
                buildPartial0(containerIdentifierSet);
            }
            onBuilt();
            return containerIdentifierSet;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ContainerIdentifierSet getDefaultInstanceForType() {
            return ContainerIdentifierSet.getDefaultInstance();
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
            this.storeAdamID_ = 0L;
            this.storePlaylistGlobalID_ = "";
            this.storePlaylistVersionHash_ = "";
            this.cloudID_ = 0L;
            this.cloudCollectionID_ = "";
            this.radioStationID_ = "";
            this.cloudUniversalLibraryID_ = "";
            this.playbackAuthorizationToken_ = "";
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof ContainerIdentifierSet) {
                return mergeFrom((ContainerIdentifierSet) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.storePlaylistGlobalID_ = "";
            this.storePlaylistVersionHash_ = "";
            this.cloudCollectionID_ = "";
            this.radioStationID_ = "";
            this.cloudUniversalLibraryID_ = "";
            this.playbackAuthorizationToken_ = "";
        }

        public Builder mergeFrom(ContainerIdentifierSet containerIdentifierSet) {
            if (containerIdentifierSet == ContainerIdentifierSet.getDefaultInstance()) {
                return this;
            }
            if (containerIdentifierSet.hasDelegateInfoID()) {
                setDelegateInfoID(containerIdentifierSet.getDelegateInfoID());
            }
            if (containerIdentifierSet.hasStoreAdamID()) {
                setStoreAdamID(containerIdentifierSet.getStoreAdamID());
            }
            if (containerIdentifierSet.hasStorePlaylistGlobalID()) {
                this.storePlaylistGlobalID_ = containerIdentifierSet.storePlaylistGlobalID_;
                this.bitField0_ |= 4;
                onChanged();
            }
            if (containerIdentifierSet.hasStorePlaylistVersionHash()) {
                this.storePlaylistVersionHash_ = containerIdentifierSet.storePlaylistVersionHash_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (containerIdentifierSet.hasCloudID()) {
                setCloudID(containerIdentifierSet.getCloudID());
            }
            if (containerIdentifierSet.hasCloudCollectionID()) {
                this.cloudCollectionID_ = containerIdentifierSet.cloudCollectionID_;
                this.bitField0_ |= 32;
                onChanged();
            }
            if (containerIdentifierSet.hasRadioStationID()) {
                this.radioStationID_ = containerIdentifierSet.radioStationID_;
                this.bitField0_ |= 64;
                onChanged();
            }
            if (containerIdentifierSet.hasCloudUniversalLibraryID()) {
                this.cloudUniversalLibraryID_ = containerIdentifierSet.cloudUniversalLibraryID_;
                this.bitField0_ |= 128;
                onChanged();
            }
            if (containerIdentifierSet.hasPlaybackAuthorizationToken()) {
                this.playbackAuthorizationToken_ = containerIdentifierSet.playbackAuthorizationToken_;
                this.bitField0_ |= 256;
                onChanged();
            }
            mo32335mergeUnknownFields(containerIdentifierSet.getUnknownFields());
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
                            } else if (iMo23461F == 16) {
                                this.storeAdamID_ = abstractC17991i.mo23481u();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F == 26) {
                                this.storePlaylistGlobalID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 4;
                            } else if (iMo23461F == 34) {
                                this.storePlaylistVersionHash_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8;
                            } else if (iMo23461F == 40) {
                                this.cloudID_ = abstractC17991i.mo23481u();
                                this.bitField0_ |= 16;
                            } else if (iMo23461F == 50) {
                                this.cloudCollectionID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 32;
                            } else if (iMo23461F == 58) {
                                this.radioStationID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 64;
                            } else if (iMo23461F == 66) {
                                this.cloudUniversalLibraryID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 128;
                            } else if (iMo23461F != 74) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.playbackAuthorizationToken_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 256;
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

    public /* synthetic */ ContainerIdentifierSet(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static ContainerIdentifierSet getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ContainerIdentifierSet parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ContainerIdentifierSet) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ContainerIdentifierSet parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<ContainerIdentifierSet> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContainerIdentifierSet)) {
            return super.equals(obj);
        }
        ContainerIdentifierSet containerIdentifierSet = (ContainerIdentifierSet) obj;
        if (hasDelegateInfoID() != containerIdentifierSet.hasDelegateInfoID()) {
            return false;
        }
        if ((hasDelegateInfoID() && getDelegateInfoID() != containerIdentifierSet.getDelegateInfoID()) || hasStoreAdamID() != containerIdentifierSet.hasStoreAdamID()) {
            return false;
        }
        if ((hasStoreAdamID() && getStoreAdamID() != containerIdentifierSet.getStoreAdamID()) || hasStorePlaylistGlobalID() != containerIdentifierSet.hasStorePlaylistGlobalID()) {
            return false;
        }
        if ((hasStorePlaylistGlobalID() && !getStorePlaylistGlobalID().equals(containerIdentifierSet.getStorePlaylistGlobalID())) || hasStorePlaylistVersionHash() != containerIdentifierSet.hasStorePlaylistVersionHash()) {
            return false;
        }
        if ((hasStorePlaylistVersionHash() && !getStorePlaylistVersionHash().equals(containerIdentifierSet.getStorePlaylistVersionHash())) || hasCloudID() != containerIdentifierSet.hasCloudID()) {
            return false;
        }
        if ((hasCloudID() && getCloudID() != containerIdentifierSet.getCloudID()) || hasCloudCollectionID() != containerIdentifierSet.hasCloudCollectionID()) {
            return false;
        }
        if ((hasCloudCollectionID() && !getCloudCollectionID().equals(containerIdentifierSet.getCloudCollectionID())) || hasRadioStationID() != containerIdentifierSet.hasRadioStationID()) {
            return false;
        }
        if ((hasRadioStationID() && !getRadioStationID().equals(containerIdentifierSet.getRadioStationID())) || hasCloudUniversalLibraryID() != containerIdentifierSet.hasCloudUniversalLibraryID()) {
            return false;
        }
        if ((!hasCloudUniversalLibraryID() || getCloudUniversalLibraryID().equals(containerIdentifierSet.getCloudUniversalLibraryID())) && hasPlaybackAuthorizationToken() == containerIdentifierSet.hasPlaybackAuthorizationToken()) {
            return (!hasPlaybackAuthorizationToken() || getPlaybackAuthorizationToken().equals(containerIdentifierSet.getPlaybackAuthorizationToken())) && getUnknownFields().equals(containerIdentifierSet.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public String getCloudCollectionID() {
        Object obj = this.cloudCollectionID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.cloudCollectionID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public AbstractC17989h getCloudCollectionIDBytes() {
        Object obj = this.cloudCollectionID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.cloudCollectionID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public long getCloudID() {
        return this.cloudID_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public AbstractC17989h getCloudUniversalLibraryIDBytes() {
        Object obj = this.cloudUniversalLibraryID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.cloudUniversalLibraryID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public long getDelegateInfoID() {
        return this.delegateInfoID_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<ContainerIdentifierSet> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public AbstractC17989h getPlaybackAuthorizationTokenBytes() {
        Object obj = this.playbackAuthorizationToken_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.playbackAuthorizationToken_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public String getRadioStationID() {
        Object obj = this.radioStationID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.radioStationID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public AbstractC17989h getRadioStationIDBytes() {
        Object obj = this.radioStationID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.radioStationID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23570m = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23570m(1, this.delegateInfoID_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23570m += AbstractC17995k.m23570m(2, this.storeAdamID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(3, this.storePlaylistGlobalID_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(4, this.storePlaylistVersionHash_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23570m += AbstractC17995k.m23570m(5, this.cloudID_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(6, this.cloudCollectionID_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(7, this.radioStationID_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(8, this.cloudUniversalLibraryID_);
        }
        if ((this.bitField0_ & 256) != 0) {
            iM23570m += AbstractC17945I.computeStringSize(9, this.playbackAuthorizationToken_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23570m;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public long getStoreAdamID() {
        return this.storeAdamID_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public String getStorePlaylistGlobalID() {
        Object obj = this.storePlaylistGlobalID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.storePlaylistGlobalID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public AbstractC17989h getStorePlaylistGlobalIDBytes() {
        Object obj = this.storePlaylistGlobalID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.storePlaylistGlobalID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public String getStorePlaylistVersionHash() {
        Object obj = this.storePlaylistVersionHash_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.storePlaylistVersionHash_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public AbstractC17989h getStorePlaylistVersionHashBytes() {
        Object obj = this.storePlaylistVersionHash_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.storePlaylistVersionHash_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasCloudCollectionID() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasCloudID() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasCloudUniversalLibraryID() {
        return (this.bitField0_ & 128) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasDelegateInfoID() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasPlaybackAuthorizationToken() {
        return (this.bitField0_ & 256) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasRadioStationID() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasStoreAdamID() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasStorePlaylistGlobalID() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public boolean hasStorePlaylistVersionHash() {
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
        if (hasStoreAdamID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + C17949K.m23278c(getStoreAdamID());
        }
        if (hasStorePlaylistGlobalID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getStorePlaylistGlobalID().hashCode();
        }
        if (hasStorePlaylistVersionHash()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getStorePlaylistVersionHash().hashCode();
        }
        if (hasCloudID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + C17949K.m23278c(getCloudID());
        }
        if (hasCloudCollectionID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + getCloudCollectionID().hashCode();
        }
        if (hasRadioStationID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + getRadioStationID().hashCode();
        }
        if (hasCloudUniversalLibraryID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getCloudUniversalLibraryID().hashCode();
        }
        if (hasPlaybackAuthorizationToken()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + getPlaybackAuthorizationToken().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = PlaybackQueueProto.f49677x3d7033fc;
        fVar.m23256c(ContainerIdentifierSet.class, Builder.class);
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
        return new ContainerIdentifierSet();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23598T(1, this.delegateInfoID_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23598T(2, this.storeAdamID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 3, this.storePlaylistGlobalID_);
        }
        if ((this.bitField0_ & 8) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 4, this.storePlaylistVersionHash_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23598T(5, this.cloudID_);
        }
        if ((this.bitField0_ & 32) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 6, this.cloudCollectionID_);
        }
        if ((this.bitField0_ & 64) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 7, this.radioStationID_);
        }
        if ((this.bitField0_ & 128) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 8, this.cloudUniversalLibraryID_);
        }
        if ((this.bitField0_ & 256) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 9, this.playbackAuthorizationToken_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private ContainerIdentifierSet(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.delegateInfoID_ = 0L;
        this.storeAdamID_ = 0L;
        this.storePlaylistGlobalID_ = "";
        this.storePlaylistVersionHash_ = "";
        this.cloudID_ = 0L;
        this.cloudCollectionID_ = "";
        this.radioStationID_ = "";
        this.cloudUniversalLibraryID_ = "";
        this.playbackAuthorizationToken_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ContainerIdentifierSet containerIdentifierSet) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(containerIdentifierSet);
    }

    public static ContainerIdentifierSet parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static ContainerIdentifierSet parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ContainerIdentifierSet) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static ContainerIdentifierSet parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ContainerIdentifierSet getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ContainerIdentifierSet parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ContainerIdentifierSet parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ContainerIdentifierSet parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static ContainerIdentifierSet parseFrom(InputStream inputStream) throws IOException {
        return (ContainerIdentifierSet) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static ContainerIdentifierSet parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ContainerIdentifierSet) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static ContainerIdentifierSet parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (ContainerIdentifierSet) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    private ContainerIdentifierSet() {
        this.delegateInfoID_ = 0L;
        this.storeAdamID_ = 0L;
        this.storePlaylistGlobalID_ = "";
        this.storePlaylistVersionHash_ = "";
        this.cloudID_ = 0L;
        this.cloudCollectionID_ = "";
        this.radioStationID_ = "";
        this.cloudUniversalLibraryID_ = "";
        this.playbackAuthorizationToken_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.storePlaylistGlobalID_ = "";
        this.storePlaylistVersionHash_ = "";
        this.cloudCollectionID_ = "";
        this.radioStationID_ = "";
        this.cloudUniversalLibraryID_ = "";
        this.playbackAuthorizationToken_ = "";
    }

    public static ContainerIdentifierSet parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (ContainerIdentifierSet) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
