package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17934C0;
import com.google.protobuf.C17949K;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.C18026z0;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC17988g0;
import com.google.protobuf.InterfaceC17994j0;
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Tracklist extends AbstractC17945I implements TracklistOrBuilder {
    public static final int ACCOUNTINFO_FIELD_NUMBER = 1;
    public static final int CONTAINER_FIELD_NUMBER = 2;
    private static final Tracklist DEFAULT_INSTANCE = new Tracklist();

    @Deprecated
    public static final InterfaceC18012s0<Tracklist> PARSER = new AbstractC17979c<Tracklist>() { // from class: com.apple.android.music.remoteclient.generated.Tracklist.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public Tracklist parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = Tracklist.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements TracklistOrBuilder {
        private C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> accountInfoBuilder_;
        private List<DelegateInfo> accountInfo_;
        private int bitField0_;
        private C18026z0<Container, Container.Builder, ContainerOrBuilder> containerBuilder_;
        private List<Container> container_;
        private int shuffleMode_;
        private C17934C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> startingItemIndexPathBuilder_;
        private IndexPath startingItemIndexPath_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(Tracklist tracklist) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 4) != 0) {
                C17934C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c17934c0 = this.startingItemIndexPathBuilder_;
                tracklist.startingItemIndexPath_ = c17934c0 == null ? this.startingItemIndexPath_ : (IndexPath) c17934c0.m23146b();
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
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            if (c18026z0 == null) {
                if ((this.bitField0_ & 1) != 0) {
                    this.accountInfo_ = Collections.unmodifiableList(this.accountInfo_);
                    this.bitField0_ &= -2;
                }
                tracklist.accountInfo_ = this.accountInfo_;
            } else {
                tracklist.accountInfo_ = c18026z0.m23998g();
            }
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z1 = this.containerBuilder_;
            if (c18026z1 != null) {
                tracklist.container_ = c18026z1.m23998g();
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

        private C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> getAccountInfoFieldBuilder() {
            if (this.accountInfoBuilder_ == null) {
                this.accountInfoBuilder_ = new C18026z0<>(this.accountInfo_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                this.accountInfo_ = null;
            }
            return this.accountInfoBuilder_;
        }

        private C18026z0<Container, Container.Builder, ContainerOrBuilder> getContainerFieldBuilder() {
            if (this.containerBuilder_ == null) {
                this.containerBuilder_ = new C18026z0<>(this.container_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                this.container_ = null;
            }
            return this.containerBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_descriptor;
        }

        private C17934C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> getStartingItemIndexPathFieldBuilder() {
            if (this.startingItemIndexPathBuilder_ == null) {
                this.startingItemIndexPathBuilder_ = new C17934C0<>(getStartingItemIndexPath(), getParentForChildren(), isClean());
                this.startingItemIndexPath_ = null;
            }
            return this.startingItemIndexPathBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getAccountInfoFieldBuilder();
                getContainerFieldBuilder();
                getStartingItemIndexPathFieldBuilder();
            }
        }

        public Builder addAccountInfo(DelegateInfo delegateInfo) {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(delegateInfo);
                return this;
            }
            delegateInfo.getClass();
            ensureAccountInfoIsMutable();
            this.accountInfo_.add(delegateInfo);
            onChanged();
            return this;
        }

        public DelegateInfo.Builder addAccountInfoBuilder() {
            return (DelegateInfo.Builder) getAccountInfoFieldBuilder().m23995d(DelegateInfo.getDefaultInstance());
        }

        public Builder addAllAccountInfo(Iterable<? extends DelegateInfo> iterable) {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureAccountInfoIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.accountInfo_);
            onChanged();
            return this;
        }

        public Builder addAllContainer(Iterable<? extends Container> iterable) {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureContainerIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.container_);
            onChanged();
            return this;
        }

        public Builder addContainer(Container container) {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(container);
                return this;
            }
            container.getClass();
            ensureContainerIsMutable();
            this.container_.add(container);
            onChanged();
            return this;
        }

        public Container.Builder addContainerBuilder() {
            return (Container.Builder) getContainerFieldBuilder().m23995d(Container.getDefaultInstance());
        }

        public Builder clearAccountInfo() {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.accountInfo_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearContainer() {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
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
            C17934C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c17934c0 = this.startingItemIndexPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.startingItemIndexPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public DelegateInfo getAccountInfo(int i10) {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            return c18026z0 == null ? this.accountInfo_.get(i10) : (DelegateInfo) c18026z0.m24004m(i10, false);
        }

        public DelegateInfo.Builder getAccountInfoBuilder(int i10) {
            return (DelegateInfo.Builder) getAccountInfoFieldBuilder().m24002k(i10);
        }

        public List<DelegateInfo.Builder> getAccountInfoBuilderList() {
            return getAccountInfoFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public int getAccountInfoCount() {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            return c18026z0 == null ? this.accountInfo_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public List<DelegateInfo> getAccountInfoList() {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.accountInfo_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public DelegateInfoOrBuilder getAccountInfoOrBuilder(int i10) {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            return c18026z0 == null ? this.accountInfo_.get(i10) : (DelegateInfoOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public List<? extends DelegateInfoOrBuilder> getAccountInfoOrBuilderList() {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.accountInfo_);
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public Container getContainer(int i10) {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            return c18026z0 == null ? this.container_.get(i10) : (Container) c18026z0.m24004m(i10, false);
        }

        public Container.Builder getContainerBuilder(int i10) {
            return (Container.Builder) getContainerFieldBuilder().m24002k(i10);
        }

        public List<Container.Builder> getContainerBuilderList() {
            return getContainerFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public int getContainerCount() {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            return c18026z0 == null ? this.container_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public List<Container> getContainerList() {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.container_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public ContainerOrBuilder getContainerOrBuilder(int i10) {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            return c18026z0 == null ? this.container_.get(i10) : (ContainerOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public List<? extends ContainerOrBuilder> getContainerOrBuilderList() {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.container_);
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public ShuffleMode getShuffleMode() {
            ShuffleMode shuffleModeForNumber = ShuffleMode.forNumber(this.shuffleMode_);
            return shuffleModeForNumber == null ? ShuffleMode.NONE : shuffleModeForNumber;
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public IndexPath getStartingItemIndexPath() {
            C17934C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c17934c0 = this.startingItemIndexPathBuilder_;
            if (c17934c0 != null) {
                return (IndexPath) c17934c0.m23149e();
            }
            IndexPath indexPath = this.startingItemIndexPath_;
            return indexPath == null ? IndexPath.getDefaultInstance() : indexPath;
        }

        public IndexPath.Builder getStartingItemIndexPathBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (IndexPath.Builder) getStartingItemIndexPathFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.TracklistOrBuilder
        public IndexPathOrBuilder getStartingItemIndexPathOrBuilder() {
            C17934C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c17934c0 = this.startingItemIndexPathBuilder_;
            if (c17934c0 != null) {
                return (IndexPathOrBuilder) c17934c0.m23150f();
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_fieldAccessorTable;
            fVar.m23256c(Tracklist.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeStartingItemIndexPath(IndexPath indexPath) {
            IndexPath indexPath2;
            C17934C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c17934c0 = this.startingItemIndexPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(indexPath);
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
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureAccountInfoIsMutable();
            this.accountInfo_.remove(i10);
            onChanged();
            return this;
        }

        public Builder removeContainer(int i10) {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureContainerIsMutable();
            this.container_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setAccountInfo(int i10, DelegateInfo delegateInfo) {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, delegateInfo);
                return this;
            }
            delegateInfo.getClass();
            ensureAccountInfoIsMutable();
            this.accountInfo_.set(i10, delegateInfo);
            onChanged();
            return this;
        }

        public Builder setContainer(int i10, Container container) {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, container);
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
            C17934C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c17934c0 = this.startingItemIndexPathBuilder_;
            if (c17934c0 == null) {
                indexPath.getClass();
                this.startingItemIndexPath_ = indexPath;
            } else {
                c17934c0.m23153i(indexPath);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            List list = Collections.EMPTY_LIST;
            this.accountInfo_ = list;
            this.container_ = list;
            this.shuffleMode_ = 0;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public Tracklist build() {
            Tracklist tracklistBuildPartial = buildPartial();
            if (tracklistBuildPartial.isInitialized()) {
                return tracklistBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) tracklistBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public Tracklist buildPartial() {
            Tracklist tracklist = new Tracklist(this);
            buildPartialRepeatedFields(tracklist);
            if (this.bitField0_ != 0) {
                buildPartial0(tracklist);
            }
            onBuilt();
            return tracklist;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public Tracklist getDefaultInstanceForType() {
            return Tracklist.getDefaultInstance();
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

        public DelegateInfo.Builder addAccountInfoBuilder(int i10) {
            return (DelegateInfo.Builder) getAccountInfoFieldBuilder().m23994c(i10, DelegateInfo.getDefaultInstance());
        }

        public Container.Builder addContainerBuilder(int i10) {
            return (Container.Builder) getContainerFieldBuilder().m23994c(i10, Container.getDefaultInstance());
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
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            if (c18026z0 == null) {
                this.accountInfo_ = Collections.EMPTY_LIST;
            } else {
                this.accountInfo_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -2;
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z1 = this.containerBuilder_;
            if (c18026z1 == null) {
                this.container_ = Collections.EMPTY_LIST;
            } else {
                this.container_ = null;
                c18026z1.m23999h();
            }
            this.bitField0_ &= -3;
            this.startingItemIndexPath_ = null;
            C17934C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c17934c0 = this.startingItemIndexPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.startingItemIndexPathBuilder_ = null;
            }
            this.shuffleMode_ = 0;
            return this;
        }

        public Builder addAccountInfo(int i10, DelegateInfo delegateInfo) {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            if (c18026z0 == null) {
                delegateInfo.getClass();
                ensureAccountInfoIsMutable();
                this.accountInfo_.add(i10, delegateInfo);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, delegateInfo);
            return this;
        }

        public Builder addContainer(int i10, Container container) {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            if (c18026z0 == null) {
                container.getClass();
                ensureContainerIsMutable();
                this.container_.add(i10, container);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, container);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof Tracklist) {
                return mergeFrom((Tracklist) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setAccountInfo(int i10, DelegateInfo.Builder builder) {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            if (c18026z0 == null) {
                ensureAccountInfoIsMutable();
                this.accountInfo_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder setContainer(int i10, Container.Builder builder) {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            if (c18026z0 == null) {
                ensureContainerIsMutable();
                this.container_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder setStartingItemIndexPath(IndexPath.Builder builder) {
            C17934C0<IndexPath, IndexPath.Builder, IndexPathOrBuilder> c17934c0 = this.startingItemIndexPathBuilder_;
            if (c17934c0 == null) {
                this.startingItemIndexPath_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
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
                if (!this.accountInfoBuilder_.f57985b.isEmpty()) {
                    this.accountInfoBuilder_.m23993b(tracklist.accountInfo_);
                } else {
                    this.accountInfoBuilder_.f57984a = null;
                    this.accountInfoBuilder_ = null;
                    this.accountInfo_ = tracklist.accountInfo_;
                    this.bitField0_ &= -2;
                    this.accountInfoBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getAccountInfoFieldBuilder() : null;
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
                if (!this.containerBuilder_.f57985b.isEmpty()) {
                    this.containerBuilder_.m23993b(tracklist.container_);
                } else {
                    this.containerBuilder_.f57984a = null;
                    this.containerBuilder_ = null;
                    this.container_ = tracklist.container_;
                    this.bitField0_ &= -3;
                    this.containerBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getContainerFieldBuilder() : null;
                }
            }
            if (tracklist.hasStartingItemIndexPath()) {
                mergeStartingItemIndexPath(tracklist.getStartingItemIndexPath());
            }
            if (tracklist.hasShuffleMode()) {
                setShuffleMode(tracklist.getShuffleMode());
            }
            mo32335mergeUnknownFields(tracklist.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addAccountInfo(DelegateInfo.Builder builder) {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            if (c18026z0 == null) {
                ensureAccountInfoIsMutable();
                this.accountInfo_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addContainer(Container.Builder builder) {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            if (c18026z0 == null) {
                ensureContainerIsMutable();
                this.container_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addAccountInfo(int i10, DelegateInfo.Builder builder) {
            C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
            if (c18026z0 == null) {
                ensureAccountInfoIsMutable();
                this.accountInfo_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
            return this;
        }

        public Builder addContainer(int i10, Container.Builder builder) {
            C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z0 = this.containerBuilder_;
            if (c18026z0 == null) {
                ensureContainerIsMutable();
                this.container_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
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
                            if (iMo23461F == 10) {
                                DelegateInfo delegateInfo = (DelegateInfo) abstractC17991i.mo23482v(DelegateInfo.PARSER, c18021x);
                                C18026z0<DelegateInfo, DelegateInfo.Builder, DelegateInfoOrBuilder> c18026z0 = this.accountInfoBuilder_;
                                if (c18026z0 == null) {
                                    ensureAccountInfoIsMutable();
                                    this.accountInfo_.add(delegateInfo);
                                } else {
                                    c18026z0.m23997f(delegateInfo);
                                }
                            } else if (iMo23461F == 18) {
                                Container container = (Container) abstractC17991i.mo23482v(Container.PARSER, c18021x);
                                C18026z0<Container, Container.Builder, ContainerOrBuilder> c18026z1 = this.containerBuilder_;
                                if (c18026z1 == null) {
                                    ensureContainerIsMutable();
                                    this.container_.add(container);
                                } else {
                                    c18026z1.m23997f(container);
                                }
                            } else if (iMo23461F == 26) {
                                abstractC17991i.mo23483w(getStartingItemIndexPathFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 4;
                            } else if (iMo23461F != 32) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (ShuffleMode.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(4, iMo23475o);
                                } else {
                                    this.shuffleMode_ = iMo23475o;
                                    this.bitField0_ |= 8;
                                }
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class IndexPath extends AbstractC17945I implements IndexPathOrBuilder {
        public static final int CONTAINERINDEX_FIELD_NUMBER = 1;
        public static final int ITEMINDEX_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int bitField0_;
        private long containerIndex_;
        private long itemIndex_;
        private byte memoizedIsInitialized;
        private static final IndexPath DEFAULT_INSTANCE = new IndexPath();

        @Deprecated
        public static final InterfaceC18012s0<IndexPath> PARSER = new AbstractC17979c<IndexPath>() { // from class: com.apple.android.music.remoteclient.generated.Tracklist.IndexPath.1
            @Override // com.google.protobuf.InterfaceC18012s0
            public IndexPath parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
                Builder builderNewBuilder = IndexPath.newBuilder();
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
        public static final class Builder extends AbstractC17945I.b<Builder> implements IndexPathOrBuilder {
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

            public static final C18007q.b getDescriptor() {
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

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public C18007q.b getDescriptorForType() {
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

            @Override // com.google.protobuf.AbstractC17945I.b
            public AbstractC17945I.f internalGetFieldAccessorTable() {
                AbstractC17945I.f fVar = PlaybackQueueProto.f49689x6165e7e3;
                fVar.m23256c(IndexPath.class, Builder.class);
                return fVar;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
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

            public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
                this(cVar);
            }

            private Builder() {
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder addRepeatedField(C18007q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public IndexPath build() {
                IndexPath indexPathBuildPartial = buildPartial();
                if (indexPathBuildPartial.isInitialized()) {
                    return indexPathBuildPartial;
                }
                throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) indexPathBuildPartial);
            }

            @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
            public IndexPath buildPartial() {
                IndexPath indexPath = new IndexPath(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(indexPath);
                }
                onBuilt();
                return indexPath;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
            public Builder clearField(C18007q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
            public IndexPath getDefaultInstanceForType() {
                return IndexPath.getDefaultInstance();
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

            private Builder(AbstractC17945I.c cVar) {
                super(cVar);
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
                this.containerIndex_ = 0L;
                this.itemIndex_ = 0L;
                return this;
            }

            @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
            /* JADX INFO: renamed from: clone */
            public Builder mo32334clone() {
                return (Builder) super.mo32334clone();
            }

            @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
            public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
                if (interfaceC17982d0 instanceof IndexPath) {
                    return mergeFrom((IndexPath) interfaceC17982d0);
                }
                super.mergeFrom(interfaceC17982d0);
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
                mo32335mergeUnknownFields(indexPath.getUnknownFields());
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
                                    this.containerIndex_ = abstractC17991i.mo23481u();
                                    this.bitField0_ |= 1;
                                } else if (iMo23461F != 16) {
                                    if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                    }
                                } else {
                                    this.itemIndex_ = abstractC17991i.mo23481u();
                                    this.bitField0_ |= 2;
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

        public /* synthetic */ IndexPath(Builder builder) {
            this((AbstractC17945I.b<?>) builder);
        }

        public static IndexPath getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final C18007q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_IndexPath_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static IndexPath parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (IndexPath) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static IndexPath parseFrom(ByteBuffer byteBuffer) throws C17951L {
            return PARSER.parseFrom(byteBuffer);
        }

        public static InterfaceC18012s0<IndexPath> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17975a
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

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
        public InterfaceC18012s0<IndexPath> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public int getSerializedSize() {
            int i10 = this.memoizedSize;
            if (i10 != -1) {
                return i10;
            }
            int iM23570m = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23570m(1, this.containerIndex_) : 0;
            if ((this.bitField0_ & 2) != 0) {
                iM23570m += AbstractC17995k.m23570m(2, this.itemIndex_);
            }
            int serializedSize = getUnknownFields().getSerializedSize() + iM23570m;
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final C17954M0 getUnknownFields() {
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

        @Override // com.google.protobuf.AbstractC17975a
        public int hashCode() {
            int i10 = this.memoizedHashCode;
            if (i10 != 0) {
                return i10;
            }
            int iHashCode = getDescriptor().hashCode() + 779;
            if (hasContainerIndex()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + C17949K.m23278c(getContainerIndex());
            }
            if (hasItemIndex()) {
                iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + C17949K.m23278c(getItemIndex());
            }
            int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.AbstractC17945I
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = PlaybackQueueProto.f49689x6165e7e3;
            fVar.m23256c(IndexPath.class, Builder.class);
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
            return new IndexPath();
        }

        @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
        public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
            if ((this.bitField0_ & 1) != 0) {
                abstractC17995k.mo23598T(1, this.containerIndex_);
            }
            if ((this.bitField0_ & 2) != 0) {
                abstractC17995k.mo23598T(2, this.itemIndex_);
            }
            getUnknownFields().writeTo(abstractC17995k);
        }

        private IndexPath(AbstractC17945I.b<?> bVar) {
            super(bVar);
            this.containerIndex_ = 0L;
            this.itemIndex_ = 0L;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(IndexPath indexPath) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(indexPath);
        }

        public static IndexPath parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(byteBuffer, c18021x);
        }

        public static IndexPath parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (IndexPath) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
        }

        public static IndexPath parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
            return PARSER.parseFrom(abstractC17989h);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public IndexPath getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder toBuilder() {
            int i10 = 0;
            return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
        }

        public static IndexPath parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(abstractC17989h, c18021x);
        }

        @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static IndexPath parseFrom(byte[] bArr) throws C17951L {
            return PARSER.parseFrom(bArr);
        }

        @Override // com.google.protobuf.AbstractC17945I
        public Builder newBuilderForType(AbstractC17945I.c cVar) {
            return new Builder(cVar, 0);
        }

        private IndexPath() {
            this.containerIndex_ = 0L;
            this.itemIndex_ = 0L;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static IndexPath parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
            return PARSER.parseFrom(bArr, c18021x);
        }

        public static IndexPath parseFrom(InputStream inputStream) throws IOException {
            return (IndexPath) AbstractC17945I.parseWithIOException(PARSER, inputStream);
        }

        public static IndexPath parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
            return (IndexPath) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
        }

        public static IndexPath parseFrom(AbstractC17991i abstractC17991i) throws IOException {
            return (IndexPath) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
        }

        public static IndexPath parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
            return (IndexPath) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface IndexPathOrBuilder extends InterfaceC17994j0 {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Map getAllFields();

        long getContainerIndex();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17982d0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ InterfaceC17988g0 getDefaultInstanceForType();

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C18007q.b getDescriptorForType();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ Object getField(C18007q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        long getItemIndex();

        /* synthetic */ C18007q.g getOneofFieldDescriptor(C18007q.k kVar);

        /* synthetic */ Object getRepeatedField(C18007q.g gVar, int i10);

        /* synthetic */ int getRepeatedFieldCount(C18007q.g gVar);

        @Override // com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ C17954M0 getUnknownFields();

        boolean hasContainerIndex();

        @Override // com.google.protobuf.InterfaceC17994j0
        /* synthetic */ boolean hasField(C18007q.g gVar);

        boolean hasItemIndex();

        /* synthetic */ boolean hasOneof(C18007q.k kVar);

        @Override // com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum ShuffleMode implements C17949K.c {
        NONE(0),
        SONGS(1);

        public static final int NONE_VALUE = 0;
        public static final int SONGS_VALUE = 1;
        private final int value;
        private static final C17949K.d<ShuffleMode> internalValueMap = new C17949K.d<ShuffleMode>() { // from class: com.apple.android.music.remoteclient.generated.Tracklist.ShuffleMode.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public ShuffleMode m32453findValueByNumber(int i10) {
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

        public static final C18007q.e getDescriptor() {
            return Tracklist.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<ShuffleMode> internalGetValueMap() {
            return internalValueMap;
        }

        public final C18007q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.C17949K.c
        public final int getNumber() {
            return this.value;
        }

        public final C18007q.f getValueDescriptor() {
            return getDescriptor().m23958q().get(ordinal());
        }

        @Deprecated
        public static ShuffleMode valueOf(int i10) {
            return forNumber(i10);
        }

        public static ShuffleMode valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ Tracklist(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static Tracklist getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Tracklist parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Tracklist) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Tracklist parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<Tracklist> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<Tracklist> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = 0;
        for (int i11 = 0; i11 < this.accountInfo_.size(); i11++) {
            iM23563f += AbstractC17995k.m23572o(1, this.accountInfo_.get(i11));
        }
        for (int i12 = 0; i12 < this.container_.size(); i12++) {
            iM23563f += AbstractC17995k.m23572o(2, this.container_.get(i12));
        }
        if ((this.bitField0_ & 1) != 0) {
            iM23563f += AbstractC17995k.m23572o(3, getStartingItemIndexPath());
        }
        if ((this.bitField0_ & 2) != 0) {
            iM23563f += AbstractC17995k.m23563f(4, this.shuffleMode_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23563f;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getAccountInfoCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getAccountInfoList().hashCode();
        }
        if (getContainerCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getContainerList().hashCode();
        }
        if (hasStartingItemIndexPath()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getStartingItemIndexPath().hashCode();
        }
        if (hasShuffleMode()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + this.shuffleMode_;
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Tracklist_fieldAccessorTable;
        fVar.m23256c(Tracklist.class, Builder.class);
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
        return new Tracklist();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        for (int i10 = 0; i10 < this.accountInfo_.size(); i10++) {
            abstractC17995k.mo23588J(1, this.accountInfo_.get(i10));
        }
        for (int i11 = 0; i11 < this.container_.size(); i11++) {
            abstractC17995k.mo23588J(2, this.container_.get(i11));
        }
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23588J(3, getStartingItemIndexPath());
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23586H(4, this.shuffleMode_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private Tracklist(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.shuffleMode_ = 0;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(Tracklist tracklist) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(tracklist);
    }

    public static Tracklist parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static Tracklist parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (Tracklist) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static Tracklist parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public Tracklist getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static Tracklist parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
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

    public static Tracklist parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static Tracklist parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static Tracklist parseFrom(InputStream inputStream) throws IOException {
        return (Tracklist) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static Tracklist parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (Tracklist) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static Tracklist parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (Tracklist) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static Tracklist parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (Tracklist) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
