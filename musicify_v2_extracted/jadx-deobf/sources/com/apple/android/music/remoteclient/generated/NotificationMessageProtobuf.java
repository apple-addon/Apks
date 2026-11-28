package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.AbstractC17945I;
import com.google.protobuf.AbstractC17975a;
import com.google.protobuf.AbstractC17977b;
import com.google.protobuf.AbstractC17979c;
import com.google.protobuf.AbstractC17989h;
import com.google.protobuf.AbstractC17991i;
import com.google.protobuf.AbstractC17995k;
import com.google.protobuf.C17950K0;
import com.google.protobuf.C17951L;
import com.google.protobuf.C17954M0;
import com.google.protobuf.C17959P;
import com.google.protobuf.C18007q;
import com.google.protobuf.C18021x;
import com.google.protobuf.C18026z0;
import com.google.protobuf.InterfaceC17961Q;
import com.google.protobuf.InterfaceC17982d0;
import com.google.protobuf.InterfaceC18012s0;
import com.google.protobuf.InterfaceC18020w0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p155H4.C1894b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NotificationMessageProtobuf extends AbstractC17945I implements NotificationMessageProtobufOrBuilder {
    public static final int NOTIFICATION_FIELD_NUMBER = 1;
    public static final int PLAYERPATH_FIELD_NUMBER = 3;
    public static final int USERINFO_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private InterfaceC17961Q notification_;
    private List<NowPlayingPlayerPathProtobuf> playerPath_;
    private List<AbstractC17989h> userInfo_;
    private static final NotificationMessageProtobuf DEFAULT_INSTANCE = new NotificationMessageProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<NotificationMessageProtobuf> PARSER = new AbstractC17979c<NotificationMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public NotificationMessageProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = NotificationMessageProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements NotificationMessageProtobufOrBuilder {
        private int bitField0_;
        private InterfaceC17961Q notification_;
        private C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private List<NowPlayingPlayerPathProtobuf> playerPath_;
        private List<AbstractC17989h> userInfo_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartialRepeatedFields(NotificationMessageProtobuf notificationMessageProtobuf) {
            if ((this.bitField0_ & 1) != 0) {
                this.notification_ = this.notification_.mo23338o();
                this.bitField0_ &= -2;
            }
            notificationMessageProtobuf.notification_ = this.notification_;
            if ((this.bitField0_ & 2) != 0) {
                this.userInfo_ = Collections.unmodifiableList(this.userInfo_);
                this.bitField0_ &= -3;
            }
            notificationMessageProtobuf.userInfo_ = this.userInfo_;
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            if (c18026z0 != null) {
                notificationMessageProtobuf.playerPath_ = c18026z0.m23998g();
                return;
            }
            if ((this.bitField0_ & 4) != 0) {
                this.playerPath_ = Collections.unmodifiableList(this.playerPath_);
                this.bitField0_ &= -5;
            }
            notificationMessageProtobuf.playerPath_ = this.playerPath_;
        }

        private void ensureNotificationIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
                this.notification_ = new C17959P(this.notification_);
                this.bitField0_ |= 1;
            }
        }

        private void ensurePlayerPathIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
                this.playerPath_ = new ArrayList(this.playerPath_);
                this.bitField0_ |= 4;
            }
        }

        private void ensureUserInfoIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.userInfo_ = new ArrayList(this.userInfo_);
                this.bitField0_ |= 2;
            }
        }

        public static final C18007q.b getDescriptor() {
            return MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_descriptor;
        }

        private C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
            if (this.playerPathBuilder_ == null) {
                this.playerPathBuilder_ = new C18026z0<>(this.playerPath_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                this.playerPath_ = null;
            }
            return this.playerPathBuilder_;
        }

        public Builder addAllNotification(Iterable<String> iterable) {
            ensureNotificationIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.notification_);
            onChanged();
            return this;
        }

        public Builder addAllPlayerPath(Iterable<? extends NowPlayingPlayerPathProtobuf> iterable) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensurePlayerPathIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.playerPath_);
            onChanged();
            return this;
        }

        public Builder addAllUserInfo(Iterable<? extends AbstractC17989h> iterable) {
            ensureUserInfoIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.userInfo_);
            onChanged();
            return this;
        }

        public Builder addNotification(String str) {
            str.getClass();
            ensureNotificationIsMutable();
            this.notification_.add(str);
            onChanged();
            return this;
        }

        public Builder addNotificationBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureNotificationIsMutable();
            this.notification_.mo23336G(abstractC17989h);
            onChanged();
            return this;
        }

        public Builder addPlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(nowPlayingPlayerPathProtobuf);
                return this;
            }
            nowPlayingPlayerPathProtobuf.getClass();
            ensurePlayerPathIsMutable();
            this.playerPath_.add(nowPlayingPlayerPathProtobuf);
            onChanged();
            return this;
        }

        public NowPlayingPlayerPathProtobuf.Builder addPlayerPathBuilder() {
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().m23995d(NowPlayingPlayerPathProtobuf.getDefaultInstance());
        }

        public Builder addUserInfo(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureUserInfoIsMutable();
            this.userInfo_.add(abstractC17989h);
            onChanged();
            return this;
        }

        public Builder clearNotification() {
            this.notification_ = C17959P.f57279c;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearPlayerPath() {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
                return this;
            }
            this.playerPath_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -5;
            onChanged();
            return this;
        }

        public Builder clearUserInfo() {
            this.userInfo_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public String getNotification(int i10) {
            return this.notification_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public AbstractC17989h getNotificationBytes(int i10) {
            return this.notification_.mo23339t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public int getNotificationCount() {
            return this.notification_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath(int i10) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            return c18026z0 == null ? this.playerPath_.get(i10) : (NowPlayingPlayerPathProtobuf) c18026z0.m24004m(i10, false);
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder(int i10) {
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().m24002k(i10);
        }

        public List<NowPlayingPlayerPathProtobuf.Builder> getPlayerPathBuilderList() {
            return getPlayerPathFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public int getPlayerPathCount() {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            return c18026z0 == null ? this.playerPath_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public List<NowPlayingPlayerPathProtobuf> getPlayerPathList() {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.playerPath_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder(int i10) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            return c18026z0 == null ? this.playerPath_.get(i10) : (NowPlayingPlayerPathProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public List<? extends NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathOrBuilderList() {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.playerPath_);
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public AbstractC17989h getUserInfo(int i10) {
            return this.userInfo_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public int getUserInfoCount() {
            return this.userInfo_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public List<AbstractC17989h> getUserInfoList() {
            return (this.bitField0_ & 2) != 0 ? Collections.unmodifiableList(this.userInfo_) : this.userInfo_;
        }

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_fieldAccessorTable;
            fVar.m23256c(NotificationMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder removePlayerPath(int i10) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensurePlayerPathIsMutable();
            this.playerPath_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setNotification(int i10, String str) {
            str.getClass();
            ensureNotificationIsMutable();
            this.notification_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setPlayerPath(int i10, NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, nowPlayingPlayerPathProtobuf);
                return this;
            }
            nowPlayingPlayerPathProtobuf.getClass();
            ensurePlayerPathIsMutable();
            this.playerPath_.set(i10, nowPlayingPlayerPathProtobuf);
            onChanged();
            return this;
        }

        public Builder setUserInfo(int i10, AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureUserInfoIsMutable();
            this.userInfo_.set(i10, abstractC17989h);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public InterfaceC18020w0 getNotificationList() {
            return this.notification_.mo23338o();
        }

        private Builder() {
            this.notification_ = C17959P.f57279c;
            List list = Collections.EMPTY_LIST;
            this.userInfo_ = list;
            this.playerPath_ = list;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public NotificationMessageProtobuf build() {
            NotificationMessageProtobuf notificationMessageProtobufBuildPartial = buildPartial();
            if (notificationMessageProtobufBuildPartial.isInitialized()) {
                return notificationMessageProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) notificationMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public NotificationMessageProtobuf buildPartial() {
            NotificationMessageProtobuf notificationMessageProtobuf = new NotificationMessageProtobuf(this);
            buildPartialRepeatedFields(notificationMessageProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(notificationMessageProtobuf);
            }
            onBuilt();
            return notificationMessageProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public NotificationMessageProtobuf getDefaultInstanceForType() {
            return NotificationMessageProtobuf.getDefaultInstance();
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

        public NowPlayingPlayerPathProtobuf.Builder addPlayerPathBuilder(int i10) {
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().m23994c(i10, NowPlayingPlayerPathProtobuf.getDefaultInstance());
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
            this.notification_ = C17959P.f57279c;
            this.bitField0_ = 0;
            List list = Collections.EMPTY_LIST;
            this.userInfo_ = list;
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            if (c18026z0 == null) {
                this.playerPath_ = list;
            } else {
                this.playerPath_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -5;
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            this.notification_ = C17959P.f57279c;
            List list = Collections.EMPTY_LIST;
            this.userInfo_ = list;
            this.playerPath_ = list;
        }

        public Builder addPlayerPath(int i10, NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            if (c18026z0 == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                ensurePlayerPathIsMutable();
                this.playerPath_.add(i10, nowPlayingPlayerPathProtobuf);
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
            if (interfaceC17982d0 instanceof NotificationMessageProtobuf) {
                return mergeFrom((NotificationMessageProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setPlayerPath(int i10, NowPlayingPlayerPathProtobuf.Builder builder) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            if (c18026z0 == null) {
                ensurePlayerPathIsMutable();
                this.playerPath_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder mergeFrom(NotificationMessageProtobuf notificationMessageProtobuf) {
            if (notificationMessageProtobuf == NotificationMessageProtobuf.getDefaultInstance()) {
                return this;
            }
            if (!notificationMessageProtobuf.notification_.isEmpty()) {
                if (this.notification_.isEmpty()) {
                    this.notification_ = notificationMessageProtobuf.notification_;
                    this.bitField0_ &= -2;
                } else {
                    ensureNotificationIsMutable();
                    this.notification_.addAll(notificationMessageProtobuf.notification_);
                }
                onChanged();
            }
            if (!notificationMessageProtobuf.userInfo_.isEmpty()) {
                if (this.userInfo_.isEmpty()) {
                    this.userInfo_ = notificationMessageProtobuf.userInfo_;
                    this.bitField0_ &= -3;
                } else {
                    ensureUserInfoIsMutable();
                    this.userInfo_.addAll(notificationMessageProtobuf.userInfo_);
                }
                onChanged();
            }
            if (this.playerPathBuilder_ == null) {
                if (!notificationMessageProtobuf.playerPath_.isEmpty()) {
                    if (this.playerPath_.isEmpty()) {
                        this.playerPath_ = notificationMessageProtobuf.playerPath_;
                        this.bitField0_ &= -5;
                    } else {
                        ensurePlayerPathIsMutable();
                        this.playerPath_.addAll(notificationMessageProtobuf.playerPath_);
                    }
                    onChanged();
                }
            } else if (!notificationMessageProtobuf.playerPath_.isEmpty()) {
                if (!this.playerPathBuilder_.f57985b.isEmpty()) {
                    this.playerPathBuilder_.m23993b(notificationMessageProtobuf.playerPath_);
                } else {
                    this.playerPathBuilder_.f57984a = null;
                    this.playerPathBuilder_ = null;
                    this.playerPath_ = notificationMessageProtobuf.playerPath_;
                    this.bitField0_ &= -5;
                    this.playerPathBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getPlayerPathFieldBuilder() : null;
                }
            }
            mo32335mergeUnknownFields(notificationMessageProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            if (c18026z0 == null) {
                ensurePlayerPathIsMutable();
                this.playerPath_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addPlayerPath(int i10, NowPlayingPlayerPathProtobuf.Builder builder) {
            C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
            if (c18026z0 == null) {
                ensurePlayerPathIsMutable();
                this.playerPath_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
            return this;
        }

        private void buildPartial0(NotificationMessageProtobuf notificationMessageProtobuf) {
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
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                ensureNotificationIsMutable();
                                this.notification_.mo23336G(hVarMo23473m);
                            } else if (iMo23461F == 18) {
                                AbstractC17989h.h hVarMo23473m2 = abstractC17991i.mo23473m();
                                ensureUserInfoIsMutable();
                                this.userInfo_.add(hVarMo23473m2);
                            } else if (iMo23461F != 26) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = (NowPlayingPlayerPathProtobuf) abstractC17991i.mo23482v(NowPlayingPlayerPathProtobuf.PARSER, c18021x);
                                C18026z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c18026z0 = this.playerPathBuilder_;
                                if (c18026z0 == null) {
                                    ensurePlayerPathIsMutable();
                                    this.playerPath_.add(nowPlayingPlayerPathProtobuf);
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

    public /* synthetic */ NotificationMessageProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static NotificationMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static NotificationMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (NotificationMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static NotificationMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<NotificationMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NotificationMessageProtobuf)) {
            return super.equals(obj);
        }
        NotificationMessageProtobuf notificationMessageProtobuf = (NotificationMessageProtobuf) obj;
        return getNotificationList().equals(notificationMessageProtobuf.getNotificationList()) && getUserInfoList().equals(notificationMessageProtobuf.getUserInfoList()) && getPlayerPathList().equals(notificationMessageProtobuf.getPlayerPathList()) && getUnknownFields().equals(notificationMessageProtobuf.getUnknownFields());
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public String getNotification(int i10) {
        return this.notification_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public AbstractC17989h getNotificationBytes(int i10) {
        return this.notification_.mo23339t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public int getNotificationCount() {
        return this.notification_.size();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<NotificationMessageProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getPlayerPath(int i10) {
        return this.playerPath_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public int getPlayerPathCount() {
        return this.playerPath_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public List<NowPlayingPlayerPathProtobuf> getPlayerPathList() {
        return this.playerPath_;
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder(int i10) {
        return this.playerPath_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public List<? extends NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathOrBuilderList() {
        return this.playerPath_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSizeNoTag = 0;
        for (int i11 = 0; i11 < this.notification_.size(); i11++) {
            iComputeStringSizeNoTag += AbstractC17945I.computeStringSizeNoTag(this.notification_.mo23335C(i11));
        }
        int size = getNotificationList().size() + iComputeStringSizeNoTag;
        int iM23561d = 0;
        for (int i12 = 0; i12 < this.userInfo_.size(); i12++) {
            iM23561d += AbstractC17995k.m23561d(this.userInfo_.get(i12));
        }
        int size2 = getUserInfoList().size() + size + iM23561d;
        for (int i13 = 0; i13 < this.playerPath_.size(); i13++) {
            size2 += AbstractC17995k.m23572o(3, this.playerPath_.get(i13));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size2;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public AbstractC17989h getUserInfo(int i10) {
        return this.userInfo_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public int getUserInfoCount() {
        return this.userInfo_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public List<AbstractC17989h> getUserInfoList() {
        return this.userInfo_;
    }

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getNotificationCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getNotificationList().hashCode();
        }
        if (getUserInfoCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getUserInfoList().hashCode();
        }
        if (getPlayerPathCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getPlayerPathList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_fieldAccessorTable;
        fVar.m23256c(NotificationMessageProtobuf.class, Builder.class);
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
        return new NotificationMessageProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        for (int i10 = 0; i10 < this.notification_.size(); i10++) {
            AbstractC17945I.writeString(abstractC17995k, 1, this.notification_.mo23335C(i10));
        }
        for (int i11 = 0; i11 < this.userInfo_.size(); i11++) {
            abstractC17995k.mo23604z(2, this.userInfo_.get(i11));
        }
        for (int i12 = 0; i12 < this.playerPath_.size(); i12++) {
            abstractC17995k.mo23588J(3, this.playerPath_.get(i12));
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private NotificationMessageProtobuf(AbstractC17945I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(NotificationMessageProtobuf notificationMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(notificationMessageProtobuf);
    }

    public static NotificationMessageProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public InterfaceC18020w0 getNotificationList() {
        return this.notification_;
    }

    public static NotificationMessageProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (NotificationMessageProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static NotificationMessageProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public NotificationMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private NotificationMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
        this.notification_ = C17959P.f57279c;
        List list = Collections.EMPTY_LIST;
        this.userInfo_ = list;
        this.playerPath_ = list;
    }

    public static NotificationMessageProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static NotificationMessageProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static NotificationMessageProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static NotificationMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (NotificationMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
    }

    public static NotificationMessageProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (NotificationMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static NotificationMessageProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (NotificationMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static NotificationMessageProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (NotificationMessageProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
