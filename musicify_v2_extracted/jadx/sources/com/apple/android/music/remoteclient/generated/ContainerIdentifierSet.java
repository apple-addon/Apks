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
public final class ContainerIdentifierSet extends I implements ContainerIdentifierSetOrBuilder {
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
    public static final InterfaceC4912s0<ContainerIdentifierSet> PARSER = new AbstractC4880c<ContainerIdentifierSet>() { // from class: com.apple.android.music.remoteclient.generated.ContainerIdentifierSet.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public ContainerIdentifierSet parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = ContainerIdentifierSet.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements ContainerIdentifierSetOrBuilder {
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

        public static final C4908q.b getDescriptor() {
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.cloudCollectionID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public AbstractC4890h getCloudCollectionIDBytes() {
            Object obj = this.cloudCollectionID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.cloudCollectionID_ = c0647hG;
            return c0647hG;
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.cloudUniversalLibraryID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public AbstractC4890h getCloudUniversalLibraryIDBytes() {
            Object obj = this.cloudUniversalLibraryID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.cloudUniversalLibraryID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public long getDelegateInfoID() {
            return this.delegateInfoID_;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public AbstractC4890h getPlaybackAuthorizationTokenBytes() {
            Object obj = this.playbackAuthorizationToken_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playbackAuthorizationToken_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public String getRadioStationID() {
            Object obj = this.radioStationID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.radioStationID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public AbstractC4890h getRadioStationIDBytes() {
            Object obj = this.radioStationID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.radioStationID_ = c0647hG;
            return c0647hG;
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
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.storePlaylistGlobalID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public AbstractC4890h getStorePlaylistGlobalIDBytes() {
            Object obj = this.storePlaylistGlobalID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.storePlaylistGlobalID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public String getStorePlaylistVersionHash() {
            Object obj = this.storePlaylistVersionHash_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.storePlaylistVersionHash_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
        public AbstractC4890h getStorePlaylistVersionHashBytes() {
            Object obj = this.storePlaylistVersionHash_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.storePlaylistVersionHash_ = c0647hG;
            return c0647hG;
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

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_fieldAccessorTable;
            fVar.c(ContainerIdentifierSet.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

        public Builder setCloudCollectionIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.cloudCollectionID_ = abstractC4890h;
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

        public Builder setCloudUniversalLibraryIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.cloudUniversalLibraryID_ = abstractC4890h;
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

        public Builder setPlaybackAuthorizationTokenBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.playbackAuthorizationToken_ = abstractC4890h;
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

        public Builder setRadioStationIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.radioStationID_ = abstractC4890h;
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

        public Builder setStorePlaylistGlobalIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.storePlaylistGlobalID_ = abstractC4890h;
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

        public Builder setStorePlaylistVersionHashBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.storePlaylistVersionHash_ = abstractC4890h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public ContainerIdentifierSet build() {
            ContainerIdentifierSet containerIdentifierSetBuildPartial = buildPartial();
            if (containerIdentifierSetBuildPartial.isInitialized()) {
                return containerIdentifierSetBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) containerIdentifierSetBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public ContainerIdentifierSet buildPartial() {
            ContainerIdentifierSet containerIdentifierSet = new ContainerIdentifierSet(this);
            if (this.bitField0_ != 0) {
                buildPartial0(containerIdentifierSet);
            }
            onBuilt();
            return containerIdentifierSet;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ContainerIdentifierSet getDefaultInstanceForType() {
            return ContainerIdentifierSet.getDefaultInstance();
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof ContainerIdentifierSet) {
                return mergeFrom((ContainerIdentifierSet) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        private Builder(I.c cVar) {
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
            mo30mergeUnknownFields(containerIdentifierSet.getUnknownFields());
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
                            } else if (iF == 16) {
                                this.storeAdamID_ = abstractC4892i.u();
                                this.bitField0_ |= 2;
                            } else if (iF == 26) {
                                this.storePlaylistGlobalID_ = abstractC4892i.m();
                                this.bitField0_ |= 4;
                            } else if (iF == 34) {
                                this.storePlaylistVersionHash_ = abstractC4892i.m();
                                this.bitField0_ |= 8;
                            } else if (iF == 40) {
                                this.cloudID_ = abstractC4892i.u();
                                this.bitField0_ |= 16;
                            } else if (iF == 50) {
                                this.cloudCollectionID_ = abstractC4892i.m();
                                this.bitField0_ |= 32;
                            } else if (iF == 58) {
                                this.radioStationID_ = abstractC4892i.m();
                                this.bitField0_ |= 64;
                            } else if (iF == 66) {
                                this.cloudUniversalLibraryID_ = abstractC4892i.m();
                                this.bitField0_ |= 128;
                            } else if (iF != 74) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.playbackAuthorizationToken_ = abstractC4892i.m();
                                this.bitField0_ |= 256;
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

    public /* synthetic */ ContainerIdentifierSet(Builder builder) {
        this((I.b<?>) builder);
    }

    public static ContainerIdentifierSet getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ContainerIdentifierSet parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ContainerIdentifierSet) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ContainerIdentifierSet parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<ContainerIdentifierSet> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.cloudCollectionID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public AbstractC4890h getCloudCollectionIDBytes() {
        Object obj = this.cloudCollectionID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.cloudCollectionID_ = c0647hG;
        return c0647hG;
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.cloudUniversalLibraryID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public AbstractC4890h getCloudUniversalLibraryIDBytes() {
        Object obj = this.cloudUniversalLibraryID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.cloudUniversalLibraryID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public long getDelegateInfoID() {
        return this.delegateInfoID_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<ContainerIdentifierSet> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public AbstractC4890h getPlaybackAuthorizationTokenBytes() {
        Object obj = this.playbackAuthorizationToken_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.playbackAuthorizationToken_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public String getRadioStationID() {
        Object obj = this.radioStationID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.radioStationID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public AbstractC4890h getRadioStationIDBytes() {
        Object obj = this.radioStationID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.radioStationID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM = (this.bitField0_ & 1) != 0 ? AbstractC4896k.m(1, this.delegateInfoID_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM += AbstractC4896k.m(2, this.storeAdamID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM += I.computeStringSize(3, this.storePlaylistGlobalID_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM += I.computeStringSize(4, this.storePlaylistVersionHash_);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM += AbstractC4896k.m(5, this.cloudID_);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM += I.computeStringSize(6, this.cloudCollectionID_);
        }
        if ((this.bitField0_ & 64) != 0) {
            iM += I.computeStringSize(7, this.radioStationID_);
        }
        if ((this.bitField0_ & 128) != 0) {
            iM += I.computeStringSize(8, this.cloudUniversalLibraryID_);
        }
        if ((this.bitField0_ & 256) != 0) {
            iM += I.computeStringSize(9, this.playbackAuthorizationToken_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM;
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
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.storePlaylistGlobalID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public AbstractC4890h getStorePlaylistGlobalIDBytes() {
        Object obj = this.storePlaylistGlobalID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.storePlaylistGlobalID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public String getStorePlaylistVersionHash() {
        Object obj = this.storePlaylistVersionHash_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.storePlaylistVersionHash_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerIdentifierSetOrBuilder
    public AbstractC4890h getStorePlaylistVersionHashBytes() {
        Object obj = this.storePlaylistVersionHash_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.storePlaylistVersionHash_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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
        if (hasStoreAdamID()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + K.c(getStoreAdamID());
        }
        if (hasStorePlaylistGlobalID()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getStorePlaylistGlobalID().hashCode();
        }
        if (hasStorePlaylistVersionHash()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getStorePlaylistVersionHash().hashCode();
        }
        if (hasCloudID()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + K.c(getCloudID());
        }
        if (hasCloudCollectionID()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + getCloudCollectionID().hashCode();
        }
        if (hasRadioStationID()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + getRadioStationID().hashCode();
        }
        if (hasCloudUniversalLibraryID()) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getCloudUniversalLibraryID().hashCode();
        }
        if (hasPlaybackAuthorizationToken()) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + getPlaybackAuthorizationToken().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_ContainerIdentifierSet_fieldAccessorTable;
        fVar.c(ContainerIdentifierSet.class, Builder.class);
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
        return new ContainerIdentifierSet();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.T(1, this.delegateInfoID_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.T(2, this.storeAdamID_);
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 3, this.storePlaylistGlobalID_);
        }
        if ((this.bitField0_ & 8) != 0) {
            I.writeString(abstractC4896k, 4, this.storePlaylistVersionHash_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.T(5, this.cloudID_);
        }
        if ((this.bitField0_ & 32) != 0) {
            I.writeString(abstractC4896k, 6, this.cloudCollectionID_);
        }
        if ((this.bitField0_ & 64) != 0) {
            I.writeString(abstractC4896k, 7, this.radioStationID_);
        }
        if ((this.bitField0_ & 128) != 0) {
            I.writeString(abstractC4896k, 8, this.cloudUniversalLibraryID_);
        }
        if ((this.bitField0_ & 256) != 0) {
            I.writeString(abstractC4896k, 9, this.playbackAuthorizationToken_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private ContainerIdentifierSet(I.b<?> bVar) {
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

    public static ContainerIdentifierSet parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static ContainerIdentifierSet parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (ContainerIdentifierSet) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static ContainerIdentifierSet parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ContainerIdentifierSet getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ContainerIdentifierSet parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ContainerIdentifierSet parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ContainerIdentifierSet parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static ContainerIdentifierSet parseFrom(InputStream inputStream) throws IOException {
        return (ContainerIdentifierSet) I.parseWithIOException(PARSER, inputStream);
    }

    public static ContainerIdentifierSet parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (ContainerIdentifierSet) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static ContainerIdentifierSet parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (ContainerIdentifierSet) I.parseWithIOException(PARSER, abstractC4892i);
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

    public static ContainerIdentifierSet parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (ContainerIdentifierSet) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
