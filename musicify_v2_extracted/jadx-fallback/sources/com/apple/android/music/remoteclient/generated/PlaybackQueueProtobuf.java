package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class PlaybackQueueProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder {
    public static final int CONTENTITEM_FIELD_NUMBER = 2;
    public static final int CONTEXT_FIELD_NUMBER = 3;
    private static final com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf DEFAULT_INSTANCE = null;
    public static final int HOMEUSERIDENTIFIERS_FIELD_NUMBER = 9;
    public static final int LOCATION_FIELD_NUMBER = 1;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> PARSER = null;
    public static final int PARTICIPANTS_FIELD_NUMBER = 8;
    public static final int QUEUEIDENTIFIER_FIELD_NUMBER = 7;
    public static final int REQUESTID_FIELD_NUMBER = 4;
    public static final int RESOLVEDPLAYERPATH_FIELD_NUMBER = 5;
    public static final int SENDINGPLAYBACKQUEUETRANSACTION_FIELD_NUMBER = 6;
    private static final long serialVersionUID = 0;
    private int bitField0_;
    private java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> contentItem_;
    private com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf context_;
    private com.google.protobuf.Q homeUserIdentifiers_;
    private int location_;
    private byte memoizedIsInitialized;
    private java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> participants_;
    private volatile java.lang.Object queueIdentifier_;
    private volatile java.lang.Object requestID_;
    private com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf resolvedPlayerPath_;
    private boolean sendingPlaybackQueueTransaction_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder {
        private int bitField0_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> contentItemBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> contentItem_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> contextBuilder_;
        private com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf context_;
        private com.google.protobuf.Q homeUserIdentifiers_;
        private int location_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> participantsBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> participants_;
        private java.lang.Object queueIdentifier_;
        private java.lang.Object requestID_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> resolvedPlayerPathBuilder_;
        private com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf resolvedPlayerPath_;
        private boolean sendingPlaybackQueueTransaction_;

        private Builder() {
                r2 = this;
                r2.<init>()
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.contentItem_ = r0
                java.lang.String r1 = ""
                r2.requestID_ = r1
                r2.queueIdentifier_ = r1
                r2.participants_ = r0
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r2.homeUserIdentifiers_ = r0
                r2.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(int r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private Builder(com.google.protobuf.I.c r2) {
                r1 = this;
                r1.<init>(r2)
                java.util.List r2 = java.util.Collections.EMPTY_LIST
                r1.contentItem_ = r2
                java.lang.String r0 = ""
                r1.requestID_ = r0
                r1.queueIdentifier_ = r0
                r1.participants_ = r2
                com.google.protobuf.P r2 = com.google.protobuf.P.f55801c
                r1.homeUserIdentifiers_ = r2
                r1.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                int r1 = r3.location_
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.k(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 4
                if (r2 == 0) goto L24
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r2 = r3.contextBuilder_
                if (r2 != 0) goto L19
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2 = r3.context_
                goto L1f
            L19:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2 = (com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf) r2
            L1f:
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.i(r4, r2)
                r1 = r1 | 2
            L24:
                r2 = r0 & 8
                if (r2 == 0) goto L2f
                java.lang.Object r2 = r3.requestID_
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.n(r4, r2)
                r1 = r1 | 4
            L2f:
                r2 = r0 & 16
                if (r2 == 0) goto L45
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r2 = r3.resolvedPlayerPathBuilder_
                if (r2 != 0) goto L3a
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r3.resolvedPlayerPath_
                goto L40
            L3a:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r2
            L40:
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.o(r4, r2)
                r1 = r1 | 8
            L45:
                r2 = r0 & 32
                if (r2 == 0) goto L50
                boolean r2 = r3.sendingPlaybackQueueTransaction_
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.p(r4, r2)
                r1 = r1 | 16
            L50:
                r0 = r0 & 64
                if (r0 == 0) goto L5b
                java.lang.Object r3 = r3.queueIdentifier_
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.m(r4, r3)
                r1 = r1 | 32
            L5b:
                int r3 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.a(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.g(r4, r3)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto L1e
                int r0 = r1.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L18
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.contentItem_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.contentItem_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
            L18:
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.contentItem_
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.h(r2, r0)
                goto L25
            L1e:
                java.util.List r0 = r0.g()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.h(r2, r0)
            L25:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L43
                int r0 = r1.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L3d
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.participants_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r1.participants_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
            L3d:
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.participants_
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.l(r2, r0)
                goto L4a
            L43:
                java.util.List r0 = r0.g()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.l(r2, r0)
            L4a:
                int r0 = r1.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L5e
                com.google.protobuf.Q r0 = r1.homeUserIdentifiers_
                com.google.protobuf.Q r0 = r0.o()
                r1.homeUserIdentifiers_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField0_ = r0
            L5e:
                com.google.protobuf.Q r1 = r1.homeUserIdentifiers_
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.j(r2, r1)
                return
        }

        private void ensureContentItemIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 2
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r2.contentItem_
                r0.<init>(r1)
                r2.contentItem_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 2
                r2.bitField0_ = r0
            L15:
                return
        }

        private void ensureHomeUserIdentifiersIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r1 = r2.homeUserIdentifiers_
                r0.<init>(r1)
                r2.homeUserIdentifiers_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 256(0x100, float:3.59E-43)
                r2.bitField0_ = r0
            L15:
                return
        }

        private void ensureParticipantsIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r2.participants_
                r0.<init>(r1)
                r2.participants_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 128(0x80, float:1.8E-43)
                r2.bitField0_ = r0
            L15:
                return
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> getContentItemFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r5.contentItemBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r5.contentItem_
                int r2 = r5.bitField0_
                r2 = r2 & 2
                if (r2 == 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.contentItemBuilder_ = r0
                r0 = 0
                r5.contentItem_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r5 = r5.contentItemBuilder_
                return r5
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> getContextFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r0 = r4.contextBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = r4.getContext()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.contextBuilder_ = r0
                r0 = 0
                r4.context_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r4 = r4.contextBuilder_
                return r4
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> getParticipantsFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r5.participantsBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r5.participants_
                int r2 = r5.bitField0_
                r2 = r2 & 128(0x80, float:1.8E-43)
                if (r2 == 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.participantsBuilder_ = r0
                r0 = 0
                r5.participants_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r5 = r5.participantsBuilder_
                return r5
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> getResolvedPlayerPathFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r4.resolvedPlayerPathBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getResolvedPlayerPath()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.resolvedPlayerPathBuilder_ = r0
                r0 = 0
                r4.resolvedPlayerPath_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r4 = r4.resolvedPlayerPathBuilder_
                return r4
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.access$000()
                if (r0 == 0) goto L12
                r1.getContentItemFieldBuilder()
                r1.getContextFieldBuilder()
                r1.getResolvedPlayerPathFieldBuilder()
                r1.getParticipantsFieldBuilder()
            L12:
                return
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addAllContentItem(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto L10
                r1.ensureContentItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.contentItem_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addAllHomeUserIdentifiers(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureHomeUserIdentifiersIsMutable()
                com.google.protobuf.Q r0 = r1.homeUserIdentifiers_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addAllParticipants(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L10
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.participants_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addContentItem(int r2, com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto L14
                r1.ensureContentItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.contentItem_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addContentItem(int r2, com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureContentItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.contentItem_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addContentItem(com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto L14
                r1.ensureContentItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.contentItem_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addContentItem(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureContentItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.contentItem_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addContentItemBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getContentItemFieldBuilder()
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addContentItemBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getContentItemFieldBuilder()
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addHomeUserIdentifiers(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureHomeUserIdentifiersIsMutable()
                com.google.protobuf.Q r0 = r1.homeUserIdentifiers_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addHomeUserIdentifiersBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureHomeUserIdentifiersIsMutable()
                com.google.protobuf.Q r0 = r1.homeUserIdentifiers_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addParticipants(int r2, com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L14
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.participants_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addParticipants(int r2, com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.participants_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addParticipants(com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L14
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.participants_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addParticipants(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.participants_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addParticipantsBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getParticipantsFieldBuilder()
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r1
                return r1
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addParticipantsBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getParticipantsFieldBuilder()
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r1
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = r1.buildPartial()
                boolean r0 = r1.isInitialized()
                if (r0 == 0) goto Lb
                return r1
            Lb:
                com.google.protobuf.K0 r1 = com.google.protobuf.AbstractC4876a.AbstractC0645a.newUninitializedMessageException(r1)
                throw r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf
                r0.<init>(r2)
                r2.buildPartialRepeatedFields(r0)
                int r1 = r2.bitField0_
                if (r1 == 0) goto Lf
                r2.buildPartial0(r0)
            Lf:
                r2.onBuilt()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clear() {
                r4 = this;
                super.clear()
                r0 = 0
                r4.bitField0_ = r0
                r4.location_ = r0
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r1 = r4.contentItemBuilder_
                r2 = 0
                if (r1 != 0) goto L12
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r4.contentItem_ = r1
                goto L17
            L12:
                r4.contentItem_ = r2
                r1.h()
            L17:
                int r1 = r4.bitField0_
                r1 = r1 & (-3)
                r4.bitField0_ = r1
                r4.context_ = r2
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r1 = r4.contextBuilder_
                if (r1 == 0) goto L27
                r1.f55632a = r2
                r4.contextBuilder_ = r2
            L27:
                java.lang.String r1 = ""
                r4.requestID_ = r1
                r4.resolvedPlayerPath_ = r2
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r3 = r4.resolvedPlayerPathBuilder_
                if (r3 == 0) goto L35
                r3.f55632a = r2
                r4.resolvedPlayerPathBuilder_ = r2
            L35:
                r4.sendingPlaybackQueueTransaction_ = r0
                r4.queueIdentifier_ = r1
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r4.participantsBuilder_
                if (r0 != 0) goto L42
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r4.participants_ = r0
                goto L47
            L42:
                r4.participants_ = r2
                r0.h()
            L47:
                int r0 = r4.bitField0_
                r1 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r4.bitField0_ = r1
                com.google.protobuf.P r1 = com.google.protobuf.P.f55801c
                r4.homeUserIdentifiers_ = r1
                r0 = r0 & (-385(0xfffffffffffffe7f, float:NaN))
                r4.bitField0_ = r0
                return r4
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clearContentItem() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.contentItem_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-3)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clearContext() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-5)
                r2.bitField0_ = r0
                r0 = 0
                r2.context_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r1 = r2.contextBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.contextBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clearHomeUserIdentifiers() {
                r1 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r1.homeUserIdentifiers_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clearLocation() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r0 = 0
                r1.location_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clearParticipants() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.participants_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clearQueueIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getQueueIdentifier()
                r1.queueIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-65)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clearRequestID() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getRequestID()
                r1.requestID_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clearResolvedPlayerPath() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-17)
                r2.bitField0_ = r0
                r0 = 0
                r2.resolvedPlayerPath_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r1 = r2.resolvedPlayerPathBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.resolvedPlayerPathBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clearSendingPlaybackQueueTransaction() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r0 = 0
                r1.sendingPlaybackQueueTransaction_ = r0
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf getContentItem(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.contentItem_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder getContentItemBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getContentItemFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder> getContentItemBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getContentItemFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public int getContentItemCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.contentItem_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> getContentItemList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.contentItem_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder getContentItemOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.contentItem_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> getContentItemOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.contentItem_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf getContext() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r0 = r1.contextBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = r1.context_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.Builder getContextBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 4
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getContextFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder getContextOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r0 = r1.contextBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = r1.context_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public java.lang.String getHomeUserIdentifiers(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.homeUserIdentifiers_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getHomeUserIdentifiersBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.homeUserIdentifiers_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public int getHomeUserIdentifiersCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.homeUserIdentifiers_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public com.google.protobuf.w0 getHomeUserIdentifiersList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.homeUserIdentifiers_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getHomeUserIdentifiersList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getHomeUserIdentifiersList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public int getLocation() {
                r0 = this;
                int r0 = r0.location_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf getParticipants(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.participants_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
                return r1
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder getParticipantsBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getParticipantsFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r0
                return r0
        }

        @java.lang.Deprecated
        public java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder> getParticipantsBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getParticipantsFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @java.lang.Deprecated
        public int getParticipantsCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.participants_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @java.lang.Deprecated
        public java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> getParticipantsList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.participants_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder getParticipantsOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.participants_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @java.lang.Deprecated
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> getParticipantsOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.participants_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public java.lang.String getQueueIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.queueIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.queueIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getQueueIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.queueIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.queueIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public java.lang.String getRequestID() {
                r2 = this;
                java.lang.Object r0 = r2.requestID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.requestID_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getRequestIDBytes() {
                r2 = this;
                java.lang.Object r0 = r2.requestID_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.requestID_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getResolvedPlayerPath() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.resolvedPlayerPathBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r1.resolvedPlayerPath_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder getResolvedPlayerPathBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 16
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getResolvedPlayerPathFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getResolvedPlayerPathOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.resolvedPlayerPathBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r1.resolvedPlayerPath_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @java.lang.Deprecated
        public boolean getSendingPlaybackQueueTransaction() {
                r0 = this;
                boolean r0 = r0.sendingPlaybackQueueTransaction_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public boolean hasContext() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public boolean hasLocation() {
                r1 = this;
                int r1 = r1.bitField0_
                r0 = 1
                r1 = r1 & r0
                if (r1 == 0) goto L7
                return r0
            L7:
                r1 = 0
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public boolean hasQueueIdentifier() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public boolean hasRequestID() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 8
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        public boolean hasResolvedPlayerPath() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
        @java.lang.Deprecated
        public boolean hasSendingPlaybackQueueTransaction() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.google.protobuf.I.f internalGetFieldAccessorTable() {
                r2 = this;
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder mergeContext(com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r0 = r2.contextBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 4
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r0 = r2.context_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder r0 = r2.getContextBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.context_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 4
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r4) {
                r3 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.getDefaultInstance()
                if (r4 != r0) goto L7
                return r3
            L7:
                boolean r0 = r4.hasLocation()
                if (r0 == 0) goto L14
                int r0 = r4.getLocation()
                r3.setLocation(r0)
            L14:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r3.contentItemBuilder_
                r1 = 0
                if (r0 != 0) goto L48
                java.util.List r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.b(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L86
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r3.contentItem_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L38
                java.util.List r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.b(r4)
                r3.contentItem_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-3)
                r3.bitField0_ = r0
                goto L44
            L38:
                r3.ensureContentItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r3.contentItem_
                java.util.List r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.b(r4)
                r0.addAll(r2)
            L44:
                r3.onChanged()
                goto L86
            L48:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.b(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L86
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r3.contentItemBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L7d
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r3.contentItemBuilder_
                r0.f56487a = r1
                r3.contentItemBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.b(r4)
                r3.contentItem_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-3)
                r3.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.access$100()
                if (r0 == 0) goto L79
                com.google.protobuf.z0 r0 = r3.getContentItemFieldBuilder()
                goto L7a
            L79:
                r0 = r1
            L7a:
                r3.contentItemBuilder_ = r0
                goto L86
            L7d:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r3.contentItemBuilder_
                java.util.List r2 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.b(r4)
                r0.b(r2)
            L86:
                boolean r0 = r4.hasContext()
                if (r0 == 0) goto L93
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r0 = r4.getContext()
                r3.mergeContext(r0)
            L93:
                boolean r0 = r4.hasRequestID()
                if (r0 == 0) goto La8
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.f(r4)
                r3.requestID_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 8
                r3.bitField0_ = r0
                r3.onChanged()
            La8:
                boolean r0 = r4.hasResolvedPlayerPath()
                if (r0 == 0) goto Lb5
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r4.getResolvedPlayerPath()
                r3.mergeResolvedPlayerPath(r0)
            Lb5:
                boolean r0 = r4.hasSendingPlaybackQueueTransaction()
                if (r0 == 0) goto Lc2
                boolean r0 = r4.getSendingPlaybackQueueTransaction()
                r3.setSendingPlaybackQueueTransaction(r0)
            Lc2:
                boolean r0 = r4.hasQueueIdentifier()
                if (r0 == 0) goto Ld7
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.e(r4)
                r3.queueIdentifier_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 64
                r3.bitField0_ = r0
                r3.onChanged()
            Ld7:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r3.participantsBuilder_
                if (r0 != 0) goto L10a
                java.util.List r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.d(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L146
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r3.participants_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Lfa
                java.util.List r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.d(r4)
                r3.participants_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r3.bitField0_ = r0
                goto L106
            Lfa:
                r3.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r3.participants_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.d(r4)
                r0.addAll(r1)
            L106:
                r3.onChanged()
                goto L146
            L10a:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.d(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L146
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r3.participantsBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L13d
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r3.participantsBuilder_
                r0.f56487a = r1
                r3.participantsBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.d(r4)
                r3.participants_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r3.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.access$200()
                if (r0 == 0) goto L13a
                com.google.protobuf.z0 r1 = r3.getParticipantsFieldBuilder()
            L13a:
                r3.participantsBuilder_ = r1
                goto L146
            L13d:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r3.participantsBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.d(r4)
                r0.b(r1)
            L146:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.c(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L174
                com.google.protobuf.Q r0 = r3.homeUserIdentifiers_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L165
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.c(r4)
                r3.homeUserIdentifiers_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r3.bitField0_ = r0
                goto L171
            L165:
                r3.ensureHomeUserIdentifiersIsMutable()
                com.google.protobuf.Q r0 = r3.homeUserIdentifiers_
                com.google.protobuf.Q r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.c(r4)
                r0.addAll(r1)
            L171:
                r3.onChanged()
            L174:
                com.google.protobuf.M0 r4 = r4.getUnknownFields()
                r3.mergeUnknownFields(r4)
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r2 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r2
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r6, com.google.protobuf.C4919x r7) throws java.io.IOException {
                r5 = this;
                r7.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto Le3
                int r1 = r6.F()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r2 = 1
                if (r1 == 0) goto L37
                r3 = 8
                if (r1 == r3) goto Lcd
                r4 = 18
                if (r1 == r4) goto Lb2
                r4 = 26
                if (r1 == r4) goto L9f
                r4 = 34
                if (r1 == r4) goto L92
                r3 = 42
                if (r1 == r3) goto L7f
                r3 = 48
                if (r1 == r3) goto L72
                r3 = 58
                if (r1 == r3) goto L65
                r3 = 66
                if (r1 == r3) goto L4c
                r3 = 74
                if (r1 == r3) goto L3f
                boolean r1 = super.parseUnknownField(r6, r7, r1)     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                if (r1 != 0) goto L4
            L37:
                r0 = r2
                goto L4
            L39:
                r6 = move-exception
                goto Ldf
            L3c:
                r6 = move-exception
                goto Lda
            L3f:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r5.ensureHomeUserIdentifiersIsMutable()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                com.google.protobuf.Q r2 = r5.homeUserIdentifiers_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r2.G(r1)     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L4c:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                com.google.protobuf.g0 r1 = r6.v(r1, r7)     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r2 = r5.participantsBuilder_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                if (r2 != 0) goto L61
                r5.ensureParticipantsIsMutable()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r2 = r5.participants_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r2.add(r1)     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L61:
                r2.f(r1)     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L65:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r5.queueIdentifier_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | 64
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L72:
                boolean r1 = r6.l()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r5.sendingPlaybackQueueTransaction_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | 32
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L7f:
                com.google.protobuf.C0 r1 = r5.getResolvedPlayerPathFieldBuilder()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r6.w(r1, r7)     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | 16
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L92:
                com.google.protobuf.h$h r1 = r6.m()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r5.requestID_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | r3
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            L9f:
                com.google.protobuf.C0 r1 = r5.getContextFieldBuilder()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r6.w(r1, r7)     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | 4
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            Lb2:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                com.google.protobuf.g0 r1 = r6.v(r1, r7)     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r2 = r5.contentItemBuilder_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                if (r2 != 0) goto Lc8
                r5.ensureContentItemIsMutable()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r2 = r5.contentItem_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r2.add(r1)     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            Lc8:
                r2.f(r1)     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            Lcd:
                int r1 = r6.t()     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r5.location_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                int r1 = r5.bitField0_     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                r1 = r1 | r2
                r5.bitField0_ = r1     // Catch: java.lang.Throwable -> L39 com.google.protobuf.L -> L3c
                goto L4
            Lda:
                java.io.IOException r6 = r6.i()     // Catch: java.lang.Throwable -> L39
                throw r6     // Catch: java.lang.Throwable -> L39
            Ldf:
                r5.onChanged()
                throw r6
            Le3:
                r5.onChanged()
                return r5
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder mergeResolvedPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r2.resolvedPlayerPathBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r2.resolvedPlayerPath_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder r0 = r2.getResolvedPlayerPathBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.resolvedPlayerPath_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 16
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder removeContentItem(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto L10
                r1.ensureContentItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.contentItem_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder removeParticipants(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L10
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.participants_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setContentItem(int r2, com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto L14
                r1.ensureContentItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.contentItem_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setContentItem(int r2, com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.contentItemBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureContentItemIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.contentItem_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setContext(com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r0 = r1.contextBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2 = r2.build()
                r1.context_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 4
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setContext(com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf$Builder, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder> r0 = r1.contextBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.context_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 4
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setHomeUserIdentifiers(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureHomeUserIdentifiersIsMutable()
                com.google.protobuf.Q r0 = r1.homeUserIdentifiers_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setLocation(int r1) {
                r0 = this;
                r0.location_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setParticipants(int r2, com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L14
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.participants_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setParticipants(int r2, com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.participantsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureParticipantsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.participants_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setQueueIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.queueIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setQueueIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.queueIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 64
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setRequestID(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.requestID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setRequestIDBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.requestID_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setResolvedPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.resolvedPlayerPathBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r2.build()
                r1.resolvedPlayerPath_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 16
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setResolvedPlayerPath(com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf$Builder, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder> r0 = r1.resolvedPlayerPathBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.resolvedPlayerPath_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 16
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        @java.lang.Deprecated
        public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setSendingPlaybackQueueTransaction(boolean r1) {
                r0 = this;
                r0.sendingPlaybackQueueTransaction_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 32
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER = r0
            return
    }

    private PlaybackQueueProtobuf() {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.location_ = r0
            java.lang.String r1 = ""
            r2.requestID_ = r1
            r2.sendingPlaybackQueueTransaction_ = r0
            r2.queueIdentifier_ = r1
            r0 = -1
            r2.memoizedIsInitialized = r0
            java.util.List r0 = java.util.Collections.EMPTY_LIST
            r2.contentItem_ = r0
            r2.requestID_ = r1
            r2.queueIdentifier_ = r1
            r2.participants_ = r0
            com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
            r2.homeUserIdentifiers_ = r0
            return
    }

    public /* synthetic */ PlaybackQueueProtobuf(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private PlaybackQueueProtobuf(com.google.protobuf.I.b<?> r2) {
            r1 = this;
            r1.<init>(r2)
            r2 = 0
            r1.location_ = r2
            java.lang.String r0 = ""
            r1.requestID_ = r0
            r1.sendingPlaybackQueueTransaction_ = r2
            r1.queueIdentifier_ = r0
            r2 = -1
            r1.memoizedIsInitialized = r2
            return
    }

    public static /* bridge */ /* synthetic */ int a(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* synthetic */ boolean access$000() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* synthetic */ boolean access$100() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* synthetic */ boolean access$200() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List b(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.contentItem_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q c(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0) {
            com.google.protobuf.Q r0 = r0.homeUserIdentifiers_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List d(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.participants_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object e(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0) {
            java.lang.Object r0 = r0.queueIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object f(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0) {
            java.lang.Object r0 = r0.requestID_
            return r0
    }

    public static /* bridge */ /* synthetic */ void g(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0, int r1) {
            r0.bitField0_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ void h(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0, java.util.List r1) {
            r0.contentItem_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void i(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0, com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1) {
            r0.context_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void j(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0, com.google.protobuf.Q r1) {
            r0.homeUserIdentifiers_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void k(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0, int r1) {
            r0.location_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void l(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0, java.util.List r1) {
            r0.participants_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void m(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0, java.lang.Object r1) {
            r0.queueIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void n(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0, java.lang.Object r1) {
            r0.requestID_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1) {
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ void o(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0, com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1) {
            r0.resolvedPlayerPath_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void p(com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0, boolean r1) {
            r0.sendingPlaybackQueueTransaction_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r1 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r5 = (com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf) r5
            boolean r1 = r4.hasLocation()
            boolean r2 = r5.hasLocation()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasLocation()
            if (r1 == 0) goto L2c
            int r1 = r4.getLocation()
            int r2 = r5.getLocation()
            if (r1 == r2) goto L2c
            return r3
        L2c:
            java.util.List r1 = r4.getContentItemList()
            java.util.List r2 = r5.getContentItemList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasContext()
            boolean r2 = r5.hasContext()
            if (r1 == r2) goto L46
            return r3
        L46:
            boolean r1 = r4.hasContext()
            if (r1 == 0) goto L5b
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = r4.getContext()
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2 = r5.getContext()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L5b
            return r3
        L5b:
            boolean r1 = r4.hasRequestID()
            boolean r2 = r5.hasRequestID()
            if (r1 == r2) goto L66
            return r3
        L66:
            boolean r1 = r4.hasRequestID()
            if (r1 == 0) goto L7b
            java.lang.String r1 = r4.getRequestID()
            java.lang.String r2 = r5.getRequestID()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L7b
            return r3
        L7b:
            boolean r1 = r4.hasResolvedPlayerPath()
            boolean r2 = r5.hasResolvedPlayerPath()
            if (r1 == r2) goto L86
            return r3
        L86:
            boolean r1 = r4.hasResolvedPlayerPath()
            if (r1 == 0) goto L9b
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getResolvedPlayerPath()
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r2 = r5.getResolvedPlayerPath()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L9b
            return r3
        L9b:
            boolean r1 = r4.hasSendingPlaybackQueueTransaction()
            boolean r2 = r5.hasSendingPlaybackQueueTransaction()
            if (r1 == r2) goto La6
            return r3
        La6:
            boolean r1 = r4.hasSendingPlaybackQueueTransaction()
            if (r1 == 0) goto Lb7
            boolean r1 = r4.getSendingPlaybackQueueTransaction()
            boolean r2 = r5.getSendingPlaybackQueueTransaction()
            if (r1 == r2) goto Lb7
            return r3
        Lb7:
            boolean r1 = r4.hasQueueIdentifier()
            boolean r2 = r5.hasQueueIdentifier()
            if (r1 == r2) goto Lc2
            return r3
        Lc2:
            boolean r1 = r4.hasQueueIdentifier()
            if (r1 == 0) goto Ld7
            java.lang.String r1 = r4.getQueueIdentifier()
            java.lang.String r2 = r5.getQueueIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Ld7
            return r3
        Ld7:
            java.util.List r1 = r4.getParticipantsList()
            java.util.List r2 = r5.getParticipantsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Le6
            return r3
        Le6:
            com.google.protobuf.w0 r1 = r4.getHomeUserIdentifiersList()
            com.google.protobuf.w0 r2 = r5.getHomeUserIdentifiersList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lf5
            return r3
        Lf5:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L104
            return r3
        L104:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ContentItemProtobuf getContentItem(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.contentItem_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public int getContentItemCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.contentItem_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> getContentItemList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.contentItem_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder getContentItemOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.contentItem_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> getContentItemOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.contentItem_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf getContext() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r0 = r0.context_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobufOrBuilder getContextOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r0 = r0.context_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public java.lang.String getHomeUserIdentifiers(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.homeUserIdentifiers_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getHomeUserIdentifiersBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.homeUserIdentifiers_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public int getHomeUserIdentifiersCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.homeUserIdentifiers_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public com.google.protobuf.w0 getHomeUserIdentifiersList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.homeUserIdentifiers_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getHomeUserIdentifiersList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getHomeUserIdentifiersList()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public int getLocation() {
            r0 = this;
            int r0 = r0.location_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @java.lang.Deprecated
    public com.apple.android.music.remoteclient.generated.ContentItemProtobuf getParticipants(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.participants_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @java.lang.Deprecated
    public int getParticipantsCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.participants_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @java.lang.Deprecated
    public java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> getParticipantsList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.participants_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @java.lang.Deprecated
    public com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder getParticipantsOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.participants_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @java.lang.Deprecated
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> getParticipantsOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.participants_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public java.lang.String getQueueIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.queueIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.queueIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getQueueIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.queueIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.queueIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public java.lang.String getRequestID() {
            r2 = this;
            java.lang.Object r0 = r2.requestID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto L9
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L9:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            r0.getClass()
            java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
            java.lang.String r1 = r0.B(r1)
            boolean r0 = r0.r()
            if (r0 == 0) goto L1c
            r2.requestID_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getRequestIDBytes() {
            r2 = this;
            java.lang.Object r0 = r2.requestID_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.requestID_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf getResolvedPlayerPath() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.resolvedPlayerPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobufOrBuilder getResolvedPlayerPathOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = r0.resolvedPlayerPath_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r0 = com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @java.lang.Deprecated
    public boolean getSendingPlaybackQueueTransaction() {
            r0 = this;
            boolean r0 = r0.sendingPlaybackQueueTransaction_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r5 = this;
            int r0 = r5.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r5.bitField0_
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 == 0) goto L14
            int r0 = r5.location_
            int r0 = com.google.protobuf.AbstractC4896k.k(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            r1 = r2
        L16:
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r3 = r5.contentItem_
            int r3 = r3.size()
            r4 = 2
            if (r1 >= r3) goto L2f
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r3 = r5.contentItem_
            java.lang.Object r3 = r3.get(r1)
            com.google.protobuf.g0 r3 = (com.google.protobuf.InterfaceC4889g0) r3
            int r3 = com.google.protobuf.AbstractC4896k.o(r4, r3)
            int r0 = r0 + r3
            int r1 = r1 + 1
            goto L16
        L2f:
            int r1 = r5.bitField0_
            r1 = r1 & r4
            if (r1 == 0) goto L3e
            r1 = 3
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r3 = r5.getContext()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r3)
            int r0 = r0 + r1
        L3e:
            int r1 = r5.bitField0_
            r3 = 4
            r1 = r1 & r3
            if (r1 == 0) goto L4b
            java.lang.Object r1 = r5.requestID_
            int r1 = com.google.protobuf.I.computeStringSize(r3, r1)
            int r0 = r0 + r1
        L4b:
            int r1 = r5.bitField0_
            r3 = 8
            r1 = r1 & r3
            if (r1 == 0) goto L5c
            r1 = 5
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r4 = r5.getResolvedPlayerPath()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r4)
            int r0 = r0 + r1
        L5c:
            int r1 = r5.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L68
            r1 = 6
            int r1 = com.google.protobuf.AbstractC4896k.b(r1)
            int r0 = r0 + r1
        L68:
            int r1 = r5.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L76
            r1 = 7
            java.lang.Object r4 = r5.queueIdentifier_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r4)
            int r0 = r0 + r1
        L76:
            r1 = r2
        L77:
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r4 = r5.participants_
            int r4 = r4.size()
            if (r1 >= r4) goto L8f
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r4 = r5.participants_
            java.lang.Object r4 = r4.get(r1)
            com.google.protobuf.g0 r4 = (com.google.protobuf.InterfaceC4889g0) r4
            int r4 = com.google.protobuf.AbstractC4896k.o(r3, r4)
            int r0 = r0 + r4
            int r1 = r1 + 1
            goto L77
        L8f:
            r1 = r2
        L90:
            com.google.protobuf.Q r3 = r5.homeUserIdentifiers_
            int r3 = r3.size()
            if (r2 >= r3) goto La6
            com.google.protobuf.Q r3 = r5.homeUserIdentifiers_
            java.lang.Object r3 = r3.C(r2)
            int r3 = com.google.protobuf.I.computeStringSizeNoTag(r3)
            int r1 = r1 + r3
            int r2 = r2 + 1
            goto L90
        La6:
            int r0 = r0 + r1
            com.google.protobuf.w0 r1 = r5.getHomeUserIdentifiersList()
            int r1 = r1.size()
            int r1 = r1 + r0
            com.google.protobuf.M0 r0 = r5.getUnknownFields()
            int r0 = r0.getSerializedSize()
            int r0 = r0 + r1
            r5.memoizedSize = r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public boolean hasContext() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public boolean hasLocation() {
            r1 = this;
            int r1 = r1.bitField0_
            r0 = 1
            r1 = r1 & r0
            if (r1 == 0) goto L7
            return r0
        L7:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public boolean hasQueueIdentifier() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 32
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public boolean hasRequestID() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 4
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    public boolean hasResolvedPlayerPath() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 8
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.PlaybackQueueProtobufOrBuilder
    @java.lang.Deprecated
    public boolean hasSendingPlaybackQueueTransaction() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 16
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.google.protobuf.AbstractC4876a
    public int hashCode() {
            r4 = this;
            int r0 = r4.memoizedHashCode
            if (r0 == 0) goto L5
            return r0
        L5:
            com.google.protobuf.q$b r0 = getDescriptor()
            int r0 = r0.hashCode()
            int r0 = r0 + 779
            boolean r1 = r4.hasLocation()
            r2 = 53
            if (r1 == 0) goto L23
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.getLocation()
            int r0 = r0 + r1
        L23:
            int r1 = r4.getContentItemCount()
            if (r1 <= 0) goto L39
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getContentItemList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L39:
            boolean r1 = r4.hasContext()
            if (r1 == 0) goto L4f
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r1 = r4.getContext()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L4f:
            boolean r1 = r4.hasRequestID()
            if (r1 == 0) goto L65
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getRequestID()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L65:
            boolean r1 = r4.hasResolvedPlayerPath()
            if (r1 == 0) goto L7b
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r1 = r4.getResolvedPlayerPath()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L7b:
            boolean r1 = r4.hasSendingPlaybackQueueTransaction()
            if (r1 == 0) goto L91
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            boolean r1 = r4.getSendingPlaybackQueueTransaction()
            int r1 = com.google.protobuf.K.b(r1)
            int r0 = r0 + r1
        L91:
            boolean r1 = r4.hasQueueIdentifier()
            if (r1 == 0) goto La7
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getQueueIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        La7:
            int r1 = r4.getParticipantsCount()
            if (r1 <= 0) goto Lbe
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getParticipantsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lbe:
            int r1 = r4.getHomeUserIdentifiersCount()
            if (r1 <= 0) goto Ld5
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r4.getHomeUserIdentifiersList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Ld5:
            int r0 = r0 * 29
            com.google.protobuf.M0 r1 = r4.getUnknownFields()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            r4.memoizedHashCode = r1
            return r1
    }

    @Override // com.google.protobuf.I
    public com.google.protobuf.I.f internalGetFieldAccessorTable() {
            r2 = this;
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRPlaybackQueueProto.internal_static_PlaybackQueueProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf> r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder.class
            r2.c(r0, r1)
            return r2
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final boolean isInitialized() {
            r2 = this;
            byte r0 = r2.memoizedIsInitialized
            r1 = 1
            if (r0 != r1) goto L6
            return r1
        L6:
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            r2.memoizedIsInitialized = r1
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = new com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf r0 = com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.PlaybackQueueProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r5) throws java.io.IOException {
            r4 = this;
            int r0 = r4.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            int r0 = r4.location_
            r5.H(r1, r0)
        Lb:
            r0 = 0
            r1 = r0
        Ld:
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r2 = r4.contentItem_
            int r2 = r2.size()
            r3 = 2
            if (r1 >= r2) goto L24
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r2 = r4.contentItem_
            java.lang.Object r2 = r2.get(r1)
            com.google.protobuf.g0 r2 = (com.google.protobuf.InterfaceC4889g0) r2
            r5.J(r3, r2)
            int r1 = r1 + 1
            goto Ld
        L24:
            int r1 = r4.bitField0_
            r1 = r1 & r3
            if (r1 == 0) goto L31
            r1 = 3
            com.apple.android.music.remoteclient.generated.PlaybackQueueContextProtobuf r2 = r4.getContext()
            r5.J(r1, r2)
        L31:
            int r1 = r4.bitField0_
            r2 = 4
            r1 = r1 & r2
            if (r1 == 0) goto L3c
            java.lang.Object r1 = r4.requestID_
            com.google.protobuf.I.writeString(r5, r2, r1)
        L3c:
            int r1 = r4.bitField0_
            r2 = 8
            r1 = r1 & r2
            if (r1 == 0) goto L4b
            r1 = 5
            com.apple.android.music.remoteclient.generated.NowPlayingPlayerPathProtobuf r3 = r4.getResolvedPlayerPath()
            r5.J(r1, r3)
        L4b:
            int r1 = r4.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L57
            r1 = 6
            boolean r3 = r4.sendingPlaybackQueueTransaction_
            r5.x(r1, r3)
        L57:
            int r1 = r4.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L63
            r1 = 7
            java.lang.Object r3 = r4.queueIdentifier_
            com.google.protobuf.I.writeString(r5, r1, r3)
        L63:
            r1 = r0
        L64:
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r3 = r4.participants_
            int r3 = r3.size()
            if (r1 >= r3) goto L7a
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r3 = r4.participants_
            java.lang.Object r3 = r3.get(r1)
            com.google.protobuf.g0 r3 = (com.google.protobuf.InterfaceC4889g0) r3
            r5.J(r2, r3)
            int r1 = r1 + 1
            goto L64
        L7a:
            com.google.protobuf.Q r1 = r4.homeUserIdentifiers_
            int r1 = r1.size()
            if (r0 >= r1) goto L90
            com.google.protobuf.Q r1 = r4.homeUserIdentifiers_
            java.lang.Object r1 = r1.C(r0)
            r2 = 9
            com.google.protobuf.I.writeString(r5, r2, r1)
            int r0 = r0 + 1
            goto L7a
        L90:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            r4.writeTo(r5)
            return
    }
}
