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
import com.google.protobuf.K0;
import com.google.protobuf.L;
import com.google.protobuf.M0;
import com.google.protobuf.P;
import com.google.protobuf.Q;
import com.google.protobuf.w0;
import com.google.protobuf.z0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class NotificationMessageProtobuf extends I implements NotificationMessageProtobufOrBuilder {
    public static final int NOTIFICATION_FIELD_NUMBER = 1;
    public static final int PLAYERPATH_FIELD_NUMBER = 3;
    public static final int USERINFO_FIELD_NUMBER = 2;
    private static final long serialVersionUID = 0;
    private byte memoizedIsInitialized;
    private Q notification_;
    private List<NowPlayingPlayerPathProtobuf> playerPath_;
    private List<AbstractC4890h> userInfo_;
    private static final NotificationMessageProtobuf DEFAULT_INSTANCE = new NotificationMessageProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<NotificationMessageProtobuf> PARSER = new AbstractC4880c<NotificationMessageProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.NotificationMessageProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public NotificationMessageProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = NotificationMessageProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements NotificationMessageProtobufOrBuilder {
        private int bitField0_;
        private Q notification_;
        private z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> playerPathBuilder_;
        private List<NowPlayingPlayerPathProtobuf> playerPath_;
        private List<AbstractC4890h> userInfo_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartialRepeatedFields(NotificationMessageProtobuf notificationMessageProtobuf) {
            if ((this.bitField0_ & 1) != 0) {
                this.notification_ = this.notification_.o();
                this.bitField0_ &= -2;
            }
            notificationMessageProtobuf.notification_ = this.notification_;
            if ((this.bitField0_ & 2) != 0) {
                this.userInfo_ = Collections.unmodifiableList(this.userInfo_);
                this.bitField0_ &= -3;
            }
            notificationMessageProtobuf.userInfo_ = this.userInfo_;
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            if (z0Var != null) {
                notificationMessageProtobuf.playerPath_ = z0Var.g();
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
                this.notification_ = new P(this.notification_);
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

        public static final C4908q.b getDescriptor() {
            return MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_descriptor;
        }

        private z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathFieldBuilder() {
            if (this.playerPathBuilder_ == null) {
                this.playerPathBuilder_ = new z0<>(this.playerPath_, (this.bitField0_ & 4) != 0, getParentForChildren(), isClean());
                this.playerPath_ = null;
            }
            return this.playerPathBuilder_;
        }

        public Builder addAllNotification(Iterable<String> iterable) {
            ensureNotificationIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.notification_);
            onChanged();
            return this;
        }

        public Builder addAllPlayerPath(Iterable<? extends NowPlayingPlayerPathProtobuf> iterable) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensurePlayerPathIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.playerPath_);
            onChanged();
            return this;
        }

        public Builder addAllUserInfo(Iterable<? extends AbstractC4890h> iterable) {
            ensureUserInfoIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.userInfo_);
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

        public Builder addNotificationBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureNotificationIsMutable();
            this.notification_.G(abstractC4890h);
            onChanged();
            return this;
        }

        public Builder addPlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            if (z0Var != null) {
                z0Var.f(nowPlayingPlayerPathProtobuf);
                return this;
            }
            nowPlayingPlayerPathProtobuf.getClass();
            ensurePlayerPathIsMutable();
            this.playerPath_.add(nowPlayingPlayerPathProtobuf);
            onChanged();
            return this;
        }

        public NowPlayingPlayerPathProtobuf.Builder addPlayerPathBuilder() {
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().d(NowPlayingPlayerPathProtobuf.getDefaultInstance());
        }

        public Builder addUserInfo(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureUserInfoIsMutable();
            this.userInfo_.add(abstractC4890h);
            onChanged();
            return this;
        }

        public Builder clearNotification() {
            this.notification_ = P.f55801c;
            this.bitField0_ &= -2;
            onChanged();
            return this;
        }

        public Builder clearPlayerPath() {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            if (z0Var != null) {
                z0Var.h();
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

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public String getNotification(int i10) {
            return this.notification_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public AbstractC4890h getNotificationBytes(int i10) {
            return this.notification_.t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public int getNotificationCount() {
            return this.notification_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getPlayerPath(int i10) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            return z0Var == null ? this.playerPath_.get(i10) : (NowPlayingPlayerPathProtobuf) z0Var.m(i10, false);
        }

        public NowPlayingPlayerPathProtobuf.Builder getPlayerPathBuilder(int i10) {
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().k(i10);
        }

        public List<NowPlayingPlayerPathProtobuf.Builder> getPlayerPathBuilderList() {
            return getPlayerPathFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public int getPlayerPathCount() {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            return z0Var == null ? this.playerPath_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public List<NowPlayingPlayerPathProtobuf> getPlayerPathList() {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.playerPath_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getPlayerPathOrBuilder(int i10) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            return z0Var == null ? this.playerPath_.get(i10) : (NowPlayingPlayerPathProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public List<? extends NowPlayingPlayerPathProtobufOrBuilder> getPlayerPathOrBuilderList() {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.playerPath_);
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public AbstractC4890h getUserInfo(int i10) {
            return this.userInfo_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public int getUserInfoCount() {
            return this.userInfo_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public List<AbstractC4890h> getUserInfoList() {
            return (this.bitField0_ & 2) != 0 ? Collections.unmodifiableList(this.userInfo_) : this.userInfo_;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_fieldAccessorTable;
            fVar.c(NotificationMessageProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder removePlayerPath(int i10) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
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
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, nowPlayingPlayerPathProtobuf);
                return this;
            }
            nowPlayingPlayerPathProtobuf.getClass();
            ensurePlayerPathIsMutable();
            this.playerPath_.set(i10, nowPlayingPlayerPathProtobuf);
            onChanged();
            return this;
        }

        public Builder setUserInfo(int i10, AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureUserInfoIsMutable();
            this.userInfo_.set(i10, abstractC4890h);
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
        public w0 getNotificationList() {
            return this.notification_.o();
        }

        private Builder() {
            this.notification_ = P.f55801c;
            List list = Collections.EMPTY_LIST;
            this.userInfo_ = list;
            this.playerPath_ = list;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public NotificationMessageProtobuf build() {
            NotificationMessageProtobuf notificationMessageProtobufBuildPartial = buildPartial();
            if (notificationMessageProtobufBuildPartial.isInitialized()) {
                return notificationMessageProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) notificationMessageProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public NotificationMessageProtobuf buildPartial() {
            NotificationMessageProtobuf notificationMessageProtobuf = new NotificationMessageProtobuf(this);
            buildPartialRepeatedFields(notificationMessageProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(notificationMessageProtobuf);
            }
            onBuilt();
            return notificationMessageProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public NotificationMessageProtobuf getDefaultInstanceForType() {
            return NotificationMessageProtobuf.getDefaultInstance();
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

        public NowPlayingPlayerPathProtobuf.Builder addPlayerPathBuilder(int i10) {
            return (NowPlayingPlayerPathProtobuf.Builder) getPlayerPathFieldBuilder().c(i10, NowPlayingPlayerPathProtobuf.getDefaultInstance());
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
            this.notification_ = P.f55801c;
            this.bitField0_ = 0;
            List list = Collections.EMPTY_LIST;
            this.userInfo_ = list;
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            if (z0Var == null) {
                this.playerPath_ = list;
            } else {
                this.playerPath_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -5;
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            this.notification_ = P.f55801c;
            List list = Collections.EMPTY_LIST;
            this.userInfo_ = list;
            this.playerPath_ = list;
        }

        public Builder addPlayerPath(int i10, NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            if (z0Var == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                ensurePlayerPathIsMutable();
                this.playerPath_.add(i10, nowPlayingPlayerPathProtobuf);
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
            if (interfaceC4883d0 instanceof NotificationMessageProtobuf) {
                return mergeFrom((NotificationMessageProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setPlayerPath(int i10, NowPlayingPlayerPathProtobuf.Builder builder) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            if (z0Var == null) {
                ensurePlayerPathIsMutable();
                this.playerPath_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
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
                if (!this.playerPathBuilder_.f56488b.isEmpty()) {
                    this.playerPathBuilder_.b(notificationMessageProtobuf.playerPath_);
                } else {
                    this.playerPathBuilder_.f56487a = null;
                    this.playerPathBuilder_ = null;
                    this.playerPath_ = notificationMessageProtobuf.playerPath_;
                    this.bitField0_ &= -5;
                    this.playerPathBuilder_ = I.alwaysUseFieldBuilders ? getPlayerPathFieldBuilder() : null;
                }
            }
            mo30mergeUnknownFields(notificationMessageProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            if (z0Var == null) {
                ensurePlayerPathIsMutable();
                this.playerPath_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addPlayerPath(int i10, NowPlayingPlayerPathProtobuf.Builder builder) {
            z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
            if (z0Var == null) {
                ensurePlayerPathIsMutable();
                this.playerPath_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        private void buildPartial0(NotificationMessageProtobuf notificationMessageProtobuf) {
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
                                AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                ensureNotificationIsMutable();
                                this.notification_.G(c0647hM);
                            } else if (iF == 18) {
                                AbstractC4890h.C0647h c0647hM2 = abstractC4892i.m();
                                ensureUserInfoIsMutable();
                                this.userInfo_.add(c0647hM2);
                            } else if (iF != 26) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = (NowPlayingPlayerPathProtobuf) abstractC4892i.v(NowPlayingPlayerPathProtobuf.PARSER, c4919x);
                                z0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> z0Var = this.playerPathBuilder_;
                                if (z0Var == null) {
                                    ensurePlayerPathIsMutable();
                                    this.playerPath_.add(nowPlayingPlayerPathProtobuf);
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

    public /* synthetic */ NotificationMessageProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static NotificationMessageProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static NotificationMessageProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (NotificationMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static NotificationMessageProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<NotificationMessageProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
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
    public AbstractC4890h getNotificationBytes(int i10) {
        return this.notification_.t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public int getNotificationCount() {
        return this.notification_.size();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<NotificationMessageProtobuf> getParserForType() {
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

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iComputeStringSizeNoTag = 0;
        for (int i11 = 0; i11 < this.notification_.size(); i11++) {
            iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.notification_.C(i11));
        }
        int size = getNotificationList().size() + iComputeStringSizeNoTag;
        int iD = 0;
        for (int i12 = 0; i12 < this.userInfo_.size(); i12++) {
            iD += AbstractC4896k.d(this.userInfo_.get(i12));
        }
        int size2 = getUserInfoList().size() + size + iD;
        for (int i13 = 0; i13 < this.playerPath_.size(); i13++) {
            size2 += AbstractC4896k.o(3, this.playerPath_.get(i13));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + size2;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public AbstractC4890h getUserInfo(int i10) {
        return this.userInfo_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public int getUserInfoCount() {
        return this.userInfo_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public List<AbstractC4890h> getUserInfoList() {
        return this.userInfo_;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (getNotificationCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getNotificationList().hashCode();
        }
        if (getUserInfoCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getUserInfoList().hashCode();
        }
        if (getPlayerPathCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getPlayerPathList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRNotificationMessageProto.internal_static_NotificationMessageProtobuf_fieldAccessorTable;
        fVar.c(NotificationMessageProtobuf.class, Builder.class);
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
        return new NotificationMessageProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        for (int i10 = 0; i10 < this.notification_.size(); i10++) {
            I.writeString(abstractC4896k, 1, this.notification_.C(i10));
        }
        for (int i11 = 0; i11 < this.userInfo_.size(); i11++) {
            abstractC4896k.z(2, this.userInfo_.get(i11));
        }
        for (int i12 = 0; i12 < this.playerPath_.size(); i12++) {
            abstractC4896k.J(3, this.playerPath_.get(i12));
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private NotificationMessageProtobuf(I.b<?> bVar) {
        super(bVar);
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(NotificationMessageProtobuf notificationMessageProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(notificationMessageProtobuf);
    }

    public static NotificationMessageProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    @Override // com.apple.android.music.remoteclient.generated.NotificationMessageProtobufOrBuilder
    public w0 getNotificationList() {
        return this.notification_;
    }

    public static NotificationMessageProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (NotificationMessageProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static NotificationMessageProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public NotificationMessageProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    private NotificationMessageProtobuf() {
        this.memoizedIsInitialized = (byte) -1;
        this.notification_ = P.f55801c;
        List list = Collections.EMPTY_LIST;
        this.userInfo_ = list;
        this.playerPath_ = list;
    }

    public static NotificationMessageProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static NotificationMessageProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static NotificationMessageProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static NotificationMessageProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (NotificationMessageProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    public static NotificationMessageProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (NotificationMessageProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static NotificationMessageProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (NotificationMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static NotificationMessageProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (NotificationMessageProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
