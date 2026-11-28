package com.apple.android.music.remoteclient.generated;

import H4.b;
import com.google.protobuf.AbstractC4876a;
import com.google.protobuf.AbstractC4878b;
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
import com.google.protobuf.z0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ClientUpdatesConfigurationProtobuf extends I implements ClientUpdatesConfigurationProtobufOrBuilder {
    public static final int ARTWORKUPDATES_FIELD_NUMBER = 2;
    public static final int KEYBOARDUPDATES_FIELD_NUMBER = 4;
    public static final int NOWPLAYINGUPDATES_FIELD_NUMBER = 1;
    public static final int OUTPUTDEVICEUPDATES_FIELD_NUMBER = 5;
    public static final int SUBSCRIBEDPLAYERPATHS_FIELD_NUMBER = 7;
    public static final int SYSTEMENDPOINTUPDATES_FIELD_NUMBER = 6;
    public static final int VOLUMEUPDATES_FIELD_NUMBER = 3;
    private static final long serialVersionUID = 0;
    private boolean artworkUpdates_;
    private int bitField0_;
    private boolean keyboardUpdates_;
    private byte memoizedIsInitialized;
    private boolean nowPlayingUpdates_;
    private boolean outputDeviceUpdates_;
    private List<NowPlayingPlayerPathProtobuf> subscribedPlayerPaths_;
    private boolean systemEndpointUpdates_;
    private boolean volumeUpdates_;
    private static final ClientUpdatesConfigurationProtobuf DEFAULT_INSTANCE = new ClientUpdatesConfigurationProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<ClientUpdatesConfigurationProtobuf> PARSER = new AbstractC4880c<ClientUpdatesConfigurationProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public ClientUpdatesConfigurationProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = ClientUpdatesConfigurationProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements ClientUpdatesConfigurationProtobufOrBuilder {
        private boolean artworkUpdates_;
        private int bitField0_;
        private boolean keyboardUpdates_;
        private boolean nowPlayingUpdates_;
        private boolean outputDeviceUpdates_;
        private z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> subscribedPlayerPathsBuilder_;
        private List<NowPlayingPlayerPathProtobuf> subscribedPlayerPaths_;
        private boolean systemEndpointUpdates_;
        private boolean volumeUpdates_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                clientUpdatesConfigurationProtobuf.nowPlayingUpdates_ = this.nowPlayingUpdates_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                clientUpdatesConfigurationProtobuf.artworkUpdates_ = this.artworkUpdates_;
                i10 |= 2;
            }
            if ((i11 & 4) != 0) {
                clientUpdatesConfigurationProtobuf.volumeUpdates_ = this.volumeUpdates_;
                i10 |= 4;
            }
            if ((i11 & 8) != 0) {
                clientUpdatesConfigurationProtobuf.keyboardUpdates_ = this.keyboardUpdates_;
                i10 |= 8;
            }
            if ((i11 & 16) != 0) {
                clientUpdatesConfigurationProtobuf.outputDeviceUpdates_ = this.outputDeviceUpdates_;
                i10 |= 16;
            }
            if ((i11 & 32) != 0) {
                clientUpdatesConfigurationProtobuf.systemEndpointUpdates_ = this.systemEndpointUpdates_;
                i10 |= 32;
            }
            clientUpdatesConfigurationProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            if (z0Var != null) {
                clientUpdatesConfigurationProtobuf.subscribedPlayerPaths_ = z0Var.g();
                return;
            }
            if ((this.bitField0_ & 64) != 0) {
                this.subscribedPlayerPaths_ = Collections.unmodifiableList(this.subscribedPlayerPaths_);
                this.bitField0_ &= -65;
            }
            clientUpdatesConfigurationProtobuf.subscribedPlayerPaths_ = this.subscribedPlayerPaths_;
        }

        private void ensureSubscribedPlayerPathsIsMutable() {
            if ((this.bitField0_ & 64) == 0) {
                this.subscribedPlayerPaths_ = new ArrayList(this.subscribedPlayerPaths_);
                this.bitField0_ |= 64;
            }
        }

        public static final C4908q.b getDescriptor() {
            return MRClientUpdatesConfigurationProto.internal_static_ClientUpdatesConfigurationProtobuf_descriptor;
        }

        private z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getSubscribedPlayerPathsFieldBuilder() {
            if (this.subscribedPlayerPathsBuilder_ == null) {
                this.subscribedPlayerPathsBuilder_ = new z0<>(this.subscribedPlayerPaths_, (this.bitField0_ & 64) != 0, getParentForChildren(), isClean());
                this.subscribedPlayerPaths_ = null;
            }
            return this.subscribedPlayerPathsBuilder_;
        }

        public Builder addAllSubscribedPlayerPaths(Iterable<? extends NowPlayingPlayerPathProtobuf> iterable) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureSubscribedPlayerPathsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.subscribedPlayerPaths_);
            onChanged();
            return this;
        }

        public Builder addSubscribedPlayerPaths(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            if (z0Var != null) {
                z0Var.f(nowPlayingPlayerPathProtobuf);
                return this;
            }
            nowPlayingPlayerPathProtobuf.getClass();
            ensureSubscribedPlayerPathsIsMutable();
            this.subscribedPlayerPaths_.add(nowPlayingPlayerPathProtobuf);
            onChanged();
            return this;
        }

        public NowPlayingPlayerPathProtobuf.Builder addSubscribedPlayerPathsBuilder() {
            return (NowPlayingPlayerPathProtobuf.Builder) getSubscribedPlayerPathsFieldBuilder().d(NowPlayingPlayerPathProtobuf.getDefaultInstance());
        }

        public Builder clearArtworkUpdates() {
            this.bitField0_ &= -3;
            this.artworkUpdates_ = false;
            onChanged();
            return this;
        }

        public Builder clearKeyboardUpdates() {
            this.bitField0_ &= -9;
            this.keyboardUpdates_ = false;
            onChanged();
            return this;
        }

        public Builder clearNowPlayingUpdates() {
            this.bitField0_ &= -2;
            this.nowPlayingUpdates_ = false;
            onChanged();
            return this;
        }

        public Builder clearOutputDeviceUpdates() {
            this.bitField0_ &= -17;
            this.outputDeviceUpdates_ = false;
            onChanged();
            return this;
        }

        public Builder clearSubscribedPlayerPaths() {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.subscribedPlayerPaths_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -65;
            onChanged();
            return this;
        }

        public Builder clearSystemEndpointUpdates() {
            this.bitField0_ &= -33;
            this.systemEndpointUpdates_ = false;
            onChanged();
            return this;
        }

        public Builder clearVolumeUpdates() {
            this.bitField0_ &= -5;
            this.volumeUpdates_ = false;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean getArtworkUpdates() {
            return this.artworkUpdates_;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRClientUpdatesConfigurationProto.internal_static_ClientUpdatesConfigurationProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean getKeyboardUpdates() {
            return this.keyboardUpdates_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean getNowPlayingUpdates() {
            return this.nowPlayingUpdates_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean getOutputDeviceUpdates() {
            return this.outputDeviceUpdates_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getSubscribedPlayerPaths(int i10) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            return z0Var == null ? this.subscribedPlayerPaths_.get(i10) : (NowPlayingPlayerPathProtobuf) z0Var.m(i10, false);
        }

        public NowPlayingPlayerPathProtobuf.Builder getSubscribedPlayerPathsBuilder(int i10) {
            return (NowPlayingPlayerPathProtobuf.Builder) getSubscribedPlayerPathsFieldBuilder().k(i10);
        }

        public List<NowPlayingPlayerPathProtobuf.Builder> getSubscribedPlayerPathsBuilderList() {
            return getSubscribedPlayerPathsFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public int getSubscribedPlayerPathsCount() {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            return z0Var == null ? this.subscribedPlayerPaths_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public List<NowPlayingPlayerPathProtobuf> getSubscribedPlayerPathsList() {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.subscribedPlayerPaths_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getSubscribedPlayerPathsOrBuilder(int i10) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            return z0Var == null ? this.subscribedPlayerPaths_.get(i10) : (NowPlayingPlayerPathProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public List<? extends NowPlayingPlayerPathProtobufOrBuilder> getSubscribedPlayerPathsOrBuilderList() {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.subscribedPlayerPaths_);
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean getSystemEndpointUpdates() {
            return this.systemEndpointUpdates_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean getVolumeUpdates() {
            return this.volumeUpdates_;
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean hasArtworkUpdates() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean hasKeyboardUpdates() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean hasNowPlayingUpdates() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean hasOutputDeviceUpdates() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean hasSystemEndpointUpdates() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public boolean hasVolumeUpdates() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRClientUpdatesConfigurationProto.internal_static_ClientUpdatesConfigurationProtobuf_fieldAccessorTable;
            fVar.c(ClientUpdatesConfigurationProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder removeSubscribedPlayerPaths(int i10) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureSubscribedPlayerPathsIsMutable();
            this.subscribedPlayerPaths_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setArtworkUpdates(boolean z10) {
            this.artworkUpdates_ = z10;
            this.bitField0_ |= 2;
            onChanged();
            return this;
        }

        public Builder setKeyboardUpdates(boolean z10) {
            this.keyboardUpdates_ = z10;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setNowPlayingUpdates(boolean z10) {
            this.nowPlayingUpdates_ = z10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        public Builder setOutputDeviceUpdates(boolean z10) {
            this.outputDeviceUpdates_ = z10;
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder setSubscribedPlayerPaths(int i10, NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, nowPlayingPlayerPathProtobuf);
                return this;
            }
            nowPlayingPlayerPathProtobuf.getClass();
            ensureSubscribedPlayerPathsIsMutable();
            this.subscribedPlayerPaths_.set(i10, nowPlayingPlayerPathProtobuf);
            onChanged();
            return this;
        }

        public Builder setSystemEndpointUpdates(boolean z10) {
            this.systemEndpointUpdates_ = z10;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public Builder setVolumeUpdates(boolean z10) {
            this.volumeUpdates_ = z10;
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.subscribedPlayerPaths_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public ClientUpdatesConfigurationProtobuf build() {
            ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobufBuildPartial = buildPartial();
            if (clientUpdatesConfigurationProtobufBuildPartial.isInitialized()) {
                return clientUpdatesConfigurationProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) clientUpdatesConfigurationProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public ClientUpdatesConfigurationProtobuf buildPartial() {
            ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf = new ClientUpdatesConfigurationProtobuf(this);
            buildPartialRepeatedFields(clientUpdatesConfigurationProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(clientUpdatesConfigurationProtobuf);
            }
            onBuilt();
            return clientUpdatesConfigurationProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ClientUpdatesConfigurationProtobuf getDefaultInstanceForType() {
            return ClientUpdatesConfigurationProtobuf.getDefaultInstance();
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

        public NowPlayingPlayerPathProtobuf.Builder addSubscribedPlayerPathsBuilder(int i10) {
            return (NowPlayingPlayerPathProtobuf.Builder) getSubscribedPlayerPathsFieldBuilder().c(i10, NowPlayingPlayerPathProtobuf.getDefaultInstance());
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

        private Builder(I.c cVar) {
            super(cVar);
            this.subscribedPlayerPaths_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public Builder mo27clear() {
            super.mo27clear();
            this.bitField0_ = 0;
            this.nowPlayingUpdates_ = false;
            this.artworkUpdates_ = false;
            this.volumeUpdates_ = false;
            this.keyboardUpdates_ = false;
            this.outputDeviceUpdates_ = false;
            this.systemEndpointUpdates_ = false;
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            if (z0Var == null) {
                this.subscribedPlayerPaths_ = Collections.EMPTY_LIST;
            } else {
                this.subscribedPlayerPaths_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -65;
            return this;
        }

        public Builder addSubscribedPlayerPaths(int i10, NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            if (z0Var == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                ensureSubscribedPlayerPathsIsMutable();
                this.subscribedPlayerPaths_.add(i10, nowPlayingPlayerPathProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, nowPlayingPlayerPathProtobuf);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof ClientUpdatesConfigurationProtobuf) {
                return mergeFrom((ClientUpdatesConfigurationProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setSubscribedPlayerPaths(int i10, NowPlayingPlayerPathProtobuf.Builder builder) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            if (z0Var == null) {
                ensureSubscribedPlayerPathsIsMutable();
                this.subscribedPlayerPaths_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder mergeFrom(ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf) {
            if (clientUpdatesConfigurationProtobuf == ClientUpdatesConfigurationProtobuf.getDefaultInstance()) {
                return this;
            }
            if (clientUpdatesConfigurationProtobuf.hasNowPlayingUpdates()) {
                setNowPlayingUpdates(clientUpdatesConfigurationProtobuf.getNowPlayingUpdates());
            }
            if (clientUpdatesConfigurationProtobuf.hasArtworkUpdates()) {
                setArtworkUpdates(clientUpdatesConfigurationProtobuf.getArtworkUpdates());
            }
            if (clientUpdatesConfigurationProtobuf.hasVolumeUpdates()) {
                setVolumeUpdates(clientUpdatesConfigurationProtobuf.getVolumeUpdates());
            }
            if (clientUpdatesConfigurationProtobuf.hasKeyboardUpdates()) {
                setKeyboardUpdates(clientUpdatesConfigurationProtobuf.getKeyboardUpdates());
            }
            if (clientUpdatesConfigurationProtobuf.hasOutputDeviceUpdates()) {
                setOutputDeviceUpdates(clientUpdatesConfigurationProtobuf.getOutputDeviceUpdates());
            }
            if (clientUpdatesConfigurationProtobuf.hasSystemEndpointUpdates()) {
                setSystemEndpointUpdates(clientUpdatesConfigurationProtobuf.getSystemEndpointUpdates());
            }
            if (this.subscribedPlayerPathsBuilder_ == null) {
                if (!clientUpdatesConfigurationProtobuf.subscribedPlayerPaths_.isEmpty()) {
                    if (this.subscribedPlayerPaths_.isEmpty()) {
                        this.subscribedPlayerPaths_ = clientUpdatesConfigurationProtobuf.subscribedPlayerPaths_;
                        this.bitField0_ &= -65;
                    } else {
                        ensureSubscribedPlayerPathsIsMutable();
                        this.subscribedPlayerPaths_.addAll(clientUpdatesConfigurationProtobuf.subscribedPlayerPaths_);
                    }
                    onChanged();
                }
            } else if (!clientUpdatesConfigurationProtobuf.subscribedPlayerPaths_.isEmpty()) {
                if (!this.subscribedPlayerPathsBuilder_.f56488b.isEmpty()) {
                    this.subscribedPlayerPathsBuilder_.b(clientUpdatesConfigurationProtobuf.subscribedPlayerPaths_);
                } else {
                    this.subscribedPlayerPathsBuilder_.f56487a = null;
                    this.subscribedPlayerPathsBuilder_ = null;
                    this.subscribedPlayerPaths_ = clientUpdatesConfigurationProtobuf.subscribedPlayerPaths_;
                    this.bitField0_ &= -65;
                    this.subscribedPlayerPathsBuilder_ = I.alwaysUseFieldBuilders ? getSubscribedPlayerPathsFieldBuilder() : null;
                }
            }
            mo30mergeUnknownFields(clientUpdatesConfigurationProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addSubscribedPlayerPaths(NowPlayingPlayerPathProtobuf.Builder builder) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            if (z0Var == null) {
                ensureSubscribedPlayerPathsIsMutable();
                this.subscribedPlayerPaths_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addSubscribedPlayerPaths(int i10, NowPlayingPlayerPathProtobuf.Builder builder) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
            if (z0Var == null) {
                ensureSubscribedPlayerPathsIsMutable();
                this.subscribedPlayerPaths_.add(i10, builder.build());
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
                                this.nowPlayingUpdates_ = abstractC4892i.l();
                                this.bitField0_ |= 1;
                            } else if (iF == 16) {
                                this.artworkUpdates_ = abstractC4892i.l();
                                this.bitField0_ |= 2;
                            } else if (iF == 24) {
                                this.volumeUpdates_ = abstractC4892i.l();
                                this.bitField0_ |= 4;
                            } else if (iF == 32) {
                                this.keyboardUpdates_ = abstractC4892i.l();
                                this.bitField0_ |= 8;
                            } else if (iF == 40) {
                                this.outputDeviceUpdates_ = abstractC4892i.l();
                                this.bitField0_ |= 16;
                            } else if (iF == 48) {
                                this.systemEndpointUpdates_ = abstractC4892i.l();
                                this.bitField0_ |= 32;
                            } else if (iF != 58) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = (NowPlayingPlayerPathProtobuf) abstractC4892i.v(NowPlayingPlayerPathProtobuf.PARSER, c4919x);
                                z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.subscribedPlayerPathsBuilder_;
                                if (z0Var == null) {
                                    ensureSubscribedPlayerPathsIsMutable();
                                    this.subscribedPlayerPaths_.add(nowPlayingPlayerPathProtobuf);
                                } else {
                                    z0Var.f(nowPlayingPlayerPathProtobuf);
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

    public /* synthetic */ ClientUpdatesConfigurationProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static ClientUpdatesConfigurationProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRClientUpdatesConfigurationProto.internal_static_ClientUpdatesConfigurationProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ClientUpdatesConfigurationProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ClientUpdatesConfigurationProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<ClientUpdatesConfigurationProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientUpdatesConfigurationProtobuf)) {
            return super.equals(obj);
        }
        ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf = (ClientUpdatesConfigurationProtobuf) obj;
        if (hasNowPlayingUpdates() != clientUpdatesConfigurationProtobuf.hasNowPlayingUpdates()) {
            return false;
        }
        if ((hasNowPlayingUpdates() && getNowPlayingUpdates() != clientUpdatesConfigurationProtobuf.getNowPlayingUpdates()) || hasArtworkUpdates() != clientUpdatesConfigurationProtobuf.hasArtworkUpdates()) {
            return false;
        }
        if ((hasArtworkUpdates() && getArtworkUpdates() != clientUpdatesConfigurationProtobuf.getArtworkUpdates()) || hasVolumeUpdates() != clientUpdatesConfigurationProtobuf.hasVolumeUpdates()) {
            return false;
        }
        if ((hasVolumeUpdates() && getVolumeUpdates() != clientUpdatesConfigurationProtobuf.getVolumeUpdates()) || hasKeyboardUpdates() != clientUpdatesConfigurationProtobuf.hasKeyboardUpdates()) {
            return false;
        }
        if ((hasKeyboardUpdates() && getKeyboardUpdates() != clientUpdatesConfigurationProtobuf.getKeyboardUpdates()) || hasOutputDeviceUpdates() != clientUpdatesConfigurationProtobuf.hasOutputDeviceUpdates()) {
            return false;
        }
        if ((!hasOutputDeviceUpdates() || getOutputDeviceUpdates() == clientUpdatesConfigurationProtobuf.getOutputDeviceUpdates()) && hasSystemEndpointUpdates() == clientUpdatesConfigurationProtobuf.hasSystemEndpointUpdates()) {
            return (!hasSystemEndpointUpdates() || getSystemEndpointUpdates() == clientUpdatesConfigurationProtobuf.getSystemEndpointUpdates()) && getSubscribedPlayerPathsList().equals(clientUpdatesConfigurationProtobuf.getSubscribedPlayerPathsList()) && getUnknownFields().equals(clientUpdatesConfigurationProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean getArtworkUpdates() {
        return this.artworkUpdates_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean getKeyboardUpdates() {
        return this.keyboardUpdates_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean getNowPlayingUpdates() {
        return this.nowPlayingUpdates_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean getOutputDeviceUpdates() {
        return this.outputDeviceUpdates_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<ClientUpdatesConfigurationProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iB = (this.bitField0_ & 1) != 0 ? AbstractC4896k.b(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iB += AbstractC4896k.b(2);
        }
        if ((this.bitField0_ & 4) != 0) {
            iB += AbstractC4896k.b(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            iB += AbstractC4896k.b(4);
        }
        if ((this.bitField0_ & 16) != 0) {
            iB += AbstractC4896k.b(5);
        }
        if ((this.bitField0_ & 32) != 0) {
            iB += AbstractC4896k.b(6);
        }
        for (int i11 = 0; i11 < this.subscribedPlayerPaths_.size(); i11++) {
            iB += AbstractC4896k.o(7, this.subscribedPlayerPaths_.get(i11));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iB;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getSubscribedPlayerPaths(int i10) {
        return this.subscribedPlayerPaths_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public int getSubscribedPlayerPathsCount() {
        return this.subscribedPlayerPaths_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public List<NowPlayingPlayerPathProtobuf> getSubscribedPlayerPathsList() {
        return this.subscribedPlayerPaths_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public NowPlayingPlayerPathProtobufOrBuilder getSubscribedPlayerPathsOrBuilder(int i10) {
        return this.subscribedPlayerPaths_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public List<? extends NowPlayingPlayerPathProtobufOrBuilder> getSubscribedPlayerPathsOrBuilderList() {
        return this.subscribedPlayerPaths_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean getSystemEndpointUpdates() {
        return this.systemEndpointUpdates_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean getVolumeUpdates() {
        return this.volumeUpdates_;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean hasArtworkUpdates() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean hasKeyboardUpdates() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean hasNowPlayingUpdates() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean hasOutputDeviceUpdates() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean hasSystemEndpointUpdates() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
    public boolean hasVolumeUpdates() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasNowPlayingUpdates()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + K.b(getNowPlayingUpdates());
        }
        if (hasArtworkUpdates()) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + K.b(getArtworkUpdates());
        }
        if (hasVolumeUpdates()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + K.b(getVolumeUpdates());
        }
        if (hasKeyboardUpdates()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + K.b(getKeyboardUpdates());
        }
        if (hasOutputDeviceUpdates()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + K.b(getOutputDeviceUpdates());
        }
        if (hasSystemEndpointUpdates()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + K.b(getSystemEndpointUpdates());
        }
        if (getSubscribedPlayerPathsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + getSubscribedPlayerPathsList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRClientUpdatesConfigurationProto.internal_static_ClientUpdatesConfigurationProtobuf_fieldAccessorTable;
        fVar.c(ClientUpdatesConfigurationProtobuf.class, Builder.class);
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
        return new ClientUpdatesConfigurationProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.x(1, this.nowPlayingUpdates_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.x(2, this.artworkUpdates_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC4896k.x(3, this.volumeUpdates_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.x(4, this.keyboardUpdates_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.x(5, this.outputDeviceUpdates_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC4896k.x(6, this.systemEndpointUpdates_);
        }
        for (int i10 = 0; i10 < this.subscribedPlayerPaths_.size(); i10++) {
            abstractC4896k.J(7, this.subscribedPlayerPaths_.get(i10));
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private ClientUpdatesConfigurationProtobuf(I.b<?> bVar) {
        super(bVar);
        this.nowPlayingUpdates_ = false;
        this.artworkUpdates_ = false;
        this.volumeUpdates_ = false;
        this.keyboardUpdates_ = false;
        this.outputDeviceUpdates_ = false;
        this.systemEndpointUpdates_ = false;
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(clientUpdatesConfigurationProtobuf);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    public static ClientUpdatesConfigurationProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (ClientUpdatesConfigurationProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ClientUpdatesConfigurationProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (ClientUpdatesConfigurationProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (ClientUpdatesConfigurationProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    private ClientUpdatesConfigurationProtobuf() {
        this.nowPlayingUpdates_ = false;
        this.artworkUpdates_ = false;
        this.volumeUpdates_ = false;
        this.keyboardUpdates_ = false;
        this.outputDeviceUpdates_ = false;
        this.systemEndpointUpdates_ = false;
        this.memoizedIsInitialized = (byte) -1;
        this.subscribedPlayerPaths_ = Collections.EMPTY_LIST;
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (ClientUpdatesConfigurationProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (ClientUpdatesConfigurationProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
