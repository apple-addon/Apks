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
public final class PlaybackQueueProtobuf extends I implements PlaybackQueueProtobufOrBuilder {
    public static final int CONTENTITEM_FIELD_NUMBER = 2;
    public static final int CONTEXT_FIELD_NUMBER = 3;
    public static final int HOMEUSERIDENTIFIERS_FIELD_NUMBER = 9;
    public static final int LOCATION_FIELD_NUMBER = 1;
    public static final int PARTICIPANTS_FIELD_NUMBER = 8;
    public static final int QUEUEIDENTIFIER_FIELD_NUMBER = 7;
    public static final int REQUESTID_FIELD_NUMBER = 4;
    public static final int RESOLVEDPLAYERPATH_FIELD_NUMBER = 5;
    public static final int SENDINGPLAYBACKQUEUETRANSACTION_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private List<ContentItemProtobuf> contentItem_;
    private PlaybackQueueContextProtobuf context_;
    private Q homeUserIdentifiers_;
    private int location_;
    private byte memoizedIsInitialized;
    private List<ContentItemProtobuf> participants_;
    private volatile Object queueIdentifier_;
    private volatile Object requestID_;
    private NowPlayingPlayerPathProtobuf resolvedPlayerPath_;
    private boolean sendingPlaybackQueueTransaction_;
    private static final PlaybackQueueProtobuf DEFAULT_INSTANCE = new PlaybackQueueProtobuf();

    @Deprecated
    public static final InterfaceC4912s0<PlaybackQueueProtobuf> PARSER = new AbstractC4880c<PlaybackQueueProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.1
        @Override // com.google.protobuf.InterfaceC4912s0
        public PlaybackQueueProtobuf parsePartialFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws L {
            Builder builderNewBuilder = PlaybackQueueProtobuf.newBuilder();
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
    public static final class Builder extends I.b<Builder> implements PlaybackQueueProtobufOrBuilder {
        private int bitField0_;
        private z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> contentItemBuilder_;
        private List<ContentItemProtobuf> contentItem_;
        private C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> contextBuilder_;
        private PlaybackQueueContextProtobuf context_;
        private Q homeUserIdentifiers_;
        private int location_;
        private z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> participantsBuilder_;
        private List<ContentItemProtobuf> participants_;
        private Object queueIdentifier_;
        private Object requestID_;
        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> resolvedPlayerPathBuilder_;
        private NowPlayingPlayerPathProtobuf resolvedPlayerPath_;
        private boolean sendingPlaybackQueueTransaction_;

        public /* synthetic */ Builder(int i10) {
            this();
        }

        private void buildPartial0(PlaybackQueueProtobuf playbackQueueProtobuf) {
            int i10;
            int i11 = this.bitField0_;
            if ((i11 & 1) != 0) {
                playbackQueueProtobuf.location_ = this.location_;
                i10 = 1;
            } else {
                i10 = 0;
            }
            if ((i11 & 4) != 0) {
                C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
                playbackQueueProtobuf.context_ = c10 == null ? this.context_ : (PlaybackQueueContextProtobuf) c10.b();
                i10 |= 2;
            }
            if ((i11 & 8) != 0) {
                playbackQueueProtobuf.requestID_ = this.requestID_;
                i10 |= 4;
            }
            if ((i11 & 16) != 0) {
                C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c11 = this.resolvedPlayerPathBuilder_;
                playbackQueueProtobuf.resolvedPlayerPath_ = c11 == null ? this.resolvedPlayerPath_ : (NowPlayingPlayerPathProtobuf) c11.b();
                i10 |= 8;
            }
            if ((i11 & 32) != 0) {
                playbackQueueProtobuf.sendingPlaybackQueueTransaction_ = this.sendingPlaybackQueueTransaction_;
                i10 |= 16;
            }
            if ((i11 & 64) != 0) {
                playbackQueueProtobuf.queueIdentifier_ = this.queueIdentifier_;
                i10 |= 32;
            }
            playbackQueueProtobuf.bitField0_ |= i10;
        }

        private void buildPartialRepeatedFields(PlaybackQueueProtobuf playbackQueueProtobuf) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            if (z0Var == null) {
                if ((this.bitField0_ & 2) != 0) {
                    this.contentItem_ = Collections.unmodifiableList(this.contentItem_);
                    this.bitField0_ &= -3;
                }
                playbackQueueProtobuf.contentItem_ = this.contentItem_;
            } else {
                playbackQueueProtobuf.contentItem_ = z0Var.g();
            }
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var2 = this.participantsBuilder_;
            if (z0Var2 == null) {
                if ((this.bitField0_ & 128) != 0) {
                    this.participants_ = Collections.unmodifiableList(this.participants_);
                    this.bitField0_ &= -129;
                }
                playbackQueueProtobuf.participants_ = this.participants_;
            } else {
                playbackQueueProtobuf.participants_ = z0Var2.g();
            }
            if ((this.bitField0_ & 256) != 0) {
                this.homeUserIdentifiers_ = this.homeUserIdentifiers_.o();
                this.bitField0_ &= -257;
            }
            playbackQueueProtobuf.homeUserIdentifiers_ = this.homeUserIdentifiers_;
        }

        private void ensureContentItemIsMutable() {
            if ((this.bitField0_ & 2) == 0) {
                this.contentItem_ = new ArrayList(this.contentItem_);
                this.bitField0_ |= 2;
            }
        }

        private void ensureHomeUserIdentifiersIsMutable() {
            if ((this.bitField0_ & 256) == 0) {
                this.homeUserIdentifiers_ = new P(this.homeUserIdentifiers_);
                this.bitField0_ |= 256;
            }
        }

        private void ensureParticipantsIsMutable() {
            if ((this.bitField0_ & 128) == 0) {
                this.participants_ = new ArrayList(this.participants_);
                this.bitField0_ |= 128;
            }
        }

        private z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> getContentItemFieldBuilder() {
            if (this.contentItemBuilder_ == null) {
                this.contentItemBuilder_ = new z0<>(this.contentItem_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                this.contentItem_ = null;
            }
            return this.contentItemBuilder_;
        }

        private C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> getContextFieldBuilder() {
            if (this.contextBuilder_ == null) {
                this.contextBuilder_ = new C0<>(getContext(), getParentForChildren(), isClean());
                this.context_ = null;
            }
            return this.contextBuilder_;
        }

        public static final C4908q.b getDescriptor() {
            return MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_descriptor;
        }

        private z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> getParticipantsFieldBuilder() {
            if (this.participantsBuilder_ == null) {
                this.participantsBuilder_ = new z0<>(this.participants_, (this.bitField0_ & 128) != 0, getParentForChildren(), isClean());
                this.participants_ = null;
            }
            return this.participantsBuilder_;
        }

        private C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getResolvedPlayerPathFieldBuilder() {
            if (this.resolvedPlayerPathBuilder_ == null) {
                this.resolvedPlayerPathBuilder_ = new C0<>(getResolvedPlayerPath(), getParentForChildren(), isClean());
                this.resolvedPlayerPath_ = null;
            }
            return this.resolvedPlayerPathBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (I.alwaysUseFieldBuilders) {
                getContentItemFieldBuilder();
                getContextFieldBuilder();
                getResolvedPlayerPathFieldBuilder();
                getParticipantsFieldBuilder();
            }
        }

        public Builder addAllContentItem(Iterable<? extends ContentItemProtobuf> iterable) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureContentItemIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.contentItem_);
            onChanged();
            return this;
        }

