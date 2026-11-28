package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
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
public final class ClientUpdatesConfigurationProtobuf extends AbstractC17945I implements ClientUpdatesConfigurationProtobufOrBuilder {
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
    public static final InterfaceC18012s0<ClientUpdatesConfigurationProtobuf> PARSER = new AbstractC17979c<ClientUpdatesConfigurationProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public ClientUpdatesConfigurationProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = ClientUpdatesConfigurationProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements ClientUpdatesConfigurationProtobufOrBuilder {
        private boolean artworkUpdates_;
        private int bitField0_;
        private boolean keyboardUpdates_;
        private boolean nowPlayingUpdates_;
        private boolean outputDeviceUpdates_;
        private C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> subscribedPlayerPathsBuilder_;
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
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            if (c18026z0 != null) {
                clientUpdatesConfigurationProtobuf.subscribedPlayerPaths_ = c18026z0.m23998g();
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

        public static final C18007q.b getDescriptor() {
            return MRClientUpdatesConfigurationProto.internal_static_ClientUpdatesConfigurationProtobuf_descriptor;
        }

        private C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getSubscribedPlayerPathsFieldBuilder() {
            if (this.subscribedPlayerPathsBuilder_ == null) {
                this.subscribedPlayerPathsBuilder_ = new C18026z0<>(this.subscribedPlayerPaths_, (this.bitField0_ & 64) != 0, getParentForChildren(), isClean());
                this.subscribedPlayerPaths_ = null;
            }
            return this.subscribedPlayerPathsBuilder_;
        }

        public Builder addAllSubscribedPlayerPaths(Iterable<? extends NowPlayingPlayerPathProtobuf> iterable) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureSubscribedPlayerPathsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.subscribedPlayerPaths_);
            onChanged();
            return this;
        }

