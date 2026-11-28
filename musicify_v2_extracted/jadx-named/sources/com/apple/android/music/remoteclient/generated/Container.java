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
import com.google.protobuf.InterfaceC18012s0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Container extends AbstractC17945I implements ContainerOrBuilder {
    public static final int CONTAINERTYPE_FIELD_NUMBER = 1;
    public static final int IDENTIFIERSET_FIELD_NUMBER = 2;
    public static final int ITEM_FIELD_NUMBER = 3;
    public static final int PLAYACTIVITYFEATURENAME_FIELD_NUMBER = 4;
    public static final int PLAYACTIVITYQUEUEGROUPINGID_FIELD_NUMBER = 5;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private int containerType_;
    private ContainerIdentifierSet identifierSet_;
    private List<Item> item_;
    private byte memoizedIsInitialized;
    private volatile Object playActivityFeatureName_;
    private volatile Object playActivityQueueGroupingID_;
    private static final Container DEFAULT_INSTANCE = new Container();

    @Deprecated
    public static final InterfaceC18012s0<Container> PARSER = new AbstractC17979c<Container>() { // from class: com.apple.android.music.remoteclient.generated.Container.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public Container parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = Container.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements ContainerOrBuilder {
        private int bitField0_;
        private int containerType_;
        private C17934C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> identifierSetBuilder_;
        private ContainerIdentifierSet identifierSet_;
        private C18026z0<Item, Item.Builder, ItemOrBuilder> itemBuilder_;
        private List<Item> item_;
        private Object playActivityFeatureName_;
        private Object playActivityQueueGroupingID_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(Container container) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                container.containerType_ = this.containerType_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                C17934C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
                container.identifierSet_ = c17934c0 == null ? this.identifierSet_ : (ContainerIdentifierSet) c17934c0.m23146b();
                i10 |= 2;
            }
            if ((i11 & 8) != 0) {
                container.playActivityFeatureName_ = this.playActivityFeatureName_;
                i10 |= 4;
            }
            if ((i11 & 16) != 0) {
                container.playActivityQueueGroupingID_ = this.playActivityQueueGroupingID_;
                i10 |= 8;
            }
            container.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(Container container) {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            if (c18026z0 != null) {
                container.item_ = c18026z0.m23998g();
                return;
            }
            if ((this.bitField0_ & 4) != 0) {
                this.item_ = Collections.unmodifiableList(this.item_);
                this.bitField0_ &= -5;
            }
            container.item_ = this.item_;
        }

        private void ensureItemIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.item_ = new ArrayList(this.item_);
                this.bitField0_ |= 4;
            }
        }

        public static final C18007q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Container_descriptor;
        }

        private C17934C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> getIdentifierSetFieldBuilder() {
            if (this.identifierSetBuilder_ == null) {
                this.identifierSetBuilder_ = new C17934C0<>(getIdentifierSet(), getParentForChildren(), isClean());
                this.identifierSet_ = null;
            }
            return this.identifierSetBuilder_;
        }

        private C18026z0<Item, Item.Builder, ItemOrBuilder> getItemFieldBuilder() {
            if (this.itemBuilder_ == null) {
                this.itemBuilder_ = new C18026z0<>(this.item_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                this.item_ = null;
            }
            return this.itemBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getIdentifierSetFieldBuilder();
                getItemFieldBuilder();
            }
        }

        public Builder addAllItem(Iterable<? extends Item> iterable) {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureItemIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.item_);
            onChanged();
            return this;
        }

        public Builder addItem(Item item) {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(item);
                return this;
            }
            item.getClass();
            ensureItemIsMutable();
            this.item_.add(item);
            onChanged();
            return this;
        }

        public Item.Builder addItemBuilder() {
            return (Item.Builder) getItemFieldBuilder().m23995d(Item.getDefaultInstance());
        }

        public Builder clearContainerType() {
            this.bitField0_ &= -2;
            this.containerType_ = 0;
            onChanged();
            return this;
        }

        public Builder clearIdentifierSet() {
            this.bitField0_ &= -3;
            this.identifierSet_ = null;
            C17934C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.identifierSetBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearItem() {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.item_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearPlayActivityFeatureName() {
            this.playActivityFeatureName_ = Container.getDefaultInstance().getPlayActivityFeatureName();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearPlayActivityQueueGroupingID() {
            this.playActivityQueueGroupingID_ = Container.getDefaultInstance().getPlayActivityQueueGroupingID();
            this.bitField0_ &= -17;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public ContainerType getContainerType() {
            ContainerType containerTypeForNumber = ContainerType.forNumber(this.containerType_);
            return containerTypeForNumber == null ? ContainerType.UNKNOWN : containerTypeForNumber;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Container_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public ContainerIdentifierSet getIdentifierSet() {
            C17934C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 != null) {
                return (ContainerIdentifierSet) c17934c0.m23149e();
            }
            ContainerIdentifierSet containerIdentifierSet = this.identifierSet_;
            return containerIdentifierSet == null ? ContainerIdentifierSet.getDefaultInstance() : containerIdentifierSet;
        }

        public ContainerIdentifierSet.Builder getIdentifierSetBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (ContainerIdentifierSet.Builder) getIdentifierSetFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public ContainerIdentifierSetOrBuilder getIdentifierSetOrBuilder() {
            C17934C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 != null) {
                return (ContainerIdentifierSetOrBuilder) c17934c0.m23150f();
            }
            ContainerIdentifierSet containerIdentifierSet = this.identifierSet_;
            return containerIdentifierSet == null ? ContainerIdentifierSet.getDefaultInstance() : containerIdentifierSet;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public Item getItem(int i10) {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            return c18026z0 == null ? this.item_.get(i10) : (Item) c18026z0.m24004m(i10, false);
        }

        public Item.Builder getItemBuilder(int i10) {
            return (Item.Builder) getItemFieldBuilder().m24002k(i10);
        }

        public List<Item.Builder> getItemBuilderList() {
            return getItemFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public int getItemCount() {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            return c18026z0 == null ? this.item_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public List<Item> getItemList() {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.item_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public ItemOrBuilder getItemOrBuilder(int i10) {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            return c18026z0 == null ? this.item_.get(i10) : (ItemOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public List<? extends ItemOrBuilder> getItemOrBuilderList() {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.item_);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public String getPlayActivityFeatureName() {
            Object obj = this.playActivityFeatureName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.playActivityFeatureName_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public AbstractC17989h getPlayActivityFeatureNameBytes() {
            Object obj = this.playActivityFeatureName_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.playActivityFeatureName_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public String getPlayActivityQueueGroupingID() {
            Object obj = this.playActivityQueueGroupingID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.playActivityQueueGroupingID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public AbstractC17989h getPlayActivityQueueGroupingIDBytes() {
            Object obj = this.playActivityQueueGroupingID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.playActivityQueueGroupingID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public boolean hasContainerType() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public boolean hasIdentifierSet() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public boolean hasPlayActivityFeatureName() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public boolean hasPlayActivityQueueGroupingID() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Container_fieldAccessorTable;
            fVar.m23256c(Container.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeIdentifierSet(ContainerIdentifierSet containerIdentifierSet) {
            ContainerIdentifierSet containerIdentifierSet2;
            C17934C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(containerIdentifierSet);
            } else if ((this.bitField0_ & 2) == 0 || (containerIdentifierSet2 = this.identifierSet_) == null || containerIdentifierSet2 == ContainerIdentifierSet.getDefaultInstance()) {
                this.identifierSet_ = containerIdentifierSet;
            } else {
                getIdentifierSetBuilder().mergeFrom(containerIdentifierSet);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder removeItem(int i10) {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureItemIsMutable();
            this.item_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setContainerType(ContainerType containerType) {
            containerType.getClass();
            this.bitField0_ |= 1;
            this.containerType_ = containerType.getNumber();
            onChanged();
            return this;
        }

        public Builder setIdentifierSet(ContainerIdentifierSet containerIdentifierSet) {
            C17934C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 == null) {
                containerIdentifierSet.getClass();
                this.identifierSet_ = containerIdentifierSet;
            } else {
                c17934c0.m23153i(containerIdentifierSet);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setItem(int i10, Item item) {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, item);
                return this;
            }
            item.getClass();
            ensureItemIsMutable();
            this.item_.set(i10, item);
            onChanged();
            return this;
        }

        public Builder setPlayActivityFeatureName(String str) {
            str.getClass();
            this.playActivityFeatureName_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setPlayActivityFeatureNameBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.playActivityFeatureName_ = abstractC17989h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setPlayActivityQueueGroupingID(String str) {
            str.getClass();
            this.playActivityQueueGroupingID_ = str;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setPlayActivityQueueGroupingIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.playActivityQueueGroupingID_ = abstractC17989h;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.containerType_ = 0;
            this.item_ = Collections.EMPTY_LIST;
            this.playActivityFeatureName_ = "";
            this.playActivityQueueGroupingID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public Container build() {
            Container containerBuildPartial = buildPartial();
            if (containerBuildPartial.isInitialized()) {
                return containerBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) containerBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public Container buildPartial() {
            Container container = new Container(this);
            buildPartialRepeatedFields(container);
            if (this.bitField0_ != 0) {
                buildPartial0(container);
            }
            onBuilt();
            return container;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public Container getDefaultInstanceForType() {
            return Container.getDefaultInstance();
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

        public Item.Builder addItemBuilder(int i10) {
            return (Item.Builder) getItemFieldBuilder().m23994c(i10, Item.getDefaultInstance());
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
            this.containerType_ = 0;
            this.identifierSet_ = null;
            C17934C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.identifierSetBuilder_ = null;
            }
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            if (c18026z0 == null) {
                this.item_ = Collections.EMPTY_LIST;
            } else {
                this.item_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -5;
            this.playActivityFeatureName_ = "";
            this.playActivityQueueGroupingID_ = "";
            return this;
        }

        public Builder addItem(int i10, Item item) {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            if (c18026z0 == null) {
                item.getClass();
                ensureItemIsMutable();
                this.item_.add(i10, item);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, item);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof Container) {
                return mergeFrom((Container) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setIdentifierSet(ContainerIdentifierSet.Builder builder) {
            C17934C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c17934c0 = this.identifierSetBuilder_;
            if (c17934c0 == null) {
                this.identifierSet_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setItem(int i10, Item.Builder builder) {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            if (c18026z0 == null) {
                ensureItemIsMutable();
                this.item_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.containerType_ = 0;
            this.item_ = Collections.EMPTY_LIST;
            this.playActivityFeatureName_ = "";
            this.playActivityQueueGroupingID_ = "";
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(Container container) {
            if (container == Container.getDefaultInstance()) {
                return this;
            }
            if (container.hasContainerType()) {
                setContainerType(container.getContainerType());
            }
            if (container.hasIdentifierSet()) {
                mergeIdentifierSet(container.getIdentifierSet());
            }
            if (this.itemBuilder_ == null) {
                if (!container.item_.isEmpty()) {
                    if (this.item_.isEmpty()) {
                        this.item_ = container.item_;
                        this.bitField0_ &= -5;
                    } else {
                        ensureItemIsMutable();
                        this.item_.addAll(container.item_);
                    }
                    onChanged();
                }
            } else if (!container.item_.isEmpty()) {
                if (!this.itemBuilder_.f57985b.isEmpty()) {
                    this.itemBuilder_.m23993b(container.item_);
                } else {
                    this.itemBuilder_.f57984a = null;
                    this.itemBuilder_ = null;
                    this.item_ = container.item_;
                    this.bitField0_ &= -5;
                    this.itemBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getItemFieldBuilder() : null;
                }
            }
            if (container.hasPlayActivityFeatureName()) {
                this.playActivityFeatureName_ = container.playActivityFeatureName_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (container.hasPlayActivityQueueGroupingID()) {
                this.playActivityQueueGroupingID_ = container.playActivityQueueGroupingID_;
                this.bitField0_ |= 16;
                onChanged();
            }
            mo32335mergeUnknownFields(container.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addItem(Item.Builder builder) {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            if (c18026z0 == null) {
                ensureItemIsMutable();
                this.item_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addItem(int i10, Item.Builder builder) {
            C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
            if (c18026z0 == null) {
                ensureItemIsMutable();
                this.item_.add(i10, builder.build());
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
                            if (iMo23461F == 8) {
                                int iMo23475o = abstractC17991i.mo23475o();
                                if (ContainerType.forNumber(iMo23475o) == null) {
                                    mergeUnknownVarintField(1, iMo23475o);
                                } else {
                                    this.containerType_ = iMo23475o;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iMo23461F == 18) {
                                abstractC17991i.mo23483w(getIdentifierSetFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 2;
                            } else if (iMo23461F == 26) {
                                Item item = (Item) abstractC17991i.mo23482v(Item.PARSER, c18021x);
                                C18026z0<Item, Item.Builder, ItemOrBuilder> c18026z0 = this.itemBuilder_;
                                if (c18026z0 == null) {
                                    ensureItemIsMutable();
                                    this.item_.add(item);
                                } else {
                                    c18026z0.m23997f(item);
                                }
                            } else if (iMo23461F == 34) {
                                this.playActivityFeatureName_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8;
                            } else if (iMo23461F != 42) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                this.playActivityQueueGroupingID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 16;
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
    public enum ContainerType implements C17949K.c {
        UNKNOWN(0),
        ALBUM(1),
        ARTIST(2),
        GENRE(3),
        COMPOSER(4),
        PLAYLIST(5),
        SHOW(6),
        SEASON(7),
        RADIO_STATION(8);

        public static final int ALBUM_VALUE = 1;
        public static final int ARTIST_VALUE = 2;
        public static final int COMPOSER_VALUE = 4;
        public static final int GENRE_VALUE = 3;
        public static final int PLAYLIST_VALUE = 5;
        public static final int RADIO_STATION_VALUE = 8;
        public static final int SEASON_VALUE = 7;
        public static final int SHOW_VALUE = 6;
        public static final int UNKNOWN_VALUE = 0;
        private final int value;
        private static final C17949K.d<ContainerType> internalValueMap = new C17949K.d<ContainerType>() { // from class: com.apple.android.music.remoteclient.generated.Container.ContainerType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public ContainerType m32354findValueByNumber(int i10) {
                return ContainerType.forNumber(i10);
            }
        };
        private static final ContainerType[] VALUES = values();

        ContainerType(int i10) {
            this.value = i10;
        }

        public static ContainerType forNumber(int i10) {
            switch (i10) {
                case 0:
                    return UNKNOWN;
                case 1:
                    return ALBUM;
                case 2:
                    return ARTIST;
                case 3:
                    return GENRE;
                case 4:
                    return COMPOSER;
                case 5:
                    return PLAYLIST;
                case 6:
                    return SHOW;
                case 7:
                    return SEASON;
                case 8:
                    return RADIO_STATION;
                default:
                    return null;
            }
        }

        public static final C18007q.e getDescriptor() {
            return Container.getDescriptor().m23947r().get(0);
        }

        public static C17949K.d<ContainerType> internalGetValueMap() {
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
        public static ContainerType valueOf(int i10) {
            return forNumber(i10);
        }

        public static ContainerType valueOf(C18007q.f fVar) {
            if (fVar.f57912d == getDescriptor()) {
                return VALUES[fVar.f57909a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ Container(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static Container getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_Container_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Container parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Container) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Container parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<Container> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Container)) {
            return super.equals(obj);
        }
        Container container = (Container) obj;
        if (hasContainerType() != container.hasContainerType()) {
            return false;
        }
        if ((hasContainerType() && this.containerType_ != container.containerType_) || hasIdentifierSet() != container.hasIdentifierSet()) {
            return false;
        }
        if ((hasIdentifierSet() && !getIdentifierSet().equals(container.getIdentifierSet())) || !getItemList().equals(container.getItemList()) || hasPlayActivityFeatureName() != container.hasPlayActivityFeatureName()) {
            return false;
        }
        if ((!hasPlayActivityFeatureName() || getPlayActivityFeatureName().equals(container.getPlayActivityFeatureName())) && hasPlayActivityQueueGroupingID() == container.hasPlayActivityQueueGroupingID()) {
            return (!hasPlayActivityQueueGroupingID() || getPlayActivityQueueGroupingID().equals(container.getPlayActivityQueueGroupingID())) && getUnknownFields().equals(container.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public ContainerType getContainerType() {
        ContainerType containerTypeForNumber = ContainerType.forNumber(this.containerType_);
        return containerTypeForNumber == null ? ContainerType.UNKNOWN : containerTypeForNumber;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public ContainerIdentifierSet getIdentifierSet() {
        ContainerIdentifierSet containerIdentifierSet = this.identifierSet_;
        return containerIdentifierSet == null ? ContainerIdentifierSet.getDefaultInstance() : containerIdentifierSet;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public ContainerIdentifierSetOrBuilder getIdentifierSetOrBuilder() {
        ContainerIdentifierSet containerIdentifierSet = this.identifierSet_;
        return containerIdentifierSet == null ? ContainerIdentifierSet.getDefaultInstance() : containerIdentifierSet;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public Item getItem(int i10) {
        return this.item_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public int getItemCount() {
        return this.item_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public List<Item> getItemList() {
        return this.item_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public ItemOrBuilder getItemOrBuilder(int i10) {
        return this.item_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public List<? extends ItemOrBuilder> getItemOrBuilderList() {
        return this.item_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<Container> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public String getPlayActivityFeatureName() {
        Object obj = this.playActivityFeatureName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.playActivityFeatureName_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public AbstractC17989h getPlayActivityFeatureNameBytes() {
        Object obj = this.playActivityFeatureName_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.playActivityFeatureName_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public String getPlayActivityQueueGroupingID() {
        Object obj = this.playActivityQueueGroupingID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.playActivityQueueGroupingID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public AbstractC17989h getPlayActivityQueueGroupingIDBytes() {
        Object obj = this.playActivityQueueGroupingID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.playActivityQueueGroupingID_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23563f = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23563f(1, this.containerType_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23563f += AbstractC17995k.m23572o(2, getIdentifierSet());
        }
        for (int i11 = 0; i11 < this.item_.size(); i11++) {
            iM23563f += AbstractC17995k.m23572o(3, this.item_.get(i11));
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(4, this.playActivityFeatureName_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23563f += AbstractC17945I.computeStringSize(5, this.playActivityQueueGroupingID_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23563f;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public boolean hasContainerType() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public boolean hasIdentifierSet() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public boolean hasPlayActivityFeatureName() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public boolean hasPlayActivityQueueGroupingID() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasContainerType()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + this.containerType_;
        }
        if (hasIdentifierSet()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getIdentifierSet().hashCode();
        }
        if (getItemCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getItemList().hashCode();
        }
        if (hasPlayActivityFeatureName()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getPlayActivityFeatureName().hashCode();
        }
        if (hasPlayActivityQueueGroupingID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getPlayActivityQueueGroupingID().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Container_fieldAccessorTable;
        fVar.m23256c(Container.class, Builder.class);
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
        return new Container();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.containerType_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23588J(2, getIdentifierSet());
        }
        for (int i10 = 0; i10 < this.item_.size(); i10++) {
            abstractC17995k.mo23588J(3, this.item_.get(i10));
        }
        if ((this.bitField0_ & 4) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 4, this.playActivityFeatureName_);
        }
        if ((this.bitField0_ & 8) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 5, this.playActivityQueueGroupingID_);
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private Container(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.containerType_ = 0;
        this.playActivityFeatureName_ = "";
        this.playActivityQueueGroupingID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(Container container) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(container);
    }

    public static Container parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static Container parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (Container) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static Container parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public Container getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static Container parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Container parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static Container parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    private Container() {
        this.containerType_ = 0;
        this.playActivityFeatureName_ = "";
        this.playActivityQueueGroupingID_ = "";
        this.memoizedIsInitialized = (byte) -1;
        this.containerType_ = 0;
        this.item_ = Collections.EMPTY_LIST;
        this.playActivityFeatureName_ = "";
        this.playActivityQueueGroupingID_ = "";
    }

    public static Container parseFrom(InputStream inputStream) throws IOException {
        return (Container) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static Container parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (Container) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static Container parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (Container) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static Container parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (Container) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