        public Builder addAllHomeUserIdentifiers(Iterable<String> iterable) {
            ensureHomeUserIdentifiersIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.homeUserIdentifiers_);
            onChanged();
            return this;
        }

        @Deprecated
        public Builder addAllParticipants(Iterable<? extends ContentItemProtobuf> iterable) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var != null) {
                z0Var.b(iterable);
                return this;
            }
            ensureParticipantsIsMutable();
            AbstractC4878b.a.addAll((Iterable) iterable, (List) this.participants_);
            onChanged();
            return this;
        }

        public Builder addContentItem(ContentItemProtobuf contentItemProtobuf) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            if (z0Var != null) {
                z0Var.f(contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureContentItemIsMutable();
            this.contentItem_.add(contentItemProtobuf);
            onChanged();
            return this;
        }

        public ContentItemProtobuf.Builder addContentItemBuilder() {
            return (ContentItemProtobuf.Builder) getContentItemFieldBuilder().d(ContentItemProtobuf.getDefaultInstance());
        }

        public Builder addHomeUserIdentifiers(String str) {
            str.getClass();
            ensureHomeUserIdentifiersIsMutable();
            this.homeUserIdentifiers_.add(str);
            onChanged();
            return this;
        }

        public Builder addHomeUserIdentifiersBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            ensureHomeUserIdentifiersIsMutable();
            this.homeUserIdentifiers_.G(abstractC4890h);
            onChanged();
            return this;
        }

        @Deprecated
        public Builder addParticipants(ContentItemProtobuf contentItemProtobuf) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var != null) {
                z0Var.f(contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureParticipantsIsMutable();
            this.participants_.add(contentItemProtobuf);
            onChanged();
            return this;
        }

        @Deprecated
        public ContentItemProtobuf.Builder addParticipantsBuilder() {
            return (ContentItemProtobuf.Builder) getParticipantsFieldBuilder().d(ContentItemProtobuf.getDefaultInstance());
        }

        public Builder clearContentItem() {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.contentItem_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -3;
            onChanged();
            return this;
        }

        public Builder clearContext() {
            this.bitField0_ &= -5;
            this.context_ = null;
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.contextBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearHomeUserIdentifiers() {
            this.homeUserIdentifiers_ = P.f55801c;
            this.bitField0_ &= -257;
            onChanged();
            return this;
        }

        public Builder clearLocation() {
            this.bitField0_ &= -2;
            this.location_ = 0;
            onChanged();
            return this;
        }

        @Deprecated
        public Builder clearParticipants() {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var != null) {
                z0Var.h();
                return this;
            }
            this.participants_ = Collections.EMPTY_LIST;
            this.bitField0_ &= -129;
            onChanged();
            return this;
        }

        public Builder clearQueueIdentifier() {
            this.queueIdentifier_ = PlaybackQueueProtobuf.getDefaultInstance().getQueueIdentifier();
            this.bitField0_ &= -65;
            onChanged();
            return this;
        }

        public Builder clearRequestID() {
            this.requestID_ = PlaybackQueueProtobuf.getDefaultInstance().getRequestID();
            this.bitField0_ &= -9;
            onChanged();
            return this;
        }

        public Builder clearResolvedPlayerPath() {
            this.bitField0_ &= -17;
            this.resolvedPlayerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.resolvedPlayerPathBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.resolvedPlayerPathBuilder_ = null;
            }
            onChanged();
            return this;
        }

        @Deprecated
        public Builder clearSendingPlaybackQueueTransaction() {
            this.bitField0_ &= -33;
            this.sendingPlaybackQueueTransaction_ = false;
            onChanged();
            return this;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public ContentItemProtobuf getContentItem(int i10) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            return z0Var == null ? this.contentItem_.get(i10) : (ContentItemProtobuf) z0Var.m(i10, false);
        }

        public ContentItemProtobuf.Builder getContentItemBuilder(int i10) {
            return (ContentItemProtobuf.Builder) getContentItemFieldBuilder().k(i10);
        }

        public List<ContentItemProtobuf.Builder> getContentItemBuilderList() {
            return getContentItemFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public int getContentItemCount() {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            return z0Var == null ? this.contentItem_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public List<ContentItemProtobuf> getContentItemList() {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.contentItem_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public ContentItemProtobufOrBuilder getContentItemOrBuilder(int i10) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            return z0Var == null ? this.contentItem_.get(i10) : (ContentItemProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public List<? extends ContentItemProtobufOrBuilder> getContentItemOrBuilderList() {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.contentItem_);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public PlaybackQueueContextProtobuf getContext() {
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 != null) {
                return (PlaybackQueueContextProtobuf) c10.e();
            }
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf = this.context_;
            return playbackQueueContextProtobuf == null ? PlaybackQueueContextProtobuf.getDefaultInstance() : playbackQueueContextProtobuf;
        }

        public PlaybackQueueContextProtobuf.Builder getContextBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (PlaybackQueueContextProtobuf.Builder) getContextFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public PlaybackQueueContextProtobufOrBuilder getContextOrBuilder() {
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 != null) {
                return (PlaybackQueueContextProtobufOrBuilder) c10.f();
            }
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf = this.context_;
            return playbackQueueContextProtobuf == null ? PlaybackQueueContextProtobuf.getDefaultInstance() : playbackQueueContextProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C4908q.b getDescriptorForType() {
            return MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public String getHomeUserIdentifiers(int i10) {
            return this.homeUserIdentifiers_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public AbstractC4890h getHomeUserIdentifiersBytes(int i10) {
            return this.homeUserIdentifiers_.t(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public int getHomeUserIdentifiersCount() {
            return this.homeUserIdentifiers_.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public int getLocation() {
            return this.location_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @Deprecated
        public ContentItemProtobuf getParticipants(int i10) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            return z0Var == null ? this.participants_.get(i10) : (ContentItemProtobuf) z0Var.m(i10, false);
        }

        @Deprecated
        public ContentItemProtobuf.Builder getParticipantsBuilder(int i10) {
            return (ContentItemProtobuf.Builder) getParticipantsFieldBuilder().k(i10);
        }

        @Deprecated
        public List<ContentItemProtobuf.Builder> getParticipantsBuilderList() {
            return getParticipantsFieldBuilder().l();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @Deprecated
        public int getParticipantsCount() {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            return z0Var == null ? this.participants_.size() : z0Var.f56488b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @Deprecated
        public List<ContentItemProtobuf> getParticipantsList() {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            return z0Var == null ? Collections.unmodifiableList(this.participants_) : z0Var.n();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @Deprecated
        public ContentItemProtobufOrBuilder getParticipantsOrBuilder(int i10) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            return z0Var == null ? this.participants_.get(i10) : (ContentItemProtobufOrBuilder) z0Var.o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @Deprecated
        public List<? extends ContentItemProtobufOrBuilder> getParticipantsOrBuilderList() {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            return z0Var != null ? z0Var.p() : Collections.unmodifiableList(this.participants_);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public String getQueueIdentifier() {
            Object obj = this.queueIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.queueIdentifier_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public AbstractC4890h getQueueIdentifierBytes() {
            Object obj = this.queueIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.queueIdentifier_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public String getRequestID() {
            Object obj = this.requestID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
            abstractC4890h.getClass();
            String strB = abstractC4890h.B(K.f55772a);
            if (abstractC4890h.r()) {
                this.requestID_ = strB;
            }
            return strB;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public AbstractC4890h getRequestIDBytes() {
            Object obj = this.requestID_;
            if (!(obj instanceof String)) {
                return (AbstractC4890h) obj;
            }
            AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
            this.requestID_ = c0647hG;
            return c0647hG;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getResolvedPlayerPath() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.resolvedPlayerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobuf) c10.e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.resolvedPlayerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getResolvedPlayerPathBuilder() {
            this.bitField0_ |= 16;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getResolvedPlayerPathFieldBuilder().d();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getResolvedPlayerPathOrBuilder() {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.resolvedPlayerPathBuilder_;
            if (c10 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c10.f();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.resolvedPlayerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @Deprecated
        public boolean getSendingPlaybackQueueTransaction() {
            return this.sendingPlaybackQueueTransaction_;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public boolean hasContext() {
            return (this.bitField0_ & 4) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public boolean hasLocation() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public boolean hasQueueIdentifier() {
            return (this.bitField0_ & 64) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public boolean hasRequestID() {
            return (this.bitField0_ & 8) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public boolean hasResolvedPlayerPath() {
            return (this.bitField0_ & 16) != 0;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @Deprecated
        public boolean hasSendingPlaybackQueueTransaction() {
            return (this.bitField0_ & 32) != 0;
        }

        @Override // com.google.protobuf.I.b
        public I.f internalGetFieldAccessorTable() {
            I.f fVar = MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_fieldAccessorTable;
            fVar.c(PlaybackQueueProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeContext(PlaybackQueueContextProtobuf playbackQueueContextProtobuf) {
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf2;
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 != null) {
                c10.g(playbackQueueContextProtobuf);
            } else if ((this.bitField0_ & 4) == 0 || (playbackQueueContextProtobuf2 = this.context_) == null || playbackQueueContextProtobuf2 == PlaybackQueueContextProtobuf.getDefaultInstance()) {
                this.context_ = playbackQueueContextProtobuf;
            } else {
                getContextBuilder().mergeFrom(playbackQueueContextProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder mergeResolvedPlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf2;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.resolvedPlayerPathBuilder_;
            if (c10 != null) {
                c10.g(nowPlayingPlayerPathProtobuf);
            } else if ((this.bitField0_ & 16) == 0 || (nowPlayingPlayerPathProtobuf2 = this.resolvedPlayerPath_) == null || nowPlayingPlayerPathProtobuf2 == NowPlayingPlayerPathProtobuf.getDefaultInstance()) {
                this.resolvedPlayerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                getResolvedPlayerPathBuilder().mergeFrom(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        public Builder removeContentItem(int i10) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureContentItemIsMutable();
            this.contentItem_.remove(i10);
            onChanged();
            return this;
        }

        @Deprecated
        public Builder removeParticipants(int i10) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var != null) {
                z0Var.s(i10);
                return this;
            }
            ensureParticipantsIsMutable();
            this.participants_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setContentItem(int i10, ContentItemProtobuf contentItemProtobuf) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureContentItemIsMutable();
            this.contentItem_.set(i10, contentItemProtobuf);
            onChanged();
            return this;
        }

        public Builder setContext(PlaybackQueueContextProtobuf playbackQueueContextProtobuf) {
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 == null) {
                playbackQueueContextProtobuf.getClass();
                this.context_ = playbackQueueContextProtobuf;
            } else {
                c10.i(playbackQueueContextProtobuf);
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        public Builder setHomeUserIdentifiers(int i10, String str) {
            str.getClass();
            ensureHomeUserIdentifiersIsMutable();
            this.homeUserIdentifiers_.set(i10, str);
            onChanged();
            return this;
        }

        public Builder setLocation(int i10) {
            this.location_ = i10;
            this.bitField0_ |= 1;
            onChanged();
            return this;
        }

        @Deprecated
        public Builder setParticipants(int i10, ContentItemProtobuf contentItemProtobuf) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var != null) {
                z0Var.t(i10, contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureParticipantsIsMutable();
            this.participants_.set(i10, contentItemProtobuf);
            onChanged();
            return this;
        }

        public Builder setQueueIdentifier(String str) {
            str.getClass();
            this.queueIdentifier_ = str;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setQueueIdentifierBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.queueIdentifier_ = abstractC4890h;
            this.bitField0_ |= 64;
            onChanged();
            return this;
        }

        public Builder setRequestID(String str) {
            str.getClass();
            this.requestID_ = str;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setRequestIDBytes(AbstractC4890h abstractC4890h) {
            abstractC4890h.getClass();
            this.requestID_ = abstractC4890h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setResolvedPlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.resolvedPlayerPathBuilder_;
            if (c10 == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                this.resolvedPlayerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                c10.i(nowPlayingPlayerPathProtobuf);
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        @Deprecated
        public Builder setSendingPlaybackQueueTransaction(boolean z10) {
            this.sendingPlaybackQueueTransaction_ = z10;
            this.bitField0_ |= 32;
            onChanged();
            return this;
        }

        public /* synthetic */ Builder(I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public w0 getHomeUserIdentifiersList() {
            return this.homeUserIdentifiers_.o();
        }

        private Builder() {
            List<ContentItemProtobuf> list = Collections.EMPTY_LIST;
            this.contentItem_ = list;
            this.requestID_ = "";
            this.queueIdentifier_ = "";
            this.participants_ = list;
            this.homeUserIdentifiers_ = P.f55801c;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder addRepeatedField(C4908q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PlaybackQueueProtobuf build() {
            PlaybackQueueProtobuf playbackQueueProtobufBuildPartial = buildPartial();
            if (playbackQueueProtobufBuildPartial.isInitialized()) {
                return playbackQueueProtobufBuildPartial;
            }
            throw AbstractC4876a.AbstractC0645a.newUninitializedMessageException((InterfaceC4883d0) playbackQueueProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public PlaybackQueueProtobuf buildPartial() {
            PlaybackQueueProtobuf playbackQueueProtobuf = new PlaybackQueueProtobuf(this);
            buildPartialRepeatedFields(playbackQueueProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(playbackQueueProtobuf);
            }
            onBuilt();
            return playbackQueueProtobuf;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public Builder clearField(C4908q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PlaybackQueueProtobuf getDefaultInstanceForType() {
            return PlaybackQueueProtobuf.getDefaultInstance();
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

        public ContentItemProtobuf.Builder addContentItemBuilder(int i10) {
            return (ContentItemProtobuf.Builder) getContentItemFieldBuilder().c(i10, ContentItemProtobuf.getDefaultInstance());
        }

        @Deprecated
        public ContentItemProtobuf.Builder addParticipantsBuilder(int i10) {
            return (ContentItemProtobuf.Builder) getParticipantsFieldBuilder().c(i10, ContentItemProtobuf.getDefaultInstance());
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
            this.location_ = 0;
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            if (z0Var == null) {
                this.contentItem_ = Collections.EMPTY_LIST;
            } else {
                this.contentItem_ = null;
                z0Var.h();
            }
            this.bitField0_ &= -3;
            this.context_ = null;
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 != null) {
                c10.f55632a = null;
                this.contextBuilder_ = null;
            }
            this.requestID_ = "";
            this.resolvedPlayerPath_ = null;
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c11 = this.resolvedPlayerPathBuilder_;
            if (c11 != null) {
                c11.f55632a = null;
                this.resolvedPlayerPathBuilder_ = null;
            }
            this.sendingPlaybackQueueTransaction_ = false;
            this.queueIdentifier_ = "";
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var2 = this.participantsBuilder_;
            if (z0Var2 == null) {
                this.participants_ = Collections.EMPTY_LIST;
            } else {
                this.participants_ = null;
                z0Var2.h();
            }
            int i10 = this.bitField0_;
            this.bitField0_ = i10 & (-129);
            this.homeUserIdentifiers_ = P.f55801c;
            this.bitField0_ = i10 & (-385);
            return this;
        }

        public Builder addContentItem(int i10, ContentItemProtobuf contentItemProtobuf) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            if (z0Var == null) {
                contentItemProtobuf.getClass();
                ensureContentItemIsMutable();
                this.contentItem_.add(i10, contentItemProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, contentItemProtobuf);
            return this;
        }

        @Deprecated
        public Builder addParticipants(int i10, ContentItemProtobuf contentItemProtobuf) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var == null) {
                contentItemProtobuf.getClass();
                ensureParticipantsIsMutable();
                this.participants_.add(i10, contentItemProtobuf);
                onChanged();
                return this;
            }
            z0Var.e(i10, contentItemProtobuf);
            return this;
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo29clone() {
            return (Builder) super.mo29clone();
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public Builder mergeFrom(InterfaceC4883d0 interfaceC4883d0) {
            if (interfaceC4883d0 instanceof PlaybackQueueProtobuf) {
                return mergeFrom((PlaybackQueueProtobuf) interfaceC4883d0);
            }
            super.mergeFrom(interfaceC4883d0);
            return this;
        }

        public Builder setContentItem(int i10, ContentItemProtobuf.Builder builder) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            if (z0Var == null) {
                ensureContentItemIsMutable();
                this.contentItem_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setContext(PlaybackQueueContextProtobuf.Builder builder) {
            C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c10 = this.contextBuilder_;
            if (c10 == null) {
                this.context_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        @Deprecated
        public Builder setParticipants(int i10, ContentItemProtobuf.Builder builder) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var == null) {
                ensureParticipantsIsMutable();
                this.participants_.set(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.t(i10, builder.build());
            return this;
        }

        public Builder setResolvedPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c10 = this.resolvedPlayerPathBuilder_;
            if (c10 == null) {
                this.resolvedPlayerPath_ = builder.build();
            } else {
                c10.i(builder.build());
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        private Builder(I.c cVar) {
            super(cVar);
            List<ContentItemProtobuf> list = Collections.EMPTY_LIST;
            this.contentItem_ = list;
            this.requestID_ = "";
            this.queueIdentifier_ = "";
            this.participants_ = list;
            this.homeUserIdentifiers_ = P.f55801c;
            maybeForceBuilderInitialization();
        }

        public Builder mergeFrom(PlaybackQueueProtobuf playbackQueueProtobuf) {
            if (playbackQueueProtobuf == PlaybackQueueProtobuf.getDefaultInstance()) {
                return this;
            }
            if (playbackQueueProtobuf.hasLocation()) {
                setLocation(playbackQueueProtobuf.getLocation());
            }
            if (this.contentItemBuilder_ == null) {
                if (!playbackQueueProtobuf.contentItem_.isEmpty()) {
                    if (this.contentItem_.isEmpty()) {
                        this.contentItem_ = playbackQueueProtobuf.contentItem_;
                        this.bitField0_ &= -3;
                    } else {
                        ensureContentItemIsMutable();
                        this.contentItem_.addAll(playbackQueueProtobuf.contentItem_);
                    }
                    onChanged();
                }
            } else if (!playbackQueueProtobuf.contentItem_.isEmpty()) {
                if (!this.contentItemBuilder_.f56488b.isEmpty()) {
                    this.contentItemBuilder_.b(playbackQueueProtobuf.contentItem_);
                } else {
                    this.contentItemBuilder_.f56487a = null;
                    this.contentItemBuilder_ = null;
                    this.contentItem_ = playbackQueueProtobuf.contentItem_;
                    this.bitField0_ &= -3;
                    this.contentItemBuilder_ = I.alwaysUseFieldBuilders ? getContentItemFieldBuilder() : null;
                }
            }
            if (playbackQueueProtobuf.hasContext()) {
                mergeContext(playbackQueueProtobuf.getContext());
            }
            if (playbackQueueProtobuf.hasRequestID()) {
                this.requestID_ = playbackQueueProtobuf.requestID_;
                this.bitField0_ |= 8;
                onChanged();
            }
            if (playbackQueueProtobuf.hasResolvedPlayerPath()) {
                mergeResolvedPlayerPath(playbackQueueProtobuf.getResolvedPlayerPath());
            }
            if (playbackQueueProtobuf.hasSendingPlaybackQueueTransaction()) {
                setSendingPlaybackQueueTransaction(playbackQueueProtobuf.getSendingPlaybackQueueTransaction());
            }
            if (playbackQueueProtobuf.hasQueueIdentifier()) {
                this.queueIdentifier_ = playbackQueueProtobuf.queueIdentifier_;
                this.bitField0_ |= 64;
                onChanged();
            }
            if (this.participantsBuilder_ == null) {
                if (!playbackQueueProtobuf.participants_.isEmpty()) {
                    if (this.participants_.isEmpty()) {
                        this.participants_ = playbackQueueProtobuf.participants_;
                        this.bitField0_ &= -129;
                    } else {
                        ensureParticipantsIsMutable();
                        this.participants_.addAll(playbackQueueProtobuf.participants_);
                    }
                    onChanged();
                }
            } else if (!playbackQueueProtobuf.participants_.isEmpty()) {
                if (!this.participantsBuilder_.f56488b.isEmpty()) {
                    this.participantsBuilder_.b(playbackQueueProtobuf.participants_);
                } else {
                    this.participantsBuilder_.f56487a = null;
                    this.participantsBuilder_ = null;
                    this.participants_ = playbackQueueProtobuf.participants_;
                    this.bitField0_ &= -129;
                    this.participantsBuilder_ = I.alwaysUseFieldBuilders ? getParticipantsFieldBuilder() : null;
                }
            }
            if (!playbackQueueProtobuf.homeUserIdentifiers_.isEmpty()) {
                if (this.homeUserIdentifiers_.isEmpty()) {
                    this.homeUserIdentifiers_ = playbackQueueProtobuf.homeUserIdentifiers_;
                    this.bitField0_ &= -257;
                } else {
                    ensureHomeUserIdentifiersIsMutable();
                    this.homeUserIdentifiers_.addAll(playbackQueueProtobuf.homeUserIdentifiers_);
                }
                onChanged();
            }
            mo30mergeUnknownFields(playbackQueueProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addContentItem(ContentItemProtobuf.Builder builder) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            if (z0Var == null) {
                ensureContentItemIsMutable();
                this.contentItem_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        @Deprecated
        public Builder addParticipants(ContentItemProtobuf.Builder builder) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var == null) {
                ensureParticipantsIsMutable();
                this.participants_.add(builder.build());
                onChanged();
                return this;
            }
            z0Var.f(builder.build());
            return this;
        }

        public Builder addContentItem(int i10, ContentItemProtobuf.Builder builder) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
            if (z0Var == null) {
                ensureContentItemIsMutable();
                this.contentItem_.add(i10, builder.build());
                onChanged();
                return this;
            }
            z0Var.e(i10, builder.build());
            return this;
        }

        @Deprecated
        public Builder addParticipants(int i10, ContentItemProtobuf.Builder builder) {
            z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.participantsBuilder_;
            if (z0Var == null) {
                ensureParticipantsIsMutable();
                this.participants_.add(i10, builder.build());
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
                                this.location_ = abstractC4892i.t();
                                this.bitField0_ |= 1;
                            } else if (iF == 18) {
                                ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) abstractC4892i.v(ContentItemProtobuf.PARSER, c4919x);
                                z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var = this.contentItemBuilder_;
                                if (z0Var == null) {
                                    ensureContentItemIsMutable();
                                    this.contentItem_.add(contentItemProtobuf);
                                } else {
                                    z0Var.f(contentItemProtobuf);
                                }
                            } else if (iF == 26) {
                                abstractC4892i.w(getContextFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 4;
                            } else if (iF == 34) {
                                this.requestID_ = abstractC4892i.m();
                                this.bitField0_ |= 8;
                            } else if (iF == 42) {
                                abstractC4892i.w(getResolvedPlayerPathFieldBuilder().d(), c4919x);
                                this.bitField0_ |= 16;
                            } else if (iF == 48) {
                                this.sendingPlaybackQueueTransaction_ = abstractC4892i.l();
                                this.bitField0_ |= 32;
                            } else if (iF == 58) {
                                this.queueIdentifier_ = abstractC4892i.m();
                                this.bitField0_ |= 64;
                            } else if (iF == 66) {
                                ContentItemProtobuf contentItemProtobuf2 = (ContentItemProtobuf) abstractC4892i.v(ContentItemProtobuf.PARSER, c4919x);
                                z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> z0Var2 = this.participantsBuilder_;
                                if (z0Var2 == null) {
                                    ensureParticipantsIsMutable();
                                    this.participants_.add(contentItemProtobuf2);
                                } else {
                                    z0Var2.f(contentItemProtobuf2);
                                }
                            } else if (iF != 74) {
                                if (!super.parseUnknownField(abstractC4892i, c4919x, iF)) {
                                }
                            } else {
                                AbstractC4890h.C0647h c0647hM = abstractC4892i.m();
                                ensureHomeUserIdentifiersIsMutable();
                                this.homeUserIdentifiers_.G(c0647hM);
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

    public /* synthetic */ PlaybackQueueProtobuf(Builder builder) {
        this((I.b<?>) builder);
    }

    public static PlaybackQueueProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C4908q.b getDescriptor() {
        return MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PlaybackQueueProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueProtobuf parseFrom(ByteBuffer byteBuffer) throws L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC4912s0<PlaybackQueueProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlaybackQueueProtobuf)) {
            return super.equals(obj);
        }
        PlaybackQueueProtobuf playbackQueueProtobuf = (PlaybackQueueProtobuf) obj;
        if (hasLocation() != playbackQueueProtobuf.hasLocation()) {
            return false;
        }
        if ((hasLocation() && getLocation() != playbackQueueProtobuf.getLocation()) || !getContentItemList().equals(playbackQueueProtobuf.getContentItemList()) || hasContext() != playbackQueueProtobuf.hasContext()) {
            return false;
        }
        if ((hasContext() && !getContext().equals(playbackQueueProtobuf.getContext())) || hasRequestID() != playbackQueueProtobuf.hasRequestID()) {
            return false;
        }
        if ((hasRequestID() && !getRequestID().equals(playbackQueueProtobuf.getRequestID())) || hasResolvedPlayerPath() != playbackQueueProtobuf.hasResolvedPlayerPath()) {
            return false;
        }
        if ((hasResolvedPlayerPath() && !getResolvedPlayerPath().equals(playbackQueueProtobuf.getResolvedPlayerPath())) || hasSendingPlaybackQueueTransaction() != playbackQueueProtobuf.hasSendingPlaybackQueueTransaction()) {
            return false;
        }
        if ((!hasSendingPlaybackQueueTransaction() || getSendingPlaybackQueueTransaction() == playbackQueueProtobuf.getSendingPlaybackQueueTransaction()) && hasQueueIdentifier() == playbackQueueProtobuf.hasQueueIdentifier()) {
            return (!hasQueueIdentifier() || getQueueIdentifier().equals(playbackQueueProtobuf.getQueueIdentifier())) && getParticipantsList().equals(playbackQueueProtobuf.getParticipantsList()) && getHomeUserIdentifiersList().equals(playbackQueueProtobuf.getHomeUserIdentifiersList()) && getUnknownFields().equals(playbackQueueProtobuf.getUnknownFields());
        }
        return false;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public ContentItemProtobuf getContentItem(int i10) {
        return this.contentItem_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public int getContentItemCount() {
        return this.contentItem_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public List<ContentItemProtobuf> getContentItemList() {
        return this.contentItem_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public ContentItemProtobufOrBuilder getContentItemOrBuilder(int i10) {
        return this.contentItem_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public List<? extends ContentItemProtobufOrBuilder> getContentItemOrBuilderList() {
        return this.contentItem_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public PlaybackQueueContextProtobuf getContext() {
        PlaybackQueueContextProtobuf playbackQueueContextProtobuf = this.context_;
        return playbackQueueContextProtobuf == null ? PlaybackQueueContextProtobuf.getDefaultInstance() : playbackQueueContextProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public PlaybackQueueContextProtobufOrBuilder getContextOrBuilder() {
        PlaybackQueueContextProtobuf playbackQueueContextProtobuf = this.context_;
        return playbackQueueContextProtobuf == null ? PlaybackQueueContextProtobuf.getDefaultInstance() : playbackQueueContextProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public String getHomeUserIdentifiers(int i10) {
        return this.homeUserIdentifiers_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public AbstractC4890h getHomeUserIdentifiersBytes(int i10) {
        return this.homeUserIdentifiers_.t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public int getHomeUserIdentifiersCount() {
        return this.homeUserIdentifiers_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public int getLocation() {
        return this.location_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public InterfaceC4912s0<PlaybackQueueProtobuf> getParserForType() {
        return PARSER;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @Deprecated
    public ContentItemProtobuf getParticipants(int i10) {
        return this.participants_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @Deprecated
    public int getParticipantsCount() {
        return this.participants_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @Deprecated
    public List<ContentItemProtobuf> getParticipantsList() {
        return this.participants_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @Deprecated
    public ContentItemProtobufOrBuilder getParticipantsOrBuilder(int i10) {
        return this.participants_.get(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @Deprecated
    public List<? extends ContentItemProtobufOrBuilder> getParticipantsOrBuilderList() {
        return this.participants_;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public String getQueueIdentifier() {
        Object obj = this.queueIdentifier_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.queueIdentifier_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public AbstractC4890h getQueueIdentifierBytes() {
        Object obj = this.queueIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.queueIdentifier_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public String getRequestID() {
        Object obj = this.requestID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC4890h abstractC4890h = (AbstractC4890h) obj;
        abstractC4890h.getClass();
        String strB = abstractC4890h.B(K.f55772a);
        if (abstractC4890h.r()) {
            this.requestID_ = strB;
        }
        return strB;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public AbstractC4890h getRequestIDBytes() {
        Object obj = this.requestID_;
        if (!(obj instanceof String)) {
            return (AbstractC4890h) obj;
        }
        AbstractC4890h.C0647h c0647hG = AbstractC4890h.g((String) obj);
        this.requestID_ = c0647hG;
        return c0647hG;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public NowPlayingPlayerPathProtobuf getResolvedPlayerPath() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.resolvedPlayerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public NowPlayingPlayerPathProtobufOrBuilder getResolvedPlayerPathOrBuilder() {
        NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.resolvedPlayerPath_;
        return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @Deprecated
    public boolean getSendingPlaybackQueueTransaction() {
        return this.sendingPlaybackQueueTransaction_;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iK = (this.bitField0_ & 1) != 0 ? AbstractC4896k.k(1, this.location_) : 0;
        for (int i11 = 0; i11 < this.contentItem_.size(); i11++) {
            iK += AbstractC4896k.o(2, this.contentItem_.get(i11));
        }
        if ((this.bitField0_ & 2) != 0) {
            iK += AbstractC4896k.o(3, getContext());
        }
        if ((this.bitField0_ & 4) != 0) {
            iK += I.computeStringSize(4, this.requestID_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iK += AbstractC4896k.o(5, getResolvedPlayerPath());
        }
        if ((this.bitField0_ & 16) != 0) {
            iK += AbstractC4896k.b(6);
        }
        if ((this.bitField0_ & 32) != 0) {
            iK += I.computeStringSize(7, this.queueIdentifier_);
        }
        for (int i12 = 0; i12 < this.participants_.size(); i12++) {
            iK += AbstractC4896k.o(8, this.participants_.get(i12));
        }
        int iComputeStringSizeNoTag = 0;
        for (int i13 = 0; i13 < this.homeUserIdentifiers_.size(); i13++) {
            iComputeStringSizeNoTag += I.computeStringSizeNoTag(this.homeUserIdentifiers_.C(i13));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + getHomeUserIdentifiersList().size() + iK + iComputeStringSizeNoTag;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final M0 getUnknownFields() {
        return this.unknownFields;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public boolean hasContext() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public boolean hasLocation() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public boolean hasQueueIdentifier() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public boolean hasRequestID() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public boolean hasResolvedPlayerPath() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @Deprecated
    public boolean hasSendingPlaybackQueueTransaction() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasLocation()) {
            iHashCode = b.a(iHashCode, 37, 1, 53) + getLocation();
        }
        if (getContentItemCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 2, 53) + getContentItemList().hashCode();
        }
        if (hasContext()) {
            iHashCode = b.a(iHashCode, 37, 3, 53) + getContext().hashCode();
        }
        if (hasRequestID()) {
            iHashCode = b.a(iHashCode, 37, 4, 53) + getRequestID().hashCode();
        }
        if (hasResolvedPlayerPath()) {
            iHashCode = b.a(iHashCode, 37, 5, 53) + getResolvedPlayerPath().hashCode();
        }
        if (hasSendingPlaybackQueueTransaction()) {
            iHashCode = b.a(iHashCode, 37, 6, 53) + K.b(getSendingPlaybackQueueTransaction());
        }
        if (hasQueueIdentifier()) {
            iHashCode = b.a(iHashCode, 37, 7, 53) + getQueueIdentifier().hashCode();
        }
        if (getParticipantsCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 8, 53) + getParticipantsList().hashCode();
        }
        if (getHomeUserIdentifiersCount() > 0) {
            iHashCode = b.a(iHashCode, 37, 9, 53) + getHomeUserIdentifiersList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.I
    public I.f internalGetFieldAccessorTable() {
        I.f fVar = MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_fieldAccessorTable;
        fVar.c(PlaybackQueueProtobuf.class, Builder.class);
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
        return new PlaybackQueueProtobuf();
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(AbstractC4896k abstractC4896k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC4896k.H(1, this.location_);
        }
        for (int i10 = 0; i10 < this.contentItem_.size(); i10++) {
            abstractC4896k.J(2, this.contentItem_.get(i10));
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC4896k.J(3, getContext());
        }
        if ((this.bitField0_ & 4) != 0) {
            I.writeString(abstractC4896k, 4, this.requestID_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC4896k.J(5, getResolvedPlayerPath());
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC4896k.x(6, this.sendingPlaybackQueueTransaction_);
        }
        if ((this.bitField0_ & 32) != 0) {
            I.writeString(abstractC4896k, 7, this.queueIdentifier_);
        }
        for (int i11 = 0; i11 < this.participants_.size(); i11++) {
            abstractC4896k.J(8, this.participants_.get(i11));
        }
        for (int i12 = 0; i12 < this.homeUserIdentifiers_.size(); i12++) {
            I.writeString(abstractC4896k, 9, this.homeUserIdentifiers_.C(i12));
        }
        getUnknownFields().writeTo(abstractC4896k);
    }

    private PlaybackQueueProtobuf(I.b<?> bVar) {
        super(bVar);
        this.location_ = 0;
        this.requestID_ = "";
        this.sendingPlaybackQueueTransaction_ = false;
        this.queueIdentifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
    }

    public static Builder newBuilder(PlaybackQueueProtobuf playbackQueueProtobuf) {
        return DEFAULT_INSTANCE.toBuilder().mergeFrom(playbackQueueProtobuf);
    }

    public static PlaybackQueueProtobuf parseFrom(ByteBuffer byteBuffer, C4919x c4919x) throws L {
        return PARSER.parseFrom(byteBuffer, c4919x);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public w0 getHomeUserIdentifiersList() {
        return this.homeUserIdentifiers_;
    }

    public static PlaybackQueueProtobuf parseDelimitedFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PlaybackQueueProtobuf) I.parseDelimitedWithIOException(PARSER, inputStream, c4919x);
    }

    public static PlaybackQueueProtobuf parseFrom(AbstractC4890h abstractC4890h) throws L {
        return PARSER.parseFrom(abstractC4890h);
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PlaybackQueueProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static PlaybackQueueProtobuf parseFrom(AbstractC4890h abstractC4890h, C4919x c4919x) throws L {
        return PARSER.parseFrom(abstractC4890h, c4919x);
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static PlaybackQueueProtobuf parseFrom(byte[] bArr) throws L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.I
    public Builder newBuilderForType(I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PlaybackQueueProtobuf parseFrom(byte[] bArr, C4919x c4919x) throws L {
        return PARSER.parseFrom(bArr, c4919x);
    }

    public static PlaybackQueueProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueProtobuf) I.parseWithIOException(PARSER, inputStream);
    }

    private PlaybackQueueProtobuf() {
        this.location_ = 0;
        this.requestID_ = "";
        this.sendingPlaybackQueueTransaction_ = false;
        this.queueIdentifier_ = "";
        this.memoizedIsInitialized = (byte) -1;
        List<ContentItemProtobuf> list = Collections.EMPTY_LIST;
        this.contentItem_ = list;
        this.requestID_ = "";
        this.queueIdentifier_ = "";
        this.participants_ = list;
        this.homeUserIdentifiers_ = P.f55801c;
    }

    public static PlaybackQueueProtobuf parseFrom(InputStream inputStream, C4919x c4919x) throws IOException {
        return (PlaybackQueueProtobuf) I.parseWithIOException(PARSER, inputStream, c4919x);
    }

    public static PlaybackQueueProtobuf parseFrom(AbstractC4892i abstractC4892i) throws IOException {
        return (PlaybackQueueProtobuf) I.parseWithIOException(PARSER, abstractC4892i);
    }

    public static PlaybackQueueProtobuf parseFrom(AbstractC4892i abstractC4892i, C4919x c4919x) throws IOException {
        return (PlaybackQueueProtobuf) I.parseWithIOException(PARSER, abstractC4892i, c4919x);
    }
}