        public Builder addSubscribedPlayerPaths(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(nowPlayingPlayerPathProtobuf);
                return this;
            }
            nowPlayingPlayerPathProtobuf.getClass();
            ensureSubscribedPlayerPathsIsMutable();
            this.subscribedPlayerPaths_.add(nowPlayingPlayerPathProtobuf);
            onChanged();
            return this;
        }

        public NowPlayingPlayerPathProtobuf.Builder addSubscribedPlayerPathsBuilder() {
            return (NowPlayingPlayerPathProtobuf.Builder) getSubscribedPlayerPathsFieldBuilder().m23995d(NowPlayingPlayerPathProtobuf.getDefaultInstance());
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
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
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

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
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
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            return c18026z0 == null ? this.subscribedPlayerPaths_.get(i10) : (NowPlayingPlayerPathProtobuf) c18026z0.m24004m(i10, false);
        }

        public NowPlayingPlayerPathProtobuf.Builder getSubscribedPlayerPathsBuilder(int i10) {
            return (NowPlayingPlayerPathProtobuf.Builder) getSubscribedPlayerPathsFieldBuilder().m24002k(i10);
        }

        public List<NowPlayingPlayerPathProtobuf.Builder> getSubscribedPlayerPathsBuilderList() {
            return getSubscribedPlayerPathsFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public int getSubscribedPlayerPathsCount() {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            return c18026z0 == null ? this.subscribedPlayerPaths_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public List<NowPlayingPlayerPathProtobuf> getSubscribedPlayerPathsList() {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.subscribedPlayerPaths_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getSubscribedPlayerPathsOrBuilder(int i10) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            return c18026z0 == null ? this.subscribedPlayerPaths_.get(i10) : (NowPlayingPlayerPathProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.ClientUpdatesConfigurationProtobufOrBuilder
        public List<? extends NowPlayingPlayerPathProtobufOrBuilder> getSubscribedPlayerPathsOrBuilderList() {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.subscribedPlayerPaths_);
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRClientUpdatesConfigurationProto.f49636xde7107fb;
            fVar.m23256c(ClientUpdatesConfigurationProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder removeSubscribedPlayerPaths(int i10) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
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
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, nowPlayingPlayerPathProtobuf);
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

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        private Builder() {
            this.subscribedPlayerPaths_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ClientUpdatesConfigurationProtobuf build() {
            ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobufBuildPartial = buildPartial();
            if (clientUpdatesConfigurationProtobufBuildPartial.isInitialized()) {
                return clientUpdatesConfigurationProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) clientUpdatesConfigurationProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public ClientUpdatesConfigurationProtobuf buildPartial() {
            ClientUpdatesConfigurationProtobuf clientUpdatesConfigurationProtobuf = new ClientUpdatesConfigurationProtobuf(this);
            buildPartialRepeatedFields(clientUpdatesConfigurationProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(clientUpdatesConfigurationProtobuf);
            }
            onBuilt();
            return clientUpdatesConfigurationProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public ClientUpdatesConfigurationProtobuf getDefaultInstanceForType() {
            return ClientUpdatesConfigurationProtobuf.getDefaultInstance();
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

        public NowPlayingPlayerPathProtobuf.Builder addSubscribedPlayerPathsBuilder(int i10) {
            return (NowPlayingPlayerPathProtobuf.Builder) getSubscribedPlayerPathsFieldBuilder().m23994c(i10, NowPlayingPlayerPathProtobuf.getDefaultInstance());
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

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.subscribedPlayerPaths_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a
        /* JADX INFO: renamed from: clear */
        public Builder mo32332clear() {
            super.mo32332clear();
            this.bitField0_ = 0;
            this.nowPlayingUpdates_ = false;
            this.artworkUpdates_ = false;
            this.volumeUpdates_ = false;
            this.keyboardUpdates_ = false;
            this.outputDeviceUpdates_ = false;
            this.systemEndpointUpdates_ = false;
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            if (c18026z0 == null) {
                this.subscribedPlayerPaths_ = Collections.EMPTY_LIST;
            } else {
                this.subscribedPlayerPaths_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -65;
            return this;
        }

        public Builder addSubscribedPlayerPaths(int i10, NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            if (c18026z0 == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                ensureSubscribedPlayerPathsIsMutable();
                this.subscribedPlayerPaths_.add(i10, nowPlayingPlayerPathProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, nowPlayingPlayerPathProtobuf);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof ClientUpdatesConfigurationProtobuf) {
                return mergeFrom((ClientUpdatesConfigurationProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setSubscribedPlayerPaths(int i10, NowPlayingPlayerPathProtobuf.Builder builder) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            if (c18026z0 == null) {
                ensureSubscribedPlayerPathsIsMutable();
                this.subscribedPlayerPaths_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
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
                if (!this.subscribedPlayerPathsBuilder_.f57985b.isEmpty()) {
                    this.subscribedPlayerPathsBuilder_.m23993b(clientUpdatesConfigurationProtobuf.subscribedPlayerPaths_);
                } else {
                    this.subscribedPlayerPathsBuilder_.f57984a = null;
                    this.subscribedPlayerPathsBuilder_ = null;
                    this.subscribedPlayerPaths_ = clientUpdatesConfigurationProtobuf.subscribedPlayerPaths_;
                    this.bitField0_ &= -65;
                    this.subscribedPlayerPathsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getSubscribedPlayerPathsFieldBuilder() : null;
                }
            }
            mo32335mergeUnknownFields(clientUpdatesConfigurationProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addSubscribedPlayerPaths(NowPlayingPlayerPathProtobuf.Builder builder) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            if (c18026z0 == null) {
                ensureSubscribedPlayerPathsIsMutable();
                this.subscribedPlayerPaths_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addSubscribedPlayerPaths(int i10, NowPlayingPlayerPathProtobuf.Builder builder) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
            if (c18026z0 == null) {
                ensureSubscribedPlayerPathsIsMutable();
                this.subscribedPlayerPaths_.add(i10, builder.build());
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
                                this.nowPlayingUpdates_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 16) {
                                this.artworkUpdates_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 2;
                            } else if (iMo23461F == 24) {
                                this.volumeUpdates_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 4;
                            } else if (iMo23461F == 32) {
                                this.keyboardUpdates_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 8;
                            } else if (iMo23461F == 40) {
                                this.outputDeviceUpdates_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 16;
                            } else if (iMo23461F == 48) {
                                this.systemEndpointUpdates_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 32;
                            } else if (iMo23461F != 58) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = (NowPlayingPlayerPathProtobuf) abstractC17991i.mo23482v(NowPlayingPlayerPathProtobuf.PARSER, c18021x);
                                C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.subscribedPlayerPathsBuilder_;
                                if (c18026z0 == null) {
                                    ensureSubscribedPlayerPathsIsMutable();
                                    this.subscribedPlayerPaths_.add(nowPlayingPlayerPathProtobuf);
                                } else {
                                    c18026z0.m23997f(nowPlayingPlayerPathProtobuf);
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

    public /* synthetic */ ClientUpdatesConfigurationProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static ClientUpdatesConfigurationProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRClientUpdatesConfigurationProto.internal_static_ClientUpdatesConfigurationProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static ClientUpdatesConfigurationProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ClientUpdatesConfigurationProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<ClientUpdatesConfigurationProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<ClientUpdatesConfigurationProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23559b = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23559b(1) : 0;
        if ((this.bitField0_ & 2) != 0) {
            iM23559b += AbstractC17995k.m23559b(2);
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23559b += AbstractC17995k.m23559b(3);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23559b += AbstractC17995k.m23559b(4);
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23559b += AbstractC17995k.m23559b(5);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM23559b += AbstractC17995k.m23559b(6);
        }
        for (int i11 = 0; i11 < this.subscribedPlayerPaths_.size(); i11++) {
            iM23559b += AbstractC17995k.m23572o(7, this.subscribedPlayerPaths_.get(i11));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + iM23559b;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasNowPlayingUpdates()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + C17949K.m23277b(getNowPlayingUpdates());
        }
        if (hasArtworkUpdates()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + C17949K.m23277b(getArtworkUpdates());
        }
        if (hasVolumeUpdates()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + C17949K.m23277b(getVolumeUpdates());
        }
        if (hasKeyboardUpdates()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + C17949K.m23277b(getKeyboardUpdates());
        }
        if (hasOutputDeviceUpdates()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + C17949K.m23277b(getOutputDeviceUpdates());
        }
        if (hasSystemEndpointUpdates()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + C17949K.m23277b(getSystemEndpointUpdates());
        }
        if (getSubscribedPlayerPathsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + getSubscribedPlayerPathsList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRClientUpdatesConfigurationProto.f49636xde7107fb;
        fVar.m23256c(ClientUpdatesConfigurationProtobuf.class, Builder.class);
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
        return new ClientUpdatesConfigurationProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23602x(1, this.nowPlayingUpdates_);
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23602x(2, this.artworkUpdates_);
        }
        if ((this.bitField0_ & 4) != 0) {
            abstractC17995k.mo23602x(3, this.volumeUpdates_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23602x(4, this.keyboardUpdates_);
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23602x(5, this.outputDeviceUpdates_);
        }
        if ((this.bitField0_ & 32) != 0) {
            abstractC17995k.mo23602x(6, this.systemEndpointUpdates_);
        }
        for (int i10 = 0; i10 < this.subscribedPlayerPaths_.size(); i10++) {
            abstractC17995k.mo23588J(7, this.subscribedPlayerPaths_.get(i10));
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private ClientUpdatesConfigurationProtobuf(AbstractC17945I.b<?> bVar) {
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

    public static ClientUpdatesConfigurationProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    public static ClientUpdatesConfigurationProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ClientUpdatesConfigurationProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public ClientUpdatesConfigurationProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (ClientUpdatesConfigurationProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (ClientUpdatesConfigurationProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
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

    public static ClientUpdatesConfigurationProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (ClientUpdatesConfigurationProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static ClientUpdatesConfigurationProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (ClientUpdatesConfigurationProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
