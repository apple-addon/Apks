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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Container extends I implements ContainerOrBuilder {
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
    public static final InterfaceC4912s0<Container> PARSER = new AbstractC4880c<Container>() { // from class: com.apple.android.music.remoteclient.generated.Container.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public Container parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = Container.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements ContainerOrBuilder {
        private int bitField0_;
        private int containerType_;
        private C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> identifierSetBuilder_;
        private ContainerIdentifierSet identifierSet_;
        private z0<Item, Item.Builder, ItemOrBuilder> itemBuilder_;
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
                C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
                container.identifierSet_ = c10 == null ? this.identifierSet_ : (ContainerIdentifierSet) c10.b();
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
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            if (z0Var != null) {
                container.item_ = z0Var.g();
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

        public static final C4908q.b getDescriptor() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Container_descriptor;
        }

        private C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> getIdentifierSetFieldBuilder() {
            if (this.identifierSetBuilder_ == null) {
                this.identifierSetBuilder_ = new C0<>(getIdentifierSet(), getParentForChildren(), isClean());
                this.identifierSet_ = null;
            }
            return this.identifierSetBuilder_;
        }

        private z0<Item, Item.Builder, ItemOrBuilder> getItemFieldBuilder() {
            if (this.itemBuilder_ == null) {
                this.itemBuilder_ = new z0<>(this.item_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                this.item_ = null;
            }
            return this.itemBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getIdentifierSetFieldBuilder();
                getItemFieldBuilder();
            }
        }

        public Builder addAllItem(Iterable<? extends Item> iterable) {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureItemIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.item_);
            onChanged();
            return this;
        }

        public Builder addItem(Item item) {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            if (z0Var != null) {
                z0Var.f(item);
                return this;
            }
            item.getClass();
            ensureItemIsMutable();
            this.item_.add(item);
            onChanged();
            return this;
        }

        public Item.Builder addItemBuilder() {
            return (Item.Builder) getItemFieldBuilder().d(Item.getDefaultInstance());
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
            C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.identifierSetBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearItem() {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            if (z0Var != null) {
                z0Var.h();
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return PlaybackQueueProto.internal_static_PlaybackQueue_Container_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public ContainerIdentifierSet getIdentifierSet() {
            C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 != null) {
                return (ContainerIdentifierSet) c10.e();
            }
            ContainerIdentifierSet containerIdentifierSet = this.identifierSet_;
            return containerIdentifierSet == null ? ContainerIdentifierSet.getDefaultInstance() : containerIdentifierSet;
        }

        public ContainerIdentifierSet.Builder getIdentifierSetBuilder() {
            this.bitField0_ |= 2;
            onChanged();
            return (ContainerIdentifierSet.Builder) getIdentifierSetFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public ContainerIdentifierSetOrBuilder getIdentifierSetOrBuilder() {
            C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 != null) {
                return (ContainerIdentifierSetOrBuilder) c10.f();
            }
            ContainerIdentifierSet containerIdentifierSet = this.identifierSet_;
            return containerIdentifierSet == null ? ContainerIdentifierSet.getDefaultInstance() : containerIdentifierSet;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public Item getItem(int i10) {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            return z0Var == null ? this.item_.get(i10) : (Item) z0Var.m(i10, false);
        }

        public Item.Builder getItemBuilder(int i10) {
            return (Item.Builder) getItemFieldBuilder().k(i10);
        }

        public List<Item.Builder> getItemBuilderList() {
            return getItemFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public int getItemCount() {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            return z0Var == null ? this.item_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public List<Item> getItemList() {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.item_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public ItemOrBuilder getItemOrBuilder(int i10) {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            return z0Var == null ? this.item_.get(i10) : (ItemOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public List<? extends ItemOrBuilder> getItemOrBuilderList() {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.item_);
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public String getPlayActivityFeatureName() {
            Object obj = this.playActivityFeatureName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.playActivityFeatureName_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public AbstractC4890h getPlayActivityFeatureNameBytes() {
            Object obj = this.playActivityFeatureName_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playActivityFeatureName_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public String getPlayActivityQueueGroupingID() {
            Object obj = this.playActivityQueueGroupingID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.playActivityQueueGroupingID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
        public AbstractC4890h getPlayActivityQueueGroupingIDBytes() {
            Object obj = this.playActivityQueueGroupingID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.playActivityQueueGroupingID_ = c0647hG;
            return c0647hG;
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

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Container_fieldAccessorTable;
            fVar.c(Container.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeIdentifierSet(ContainerIdentifierSet containerIdentifierSet) {
            ContainerIdentifierSet containerIdentifierSet2;
            C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 != null) {
                c10.g(containerIdentifierSet);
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
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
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
            C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 == null) {
                containerIdentifierSet.getClass();
                this.identifierSet_ = containerIdentifierSet;
            } else {
                c10.i(containerIdentifierSet);
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setItem(int i10, Item item) {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, item);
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

        public Builder setPlayActivityFeatureNameBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.playActivityFeatureName_ = abstractC4890h;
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

        public Builder setPlayActivityQueueGroupingIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.playActivityQueueGroupingID_ = abstractC4890h;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.containerType_ = 0;
            this.item_ = Collections.EMPTY_LIST;
            this.playActivityFeatureName_ = "";
            this.playActivityQueueGroupingID_ = "";
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public Container build() {
            Container containerBuildPartial = buildPartial();
            if (containerBuildPartial.isInitialized()) {
                return containerBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) containerBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public Container buildPartial() {
            Container container = new Container(this);
            buildPartialRepeatedFields(container);
            if (this.bitField0_ != 0) {
                buildPartial0(container);
            }
            onBuilt();
            return container;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public Container getDefaultInstanceForType() {
            return Container.getDefaultInstance();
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

        public Item.Builder addItemBuilder(int i10) {
            return (Item.Builder) getItemFieldBuilder().c(i10, Item.getDefaultInstance());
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
            this.containerType_ = 0;
            this.identifierSet_ = null;
            C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.identifierSetBuilder_ = null;
            }
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            if (z0Var == null) {
                this.item_ = Collections.EMPTY_LIST;
            } else {
                this.item_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -5;
            this.playActivityFeatureName_ = "";
            this.playActivityQueueGroupingID_ = "";
            return this;
        }

        public Builder addItem(int i10, Item item) {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            if (z0Var == null) {
                item.getClass();
                ensureItemIsMutable();
                this.item_.add(i10, item);
                onChanged();
                return this;
            }
            z0Var.e(i10, item);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof Container) {
                return mergeFrom((Container) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setIdentifierSet(ContainerIdentifierSet.Builder builder) {
            C0<ContainerIdentifierSet, ContainerIdentifierSet.Builder, ContainerIdentifierSetOrBuilder> c10 = this.identifierSetBuilder_;
            if (c10 == null) {
                this.identifierSet_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setItem(int i10, Item.Builder builder) {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            if (z0Var == null) {
                ensureItemIsMutable();
                this.item_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        private Builder(I.c cVar) {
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
                if (!this.itemBuilder_.f56488b.isEmpty()) {
                    this.itemBuilder_.b(container.item_);
                } else {
                    this.itemBuilder_.f56487a = null;
                    this.itemBuilder_ = null;
                    this.item_ = container.item_;
                    this.bitField0_ &= -5;
                    this.itemBuilder_ = I.alwaysUseFieldBuilders ? getItemFieldBuilder() : null;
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
            mo30mergeUnknownFields(container.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addItem(Item.Builder builder) {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            if (z0Var == null) {
                ensureItemIsMutable();
                this.item_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addItem(int i10, Item.Builder builder) {
            z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
            if (z0Var == null) {
                ensureItemIsMutable();
                this.item_.add(i10, builder.build());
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
                            if (iF == 8) {
                                int iO = abstractC4892i.o();
                                if (ContainerType.forNumber(iO) == null) {
                                    mergeUnknownVarintField(1, iO);
                                } else {
                                    this.containerType_ = iO;
                                    this.bitField0_ |= 1;
                                }
                            } else if (iF == 18) {
                                abstractC4892i.w(getIdentifierSetFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 2;
                            } else if (iF == 26) {
                                Item item = (Item) abstractC4892i.v(Item.PARSER, c4919x);
                                z0<Item, Item.Builder, ItemOrBuilder> z0Var = this.itemBuilder_;
                                if (z0Var == null) {
                                    ensureItemIsMutable();
                                    this.item_.add(item);
                                } else {
                                    z0Var.f(item);
                                }
                            } else if (iF == 34) {
                                this.playActivityFeatureName_ = abstractC4892i.m();
                                this.bitField0_ |= 8;
                            } else if (iF != 42) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                this.playActivityQueueGroupingID_ = abstractC4892i.m();
                                this.bitField0_ |= 16;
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
    public enum ContainerType implements K.c {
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
        private static final K.d<ContainerType> internalValueMap = new K.d<ContainerType>() { // from class: com.apple.android.music.remoteclient.generated.Container.ContainerType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public ContainerType m49findValueByNumber(int i10) {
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

        public static final C4908q.e getDescriptor() {
            return Container.getDescriptor().r().get(0);
        }

        public static K.d<ContainerType> internalGetValueMap() {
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
        public static ContainerType valueOf(int i10) {
            return forNumber(i10);
        }

        public static ContainerType valueOf(C4908q.f fVar) {
            if (fVar.f56416d == getDescriptor()) {
                return VALUES[fVar.f56413a];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public /* synthetic */ Container(Builder builder) {
        this((I.b<?>) builder);
    }

    public static Container getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return PlaybackQueueProto.internal_static_PlaybackQueue_Container_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static Container parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (Container) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static Container parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<Container> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<Container> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public String getPlayActivityFeatureName() {
        Object obj = this.playActivityFeatureName_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.playActivityFeatureName_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public AbstractC4890h getPlayActivityFeatureNameBytes() {
        Object obj = this.playActivityFeatureName_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.playActivityFeatureName_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public String getPlayActivityQueueGroupingID() {
        Object obj = this.playActivityQueueGroupingID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.playActivityQueueGroupingID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.ContainerOrBuilder
    public AbstractC4890h getPlayActivityQueueGroupingIDBytes() {
        Object obj = this.playActivityQueueGroupingID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.playActivityQueueGroupingID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iF = (this.bitField0_ & 1) != 0 ? AbstractC4896k.f(1, this.containerType_) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iF += AbstractC4896k.o(2, getIdentifierSet());
        }
        for (int i11 = 0; i11 < this.item_.size(); i11++) {
            iF += AbstractC4896k.o(3, this.item_.get(i11));
        }
        if ((this.bitField0_ & 4) != 0) {
            iF += I.computeStringSize(4, this.playActivityFeatureName_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iF += I.computeStringSize(5, this.playActivityQueueGroupingID_);
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iF;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasContainerType()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + this.containerType_;
        }
        if (hasIdentifierSet()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getIdentifierSet().hashCode();
        }
        if (getItemCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getItemList().hashCode();
        }
        if (hasPlayActivityFeatureName()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getPlayActivityFeatureName().hashCode();
        }
        if (hasPlayActivityQueueGroupingID()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getPlayActivityQueueGroupingID().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = PlaybackQueueProto.internal_static_PlaybackQueue_Container_fieldAccessorTable;
        fVar.c(Container.class, Builder.class);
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
        return new Container();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.containerType_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.J(2, getIdentifierSet());
        }
        for (int i10 = 0; i10 < this.item_.size(); i10++) {
            abstractC4896k.J(3, this.item_.get(i10));
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 4, this.playActivityFeatureName_);
        }
        if ((this.bitField0_ & 8) != 0) {
            I.writeString(abstractC4896k, 5, this.playActivityQueueGroupingID_);
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private Container(I.b<?> bVar) {
        super(bVar);
        this.containerType_ = 0;
        this.playActivityFeatureName_ = "";
        this.playActivityQueueGroupingID_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(Container container) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(container);
    }

    public static Container parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static Container parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (Container) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static Container parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public Container getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static Container parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static Container parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static Container parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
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
        return (Container) I.parseWithIOException(PARSER, inputStream);
    }

    public static Container parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (Container) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static Container parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (Container) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static Container parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (Container) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
