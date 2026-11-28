package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
import com.google.protobuf.AbstractC4880c;
import com.google.protobuf.AbstractC4890h;
import com.google.protobuf.AbstractC4892i;
import com.google.protobuf.AbstractC4896k;
import com.google.protobuf.C0;
import com.google.protobuf.C4908q;
import com.google.protobuf.C4919x;
import com.google.protobuf.I;
import com.google.protobuf.InterfaceC4883d0;
import com.google.protobuf.InterfaceC4889g0;
import com.google.protobuf.InterfaceC4895j0;
import com.google.protobuf.InterfaceC4912s0;
import com.google.protobuf.K;
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import com.google.protobuf.z0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Tracklist extends I implements TracklistOrBuilder {
    public static final int ACCOUNTINFO_FIELD_NUMBER = 1;
    public static final int CONTAINER_FIELD_NUMBER = 2;
    private static final Tracklist DEFAULT_INSTANCE = new Tracklist();

    @Deprecated
    public static final InterfaceC4912s0<Tracklist> PARSER = new AbstractC4880c<Tracklist>() { // from class: com.apple.android.music.remoteclient.generated.Tracklist.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public Tracklist parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = Tracklist.newBuilder();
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
    public static final int SHUFFLEMODE_FIELD_NUMBER = 4;
    public static final int STARTINGITEMINDEXPATH_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private List<DelegateInfo> accountInfo_;
    private int bitField0_;
    private List<Container> container_;
    private byte memoizedIsInitialized;
    private int shuffleMode_;
    private IndexPath startingItemIndexPath_;

    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends I.b<Builder> implements TracklistOrBuilder {
        private z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> accountInfoBuilder_;
        private List<DelegateInfo> accountInfo_;
        private int bitField0_;
        private z0<Container, Container.Builder, ContainerOrBuilder> containerBuilder_;
        private List<Container> container_;
        private int shuffleMode_;
        private C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> startingItemIndexPathBuilder_;
        private IndexPath startingItemIndexPath_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(Tracklist tracklist) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 4) != 0) {
                C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c10 = this.startingItemIndexPathBuilder_;
                tracklist.startingItemIndexPath_ = c10 == null ? this.startingItemIndexPath_ : (IndexPath) c10.b();
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 8) != 0) {
                tracklist.shuffleMode_ = this.shuffleMode_;
                i10 |= 2;
            }
            tracklist.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(Tracklist tracklist) {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            if (z0Var == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.accountInfo_ = Collections.unmodifiableList(this.accountInfo_);
                    this.bitField0_ &= -2;
                }
                tracklist.accountInfo_ = this.accountInfo_;
            } else {
                tracklist.accountInfo_ = z0Var.g();
            }
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var2 = this.containerBuilder_;
            if (z0Var2 != null) {
                tracklist.container_ = z0Var2.g();
                return;
            }
            if ((this.bitField0_ & 2) != 0) {
                this.container_ = Collections.unmodifiableList(this.container_);
                this.bitField0_ &= -3;
            }
            tracklist.container_ = this.container_;
        }

        private void ensureAccountInfoIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.accountInfo_ = new ArrayList(this.accountInfo_);
                this.bitField0_ |= 1;
            }
        }

        private void ensureContainerIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.container_ = new ArrayList(this.container_);
                this.bitField0_ |= 2;
            }
        }

        private z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> getAccountInfoFieldBuilder() {
            if (this.accountInfoBuilder_ == null) {
                this.accountInfoBuilder_ = new z0<>(this.accountInfo_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.accountInfo_ = null;
            }
            return this.accountInfoBuilder_;
        }

        private z0<Container, Container.Builder, ContainerOrBuilder> getContainerFieldBuilder() {
            if (this.containerBuilder_ == null) {
                this.containerBuilder_ = new z0<>(this.container_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                this.container_ = null;
            }
            return this.containerBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_descriptor;
        }

        private C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> getStartingItemIndexPathFieldBuilder() {
            if (this.startingItemIndexPathBuilder_ == null) {
                this.startingItemIndexPathBuilder_ = new C0<>(getStartingItemIndexPath(), getParentForChildren(), isClean());
                this.startingItemIndexPath_ = null;
            }
            return this.startingItemIndexPathBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getAccountInfoFieldBuilder();
                getContainerFieldBuilder();
                getStartingItemIndexPathFieldBuilder();
            }
        }

        public Builder addAccountInfo(DelegateInfo delegateInfo) {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            if (z0Var != null) {
                z0Var.f(delegateInfo);
                return this;
            }
            delegateInfo.getClass();
            ensureAccountInfoIsMutable();
            this.accountInfo_.add(delegateInfo);
            onChanged();
            return this;
        }

        public DelegateInfo.Builder addAccountInfoBuilder() {
            return (DelegateInfo.Builder) getAccountInfoFieldBuilder().d(DelegateInfo.getDefaultInstance());
        }

        public Builder addAllAccountInfo(Iterable<? extends DelegateInfo> iterable) {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureAccountInfoIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.accountInfo_);
            onChanged();
            return this;
        }

        public Builder addAllContainer(Iterable<? extends Container> iterable) {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureContainerIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.container_);
            onChanged();
            return this;
        }

        public Builder addContainer(Container container) {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            if (z0Var != null) {
                z0Var.f(container);
                return this;
            }
            container.getClass();
            ensureContainerIsMutable();
            this.container_.add(container);
            onChanged();
            return this;
        }

        public Container.Builder addContainerBuilder() {
            return (Container.Builder) getContainerFieldBuilder().d(Container.getDefaultInstance());
        }

        public Builder clearAccountInfo() {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.accountInfo_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearContainer() {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.container_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearShuffleMode() {
            this.bitField0_ &= -9;
            this.shuffleMode_ = 0;
            onChanged();
            return this;
        }

        public Builder clearStartingItemIndexPath() {
            this.bitField0_ &= -5;
            this.startingItemIndexPath_ = null;
            C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c10 = this.startingItemIndexPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.startingItemIndexPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public DelegateInfo getAccountInfo(int i10) {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            return z0Var == null ? this.accountInfo_.get(i10) : (DelegateInfo) z0Var.m(i10, false);
        }

        public DelegateInfo.Builder getAccountInfoBuilder(int i10) {
            return (DelegateInfo.Builder) getAccountInfoFieldBuilder().k(i10);
        }

        public List<DelegateInfo.Builder> getAccountInfoBuilderList() {
            return getAccountInfoFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public int getAccountInfoCount() {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            return z0Var == null ? this.accountInfo_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public List<DelegateInfo> getAccountInfoList() {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.accountInfo_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public DelegateInfoOrBuilder getAccountInfoOrBuilder(int i10) {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            return z0Var == null ? this.accountInfo_.get(i10) : (DelegateInfoOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public List<? extends DelegateInfoOrBuilder> getAccountInfoOrBuilderList() {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.accountInfo_);
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public Container getContainer(int i10) {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            return z0Var == null ? this.container_.get(i10) : (Container) z0Var.m(i10, false);
        }

        public Container.Builder getContainerBuilder(int i10) {
            return (Container.Builder) getContainerFieldBuilder().k(i10);
        }

        public List<Container.Builder> getContainerBuilderList() {
            return getContainerFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public int getContainerCount() {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            return z0Var == null ? this.container_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public List<Container> getContainerList() {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.container_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public ContainerOrBuilder getContainerOrBuilder(int i10) {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            return z0Var == null ? this.container_.get(i10) : (ContainerOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public List<? extends ContainerOrBuilder> getContainerOrBuilderList() {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.container_);
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public ShuffleMode getShuffleMode() {
            ShuffleMode shuffleModeForNumber = ShuffleMode.forNumber(this.shuffleMode_);
            return shuffleModeForNumber == null ? ShuffleMode.NONE : shuffleModeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public IndexPath getStartingItemIndexPath() {
            C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c10 = this.startingItemIndexPathBuilder_;
            if (c10 != null) {
                return (IndexPath) c10.e();
            }
            IndexPath indexPath = this.startingItemIndexPath_;
            return indexPath == null ? IndexPath.getDefaultInstance() : indexPath;
        }

        public IndexPath.Builder getStartingItemIndexPathBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (IndexPath.Builder) getStartingItemIndexPathFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public IndexPathOrBuilder getStartingItemIndexPathOrBuilder() {
            C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c10 = this.startingItemIndexPathBuilder_;
            if (c10 != null) {
                return (IndexPathOrBuilder) c10.f();
            }
            IndexPath indexPath = this.startingItemIndexPath_;
            return indexPath == null ? IndexPath.getDefaultInstance() : indexPath;
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public boolean hasShuffleMode() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public boolean hasStartingItemIndexPath() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_fieldAccessorTable;
            fVar.c(Tracklist.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeStartingItemIndexPath(IndexPath indexPath) {
            IndexPath indexPath2;
            C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c10 = this.startingItemIndexPathBuilder_;
            if (c10 != null) {
                c10.g(indexPath);
            } else if ((this.bitField0_ & 4) == 0 || (indexPath2 = this.startingItemIndexPath_) == null || indexPath2 == IndexPath.getDefaultInstance()) {
                this.startingItemIndexPath_ = indexPath;
            } else {
                getStartingItemIndexPathBuilder().mergeFrom(indexPath);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder removeAccountInfo(int i10) {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureAccountInfoIsMutable();
            this.accountInfo_.remove(i10);
            onChanged();
            return this;
        }

        public Builder removeContainer(int i10) {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureContainerIsMutable();
            this.container_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setAccountInfo(int i10, DelegateInfo delegateInfo) {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, delegateInfo);
                return this;
            }
            delegateInfo.getClass();
            ensureAccountInfoIsMutable();
            this.accountInfo_.set(i10, delegateInfo);
            onChanged();
            return this;
        }

        public Builder setContainer(int i10, Container container) {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, container);
                return this;
            }
            container.getClass();
            ensureContainerIsMutable();
            this.container_.set(i10, container);
            onChanged();
            return this;
        }

        public Builder setShuffleMode(ShuffleMode shuffleMode) {
            shuffleMode.getClass();
            this.bitField0_ |= 8;
            this.shuffleMode_ = shuffleMode.getNumber();
            onChanged();
            return this;
        }

        public Builder setStartingItemIndexPath(IndexPath indexPath) {
            C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c10 = this.startingItemIndexPathBuilder_;
            if (c10 == null) {
                indexPath.getClass();
                this.startingItemIndexPath_ = indexPath;
            } else {
                c10.i(indexPath);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            List list = Collections.EMPTY_LIST;
            this.accountInfo_ = list;
            this.container_ = list;
            this.shuffleMode_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public Tracklist build() {
            Tracklist tracklistBuildPartial = buildPartial();
            if (tracklistBuildPartial.isInitialized()) {
                return tracklistBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) tracklistBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public Tracklist buildPartial() {
            Tracklist tracklist = new Tracklist(this);
            buildPartialRepeatedFields(tracklist);
            if (this.bitField0_ != 0) {
                buildPartial0(tracklist);
            }
            onBuilt();
            return tracklist;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public Tracklist getDefaultInstanceForType() {
            return Tracklist.getDefaultInstance();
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

        public DelegateInfo.Builder addAccountInfoBuilder(int i10) {
            return (DelegateInfo.Builder) getAccountInfoFieldBuilder().c(i10, DelegateInfo.getDefaultInstance());
        }

        public Container.Builder addContainerBuilder(int i10) {
            return (Container.Builder) getContainerFieldBuilder().c(i10, Container.getDefaultInstance());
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
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            if (z0Var == null) {
                this.accountInfo_ = Collections.EMPTY_LIST;
            } else {
                this.accountInfo_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -2;
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var2 = this.containerBuilder_;
            if (z0Var2 == null) {
                this.container_ = Collections.EMPTY_LIST;
            } else {
                this.container_ = null;
                z0Var2.h();
            }
            this.bitField0_ &= -3;
            this.startingItemIndexPath_ = null;
            C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c10 = this.startingItemIndexPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.startingItemIndexPathBuilder_ = null;
            }
            this.shuffleMode_ = 0;
            return this;
        }

        public Builder addAccountInfo(int i10, DelegateInfo delegateInfo) {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            if (z0Var == null) {
                delegateInfo.getClass();
                ensureAccountInfoIsMutable();
                this.accountInfo_.add(i10, delegateInfo);
                onChanged();
                return this;
            }
            z0Var.e(i10, delegateInfo);
            return this;
        }

        public Builder addContainer(int i10, Container container) {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            if (z0Var == null) {
                container.getClass();
                ensureContainerIsMutable();
                this.container_.add(i10, container);
                onChanged();
                return this;
            }
            z0Var.e(i10, container);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof Tracklist) {
                return mergeFrom((Tracklist) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setAccountInfo(int i10, DelegateInfo.Builder builder) {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            if (z0Var == null) {
                ensureAccountInfoIsMutable();
                this.accountInfo_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setContainer(int i10, Container.Builder builder) {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            if (z0Var == null) {
                ensureContainerIsMutable();
                this.container_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setStartingItemIndexPath(IndexPath.Builder builder) {
            C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c10 = this.startingItemIndexPathBuilder_;
            if (c10 == null) {
                this.startingItemIndexPath_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            List list = Collections.EMPTY_LIST;
            this.accountInfo_ = list;
            this.container_ = list;
            this.shuffleMode_ = 0;
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(Tracklist tracklist) {
            if (tracklist == Tracklist.getDefaultInstance()) {
                return this;
            }
            if (this.accountInfoBuilder_ == null) {
                if (!tracklist.accountInfo_.isEmpty()) {
                    if (this.accountInfo_.isEmpty()) {
                        this.accountInfo_ = tracklist.accountInfo_;
                        this.bitField0_ &= -2;
                    } else {
                        ensureAccountInfoIsMutable();
                        this.accountInfo_.addAll(tracklist.accountInfo_);
                    }
                    onChanged();
                }
            } else if (!tracklist.accountInfo_.isEmpty()) {
                if (!this.accountInfoBuilder_.f56488b.isEmpty()) {
                    this.accountInfoBuilder_.b(tracklist.accountInfo_);
                } else {
                    this.accountInfoBuilder_.f56487a = null;
                    this.accountInfoBuilder_ = null;
                    this.accountInfo_ = tracklist.accountInfo_;
                    this.bitField0_ &= -2;
                    this.accountInfoBuilder_ = I.alwaysUseFieldBuilders ? getAccountInfoFieldBuilder() : null;
                }
            }
            if (this.containerBuilder_ == null) {
                if (!tracklist.container_.isEmpty()) {
                    if (this.container_.isEmpty()) {
                        this.container_ = tracklist.container_;
                        this.bitField0_ &= -3;
                    } else {
                        ensureContainerIsMutable();
                        this.container_.addAll(tracklist.container_);
                    }
                    onChanged();
                }
            } else if (!tracklist.container_.isEmpty()) {
                if (!this.containerBuilder_.f56488b.isEmpty()) {
                    this.containerBuilder_.b(tracklist.container_);
                } else {
                    this.containerBuilder_.f56487a = null;
                    this.containerBuilder_ = null;
                    this.container_ = tracklist.container_;
                    this.bitField0_ &= -3;
                    this.containerBuilder_ = I.alwaysUseFieldBuilders ? getContainerFieldBuilder() : null;
                }
            }
            if (tracklist.hasStartingItemIndexPath()) {
                mergeStartingItemIndexPath(tracklist.getStartingItemIndexPath());
            }
            if (tracklist.hasShuffleMode()) {
                setShuffleMode(tracklist.getShuffleMode());
            }
            mo30mergeUnknownFields(tracklist.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addAccountInfo(DelegateInfo.Builder builder) {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            if (z0Var == null) {
                ensureAccountInfoIsMutable();
                this.accountInfo_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addContainer(Container.Builder builder) {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            if (z0Var == null) {
                ensureContainerIsMutable();
                this.container_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addAccountInfo(int i10, DelegateInfo.Builder builder) {
            z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
            if (z0Var == null) {
                ensureAccountInfoIsMutable();
                this.accountInfo_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        public Builder addContainer(int i10, Container.Builder builder) {
            z0<Container, Container.Builder, ContainerOrBuilder> z0Var = this.containerBuilder_;
            if (z0Var == null) {
                ensureContainerIsMutable();
                this.container_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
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
                            if (iF == 10) {
                                DelegateInfo delegateInfo = (DelegateInfo) abstractC4892i.v(DelegateInfo.PARSER, c4919x);
                                z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> z0Var = this.accountInfoBuilder_;
                                if (z0Var == null) {
                                    ensureAccountInfoIsMutable();
                                    this.accountInfo_.add(delegateInfo);
                                } else {
                                    z0Var.f(delegateInfo);
                                }
                            } else if (iF == 18) {
                                Container container = (Container) abstractC4892i.v(Container.PARSER, c4919x);
                                z0<Container, Container.Builder, ContainerOrBuilder> z0Var2 = this.containerBuilder_;
                                if (z0Var2 == null) {
                                    ensureContainerIsMutable();
                                    this.container_.add(container);
                                } else {
                                    z0Var2.f(container);
                                }
                            } else if (iF == 26) {
                                abstractC4892i.w(getStartingItemIndexPathFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 4;
                            } else if (iF != 32) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                int iO = abstractC4892i.o();
                                if (ShuffleMode.forNumber(iO) == null) {
                                    mergeUnknownVarintField(4, iO);
                                } else {
                                    this.shuffleMode_ = iO;
                                    this.bitField0_ |= 8;
                                }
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class IndexPath extends I implements IndexPathOrBuilder {
        public static final int CONTAINERINDEX_FIELD_NUMBER = 1;
        public static final int ITEMINDEX_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private long containerIndex_;
        private long itemIndex_;
        private byte memoizedIsInitialized;
        private static final IndexPath DEFAULT_INSTANCE = new IndexPath();

        @Deprecated
        public static final InterfaceC4912s0<IndexPath> PARSER = new AbstractC4880c<IndexPath>() { // from class: com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.1
            @Override // com.google.protobuf.InterfaceC4912s0
            public IndexPath parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
                Builder builderNewBuilder = IndexPath.newBuilder();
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
        public static final class Builder extends I.b<Builder> implements IndexPathOrBuilder {
            private int bitField0_;
            private long containerIndex_;
            private long itemIndex_;

            public /* synthetic */ Builder(int i10) {
                this();
            }

            private void buildPartial0(IndexPath indexPath) {
                int i10;
                int i11 = this.bitField0_;
                if ((i11 & 1) != 0) {
                    indexPath.containerIndex_ = this.containerIndex_;
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                if ((i11 & 2) != 0) {
                    indexPath.itemIndex_ = this.itemIndex_;
                    i10 |= 2;
                }
                indexPath.bitField0_ |= i10;
            }

            public static final C4908q.b getDescriptor() {
                return PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor;
            }

            public Builder clearContainerIndex() {
                this.bitField0_ &= -2;
                this.containerIndex_ = 0L;
                onChanged();
                return this;
            }

            public Builder clearItemIndex() {
                this.bitField0_ &= -3;
                this.itemIndex_ = 0L;
                onChanged();
                return this;
            }

            @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
            public long getContainerIndex() {
                return this.containerIndex_;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C4908q.b getDescriptorForType() {
                return PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor;
            }

            @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
            public long getItemIndex() {
                return this.itemIndex_;
            }

            @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
            public boolean hasContainerIndex() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
            public boolean hasItemIndex() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.google.protobuf.I.b
            public I.f internalGetFieldAccessorTable() {
                I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_fieldAccessorTable;
                fVar.c(IndexPath.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder setContainerIndex(long j10) {
                this.containerIndex_ = j10;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setItemIndex(long j10) {
                this.itemIndex_ = j10;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public /* synthetic */ Builder(I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder addRepeatedField(C4908q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public IndexPath build() {
                IndexPath indexPathBuildPartial = buildPartial();
                if (indexPathBuildPartial.isInitialized()) {
                    return indexPathBuildPartial;
                }
                throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) indexPathBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
            public IndexPath buildPartial() {
                IndexPath indexPath = new IndexPath(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(indexPath);
                }
                onBuilt();
                return indexPath;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
            public Builder clearField(C4908q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public IndexPath getDefaultInstanceForType() {
                return IndexPath.getDefaultInstance();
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

            private Builder(I.c cVar) {
                super(cVar);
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
                this.containerIndex_ = 0L;
                this.itemIndex_ = 0L;
                return this;
            }

            @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo29clone() {
                return (Builder) super.mo29clone();
            }

            @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
            public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
                if (interfaceC4883d0 instanceof IndexPath) {
                    return mergeFrom((IndexPath) interfaceC4883d0);
                }
                super.mergeFrom(interfaceC4883d0);
                return this;
            }

            public Builder mergeFrom(IndexPath indexPath) {
                if (indexPath == IndexPath.getDefaultInstance()) {
                    return this;
                }
                if (indexPath.hasContainerIndex()) {
                    setContainerIndex(indexPath.getContainerIndex());
                }
                if (indexPath.hasItemIndex()) {
                    setItemIndex(indexPath.getItemIndex());
                }
                mo30mergeUnknownFields(indexPath.getUnknownFields());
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
                                    this.containerIndex_ = abstractC4892i.u();
                                    this.bitField0_ |= 1;
                                } else if (iF != 16) {
                                    if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                    }
                                } else {
                                    this.itemIndex_ = abstractC4892i.u();
                                    this.bitField0_ |= 2;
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

        public /* synthetic */ IndexPath(Builder builder) {
            this((I.b<?>) builder);
        }

        public static IndexPath getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C4908q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static IndexPath parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (IndexPath) I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static IndexPath parseFrom(ByteBuffer byteBuffer) throws L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC4912s0<IndexPath> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof IndexPath)) {
                return super.equals(obj);
            }
            IndexPath indexPath = (IndexPath) obj;
            if (hasContainerIndex() != indexPath.hasContainerIndex()) {
                return false;
            }
            if ((!hasContainerIndex() || getContainerIndex() == indexPath.getContainerIndex()) && hasItemIndex() == indexPath.hasItemIndex()) {
                return (!hasItemIndex() || getItemIndex() == indexPath.getItemIndex()) && getUnknownFields().equals(indexPath.getUnknownFields());
            }
            return false;
        }

        @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
        public long getContainerIndex() {
            return this.containerIndex_;
        }

        @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
        public long getItemIndex() {
            return this.itemIndex_;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
        public InterfaceC4912s0<IndexPath> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iM = (this.bitField0_ & 1) != 0 ? AbstractC4896k.m(1, this.containerIndex_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iM += AbstractC4896k.m(2, this.itemIndex_);
            }
            int serializedSize = getUnknownFields().getSerializedSize() + iM;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final M0 getUnknownFields() {
            return this.unknownFields;
        }

        @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
        public boolean hasContainerIndex() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.Tracklist.IndexPathOrBuilder
        public boolean hasItemIndex() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.google.protobuf.AbstractC4876a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasContainerIndex()) {
                iHashCode = b.a(iHashCode, 37, 1, 53) + K.c(getContainerIndex());
            }
            if (hasItemIndex()) {
                iHashCode = b.a(iHashCode, 37, 2, 53) + K.c(getItemIndex());
            }
            int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.I
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_fieldAccessorTable;
            fVar.c(IndexPath.class, Builder.class);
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
            return new IndexPath();
        }

        @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
        public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                abstractC4896k.T(1, this.containerIndex_);
            }
            if ((this.bitField0_ & 2) != 0) {
                abstractC4896k.T(2, this.itemIndex_);
            }
            getUnknownFields().writeTo(abstractC4896k);
        }

        private IndexPath(I.b<?> bVar) {
            super(bVar);
            this.containerIndex_ = 0L;
            this.itemIndex_ = 0L;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(IndexPath indexPath) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(indexPath);
        }

        public static IndexPath parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
            return PARSER.parseFrom(byteBuffer, c4919x);
        }

        public static IndexPath parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (IndexPath) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
        }

        public static IndexPath parseFrom(AbstractC4890h abstractC4890h) throws L {
            return PARSER.parseFrom(abstractC4890h);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public IndexPath getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static IndexPath parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
            return PARSER.parseFrom(abstractC4890h, c4919x);
        }

        @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static IndexPath parseFrom(byte[] bArr) throws L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.I
        public Builder newBuilderForType(I.c cVar) {
            return new Builder(cVar, 0);
        }

        private IndexPath() {
            this.containerIndex_ = 0L;
            this.itemIndex_ = 0L;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static IndexPath parseFrom(byte[] bArr, C4919x c4919x) throws L {
            return PARSER.parseFrom(bArr, c4919x);
        }

        public static IndexPath parseFrom(InputStream inputStream) throws IOException {
            return (IndexPath) I.parseWithIOException(PARSER, inputStream);
        }

        public static IndexPath parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
            return (IndexPath) I.parseWithIOException(PARSER, inputStream, c4919x);
        }

        public static IndexPath parseFrom(AbstractC4892i abstractC4892i) throws IOException {
            return (IndexPath) I.parseWithIOException(PARSER, abstractC4892i);
        }

        public static IndexPath parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
            return (IndexPath) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface IndexPathOrBuilder extends InterfaceC4895j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Map getAllFields();

        long getContainerIndex();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4883d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC4889g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C4908q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ Object getField(C4908q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        long getItemIndex();

        /* synthetic */ C4908q.g getOneofFieldDescriptor(C4908q.k kVar);

        /* synthetic */ Object getRepeatedField(C4908q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C4908q.g gVar);

        @Override // com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ M0 getUnknownFields();

        boolean hasContainerIndex();

        @Override // com.google.protobuf.InterfaceC4895j0
        /* synthetic */ boolean hasField(C4908q.g gVar);

        boolean hasItemIndex();

        /* synthetic */ boolean hasOneof(C4908q.k kVar);

        @Override // com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum ShuffleMode implements K.c {
        NONE(0),
        SONGS(1);

        public static final int NONE_VALUE = 0;
        public static final int SONGS_VALUE = 1;
        private final int value;
        private static final K.d<ShuffleMode> internalValueMap = new K.d<ShuffleMode>() { // from class: com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public ShuffleMode m148findValueByNumber(int i10) {
                return ShuffleMode.forNumber(i10);
            }
        };
        private static final ShuffleMode[] VALUES = values();

        ShuffleMode(int i10) {
            this.value = i10;
        }

        public static ShuffleMode forNumber(int i10) {
            if (i10 == 0) {
                return NONE;
            }
            if (i10 != 1) {
                return null;
            }
            return SONGS;
        }

        public static final C4908q.e getDescriptor() {
            return Tracklist.getDescriptor().r().get(0);
        }

        public static K.d<ShuffleMode> internalGetValueMap() {
            return internalValueMap;
        }

        public final C4908q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.K.c
        public final int getNumber() {
            return this.value;
        }

        public final C4908q.f getValueDescriptor() {
            return getDescriptor().q().get(ordinal());
        }

        @Deprecated
        public static ShuffleMode valueOf(int i10) {
            return forNumber(i10);
        }

        public static ShuffleMode valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ Tracklist(Builder builder) {
        this((I.b<?>) builder);
    }

    public static Tracklist getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Tracklist parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Tracklist) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Tracklist parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<Tracklist> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Tracklist)) {
            return super.equals(obj);
        }
        Tracklist tracklist = (Tracklist) obj;
        if (!getAccountInfoList().equals(tracklist.getAccountInfoList()) || !getContainerList().equals(tracklist.getContainerList()) || hasStartingItemIndexPath() != tracklist.hasStartingItemIndexPath()) {
            return false;
        }
        if ((!hasStartingItemIndexPath() || getStartingItemIndexPath().equals(tracklist.getStartingItemIndexPath())) && hasShuffleMode() == tracklist.hasShuffleMode()) {
            return (!hasShuffleMode() || this.shuffleMode_ == tracklist.shuffleMode_) && getUnknownFields().equals(tracklist.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public DelegateInfo getAccountInfo(int i10) {
        return this.accountInfo_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public int getAccountInfoCount() {
        return this.accountInfo_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public List<DelegateInfo> getAccountInfoList() {
        return this.accountInfo_;
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public DelegateInfoOrBuilder getAccountInfoOrBuilder(int i10) {
        return this.accountInfo_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public List<? extends DelegateInfoOrBuilder> getAccountInfoOrBuilderList() {
        return this.accountInfo_;
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public Container getContainer(int i10) {
        return this.container_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public int getContainerCount() {
        return this.container_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public List<Container> getContainerList() {
        return this.container_;
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public ContainerOrBuilder getContainerOrBuilder(int i10) {
        return this.container_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public List<? extends ContainerOrBuilder> getContainerOrBuilderList() {
        return this.container_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<Tracklist> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = 0;
        for (int i11 = 0; i11 < this.accountInfo_.size(); i11++) {
            iF += AbstractC4896k.o(1, this.accountInfo_.get(i11));
        }
        for (int i12 = 0; i12 < this.container_.size(); i12++) {
            iF += AbstractC4896k.o(2, this.container_.get(i12));
        }
        if ((this.bitField0_ & 1) != 0) {
            iF += AbstractC4896k.o(3, getStartingItemIndexPath());
        }
        if ((this.bitField0_ & 2) != 0) {
            iF += AbstractC4896k.f(4, this.shuffleMode_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iF;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public ShuffleMode getShuffleMode() {
        ShuffleMode shuffleModeForNumber = ShuffleMode.forNumber(this.shuffleMode_);
        return shuffleModeForNumber == null ? ShuffleMode.NONE : shuffleModeForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public IndexPath getStartingItemIndexPath() {
        IndexPath indexPath = this.startingItemIndexPath_;
        return indexPath == null ? IndexPath.getDefaultInstance() : indexPath;
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public IndexPathOrBuilder getStartingItemIndexPathOrBuilder() {
        IndexPath indexPath = this.startingItemIndexPath_;
        return indexPath == null ? IndexPath.getDefaultInstance() : indexPath;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public boolean hasShuffleMode() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
    public boolean hasStartingItemIndexPath() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getAccountInfoCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getAccountInfoList().hashCode();
        }
        if (getContainerCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getContainerList().hashCode();
        }
        if (hasStartingItemIndexPath()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getStartingItemIndexPath().hashCode();
        }
        if (hasShuffleMode()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + this.shuffleMode_;
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_fieldAccessorTable;
        fVar.c(Tracklist.class, Builder.class);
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
        return new Tracklist();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        for (int i10 = 0; i10 < this.accountInfo_.size(); i10++) {
            abstractC4896k.J(1, this.accountInfo_.get(i10));
        }
        for (int i11 = 0; i11 < this.container_.size(); i11++) {
            abstractC4896k.J(2, this.container_.get(i11));
        }
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.J(3, getStartingItemIndexPath());
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.H(4, this.shuffleMode_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private Tracklist(I.b<?> bVar) {
        super(bVar);
        this.shuffleMode_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(Tracklist tracklist) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(tracklist);
    }

    public static Tracklist parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static Tracklist parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (Tracklist) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static Tracklist parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public Tracklist getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static Tracklist parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    private Tracklist() {
        this.shuffleMode_ = 0;
        this.memoizedIsInitialized = (byte) -1;
        List list = Collections.EMPTY_LIST;
        this.accountInfo_ = list;
        this.container_ = list;
        this.shuffleMode_ = 0;
    }

    public static Tracklist parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static Tracklist parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static Tracklist parseFrom(InputStream inputStream) throws IOException {
        return (Tracklist) I.parseWithIOException(PARSER, inputStream);
    }

    public static Tracklist parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (Tracklist) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static Tracklist parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (Tracklist) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static Tracklist parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (Tracklist) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
