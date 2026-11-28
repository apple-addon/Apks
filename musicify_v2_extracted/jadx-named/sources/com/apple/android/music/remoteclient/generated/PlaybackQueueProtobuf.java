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
public final class PlaybackQueueProtobuf extends AbstractC17945I implements PlaybackQueueProtobufOrBuilder {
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
    private InterfaceC17961Q homeUserIdentifiers_;
    private int location_;
    private byte memoizedIsInitialized;
    private List<ContentItemProtobuf> participants_;
    private volatile Object queueIdentifier_;
    private volatile Object requestID_;
    private NowPlayingPlayerPathProtobuf resolvedPlayerPath_;
    private boolean sendingPlaybackQueueTransaction_;
    private static final PlaybackQueueProtobuf DEFAULT_INSTANCE = new PlaybackQueueProtobuf();

    @Deprecated
    public static final InterfaceC18012s0<PlaybackQueueProtobuf> PARSER = new AbstractC17979c<PlaybackQueueProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.1
        @Override // com.google.protobuf.InterfaceC18012s0
        public PlaybackQueueProtobuf parsePartialFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws C17951L {
            Builder builderNewBuilder = PlaybackQueueProtobuf.newBuilder();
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
    public static final class Builder extends AbstractC17945I.b<Builder> implements PlaybackQueueProtobufOrBuilder {
        private int bitField0_;
        private C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> contentItemBuilder_;
        private List<ContentItemProtobuf> contentItem_;
        private C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> contextBuilder_;
        private PlaybackQueueContextProtobuf context_;
        private InterfaceC17961Q homeUserIdentifiers_;
        private int location_;
        private C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> participantsBuilder_;
        private List<ContentItemProtobuf> participants_;
        private Object queueIdentifier_;
        private Object requestID_;
        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> resolvedPlayerPathBuilder_;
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
                C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
                playbackQueueProtobuf.context_ = c17934c0 == null ? this.context_ : (PlaybackQueueContextProtobuf) c17934c0.m23146b();
                i10 |= 2;
            }
            if ((i11 & 8) != 0) {
                playbackQueueProtobuf.requestID_ = this.requestID_;
                i10 |= 4;
            }
            if ((i11 & 16) != 0) {
                C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c1 = this.resolvedPlayerPathBuilder_;
                playbackQueueProtobuf.resolvedPlayerPath_ = c17934c1 == null ? this.resolvedPlayerPath_ : (NowPlayingPlayerPathProtobuf) c17934c1.m23146b();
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
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            if (c18026z0 == null) {
                if ((this.bitField0_ & 2) != 0) {
                    this.contentItem_ = Collections.unmodifiableList(this.contentItem_);
                    this.bitField0_ &= -3;
                }
                playbackQueueProtobuf.contentItem_ = this.contentItem_;
            } else {
                playbackQueueProtobuf.contentItem_ = c18026z0.m23998g();
            }
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z1 = this.participantsBuilder_;
            if (c18026z1 == null) {
                if ((this.bitField0_ & 128) != 0) {
                    this.participants_ = Collections.unmodifiableList(this.participants_);
                    this.bitField0_ &= -129;
                }
                playbackQueueProtobuf.participants_ = this.participants_;
            } else {
                playbackQueueProtobuf.participants_ = c18026z1.m23998g();
            }
            if ((this.bitField0_ & 256) != 0) {
                this.homeUserIdentifiers_ = this.homeUserIdentifiers_.mo23338o();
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
                this.homeUserIdentifiers_ = new C17959P(this.homeUserIdentifiers_);
                this.bitField0_ |= 256;
            }
        }

        private void ensureParticipantsIsMutable() {
            if ((this.bitField0_ & 128) == 0) {
                this.participants_ = new ArrayList(this.participants_);
                this.bitField0_ |= 128;
            }
        }

        private C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> getContentItemFieldBuilder() {
            if (this.contentItemBuilder_ == null) {
                this.contentItemBuilder_ = new C18026z0<>(this.contentItem_, (this.bitField0_ & 2) != 0, getParentForChildren(), isClean());
                this.contentItem_ = null;
            }
            return this.contentItemBuilder_;
        }

        private C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> getContextFieldBuilder() {
            if (this.contextBuilder_ == null) {
                this.contextBuilder_ = new C17934C0<>(getContext(), getParentForChildren(), isClean());
                this.context_ = null;
            }
            return this.contextBuilder_;
        }

        public static final C18007q.b getDescriptor() {
            return MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_descriptor;
        }

        private C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> getParticipantsFieldBuilder() {
            if (this.participantsBuilder_ == null) {
                this.participantsBuilder_ = new C18026z0<>(this.participants_, (this.bitField0_ & 128) != 0, getParentForChildren(), isClean());
                this.participants_ = null;
            }
            return this.participantsBuilder_;
        }

        private C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> getResolvedPlayerPathFieldBuilder() {
            if (this.resolvedPlayerPathBuilder_ == null) {
                this.resolvedPlayerPathBuilder_ = new C17934C0<>(getResolvedPlayerPath(), getParentForChildren(), isClean());
                this.resolvedPlayerPath_ = null;
            }
            return this.resolvedPlayerPathBuilder_;
        }

        private void maybeForceBuilderInitialization() {
            if (AbstractC17945I.alwaysUseFieldBuilders) {
                getContentItemFieldBuilder();
                getContextFieldBuilder();
                getResolvedPlayerPathFieldBuilder();
                getParticipantsFieldBuilder();
            }
        }

        public Builder addAllContentItem(Iterable<? extends ContentItemProtobuf> iterable) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureContentItemIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.contentItem_);
            onChanged();
            return this;
        }

        public Builder addAllHomeUserIdentifiers(Iterable<String> iterable) {
            ensureHomeUserIdentifiersIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.homeUserIdentifiers_);
            onChanged();
            return this;
        }

        @Deprecated
        public Builder addAllParticipants(Iterable<? extends ContentItemProtobuf> iterable) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23993b(iterable);
                return this;
            }
            ensureParticipantsIsMutable();
            AbstractC17977b.a.addAll((Iterable) iterable, (List) this.participants_);
            onChanged();
            return this;
        }

        public Builder addContentItem(ContentItemProtobuf contentItemProtobuf) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureContentItemIsMutable();
            this.contentItem_.add(contentItemProtobuf);
            onChanged();
            return this;
        }

        public ContentItemProtobuf.Builder addContentItemBuilder() {
            return (ContentItemProtobuf.Builder) getContentItemFieldBuilder().m23995d(ContentItemProtobuf.getDefaultInstance());
        }

        public Builder addHomeUserIdentifiers(String str) {
            str.getClass();
            ensureHomeUserIdentifiersIsMutable();
            this.homeUserIdentifiers_.add(str);
            onChanged();
            return this;
        }

        public Builder addHomeUserIdentifiersBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            ensureHomeUserIdentifiersIsMutable();
            this.homeUserIdentifiers_.mo23336G(abstractC17989h);
            onChanged();
            return this;
        }

        @Deprecated
        public Builder addParticipants(ContentItemProtobuf contentItemProtobuf) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23997f(contentItemProtobuf);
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
            return (ContentItemProtobuf.Builder) getParticipantsFieldBuilder().m23995d(ContentItemProtobuf.getDefaultInstance());
        }

        public Builder clearContentItem() {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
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
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.contextBuilder_ = null;
            }
            onChanged();
            return this;
        }

        public Builder clearHomeUserIdentifiers() {
            this.homeUserIdentifiers_ = C17959P.f57279c;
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
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m23999h();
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
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.resolvedPlayerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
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
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            return c18026z0 == null ? this.contentItem_.get(i10) : (ContentItemProtobuf) c18026z0.m24004m(i10, false);
        }

        public ContentItemProtobuf.Builder getContentItemBuilder(int i10) {
            return (ContentItemProtobuf.Builder) getContentItemFieldBuilder().m24002k(i10);
        }

        public List<ContentItemProtobuf.Builder> getContentItemBuilderList() {
            return getContentItemFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public int getContentItemCount() {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            return c18026z0 == null ? this.contentItem_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public List<ContentItemProtobuf> getContentItemList() {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.contentItem_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public ContentItemProtobufOrBuilder getContentItemOrBuilder(int i10) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            return c18026z0 == null ? this.contentItem_.get(i10) : (ContentItemProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public List<? extends ContentItemProtobufOrBuilder> getContentItemOrBuilderList() {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.contentItem_);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public PlaybackQueueContextProtobuf getContext() {
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueContextProtobuf) c17934c0.m23149e();
            }
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf = this.context_;
            return playbackQueueContextProtobuf == null ? PlaybackQueueContextProtobuf.getDefaultInstance() : playbackQueueContextProtobuf;
        }

        public PlaybackQueueContextProtobuf.Builder getContextBuilder() {
            this.bitField0_ |= 4;
            onChanged();
            return (PlaybackQueueContextProtobuf.Builder) getContextFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public PlaybackQueueContextProtobufOrBuilder getContextOrBuilder() {
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 != null) {
                return (PlaybackQueueContextProtobufOrBuilder) c17934c0.m23150f();
            }
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf = this.context_;
            return playbackQueueContextProtobuf == null ? PlaybackQueueContextProtobuf.getDefaultInstance() : playbackQueueContextProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public C18007q.b getDescriptorForType() {
            return MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_descriptor;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public String getHomeUserIdentifiers(int i10) {
            return this.homeUserIdentifiers_.get(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public AbstractC17989h getHomeUserIdentifiersBytes(int i10) {
            return this.homeUserIdentifiers_.mo23339t(i10);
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
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            return c18026z0 == null ? this.participants_.get(i10) : (ContentItemProtobuf) c18026z0.m24004m(i10, false);
        }

        @Deprecated
        public ContentItemProtobuf.Builder getParticipantsBuilder(int i10) {
            return (ContentItemProtobuf.Builder) getParticipantsFieldBuilder().m24002k(i10);
        }

        @Deprecated
        public List<ContentItemProtobuf.Builder> getParticipantsBuilderList() {
            return getParticipantsFieldBuilder().m24003l();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @Deprecated
        public int getParticipantsCount() {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            return c18026z0 == null ? this.participants_.size() : c18026z0.f57985b.size();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @Deprecated
        public List<ContentItemProtobuf> getParticipantsList() {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            return c18026z0 == null ? Collections.unmodifiableList(this.participants_) : c18026z0.m24005n();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @Deprecated
        public ContentItemProtobufOrBuilder getParticipantsOrBuilder(int i10) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            return c18026z0 == null ? this.participants_.get(i10) : (ContentItemProtobufOrBuilder) c18026z0.m24006o(i10);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @Deprecated
        public List<? extends ContentItemProtobufOrBuilder> getParticipantsOrBuilderList() {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            return c18026z0 != null ? c18026z0.m24007p() : Collections.unmodifiableList(this.participants_);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public String getQueueIdentifier() {
            Object obj = this.queueIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.queueIdentifier_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public AbstractC17989h getQueueIdentifierBytes() {
            Object obj = this.queueIdentifier_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.queueIdentifier_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public String getRequestID() {
            Object obj = this.requestID_;
            if (obj instanceof String) {
                return (String) obj;
            }
            AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
            abstractC17989h.getClass();
            String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
            if (abstractC17989h.mo23444r()) {
                this.requestID_ = strM23438B;
            }
            return strM23438B;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public AbstractC17989h getRequestIDBytes() {
            Object obj = this.requestID_;
            if (!(obj instanceof String)) {
                return (AbstractC17989h) obj;
            }
            AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
            this.requestID_ = hVarM23436g;
            return hVarM23436g;
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public NowPlayingPlayerPathProtobuf getResolvedPlayerPath() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.resolvedPlayerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobuf) c17934c0.m23149e();
            }
            NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf = this.resolvedPlayerPath_;
            return nowPlayingPlayerPathProtobuf == null ? NowPlayingPlayerPathProtobuf.getDefaultInstance() : nowPlayingPlayerPathProtobuf;
        }

        public NowPlayingPlayerPathProtobuf.Builder getResolvedPlayerPathBuilder() {
            this.bitField0_ |= 16;
            onChanged();
            return (NowPlayingPlayerPathProtobuf.Builder) getResolvedPlayerPathFieldBuilder().m23148d();
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public NowPlayingPlayerPathProtobufOrBuilder getResolvedPlayerPathOrBuilder() {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.resolvedPlayerPathBuilder_;
            if (c17934c0 != null) {
                return (NowPlayingPlayerPathProtobufOrBuilder) c17934c0.m23150f();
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

        @Override // com.google.protobuf.AbstractC17945I.b
        public AbstractC17945I.f internalGetFieldAccessorTable() {
            AbstractC17945I.f fVar = MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_fieldAccessorTable;
            fVar.m23256c(PlaybackQueueProtobuf.class, Builder.class);
            return fVar;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17990h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
            return true;
        }

        public Builder mergeContext(PlaybackQueueContextProtobuf playbackQueueContextProtobuf) {
            PlaybackQueueContextProtobuf playbackQueueContextProtobuf2;
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(playbackQueueContextProtobuf);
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
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.resolvedPlayerPathBuilder_;
            if (c17934c0 != null) {
                c17934c0.m23151g(nowPlayingPlayerPathProtobuf);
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
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureContentItemIsMutable();
            this.contentItem_.remove(i10);
            onChanged();
            return this;
        }

        @Deprecated
        public Builder removeParticipants(int i10) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24010s(i10);
                return this;
            }
            ensureParticipantsIsMutable();
            this.participants_.remove(i10);
            onChanged();
            return this;
        }

        public Builder setContentItem(int i10, ContentItemProtobuf contentItemProtobuf) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, contentItemProtobuf);
                return this;
            }
            contentItemProtobuf.getClass();
            ensureContentItemIsMutable();
            this.contentItem_.set(i10, contentItemProtobuf);
            onChanged();
            return this;
        }

        public Builder setContext(PlaybackQueueContextProtobuf playbackQueueContextProtobuf) {
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 == null) {
                playbackQueueContextProtobuf.getClass();
                this.context_ = playbackQueueContextProtobuf;
            } else {
                c17934c0.m23153i(playbackQueueContextProtobuf);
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
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 != null) {
                c18026z0.m24011t(i10, contentItemProtobuf);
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

        public Builder setQueueIdentifierBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.queueIdentifier_ = abstractC17989h;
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

        public Builder setRequestIDBytes(AbstractC17989h abstractC17989h) {
            abstractC17989h.getClass();
            this.requestID_ = abstractC17989h;
            this.bitField0_ |= 8;
            onChanged();
            return this;
        }

        public Builder setResolvedPlayerPath(NowPlayingPlayerPathProtobuf nowPlayingPlayerPathProtobuf) {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.resolvedPlayerPathBuilder_;
            if (c17934c0 == null) {
                nowPlayingPlayerPathProtobuf.getClass();
                this.resolvedPlayerPath_ = nowPlayingPlayerPathProtobuf;
            } else {
                c17934c0.m23153i(nowPlayingPlayerPathProtobuf);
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

        public /* synthetic */ Builder(AbstractC17945I.c cVar, int i10) {
            this(cVar);
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public InterfaceC18020w0 getHomeUserIdentifiersList() {
            return this.homeUserIdentifiers_.mo23338o();
        }

        private Builder() {
            List<ContentItemProtobuf> list = Collections.EMPTY_LIST;
            this.contentItem_ = list;
            this.requestID_ = "";
            this.queueIdentifier_ = "";
            this.participants_ = list;
            this.homeUserIdentifiers_ = C17959P.f57279c;
            maybeForceBuilderInitialization();
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder addRepeatedField(C18007q.g gVar, Object obj) {
            return (Builder) super.addRepeatedField(gVar, obj);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public PlaybackQueueProtobuf build() {
            PlaybackQueueProtobuf playbackQueueProtobufBuildPartial = buildPartial();
            if (playbackQueueProtobufBuildPartial.isInitialized()) {
                return playbackQueueProtobufBuildPartial;
            }
            throw AbstractC17975a.a.newUninitializedMessageException((InterfaceC17982d0) playbackQueueProtobufBuildPartial);
        }

        @Override // com.google.protobuf.InterfaceC17988g0.a, com.google.protobuf.InterfaceC17982d0.a
        public PlaybackQueueProtobuf buildPartial() {
            PlaybackQueueProtobuf playbackQueueProtobuf = new PlaybackQueueProtobuf(this);
            buildPartialRepeatedFields(playbackQueueProtobuf);
            if (this.bitField0_ != 0) {
                buildPartial0(playbackQueueProtobuf);
            }
            onBuilt();
            return playbackQueueProtobuf;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.InterfaceC17982d0.a
        public Builder clearField(C18007q.g gVar) {
            return (Builder) super.clearField(gVar);
        }

        @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public PlaybackQueueProtobuf getDefaultInstanceForType() {
            return PlaybackQueueProtobuf.getDefaultInstance();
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

        public ContentItemProtobuf.Builder addContentItemBuilder(int i10) {
            return (ContentItemProtobuf.Builder) getContentItemFieldBuilder().m23994c(i10, ContentItemProtobuf.getDefaultInstance());
        }

        @Deprecated
        public ContentItemProtobuf.Builder addParticipantsBuilder(int i10) {
            return (ContentItemProtobuf.Builder) getParticipantsFieldBuilder().m23994c(i10, ContentItemProtobuf.getDefaultInstance());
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
            this.location_ = 0;
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            if (c18026z0 == null) {
                this.contentItem_ = Collections.EMPTY_LIST;
            } else {
                this.contentItem_ = null;
                c18026z0.m23999h();
            }
            this.bitField0_ &= -3;
            this.context_ = null;
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 != null) {
                c17934c0.f57109a = null;
                this.contextBuilder_ = null;
            }
            this.requestID_ = "";
            this.resolvedPlayerPath_ = null;
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c1 = this.resolvedPlayerPathBuilder_;
            if (c17934c1 != null) {
                c17934c1.f57109a = null;
                this.resolvedPlayerPathBuilder_ = null;
            }
            this.sendingPlaybackQueueTransaction_ = false;
            this.queueIdentifier_ = "";
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z1 = this.participantsBuilder_;
            if (c18026z1 == null) {
                this.participants_ = Collections.EMPTY_LIST;
            } else {
                this.participants_ = null;
                c18026z1.m23999h();
            }
            int i10 = this.bitField0_;
            this.bitField0_ = i10 & (-129);
            this.homeUserIdentifiers_ = C17959P.f57279c;
            this.bitField0_ = i10 & (-385);
            return this;
        }

        public Builder addContentItem(int i10, ContentItemProtobuf contentItemProtobuf) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            if (c18026z0 == null) {
                contentItemProtobuf.getClass();
                ensureContentItemIsMutable();
                this.contentItem_.add(i10, contentItemProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, contentItemProtobuf);
            return this;
        }

        @Deprecated
        public Builder addParticipants(int i10, ContentItemProtobuf contentItemProtobuf) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 == null) {
                contentItemProtobuf.getClass();
                ensureParticipantsIsMutable();
                this.participants_.add(i10, contentItemProtobuf);
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, contentItemProtobuf);
            return this;
        }

        @Override // com.google.protobuf.AbstractC17945I.b, com.google.protobuf.AbstractC17975a.a, com.google.protobuf.AbstractC17977b.a
        /* JADX INFO: renamed from: clone */
        public Builder mo32334clone() {
            return (Builder) super.mo32334clone();
        }

        @Override // com.google.protobuf.AbstractC17975a.a, com.google.protobuf.InterfaceC17982d0.a
        public Builder mergeFrom(InterfaceC17982d0 interfaceC17982d0) {
            if (interfaceC17982d0 instanceof PlaybackQueueProtobuf) {
                return mergeFrom((PlaybackQueueProtobuf) interfaceC17982d0);
            }
            super.mergeFrom(interfaceC17982d0);
            return this;
        }

        public Builder setContentItem(int i10, ContentItemProtobuf.Builder builder) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            if (c18026z0 == null) {
                ensureContentItemIsMutable();
                this.contentItem_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder setContext(PlaybackQueueContextProtobuf.Builder builder) {
            C17934C0<PlaybackQueueContextProtobuf, PlaybackQueueContextProtobuf.Builder, PlaybackQueueContextProtobufOrBuilder> c17934c0 = this.contextBuilder_;
            if (c17934c0 == null) {
                this.context_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 4;
            onChanged();
            return this;
        }

        @Deprecated
        public Builder setParticipants(int i10, ContentItemProtobuf.Builder builder) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 == null) {
                ensureParticipantsIsMutable();
                this.participants_.set(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m24011t(i10, builder.build());
            return this;
        }

        public Builder setResolvedPlayerPath(NowPlayingPlayerPathProtobuf.Builder builder) {
            C17934C0<NowPlayingPlayerPathProtobuf, NowPlayingPlayerPathProtobuf.Builder, NowPlayingPlayerPathProtobufOrBuilder> c17934c0 = this.resolvedPlayerPathBuilder_;
            if (c17934c0 == null) {
                this.resolvedPlayerPath_ = builder.build();
            } else {
                c17934c0.m23153i(builder.build());
            }
            this.bitField0_ |= 16;
            onChanged();
            return this;
        }

        private Builder(AbstractC17945I.c cVar) {
            super(cVar);
            List<ContentItemProtobuf> list = Collections.EMPTY_LIST;
            this.contentItem_ = list;
            this.requestID_ = "";
            this.queueIdentifier_ = "";
            this.participants_ = list;
            this.homeUserIdentifiers_ = C17959P.f57279c;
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
                if (!this.contentItemBuilder_.f57985b.isEmpty()) {
                    this.contentItemBuilder_.m23993b(playbackQueueProtobuf.contentItem_);
                } else {
                    this.contentItemBuilder_.f57984a = null;
                    this.contentItemBuilder_ = null;
                    this.contentItem_ = playbackQueueProtobuf.contentItem_;
                    this.bitField0_ &= -3;
                    this.contentItemBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getContentItemFieldBuilder() : null;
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
                if (!this.participantsBuilder_.f57985b.isEmpty()) {
                    this.participantsBuilder_.m23993b(playbackQueueProtobuf.participants_);
                } else {
                    this.participantsBuilder_.f57984a = null;
                    this.participantsBuilder_ = null;
                    this.participants_ = playbackQueueProtobuf.participants_;
                    this.bitField0_ &= -129;
                    this.participantsBuilder_ = AbstractC17945I.alwaysUseFieldBuilders ? getParticipantsFieldBuilder() : null;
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
            mo32335mergeUnknownFields(playbackQueueProtobuf.getUnknownFields());
            onChanged();
            return this;
        }

        public Builder addContentItem(ContentItemProtobuf.Builder builder) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            if (c18026z0 == null) {
                ensureContentItemIsMutable();
                this.contentItem_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        @Deprecated
        public Builder addParticipants(ContentItemProtobuf.Builder builder) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 == null) {
                ensureParticipantsIsMutable();
                this.participants_.add(builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23997f(builder.build());
            return this;
        }

        public Builder addContentItem(int i10, ContentItemProtobuf.Builder builder) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
            if (c18026z0 == null) {
                ensureContentItemIsMutable();
                this.contentItem_.add(i10, builder.build());
                onChanged();
                return this;
            }
            c18026z0.m23996e(i10, builder.build());
            return this;
        }

        @Deprecated
        public Builder addParticipants(int i10, ContentItemProtobuf.Builder builder) {
            C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.participantsBuilder_;
            if (c18026z0 == null) {
                ensureParticipantsIsMutable();
                this.participants_.add(i10, builder.build());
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
                                this.location_ = abstractC17991i.mo23480t();
                                this.bitField0_ |= 1;
                            } else if (iMo23461F == 18) {
                                ContentItemProtobuf contentItemProtobuf = (ContentItemProtobuf) abstractC17991i.mo23482v(ContentItemProtobuf.PARSER, c18021x);
                                C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z0 = this.contentItemBuilder_;
                                if (c18026z0 == null) {
                                    ensureContentItemIsMutable();
                                    this.contentItem_.add(contentItemProtobuf);
                                } else {
                                    c18026z0.m23997f(contentItemProtobuf);
                                }
                            } else if (iMo23461F == 26) {
                                abstractC17991i.mo23483w(getContextFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 4;
                            } else if (iMo23461F == 34) {
                                this.requestID_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 8;
                            } else if (iMo23461F == 42) {
                                abstractC17991i.mo23483w(getResolvedPlayerPathFieldBuilder().m23148d(), c18021x);
                                this.bitField0_ |= 16;
                            } else if (iMo23461F == 48) {
                                this.sendingPlaybackQueueTransaction_ = abstractC17991i.mo23472l();
                                this.bitField0_ |= 32;
                            } else if (iMo23461F == 58) {
                                this.queueIdentifier_ = abstractC17991i.mo23473m();
                                this.bitField0_ |= 64;
                            } else if (iMo23461F == 66) {
                                ContentItemProtobuf contentItemProtobuf2 = (ContentItemProtobuf) abstractC17991i.mo23482v(ContentItemProtobuf.PARSER, c18021x);
                                C18026z0<ContentItemProtobuf, ContentItemProtobuf.Builder, ContentItemProtobufOrBuilder> c18026z1 = this.participantsBuilder_;
                                if (c18026z1 == null) {
                                    ensureParticipantsIsMutable();
                                    this.participants_.add(contentItemProtobuf2);
                                } else {
                                    c18026z1.m23997f(contentItemProtobuf2);
                                }
                            } else if (iMo23461F != 74) {
                                if (!super.parseUnknownField(abstractC17991i, c18021x, iMo23461F)) {
                                }
                            } else {
                                AbstractC17989h.h hVarMo23473m = abstractC17991i.mo23473m();
                                ensureHomeUserIdentifiersIsMutable();
                                this.homeUserIdentifiers_.mo23336G(hVarMo23473m);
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

    public /* synthetic */ PlaybackQueueProtobuf(Builder builder) {
        this((AbstractC17945I.b<?>) builder);
    }

    public static PlaybackQueueProtobuf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static final C18007q.b getDescriptor() {
        return MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_descriptor;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.toBuilder();
    }

    public static PlaybackQueueProtobuf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream);
    }

    public static PlaybackQueueProtobuf parseFrom(ByteBuffer byteBuffer) throws C17951L {
        return PARSER.parseFrom(byteBuffer);
    }

    public static InterfaceC18012s0<PlaybackQueueProtobuf> parser() {
        return PARSER;
    }

    @Override // com.google.protobuf.AbstractC17975a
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
    public AbstractC17989h getHomeUserIdentifiersBytes(int i10) {
        return this.homeUserIdentifiers_.mo23339t(i10);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public int getHomeUserIdentifiersCount() {
        return this.homeUserIdentifiers_.size();
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public int getLocation() {
        return this.location_;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17988g0
    public InterfaceC18012s0<PlaybackQueueProtobuf> getParserForType() {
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
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.queueIdentifier_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public AbstractC17989h getQueueIdentifierBytes() {
        Object obj = this.queueIdentifier_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.queueIdentifier_ = hVarM23436g;
        return hVarM23436g;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public String getRequestID() {
        Object obj = this.requestID_;
        if (obj instanceof String) {
            return (String) obj;
        }
        AbstractC17989h abstractC17989h = (AbstractC17989h) obj;
        abstractC17989h.getClass();
        String strM23438B = abstractC17989h.m23438B(C17949K.f57250a);
        if (abstractC17989h.mo23444r()) {
            this.requestID_ = strM23438B;
        }
        return strM23438B;
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public AbstractC17989h getRequestIDBytes() {
        Object obj = this.requestID_;
        if (!(obj instanceof String)) {
            return (AbstractC17989h) obj;
        }
        AbstractC17989h.h hVarM23436g = AbstractC17989h.m23436g((String) obj);
        this.requestID_ = hVarM23436g;
        return hVarM23436g;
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

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public int getSerializedSize() {
        int i10 = this.memoizedSize;
        if (i10 != -1) {
            return i10;
        }
        int iM23568k = (this.bitField0_ & 1) != 0 ? AbstractC17995k.m23568k(1, this.location_) : 0;
        for (int i11 = 0; i11 < this.contentItem_.size(); i11++) {
            iM23568k += AbstractC17995k.m23572o(2, this.contentItem_.get(i11));
        }
        if ((this.bitField0_ & 2) != 0) {
            iM23568k += AbstractC17995k.m23572o(3, getContext());
        }
        if ((this.bitField0_ & 4) != 0) {
            iM23568k += AbstractC17945I.computeStringSize(4, this.requestID_);
        }
        if ((this.bitField0_ & 8) != 0) {
            iM23568k += AbstractC17995k.m23572o(5, getResolvedPlayerPath());
        }
        if ((this.bitField0_ & 16) != 0) {
            iM23568k += AbstractC17995k.m23559b(6);
        }
        if ((this.bitField0_ & 32) != 0) {
            iM23568k += AbstractC17945I.computeStringSize(7, this.queueIdentifier_);
        }
        for (int i12 = 0; i12 < this.participants_.size(); i12++) {
            iM23568k += AbstractC17995k.m23572o(8, this.participants_.get(i12));
        }
        int iComputeStringSizeNoTag = 0;
        for (int i13 = 0; i13 < this.homeUserIdentifiers_.size(); i13++) {
            iComputeStringSizeNoTag += AbstractC17945I.computeStringSizeNoTag(this.homeUserIdentifiers_.mo23335C(i13));
        }
        int serializedSize = getUnknownFields().getSerializedSize() + getHomeUserIdentifiersList().size() + iM23568k + iComputeStringSizeNoTag;
        this.memoizedSize = serializedSize;
        return serializedSize;
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final C17954M0 getUnknownFields() {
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

    @Override // com.google.protobuf.AbstractC17975a
    public int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = getDescriptor().hashCode() + 779;
        if (hasLocation()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 1, 53) + getLocation();
        }
        if (getContentItemCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 2, 53) + getContentItemList().hashCode();
        }
        if (hasContext()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 3, 53) + getContext().hashCode();
        }
        if (hasRequestID()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 4, 53) + getRequestID().hashCode();
        }
        if (hasResolvedPlayerPath()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 5, 53) + getResolvedPlayerPath().hashCode();
        }
        if (hasSendingPlaybackQueueTransaction()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 6, 53) + C17949K.m23277b(getSendingPlaybackQueueTransaction());
        }
        if (hasQueueIdentifier()) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 7, 53) + getQueueIdentifier().hashCode();
        }
        if (getParticipantsCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 8, 53) + getParticipantsList().hashCode();
        }
        if (getHomeUserIdentifiersCount() > 0) {
            iHashCode = C1894b.m3196a(iHashCode, 37, 9, 53) + getHomeUserIdentifiersList().hashCode();
        }
        int iHashCode2 = getUnknownFields().hashCode() + (iHashCode * 29);
        this.memoizedHashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.google.protobuf.AbstractC17945I
    public AbstractC17945I.f internalGetFieldAccessorTable() {
        AbstractC17945I.f fVar = MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_fieldAccessorTable;
        fVar.m23256c(PlaybackQueueProtobuf.class, Builder.class);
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
        return new PlaybackQueueProtobuf();
    }

    @Override // com.google.protobuf.AbstractC17945I, com.google.protobuf.AbstractC17975a, com.google.protobuf.InterfaceC17988g0
    public void writeTo(AbstractC17995k abstractC17995k) throws IOException {
        if ((this.bitField0_ & 1) != 0) {
            abstractC17995k.mo23586H(1, this.location_);
        }
        for (int i10 = 0; i10 < this.contentItem_.size(); i10++) {
            abstractC17995k.mo23588J(2, this.contentItem_.get(i10));
        }
        if ((this.bitField0_ & 2) != 0) {
            abstractC17995k.mo23588J(3, getContext());
        }
        if ((this.bitField0_ & 4) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 4, this.requestID_);
        }
        if ((this.bitField0_ & 8) != 0) {
            abstractC17995k.mo23588J(5, getResolvedPlayerPath());
        }
        if ((this.bitField0_ & 16) != 0) {
            abstractC17995k.mo23602x(6, this.sendingPlaybackQueueTransaction_);
        }
        if ((this.bitField0_ & 32) != 0) {
            AbstractC17945I.writeString(abstractC17995k, 7, this.queueIdentifier_);
        }
        for (int i11 = 0; i11 < this.participants_.size(); i11++) {
            abstractC17995k.mo23588J(8, this.participants_.get(i11));
        }
        for (int i12 = 0; i12 < this.homeUserIdentifiers_.size(); i12++) {
            AbstractC17945I.writeString(abstractC17995k, 9, this.homeUserIdentifiers_.mo23335C(i12));
        }
        getUnknownFields().writeTo(abstractC17995k);
    }

    private PlaybackQueueProtobuf(AbstractC17945I.b<?> bVar) {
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

    public static PlaybackQueueProtobuf parseFrom(ByteBuffer byteBuffer, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(byteBuffer, c18021x);
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public InterfaceC18020w0 getHomeUserIdentifiersList() {
        return this.homeUserIdentifiers_;
    }

    public static PlaybackQueueProtobuf parseDelimitedFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (PlaybackQueueProtobuf) AbstractC17945I.parseDelimitedWithIOException(PARSER, inputStream, c18021x);
    }

    public static PlaybackQueueProtobuf parseFrom(AbstractC17989h abstractC17989h) throws C17951L {
        return PARSER.parseFrom(abstractC17989h);
    }

    @Override // com.google.protobuf.InterfaceC17990h0, com.google.protobuf.InterfaceC17994j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public PlaybackQueueProtobuf getDefaultInstanceForType() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder toBuilder() {
        int i10 = 0;
        return this == DEFAULT_INSTANCE ? new Builder(i10) : new Builder(i10).mergeFrom(this);
    }

    public static PlaybackQueueProtobuf parseFrom(AbstractC17989h abstractC17989h, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(abstractC17989h, c18021x);
    }

    @Override // com.google.protobuf.InterfaceC17988g0, com.google.protobuf.InterfaceC17982d0
    public Builder newBuilderForType() {
        return newBuilder();
    }

    public static PlaybackQueueProtobuf parseFrom(byte[] bArr) throws C17951L {
        return PARSER.parseFrom(bArr);
    }

    @Override // com.google.protobuf.AbstractC17945I
    public Builder newBuilderForType(AbstractC17945I.c cVar) {
        return new Builder(cVar, 0);
    }

    public static PlaybackQueueProtobuf parseFrom(byte[] bArr, C18021x c18021x) throws C17951L {
        return PARSER.parseFrom(bArr, c18021x);
    }

    public static PlaybackQueueProtobuf parseFrom(InputStream inputStream) throws IOException {
        return (PlaybackQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream);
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
        this.homeUserIdentifiers_ = C17959P.f57279c;
    }

    public static PlaybackQueueProtobuf parseFrom(InputStream inputStream, C18021x c18021x) throws IOException {
        return (PlaybackQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, inputStream, c18021x);
    }

    public static PlaybackQueueProtobuf parseFrom(AbstractC17991i abstractC17991i) throws IOException {
        return (PlaybackQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i);
    }

    public static PlaybackQueueProtobuf parseFrom(AbstractC17991i abstractC17991i, C18021x c18021x) throws IOException {
        return (PlaybackQueueProtobuf) AbstractC17945I.parseWithIOException(PARSER, abstractC17991i, c18021x);
    }
}
