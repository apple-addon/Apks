package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class ContentItemProtobuf extends com.google.protobuf.I implements com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder {
    public static final int ANCESTORIDENTIFIER_FIELD_NUMBER = 10;
    public static final int ARTWORKDATAHEIGHT_FIELD_NUMBER = 14;
    public static final int ARTWORKDATAWIDTH_FIELD_NUMBER = 13;
    public static final int ARTWORKDATA_FIELD_NUMBER = 3;
    public static final int ASSOCIATEDPARTICIPANTIDENTIFIER_FIELD_NUMBER = 15;
    public static final int AVAILABLEARTWORKFORMATS_FIELD_NUMBER = 16;
    public static final int AVAILABLELANGUAGEOPTIONS_FIELD_NUMBER = 5;
    public static final int AVAILABLEREMOTEARTWORKFORMATS_FIELD_NUMBER = 17;
    public static final int CURRENTLANGUAGEOPTIONS_FIELD_NUMBER = 6;
    public static final int DATAARTWORKS_FIELD_NUMBER = 18;
    private static final com.apple.android.music.remoteclient.generated.ContentItemProtobuf DEFAULT_INSTANCE = null;
    public static final int IDENTIFIER_FIELD_NUMBER = 1;
    public static final int INFO_FIELD_NUMBER = 4;
    public static final int LYRICS_FIELD_NUMBER = 7;
    public static final int METADATA_FIELD_NUMBER = 2;
    public static final int PARENTIDENTIFIER_FIELD_NUMBER = 9;

    @java.lang.Deprecated
    public static final com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> PARSER = null;
    public static final int QUEUEIDENTIFIER_FIELD_NUMBER = 11;
    public static final int REMOTEARTWORKS_FIELD_NUMBER = 19;
    public static final int REQUESTIDENTIFIER_FIELD_NUMBER = 12;
    public static final int SECTIONS_FIELD_NUMBER = 8;
    private static final long serialVersionUID = 0;
    private volatile java.lang.Object ancestorIdentifier_;
    private int artworkDataHeight_;
    private int artworkDataWidth_;
    private com.google.protobuf.AbstractC4890h artworkData_;
    private volatile java.lang.Object associatedParticipantIdentifier_;
    private com.google.protobuf.Q availableArtworkFormats_;
    private java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> availableLanguageOptions_;
    private com.google.protobuf.Q availableRemoteArtworkFormats_;
    private int bitField0_;
    private java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> currentLanguageOptions_;
    private java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> dataArtworks_;
    private volatile java.lang.Object identifier_;
    private volatile java.lang.Object info_;
    private com.apple.android.music.remoteclient.generated.LyricsItemProtobuf lyrics_;
    private byte memoizedIsInitialized;
    private com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf metadata_;
    private volatile java.lang.Object parentIdentifier_;
    private volatile java.lang.Object queueIdentifier_;
    private java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> remoteArtworks_;
    private volatile java.lang.Object requestIdentifier_;
    private java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> sections_;


    /* JADX INFO: compiled from: MusicApp */
    public static final class Builder extends com.google.protobuf.I.b<com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder> implements com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder {
        private java.lang.Object ancestorIdentifier_;
        private int artworkDataHeight_;
        private int artworkDataWidth_;
        private com.google.protobuf.AbstractC4890h artworkData_;
        private java.lang.Object associatedParticipantIdentifier_;
        private com.google.protobuf.Q availableArtworkFormats_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> availableLanguageOptionsBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> availableLanguageOptions_;
        private com.google.protobuf.Q availableRemoteArtworkFormats_;
        private int bitField0_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> currentLanguageOptionsBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> currentLanguageOptions_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> dataArtworksBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> dataArtworks_;
        private java.lang.Object identifier_;
        private java.lang.Object info_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder, com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder> lyricsBuilder_;
        private com.apple.android.music.remoteclient.generated.LyricsItemProtobuf lyrics_;
        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.Builder, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder> metadataBuilder_;
        private com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf metadata_;
        private java.lang.Object parentIdentifier_;
        private java.lang.Object queueIdentifier_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> remoteArtworksBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> remoteArtworks_;
        private java.lang.Object requestIdentifier_;
        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> sectionsBuilder_;
        private java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> sections_;

        private Builder() {
                r2 = this;
                r2.<init>()
                java.lang.String r0 = ""
                r2.identifier_ = r0
                com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
                r2.artworkData_ = r1
                r2.info_ = r0
                java.util.List r1 = java.util.Collections.EMPTY_LIST
                r2.availableLanguageOptions_ = r1
                r2.currentLanguageOptions_ = r1
                r2.sections_ = r1
                r2.parentIdentifier_ = r0
                r2.ancestorIdentifier_ = r0
                r2.queueIdentifier_ = r0
                r2.requestIdentifier_ = r0
                r2.associatedParticipantIdentifier_ = r0
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r2.availableArtworkFormats_ = r0
                r2.availableRemoteArtworkFormats_ = r0
                r2.dataArtworks_ = r1
                r2.remoteArtworks_ = r1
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
                java.lang.String r2 = ""
                r1.identifier_ = r2
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
                r1.artworkData_ = r0
                r1.info_ = r2
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.availableLanguageOptions_ = r0
                r1.currentLanguageOptions_ = r0
                r1.sections_ = r0
                r1.parentIdentifier_ = r2
                r1.ancestorIdentifier_ = r2
                r1.queueIdentifier_ = r2
                r1.requestIdentifier_ = r2
                r1.associatedParticipantIdentifier_ = r2
                com.google.protobuf.P r2 = com.google.protobuf.P.f55801c
                r1.availableArtworkFormats_ = r2
                r1.availableRemoteArtworkFormats_ = r2
                r1.dataArtworks_ = r0
                r1.remoteArtworks_ = r0
                r1.maybeForceBuilderInitialization()
                return
        }

        public /* synthetic */ Builder(com.google.protobuf.I.c r1, int r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        private void buildPartial0(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r4) {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = r0 & 1
                if (r1 == 0) goto Ld
                java.lang.Object r1 = r3.identifier_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.A(r4, r1)
                r1 = 1
                goto Le
            Ld:
                r1 = 0
            Le:
                r2 = r0 & 2
                if (r2 == 0) goto L24
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder> r2 = r3.metadataBuilder_
                if (r2 != 0) goto L19
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r2 = r3.metadata_
                goto L1f
            L19:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r2 = (com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf) r2
            L1f:
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.D(r4, r2)
                r1 = r1 | 2
            L24:
                r2 = r0 & 4
                if (r2 == 0) goto L2f
                com.google.protobuf.h r2 = r3.artworkData_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.s(r4, r2)
                r1 = r1 | 4
            L2f:
                r2 = r0 & 8
                if (r2 == 0) goto L3a
                java.lang.Object r2 = r3.info_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.B(r4, r2)
                r1 = r1 | 8
            L3a:
                r2 = r0 & 64
                if (r2 == 0) goto L50
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder> r2 = r3.lyricsBuilder_
                if (r2 != 0) goto L45
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r2 = r3.lyrics_
                goto L4b
            L45:
                com.google.protobuf.a r2 = r2.b()
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r2 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r2
            L4b:
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.C(r4, r2)
                r1 = r1 | 16
            L50:
                r2 = r0 & 256(0x100, float:3.59E-43)
                if (r2 == 0) goto L5b
                java.lang.Object r2 = r3.parentIdentifier_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.E(r4, r2)
                r1 = r1 | 32
            L5b:
                r2 = r0 & 512(0x200, float:7.17E-43)
                if (r2 == 0) goto L66
                java.lang.Object r2 = r3.ancestorIdentifier_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.p(r4, r2)
                r1 = r1 | 64
            L66:
                r2 = r0 & 1024(0x400, float:1.435E-42)
                if (r2 == 0) goto L71
                java.lang.Object r2 = r3.queueIdentifier_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.F(r4, r2)
                r1 = r1 | 128(0x80, float:1.8E-43)
            L71:
                r2 = r0 & 2048(0x800, float:2.87E-42)
                if (r2 == 0) goto L7c
                java.lang.Object r2 = r3.requestIdentifier_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.H(r4, r2)
                r1 = r1 | 256(0x100, float:3.59E-43)
            L7c:
                r2 = r0 & 4096(0x1000, float:5.74E-42)
                if (r2 == 0) goto L87
                int r2 = r3.artworkDataWidth_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.r(r2, r4)
                r1 = r1 | 512(0x200, float:7.17E-43)
            L87:
                r2 = r0 & 8192(0x2000, float:1.148E-41)
                if (r2 == 0) goto L92
                int r2 = r3.artworkDataHeight_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.q(r2, r4)
                r1 = r1 | 1024(0x400, float:1.435E-42)
            L92:
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto L9d
                java.lang.Object r3 = r3.associatedParticipantIdentifier_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.t(r4, r3)
                r1 = r1 | 2048(0x800, float:2.87E-42)
            L9d:
                int r3 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.f(r4)
                r3 = r3 | r1
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.x(r3, r4)
                return
        }

        private void buildPartialRepeatedFields(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3) {
                r2 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r2.availableLanguageOptionsBuilder_
                if (r0 != 0) goto L1e
                int r0 = r2.bitField0_
                r0 = r0 & 16
                if (r0 == 0) goto L18
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r2.availableLanguageOptions_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r2.availableLanguageOptions_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-17)
                r2.bitField0_ = r0
            L18:
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r2.availableLanguageOptions_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.v(r3, r0)
                goto L25
            L1e:
                java.util.List r0 = r0.g()
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.v(r3, r0)
            L25:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r2.currentLanguageOptionsBuilder_
                if (r0 != 0) goto L43
                int r0 = r2.bitField0_
                r0 = r0 & 32
                if (r0 == 0) goto L3d
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r2.currentLanguageOptions_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r2.currentLanguageOptions_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-33)
                r2.bitField0_ = r0
            L3d:
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r2.currentLanguageOptions_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.y(r3, r0)
                goto L4a
            L43:
                java.util.List r0 = r0.g()
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.y(r3, r0)
            L4a:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r2.sectionsBuilder_
                if (r0 != 0) goto L68
                int r0 = r2.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 == 0) goto L62
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r2.sections_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r2.sections_ = r0
                int r0 = r2.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r2.bitField0_ = r0
            L62:
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r2.sections_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.I(r3, r0)
                goto L6f
            L68:
                java.util.List r0 = r0.g()
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.I(r3, r0)
            L6f:
                int r0 = r2.bitField0_
                r1 = 32768(0x8000, float:4.5918E-41)
                r0 = r0 & r1
                if (r0 == 0) goto L87
                com.google.protobuf.Q r0 = r2.availableArtworkFormats_
                com.google.protobuf.Q r0 = r0.o()
                r2.availableArtworkFormats_ = r0
                int r0 = r2.bitField0_
                r1 = -32769(0xffffffffffff7fff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
            L87:
                com.google.protobuf.Q r0 = r2.availableArtworkFormats_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.u(r3, r0)
                int r0 = r2.bitField0_
                r1 = 65536(0x10000, float:9.1835E-41)
                r0 = r0 & r1
                if (r0 == 0) goto La3
                com.google.protobuf.Q r0 = r2.availableRemoteArtworkFormats_
                com.google.protobuf.Q r0 = r0.o()
                r2.availableRemoteArtworkFormats_ = r0
                int r0 = r2.bitField0_
                r1 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
            La3:
                com.google.protobuf.Q r0 = r2.availableRemoteArtworkFormats_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.w(r3, r0)
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r2.dataArtworksBuilder_
                if (r0 != 0) goto Lc9
                int r0 = r2.bitField0_
                r1 = 131072(0x20000, float:1.83671E-40)
                r0 = r0 & r1
                if (r0 == 0) goto Lc3
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r2.dataArtworks_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r2.dataArtworks_ = r0
                int r0 = r2.bitField0_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
            Lc3:
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r2.dataArtworks_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.z(r3, r0)
                goto Ld0
            Lc9:
                java.util.List r0 = r0.g()
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.z(r3, r0)
            Ld0:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r2.remoteArtworksBuilder_
                if (r0 != 0) goto Lf1
                int r0 = r2.bitField0_
                r1 = 262144(0x40000, float:3.67342E-40)
                r0 = r0 & r1
                if (r0 == 0) goto Leb
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r2.remoteArtworks_
                java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                r2.remoteArtworks_ = r0
                int r0 = r2.bitField0_
                r1 = -262145(0xfffffffffffbffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
            Leb:
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r2 = r2.remoteArtworks_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.G(r3, r2)
                return
            Lf1:
                java.util.List r2 = r0.g()
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf.G(r3, r2)
                return
        }

        private void ensureAvailableArtworkFormatsIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 32768(0x8000, float:4.5918E-41)
                r0 = r0 & r1
                if (r0 != 0) goto L16
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r2 = r3.availableArtworkFormats_
                r0.<init>(r2)
                r3.availableArtworkFormats_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L16:
                return
        }

        private void ensureAvailableLanguageOptionsIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 16
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r1 = r2.availableLanguageOptions_
                r0.<init>(r1)
                r2.availableLanguageOptions_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 16
                r2.bitField0_ = r0
            L15:
                return
        }

        private void ensureAvailableRemoteArtworkFormatsIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 65536(0x10000, float:9.1835E-41)
                r0 = r0 & r1
                if (r0 != 0) goto L15
                com.google.protobuf.P r0 = new com.google.protobuf.P
                com.google.protobuf.Q r2 = r3.availableRemoteArtworkFormats_
                r0.<init>(r2)
                r3.availableRemoteArtworkFormats_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L15:
                return
        }

        private void ensureCurrentLanguageOptionsIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 32
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r1 = r2.currentLanguageOptions_
                r0.<init>(r1)
                r2.currentLanguageOptions_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 32
                r2.bitField0_ = r0
            L15:
                return
        }

        private void ensureDataArtworksIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 131072(0x20000, float:1.83671E-40)
                r0 = r0 & r1
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r2 = r3.dataArtworks_
                r0.<init>(r2)
                r3.dataArtworks_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L15:
                return
        }

        private void ensureRemoteArtworksIsMutable() {
                r3 = this;
                int r0 = r3.bitField0_
                r1 = 262144(0x40000, float:3.67342E-40)
                r0 = r0 & r1
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r2 = r3.remoteArtworks_
                r0.<init>(r2)
                r3.remoteArtworks_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | r1
                r3.bitField0_ = r0
            L15:
                return
        }

        private void ensureSectionsIsMutable() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & 128(0x80, float:1.8E-43)
                if (r0 != 0) goto L15
                java.util.ArrayList r0 = new java.util.ArrayList
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r2.sections_
                r0.<init>(r1)
                r2.sections_ = r0
                int r0 = r2.bitField0_
                r0 = r0 | 128(0x80, float:1.8E-43)
                r2.bitField0_ = r0
            L15:
                return
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> getAvailableLanguageOptionsFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r5.availableLanguageOptionsBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r1 = r5.availableLanguageOptions_
                int r2 = r5.bitField0_
                r2 = r2 & 16
                if (r2 == 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.availableLanguageOptionsBuilder_ = r0
                r0 = 0
                r5.availableLanguageOptions_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r5 = r5.availableLanguageOptionsBuilder_
                return r5
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> getCurrentLanguageOptionsFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r5.currentLanguageOptionsBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r1 = r5.currentLanguageOptions_
                int r2 = r5.bitField0_
                r2 = r2 & 32
                if (r2 == 0) goto L10
                r2 = 1
                goto L11
            L10:
                r2 = 0
            L11:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.currentLanguageOptionsBuilder_ = r0
                r0 = 0
                r5.currentLanguageOptions_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r5 = r5.currentLanguageOptionsBuilder_
                return r5
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> getDataArtworksFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r5.dataArtworksBuilder_
                if (r0 != 0) goto L22
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r1 = r5.dataArtworks_
                int r2 = r5.bitField0_
                r3 = 131072(0x20000, float:1.83671E-40)
                r2 = r2 & r3
                if (r2 == 0) goto L11
                r2 = 1
                goto L12
            L11:
                r2 = 0
            L12:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.dataArtworksBuilder_ = r0
                r0 = 0
                r5.dataArtworks_ = r0
            L22:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r5 = r5.dataArtworksBuilder_
                return r5
        }

        public static final com.google.protobuf.C4908q.b getDescriptor() {
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_ContentItemProtobuf_descriptor
                return r0
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder, com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder> getLyricsFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder> r0 = r4.lyricsBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = r4.getLyrics()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.lyricsBuilder_ = r0
                r0 = 0
                r4.lyrics_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder> r4 = r4.lyricsBuilder_
                return r4
        }

        private com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.Builder, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder> getMetadataFieldBuilder() {
                r4 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder> r0 = r4.metadataBuilder_
                if (r0 != 0) goto L1a
                com.google.protobuf.C0 r0 = new com.google.protobuf.C0
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1 = r4.getMetadata()
                com.google.protobuf.I$c r2 = r4.getParentForChildren()
                boolean r3 = r4.isClean()
                r0.<init>(r1, r2, r3)
                r4.metadataBuilder_ = r0
                r0 = 0
                r4.metadata_ = r0
            L1a:
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder> r4 = r4.metadataBuilder_
                return r4
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> getRemoteArtworksFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r5.remoteArtworksBuilder_
                if (r0 != 0) goto L22
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r1 = r5.remoteArtworks_
                int r2 = r5.bitField0_
                r3 = 262144(0x40000, float:3.67342E-40)
                r2 = r2 & r3
                if (r2 == 0) goto L11
                r2 = 1
                goto L12
            L11:
                r2 = 0
            L12:
                com.google.protobuf.I$c r3 = r5.getParentForChildren()
                boolean r4 = r5.isClean()
                r0.<init>(r1, r2, r3, r4)
                r5.remoteArtworksBuilder_ = r0
                r0 = 0
                r5.remoteArtworks_ = r0
            L22:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r5 = r5.remoteArtworksBuilder_
                return r5
        }

        private com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> getSectionsFieldBuilder() {
                r5 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r5.sectionsBuilder_
                if (r0 != 0) goto L21
                com.google.protobuf.z0 r0 = new com.google.protobuf.z0
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r5.sections_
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
                r5.sectionsBuilder_ = r0
                r0 = 0
                r5.sections_ = r0
            L21:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r5 = r5.sectionsBuilder_
                return r5
        }

        private void maybeForceBuilderInitialization() {
                r1 = this;
                boolean r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.access$000()
                if (r0 == 0) goto L1b
                r1.getMetadataFieldBuilder()
                r1.getAvailableLanguageOptionsFieldBuilder()
                r1.getCurrentLanguageOptionsFieldBuilder()
                r1.getLyricsFieldBuilder()
                r1.getSectionsFieldBuilder()
                r1.getDataArtworksFieldBuilder()
                r1.getRemoteArtworksFieldBuilder()
            L1b:
                return
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAllAvailableArtworkFormats(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureAvailableArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.availableArtworkFormats_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAllAvailableLanguageOptions(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto L10
                r1.ensureAvailableLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r1.availableLanguageOptions_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAllAvailableRemoteArtworkFormats(java.lang.Iterable<java.lang.String> r2) {
                r1 = this;
                r1.ensureAvailableRemoteArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.availableRemoteArtworkFormats_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAllCurrentLanguageOptions(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto L10
                r1.ensureCurrentLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r1.currentLanguageOptions_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAllDataArtworks(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 != 0) goto L10
                r1.ensureDataArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r1.dataArtworks_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAllRemoteArtworks(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 != 0) goto L10
                r1.ensureRemoteArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r1.remoteArtworks_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAllSections(java.lang.Iterable<? extends com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto L10
                r1.ensureSectionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.sections_
                com.google.protobuf.AbstractC4878b.a.addAll(r2, r0)
                r1.onChanged()
                return r1
            L10:
                r0.b(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAvailableArtworkFormats(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureAvailableArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.availableArtworkFormats_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAvailableArtworkFormatsBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureAvailableArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.availableArtworkFormats_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAvailableLanguageOptions(int r2, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto L14
                r1.ensureAvailableLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r1.availableLanguageOptions_
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAvailableLanguageOptions(int r2, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureAvailableLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r1.availableLanguageOptions_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAvailableLanguageOptions(com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto L14
                r1.ensureAvailableLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r1.availableLanguageOptions_
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAvailableLanguageOptions(com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureAvailableLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r1.availableLanguageOptions_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.Builder addAvailableLanguageOptionsBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getAvailableLanguageOptionsFieldBuilder()
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.Builder addAvailableLanguageOptionsBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getAvailableLanguageOptionsFieldBuilder()
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAvailableRemoteArtworkFormats(java.lang.String r2) {
                r1 = this;
                r2.getClass()
                r1.ensureAvailableRemoteArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.availableRemoteArtworkFormats_
                r0.add(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addAvailableRemoteArtworkFormatsBytes(com.google.protobuf.AbstractC4890h r2) {
                r1 = this;
                r2.getClass()
                r1.ensureAvailableRemoteArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.availableRemoteArtworkFormats_
                r0.G(r2)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addCurrentLanguageOptions(int r2, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto L14
                r1.ensureCurrentLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r1.currentLanguageOptions_
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addCurrentLanguageOptions(int r2, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureCurrentLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r1.currentLanguageOptions_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addCurrentLanguageOptions(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto L14
                r1.ensureCurrentLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r1.currentLanguageOptions_
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addCurrentLanguageOptions(com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureCurrentLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r1.currentLanguageOptions_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder addCurrentLanguageOptionsBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getCurrentLanguageOptionsFieldBuilder()
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder addCurrentLanguageOptionsBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getCurrentLanguageOptionsFieldBuilder()
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addDataArtworks(int r2, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 != 0) goto L14
                r1.ensureDataArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r1.dataArtworks_
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addDataArtworks(int r2, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureDataArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r1.dataArtworks_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addDataArtworks(com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 != 0) goto L14
                r1.ensureDataArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r1.dataArtworks_
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addDataArtworks(com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureDataArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r1.dataArtworks_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.Builder addDataArtworksBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getDataArtworksFieldBuilder()
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r0 = com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.Builder addDataArtworksBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getDataArtworksFieldBuilder()
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r0 = com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addRemoteArtworks(int r2, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 != 0) goto L14
                r1.ensureRemoteArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r1.remoteArtworks_
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addRemoteArtworks(int r2, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureRemoteArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r1.remoteArtworks_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addRemoteArtworks(com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 != 0) goto L14
                r1.ensureRemoteArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r1.remoteArtworks_
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addRemoteArtworks(com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureRemoteArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r1.remoteArtworks_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.Builder addRemoteArtworksBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getRemoteArtworksFieldBuilder()
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r0 = com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.Builder addRemoteArtworksBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getRemoteArtworksFieldBuilder()
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r0 = com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.Builder) r1
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.addRepeatedField(r1, r2)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a addRepeatedField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.addRepeatedField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addSections(int r2, com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto L14
                r1.ensureSectionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.sections_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = r3.build()
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = r3.build()
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addSections(int r2, com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureSectionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.sections_
                r0.add(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.e(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addSections(com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto L14
                r1.ensureSectionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.sections_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = r2.build()
                r0.add(r2)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = r2.build()
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addSections(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto L13
                r2.getClass()
                r1.ensureSectionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.sections_
                r0.add(r2)
                r1.onChanged()
                return r1
            L13:
                r0.f(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addSectionsBuilder() {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getSectionsFieldBuilder()
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.d(r0)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder addSectionsBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0 r1 = r1.getSectionsFieldBuilder()
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                com.google.protobuf.a$a r1 = r1.c(r2, r0)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r1
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf build() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = r1.buildPartial()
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
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 build() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = r0.build()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf buildPartial() {
                r2 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = new com.apple.android.music.remoteclient.generated.ContentItemProtobuf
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
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4889g0.a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 buildPartial() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = r0.buildPartial()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clear() {
                r5 = this;
                super.clear()
                r0 = 0
                r5.bitField0_ = r0
                java.lang.String r1 = ""
                r5.identifier_ = r1
                r2 = 0
                r5.metadata_ = r2
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder> r3 = r5.metadataBuilder_
                if (r3 == 0) goto L15
                r3.f55632a = r2
                r5.metadataBuilder_ = r2
            L15:
                com.google.protobuf.h$h r3 = com.google.protobuf.AbstractC4890h.f55854b
                r5.artworkData_ = r3
                r5.info_ = r1
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r3 = r5.availableLanguageOptionsBuilder_
                if (r3 != 0) goto L24
                java.util.List r3 = java.util.Collections.EMPTY_LIST
                r5.availableLanguageOptions_ = r3
                goto L29
            L24:
                r5.availableLanguageOptions_ = r2
                r3.h()
            L29:
                int r3 = r5.bitField0_
                r3 = r3 & (-17)
                r5.bitField0_ = r3
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r3 = r5.currentLanguageOptionsBuilder_
                if (r3 != 0) goto L38
                java.util.List r3 = java.util.Collections.EMPTY_LIST
                r5.currentLanguageOptions_ = r3
                goto L3d
            L38:
                r5.currentLanguageOptions_ = r2
                r3.h()
            L3d:
                int r3 = r5.bitField0_
                r3 = r3 & (-33)
                r5.bitField0_ = r3
                r5.lyrics_ = r2
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder> r3 = r5.lyricsBuilder_
                if (r3 == 0) goto L4d
                r3.f55632a = r2
                r5.lyricsBuilder_ = r2
            L4d:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r3 = r5.sectionsBuilder_
                if (r3 != 0) goto L56
                java.util.List r3 = java.util.Collections.EMPTY_LIST
                r5.sections_ = r3
                goto L5b
            L56:
                r5.sections_ = r2
                r3.h()
            L5b:
                int r3 = r5.bitField0_
                r4 = r3 & (-129(0xffffffffffffff7f, float:NaN))
                r5.bitField0_ = r4
                r5.parentIdentifier_ = r1
                r5.ancestorIdentifier_ = r1
                r5.queueIdentifier_ = r1
                r5.requestIdentifier_ = r1
                r5.artworkDataWidth_ = r0
                r5.artworkDataHeight_ = r0
                r5.associatedParticipantIdentifier_ = r1
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r5.availableArtworkFormats_ = r0
                r5.availableRemoteArtworkFormats_ = r0
                r0 = -98433(0xfffffffffffe7f7f, float:NaN)
                r0 = r0 & r3
                r5.bitField0_ = r0
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r5.dataArtworksBuilder_
                if (r0 != 0) goto L84
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r5.dataArtworks_ = r0
                goto L89
            L84:
                r5.dataArtworks_ = r2
                r0.h()
            L89:
                int r0 = r5.bitField0_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r5.bitField0_ = r0
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r5.remoteArtworksBuilder_
                if (r0 != 0) goto L9a
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r5.remoteArtworks_ = r0
                goto L9f
            L9a:
                r5.remoteArtworks_ = r2
                r0.h()
            L9f:
                int r0 = r5.bitField0_
                r1 = -262145(0xfffffffffffbffff, float:NaN)
                r0 = r0 & r1
                r5.bitField0_ = r0
                return r5
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo26clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clear()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clear */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo27clear() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clear()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearAncestorIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getAncestorIdentifier()
                r1.ancestorIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-513(0xfffffffffffffdff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearArtworkData() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-5)
                r1.bitField0_ = r0
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                com.google.protobuf.h r0 = r0.getArtworkData()
                r1.artworkData_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearArtworkDataHeight() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-8193(0xffffffffffffdfff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.artworkDataHeight_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearArtworkDataWidth() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 & (-4097(0xffffffffffffefff, float:NaN))
                r1.bitField0_ = r0
                r0 = 0
                r1.artworkDataWidth_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearAssociatedParticipantIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getAssociatedParticipantIdentifier()
                r1.associatedParticipantIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-16385(0xffffffffffffbfff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearAvailableArtworkFormats() {
                r2 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r2.availableArtworkFormats_ = r0
                int r0 = r2.bitField0_
                r1 = -32769(0xffffffffffff7fff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearAvailableLanguageOptions() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.availableLanguageOptions_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-17)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearAvailableRemoteArtworkFormats() {
                r2 = this;
                com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
                r2.availableRemoteArtworkFormats_ = r0
                int r0 = r2.bitField0_
                r1 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearCurrentLanguageOptions() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.currentLanguageOptions_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-33)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearDataArtworks() {
                r2 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r2.dataArtworksBuilder_
                if (r0 != 0) goto L14
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.dataArtworks_ = r0
                int r0 = r2.bitField0_
                r1 = -131073(0xfffffffffffdffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
            L14:
                r0.h()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearField(r1)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a clearField(com.google.protobuf.C4908q.g r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clearField(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getIdentifier()
                r1.identifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearInfo() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getInfo()
                r1.info_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-9)
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearLyrics() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-65)
                r2.bitField0_ = r0
                r0 = 0
                r2.lyrics_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder> r1 = r2.lyricsBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.lyricsBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearMetadata() {
                r2 = this;
                int r0 = r2.bitField0_
                r0 = r0 & (-3)
                r2.bitField0_ = r0
                r0 = 0
                r2.metadata_ = r0
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder> r1 = r2.metadataBuilder_
                if (r1 == 0) goto L11
                r1.f55632a = r0
                r2.metadataBuilder_ = r0
            L11:
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clearOneof(r1)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: clearOneof */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo28clearOneof(com.google.protobuf.C4908q.k r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clearOneof(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearParentIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getParentIdentifier()
                r1.parentIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-257(0xfffffffffffffeff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearQueueIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getQueueIdentifier()
                r1.queueIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-1025(0xfffffffffffffbff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearRemoteArtworks() {
                r2 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r2.remoteArtworksBuilder_
                if (r0 != 0) goto L14
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r2.remoteArtworks_ = r0
                int r0 = r2.bitField0_
                r1 = -262145(0xfffffffffffbffff, float:NaN)
                r0 = r0 & r1
                r2.bitField0_ = r0
                r2.onChanged()
                return r2
            L14:
                r0.h()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearRequestIdentifier() {
                r1 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                java.lang.String r0 = r0.getRequestIdentifier()
                r1.requestIdentifier_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-2049(0xfffffffffffff7ff, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clearSections() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto L12
                java.util.List r0 = java.util.Collections.EMPTY_LIST
                r1.sections_ = r0
                int r0 = r1.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r1.bitField0_ = r0
                r1.onChanged()
                return r1
            L12:
                r0.h()
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder clone() {
                r0 = this;
                com.google.protobuf.I$b r0 = super.clone()
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mo540clone() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a
        /* JADX INFO: renamed from: clone */
        public /* bridge */ /* synthetic */ java.lang.Object mo29clone() throws java.lang.CloneNotSupportedException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.clone()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.lang.String getAncestorIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.ancestorIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.ancestorIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getAncestorIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.ancestorIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.ancestorIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getArtworkData() {
                r0 = this;
                com.google.protobuf.h r0 = r0.artworkData_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getArtworkDataHeight() {
                r0 = this;
                int r0 = r0.artworkDataHeight_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getArtworkDataWidth() {
                r0 = this;
                int r0 = r0.artworkDataWidth_
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.lang.String getAssociatedParticipantIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.associatedParticipantIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.associatedParticipantIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getAssociatedParticipantIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.associatedParticipantIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.associatedParticipantIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.lang.String getAvailableArtworkFormats(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.availableArtworkFormats_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getAvailableArtworkFormatsBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.availableArtworkFormats_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getAvailableArtworkFormatsCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.availableArtworkFormats_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.google.protobuf.w0 getAvailableArtworkFormatsList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.availableArtworkFormats_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getAvailableArtworkFormatsList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getAvailableArtworkFormatsList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf getAvailableLanguageOptions(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r1 = r1.availableLanguageOptions_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.Builder getAvailableLanguageOptionsBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getAvailableLanguageOptionsFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.Builder> getAvailableLanguageOptionsBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getAvailableLanguageOptionsFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getAvailableLanguageOptionsCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r1 = r1.availableLanguageOptions_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> getAvailableLanguageOptionsList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r1 = r1.availableLanguageOptions_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder getAvailableLanguageOptionsOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r1 = r1.availableLanguageOptions_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> getAvailableLanguageOptionsOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r1 = r1.availableLanguageOptions_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.lang.String getAvailableRemoteArtworkFormats(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.availableRemoteArtworkFormats_
                java.lang.Object r0 = r0.get(r1)
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getAvailableRemoteArtworkFormatsBytes(int r1) {
                r0 = this;
                com.google.protobuf.Q r0 = r0.availableRemoteArtworkFormats_
                com.google.protobuf.h r0 = r0.t(r1)
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getAvailableRemoteArtworkFormatsCount() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.availableRemoteArtworkFormats_
                int r0 = r0.size()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.google.protobuf.w0 getAvailableRemoteArtworkFormatsList() {
                r0 = this;
                com.google.protobuf.Q r0 = r0.availableRemoteArtworkFormats_
                com.google.protobuf.Q r0 = r0.o()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public /* bridge */ /* synthetic */ java.util.List getAvailableRemoteArtworkFormatsList() {
                r0 = this;
                com.google.protobuf.w0 r0 = r0.getAvailableRemoteArtworkFormatsList()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf getCurrentLanguageOptions(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r1 = r1.currentLanguageOptions_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder getCurrentLanguageOptionsBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getCurrentLanguageOptionsFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder> getCurrentLanguageOptionsBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getCurrentLanguageOptionsFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getCurrentLanguageOptionsCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r1 = r1.currentLanguageOptions_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> getCurrentLanguageOptionsList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r1 = r1.currentLanguageOptions_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder getCurrentLanguageOptionsOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r1 = r1.currentLanguageOptions_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> getCurrentLanguageOptionsOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r1 = r1.currentLanguageOptions_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DataArtworkProtobuf getDataArtworks(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r1 = r1.dataArtworks_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r1 = (com.apple.android.music.remoteclient.generated.DataArtworkProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r1 = (com.apple.android.music.remoteclient.generated.DataArtworkProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.Builder getDataArtworksBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getDataArtworksFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.Builder> getDataArtworksBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getDataArtworksFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getDataArtworksCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r1 = r1.dataArtworks_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> getDataArtworksList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r1 = r1.dataArtworks_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder getDataArtworksOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r1 = r1.dataArtworks_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> getDataArtworksOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r1 = r1.dataArtworks_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = r0.getDefaultInstanceForType()
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public com.google.protobuf.C4908q.b getDescriptorForType() {
                r0 = this;
                com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_ContentItemProtobuf_descriptor
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.lang.String getIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.identifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.identifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.identifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.identifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.lang.String getInfo() {
                r2 = this;
                java.lang.Object r0 = r2.info_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.info_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getInfoBytes() {
                r2 = this;
                java.lang.Object r0 = r2.info_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.info_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf getLyrics() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder> r0 = r1.lyricsBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = r1.lyrics_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder getLyricsBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 64
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getLyricsFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder getLyricsOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder> r0 = r1.lyricsBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = r1.lyrics_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf getMetadata() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder> r0 = r1.metadataBuilder_
                if (r0 != 0) goto Ld
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1 = r1.metadata_
                if (r1 != 0) goto Lc
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1 = com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.getDefaultInstance()
            Lc:
                return r1
            Ld:
                com.google.protobuf.a r1 = r0.e()
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.Builder getMetadataBuilder() {
                r1 = this;
                int r0 = r1.bitField0_
                r0 = r0 | 2
                r1.bitField0_ = r0
                r1.onChanged()
                com.google.protobuf.C0 r1 = r1.getMetadataFieldBuilder()
                com.google.protobuf.a$a r1 = r1.d()
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder r1 = (com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.Builder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder getMetadataOrBuilder() {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder> r0 = r1.metadataBuilder_
                if (r0 == 0) goto Lb
                com.google.protobuf.j0 r1 = r0.f()
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder) r1
                return r1
            Lb:
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1 = r1.metadata_
                if (r1 != 0) goto L13
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1 = com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.getDefaultInstance()
            L13:
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.lang.String getParentIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.parentIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.parentIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getParentIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.parentIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.parentIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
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

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf getRemoteArtworks(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r1 = r1.remoteArtworks_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r1 = (com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r1 = (com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.Builder getRemoteArtworksBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getRemoteArtworksFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.Builder> getRemoteArtworksBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getRemoteArtworksFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getRemoteArtworksCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r1 = r1.remoteArtworks_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> getRemoteArtworksList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r1 = r1.remoteArtworks_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder getRemoteArtworksOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r1 = r1.remoteArtworks_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> getRemoteArtworksOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r1 = r1.remoteArtworks_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.lang.String getRequestIdentifier() {
                r2 = this;
                java.lang.Object r0 = r2.requestIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 != 0) goto L1a
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                r0.getClass()
                java.nio.charset.Charset r1 = com.google.protobuf.K.f55772a
                java.lang.String r1 = r0.B(r1)
                boolean r0 = r0.r()
                if (r0 == 0) goto L19
                r2.requestIdentifier_ = r1
            L19:
                return r1
            L1a:
                java.lang.String r0 = (java.lang.String) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.google.protobuf.AbstractC4890h getRequestIdentifierBytes() {
                r2 = this;
                java.lang.Object r0 = r2.requestIdentifier_
                boolean r1 = r0 instanceof java.lang.String
                if (r1 == 0) goto Lf
                java.lang.String r0 = (java.lang.String) r0
                com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
                r2.requestIdentifier_ = r0
                return r0
            Lf:
                com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf getSections(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.sections_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
                return r1
            Ld:
                r1 = 0
                com.google.protobuf.a r1 = r0.m(r2, r1)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder getSectionsBuilder(int r1) {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getSectionsFieldBuilder()
                com.google.protobuf.a$a r0 = r0.k(r1)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r0
                return r0
        }

        public java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder> getSectionsBuilderList() {
                r0 = this;
                com.google.protobuf.z0 r0 = r0.getSectionsFieldBuilder()
                com.google.protobuf.z0$a r0 = r0.l()
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public int getSectionsCount() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.sections_
                int r1 = r1.size()
                return r1
            Lb:
                java.util.List<MType extends com.google.protobuf.a> r1 = r0.f56488b
                int r1 = r1.size()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> getSectionsList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto Lb
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.sections_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
            Lb:
                com.google.protobuf.z0$b r1 = r0.n()
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder getSectionsOrBuilder(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto Ld
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.sections_
                java.lang.Object r1 = r1.get(r2)
                com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder) r1
                return r1
            Ld:
                com.google.protobuf.j0 r1 = r0.o(r2)
                com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder) r1
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public java.util.List<? extends com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> getSectionsOrBuilderList() {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 == 0) goto L9
                com.google.protobuf.z0$c r1 = r0.p()
                return r1
            L9:
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = r1.sections_
                java.util.List r1 = java.util.Collections.unmodifiableList(r1)
                return r1
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasAncestorIdentifier() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 512(0x200, float:7.17E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasArtworkData() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasArtworkDataHeight() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 8192(0x2000, float:1.148E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasArtworkDataWidth() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 4096(0x1000, float:5.74E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasAssociatedParticipantIdentifier() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 16384(0x4000, float:2.2959E-41)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasIdentifier() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasInfo() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasLyrics() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasMetadata() {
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

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasParentIdentifier() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 256(0x100, float:3.59E-43)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasQueueIdentifier() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 1024(0x400, float:1.435E-42)
                if (r0 == 0) goto L8
                r0 = 1
                return r0
            L8:
                r0 = 0
                return r0
        }

        @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
        public boolean hasRequestIdentifier() {
                r0 = this;
                int r0 = r0.bitField0_
                r0 = r0 & 2048(0x800, float:2.87E-42)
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
                com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_ContentItemProtobuf_fieldAccessorTable
                java.lang.Class<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.class
                java.lang.Class<com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder.class
                r2.c(r0, r1)
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4891h0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
        public final boolean isInitialized() {
                r0 = this;
                r0 = 1
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder mergeFrom(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r4) {
                r3 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.getDefaultInstance()
                if (r4 != r0) goto L7
                return r3
            L7:
                boolean r0 = r4.hasIdentifier()
                if (r0 == 0) goto L1c
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.i(r4)
                r3.identifier_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 1
                r3.bitField0_ = r0
                r3.onChanged()
            L1c:
                boolean r0 = r4.hasMetadata()
                if (r0 == 0) goto L29
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = r4.getMetadata()
                r3.mergeMetadata(r0)
            L29:
                boolean r0 = r4.hasArtworkData()
                if (r0 == 0) goto L36
                com.google.protobuf.h r0 = r4.getArtworkData()
                r3.setArtworkData(r0)
            L36:
                boolean r0 = r4.hasInfo()
                if (r0 == 0) goto L4b
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.j(r4)
                r3.info_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 8
                r3.bitField0_ = r0
                r3.onChanged()
            L4b:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r3.availableLanguageOptionsBuilder_
                r1 = 0
                if (r0 != 0) goto L7f
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.d(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lbd
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r3.availableLanguageOptions_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L6f
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.d(r4)
                r3.availableLanguageOptions_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-17)
                r3.bitField0_ = r0
                goto L7b
            L6f:
                r3.ensureAvailableLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r3.availableLanguageOptions_
                java.util.List r2 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.d(r4)
                r0.addAll(r2)
            L7b:
                r3.onChanged()
                goto Lbd
            L7f:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.d(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto Lbd
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r3.availableLanguageOptionsBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Lb4
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r3.availableLanguageOptionsBuilder_
                r0.f56487a = r1
                r3.availableLanguageOptionsBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.d(r4)
                r3.availableLanguageOptions_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-17)
                r3.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.access$100()
                if (r0 == 0) goto Lb0
                com.google.protobuf.z0 r0 = r3.getAvailableLanguageOptionsFieldBuilder()
                goto Lb1
            Lb0:
                r0 = r1
            Lb1:
                r3.availableLanguageOptionsBuilder_ = r0
                goto Lbd
            Lb4:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r3.availableLanguageOptionsBuilder_
                java.util.List r2 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.d(r4)
                r0.b(r2)
            Lbd:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r3.currentLanguageOptionsBuilder_
                if (r0 != 0) goto Lf0
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.g(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L12e
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r3.currentLanguageOptions_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Le0
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.g(r4)
                r3.currentLanguageOptions_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-33)
                r3.bitField0_ = r0
                goto Lec
            Le0:
                r3.ensureCurrentLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r3.currentLanguageOptions_
                java.util.List r2 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.g(r4)
                r0.addAll(r2)
            Lec:
                r3.onChanged()
                goto L12e
            Lf0:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.g(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L12e
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r3.currentLanguageOptionsBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L125
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r3.currentLanguageOptionsBuilder_
                r0.f56487a = r1
                r3.currentLanguageOptionsBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.g(r4)
                r3.currentLanguageOptions_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-33)
                r3.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.access$200()
                if (r0 == 0) goto L121
                com.google.protobuf.z0 r0 = r3.getCurrentLanguageOptionsFieldBuilder()
                goto L122
            L121:
                r0 = r1
            L122:
                r3.currentLanguageOptionsBuilder_ = r0
                goto L12e
            L125:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r3.currentLanguageOptionsBuilder_
                java.util.List r2 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.g(r4)
                r0.b(r2)
            L12e:
                boolean r0 = r4.hasLyrics()
                if (r0 == 0) goto L13b
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = r4.getLyrics()
                r3.mergeLyrics(r0)
            L13b:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r3.sectionsBuilder_
                if (r0 != 0) goto L16e
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.o(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L1ac
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r3.sections_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L15e
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.o(r4)
                r3.sections_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r3.bitField0_ = r0
                goto L16a
            L15e:
                r3.ensureSectionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r3.sections_
                java.util.List r2 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.o(r4)
                r0.addAll(r2)
            L16a:
                r3.onChanged()
                goto L1ac
            L16e:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.o(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L1ac
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r3.sectionsBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L1a3
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r3.sectionsBuilder_
                r0.f56487a = r1
                r3.sectionsBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.o(r4)
                r3.sections_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & (-129(0xffffffffffffff7f, float:NaN))
                r3.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.access$300()
                if (r0 == 0) goto L19f
                com.google.protobuf.z0 r0 = r3.getSectionsFieldBuilder()
                goto L1a0
            L19f:
                r0 = r1
            L1a0:
                r3.sectionsBuilder_ = r0
                goto L1ac
            L1a3:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r3.sectionsBuilder_
                java.util.List r2 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.o(r4)
                r0.b(r2)
            L1ac:
                boolean r0 = r4.hasParentIdentifier()
                if (r0 == 0) goto L1c1
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.k(r4)
                r3.parentIdentifier_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 256(0x100, float:3.59E-43)
                r3.bitField0_ = r0
                r3.onChanged()
            L1c1:
                boolean r0 = r4.hasAncestorIdentifier()
                if (r0 == 0) goto L1d6
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.a(r4)
                r3.ancestorIdentifier_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 512(0x200, float:7.17E-43)
                r3.bitField0_ = r0
                r3.onChanged()
            L1d6:
                boolean r0 = r4.hasQueueIdentifier()
                if (r0 == 0) goto L1eb
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.l(r4)
                r3.queueIdentifier_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 1024(0x400, float:1.435E-42)
                r3.bitField0_ = r0
                r3.onChanged()
            L1eb:
                boolean r0 = r4.hasRequestIdentifier()
                if (r0 == 0) goto L200
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.n(r4)
                r3.requestIdentifier_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 2048(0x800, float:2.87E-42)
                r3.bitField0_ = r0
                r3.onChanged()
            L200:
                boolean r0 = r4.hasArtworkDataWidth()
                if (r0 == 0) goto L20d
                int r0 = r4.getArtworkDataWidth()
                r3.setArtworkDataWidth(r0)
            L20d:
                boolean r0 = r4.hasArtworkDataHeight()
                if (r0 == 0) goto L21a
                int r0 = r4.getArtworkDataHeight()
                r3.setArtworkDataHeight(r0)
            L21a:
                boolean r0 = r4.hasAssociatedParticipantIdentifier()
                if (r0 == 0) goto L22f
                java.lang.Object r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.b(r4)
                r3.associatedParticipantIdentifier_ = r0
                int r0 = r3.bitField0_
                r0 = r0 | 16384(0x4000, float:2.2959E-41)
                r3.bitField0_ = r0
                r3.onChanged()
            L22f:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.c(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L25f
                com.google.protobuf.Q r0 = r3.availableArtworkFormats_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L250
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.c(r4)
                r3.availableArtworkFormats_ = r0
                int r0 = r3.bitField0_
                r2 = -32769(0xffffffffffff7fff, float:NaN)
                r0 = r0 & r2
                r3.bitField0_ = r0
                goto L25c
            L250:
                r3.ensureAvailableArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r3.availableArtworkFormats_
                com.google.protobuf.Q r2 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.c(r4)
                r0.addAll(r2)
            L25c:
                r3.onChanged()
            L25f:
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.e(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L28f
                com.google.protobuf.Q r0 = r3.availableRemoteArtworkFormats_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L280
                com.google.protobuf.Q r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.e(r4)
                r3.availableRemoteArtworkFormats_ = r0
                int r0 = r3.bitField0_
                r2 = -65537(0xfffffffffffeffff, float:NaN)
                r0 = r0 & r2
                r3.bitField0_ = r0
                goto L28c
            L280:
                r3.ensureAvailableRemoteArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r3.availableRemoteArtworkFormats_
                com.google.protobuf.Q r2 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.e(r4)
                r0.addAll(r2)
            L28c:
                r3.onChanged()
            L28f:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r3.dataArtworksBuilder_
                r2 = -131073(0xfffffffffffdffff, float:NaN)
                if (r0 != 0) goto L2c4
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.h(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L301
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r3.dataArtworks_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L2b4
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.h(r4)
                r3.dataArtworks_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & r2
                r3.bitField0_ = r0
                goto L2c0
            L2b4:
                r3.ensureDataArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r3.dataArtworks_
                java.util.List r2 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.h(r4)
                r0.addAll(r2)
            L2c0:
                r3.onChanged()
                goto L301
            L2c4:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.h(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L301
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r3.dataArtworksBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L2f8
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r3.dataArtworksBuilder_
                r0.f56487a = r1
                r3.dataArtworksBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.h(r4)
                r3.dataArtworks_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & r2
                r3.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.access$400()
                if (r0 == 0) goto L2f4
                com.google.protobuf.z0 r0 = r3.getDataArtworksFieldBuilder()
                goto L2f5
            L2f4:
                r0 = r1
            L2f5:
                r3.dataArtworksBuilder_ = r0
                goto L301
            L2f8:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r3.dataArtworksBuilder_
                java.util.List r2 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.h(r4)
                r0.b(r2)
            L301:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r3.remoteArtworksBuilder_
                r2 = -262145(0xfffffffffffbffff, float:NaN)
                if (r0 != 0) goto L336
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.m(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L371
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r3.remoteArtworks_
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L326
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.m(r4)
                r3.remoteArtworks_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & r2
                r3.bitField0_ = r0
                goto L332
            L326:
                r3.ensureRemoteArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r3.remoteArtworks_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.m(r4)
                r0.addAll(r1)
            L332:
                r3.onChanged()
                goto L371
            L336:
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.m(r4)
                boolean r0 = r0.isEmpty()
                if (r0 != 0) goto L371
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r3.remoteArtworksBuilder_
                java.util.List<MType extends com.google.protobuf.a> r0 = r0.f56488b
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L368
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r3.remoteArtworksBuilder_
                r0.f56487a = r1
                r3.remoteArtworksBuilder_ = r1
                java.util.List r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.m(r4)
                r3.remoteArtworks_ = r0
                int r0 = r3.bitField0_
                r0 = r0 & r2
                r3.bitField0_ = r0
                boolean r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.access$500()
                if (r0 == 0) goto L365
                com.google.protobuf.z0 r1 = r3.getRemoteArtworksFieldBuilder()
            L365:
                r3.remoteArtworksBuilder_ = r1
                goto L371
            L368:
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r3.remoteArtworksBuilder_
                java.util.List r1 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.m(r4)
                r0.b(r1)
            L371:
                com.google.protobuf.M0 r4 = r4.getUnknownFields()
                r3.mergeUnknownFields(r4)
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder mergeFrom(com.google.protobuf.InterfaceC4883d0 r2) {
                r1 = this;
                boolean r0 = r2 instanceof com.apple.android.music.remoteclient.generated.ContentItemProtobuf
                if (r0 == 0) goto Lb
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r2 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r2
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r1 = r1.mergeFrom(r2)
                return r1
            Lb:
                super.mergeFrom(r2)
                return r1
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder mergeFrom(com.google.protobuf.AbstractC4892i r4, com.google.protobuf.C4919x r5) throws java.io.IOException {
                r3 = this;
                r5.getClass()
                r0 = 0
            L4:
                if (r0 != 0) goto L171
                int r1 = r4.F()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2 = 1
                switch(r1) {
                    case 0: goto L14;
                    case 10: goto L15b;
                    case 18: goto L148;
                    case 26: goto L13a;
                    case 34: goto L12c;
                    case 42: goto L111;
                    case 50: goto Lf6;
                    case 58: goto Le3;
                    case 66: goto Lc8;
                    case 74: goto Lba;
                    case 82: goto Lac;
                    case 90: goto L9e;
                    case 98: goto L90;
                    case 104: goto L82;
                    case 112: goto L75;
                    case 122: goto L68;
                    case 130: goto L5b;
                    case 138: goto L4e;
                    case 146: goto L35;
                    case 154: goto L1c;
                    default: goto Le;
                }     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
            Le:
                boolean r1 = super.parseUnknownField(r4, r5, r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r1 != 0) goto L4
            L14:
                r0 = r2
                goto L4
            L16:
                r4 = move-exception
                goto L16d
            L19:
                r4 = move-exception
                goto L168
            L1c:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r1 = com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.PARSER     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.g0 r1 = r4.v(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r1 = (com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf) r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r2 = r3.remoteArtworksBuilder_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r2 != 0) goto L31
                r3.ensureRemoteArtworksIsMutable()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r2 = r3.remoteArtworks_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2.add(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L31:
                r2.f(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L35:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r1 = com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.PARSER     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.g0 r1 = r4.v(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r1 = (com.apple.android.music.remoteclient.generated.DataArtworkProtobuf) r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r2 = r3.dataArtworksBuilder_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r2 != 0) goto L4a
                r3.ensureDataArtworksIsMutable()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r2 = r3.dataArtworks_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2.add(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L4a:
                r2.f(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L4e:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.ensureAvailableRemoteArtworkFormatsIsMutable()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.Q r2 = r3.availableRemoteArtworkFormats_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2.G(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L5b:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.ensureAvailableArtworkFormatsIsMutable()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.Q r2 = r3.availableArtworkFormats_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2.G(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L68:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.associatedParticipantIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L75:
                int r1 = r4.t()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.artworkDataHeight_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L82:
                int r1 = r4.t()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.artworkDataWidth_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L90:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.requestIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L9e:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.queueIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lac:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.ancestorIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 512(0x200, float:7.17E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lba:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.parentIdentifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 256(0x100, float:3.59E-43)
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lc8:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r1 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.g0 r1 = r4.v(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r2 = r3.sectionsBuilder_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r2 != 0) goto Lde
                r3.ensureSectionsIsMutable()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r2 = r3.sections_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2.add(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lde:
                r2.f(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Le3:
                com.google.protobuf.C0 r1 = r3.getLyricsFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.w(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 64
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            Lf6:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r1 = com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.PARSER     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.g0 r1 = r4.v(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r2 = r3.currentLanguageOptionsBuilder_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r2 != 0) goto L10c
                r3.ensureCurrentLanguageOptionsIsMutable()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r2 = r3.currentLanguageOptions_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2.add(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L10c:
                r2.f(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L111:
                com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r1 = com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.PARSER     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.g0 r1 = r4.v(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r1 = (com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf) r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r2 = r3.availableLanguageOptionsBuilder_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                if (r2 != 0) goto L127
                r3.ensureAvailableLanguageOptionsIsMutable()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r2 = r3.availableLanguageOptions_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r2.add(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L127:
                r2.f(r1)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L12c:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.info_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 8
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L13a:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.artworkData_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 4
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L148:
                com.google.protobuf.C0 r1 = r3.getMetadataFieldBuilder()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                com.google.protobuf.a$a r1 = r1.d()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r4.w(r1, r5)     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | 2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L15b:
                com.google.protobuf.h$h r1 = r4.m()     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r3.identifier_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                int r1 = r3.bitField0_     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                r1 = r1 | r2
                r3.bitField0_ = r1     // Catch: java.lang.Throwable -> L16 com.google.protobuf.L -> L19
                goto L4
            L168:
                java.io.IOException r4 = r4.i()     // Catch: java.lang.Throwable -> L16
                throw r4     // Catch: java.lang.Throwable -> L16
            L16d:
                r3.onChanged()
                throw r4
            L171:
                r3.onChanged()
                return r3
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4878b.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.InterfaceC4883d0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.mergeFrom(r1)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.AbstractC4876a.AbstractC0645a, com.google.protobuf.AbstractC4878b.a, com.google.protobuf.InterfaceC4889g0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a mergeFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.mergeFrom(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder mergeLyrics(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder> r0 = r2.lyricsBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 64
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = r2.lyrics_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder r0 = r2.getLyricsBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.lyrics_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 64
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder mergeMetadata(com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r3) {
                r2 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder> r0 = r2.metadataBuilder_
                if (r0 != 0) goto L1f
                int r0 = r2.bitField0_
                r0 = r0 & 2
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = r2.metadata_
                if (r0 == 0) goto L1c
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1 = com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.getDefaultInstance()
                if (r0 == r1) goto L1c
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder r0 = r2.getMetadataBuilder()
                r0.mergeFrom(r3)
                goto L22
            L1c:
                r2.metadata_ = r3
                goto L22
            L1f:
                r0.g(r3)
            L22:
                int r3 = r2.bitField0_
                r3 = r3 | 2
                r2.bitField0_ = r3
                r2.onChanged()
                return r2
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public final com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.mergeUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        public /* bridge */ /* synthetic */ com.google.protobuf.AbstractC4876a.AbstractC0645a mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.AbstractC4876a.AbstractC0645a
        /* JADX INFO: renamed from: mergeUnknownFields */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo30mergeUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.mergeUnknownFields(r1)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder removeAvailableLanguageOptions(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto L10
                r1.ensureAvailableLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r1.availableLanguageOptions_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder removeCurrentLanguageOptions(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto L10
                r1.ensureCurrentLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r1.currentLanguageOptions_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder removeDataArtworks(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 != 0) goto L10
                r1.ensureDataArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r1.dataArtworks_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder removeRemoteArtworks(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 != 0) goto L10
                r1.ensureRemoteArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r1.remoteArtworks_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder removeSections(int r2) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto L10
                r1.ensureSectionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.sections_
                r0.remove(r2)
                r1.onChanged()
                return r1
            L10:
                r0.s(r2)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setAncestorIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.ancestorIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setAncestorIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.ancestorIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 512(0x200, float:7.17E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setArtworkData(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.artworkData_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setArtworkDataHeight(int r1) {
                r0 = this;
                r0.artworkDataHeight_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8192(0x2000, float:1.148E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setArtworkDataWidth(int r1) {
                r0 = this;
                r0.artworkDataWidth_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 4096(0x1000, float:5.74E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setAssociatedParticipantIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.associatedParticipantIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setAssociatedParticipantIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.associatedParticipantIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 16384(0x4000, float:2.2959E-41)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setAvailableArtworkFormats(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureAvailableArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.availableArtworkFormats_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setAvailableLanguageOptions(int r2, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto L14
                r1.ensureAvailableLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r1.availableLanguageOptions_
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setAvailableLanguageOptions(int r2, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> r0 = r1.availableLanguageOptionsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureAvailableLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r1.availableLanguageOptions_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setAvailableRemoteArtworkFormats(int r2, java.lang.String r3) {
                r1 = this;
                r3.getClass()
                r1.ensureAvailableRemoteArtworkFormatsIsMutable()
                com.google.protobuf.Q r0 = r1.availableRemoteArtworkFormats_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setCurrentLanguageOptions(int r2, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto L14
                r1.ensureCurrentLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r1.currentLanguageOptions_
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setCurrentLanguageOptions(int r2, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf, com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf$Builder, com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> r0 = r1.currentLanguageOptionsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureCurrentLanguageOptionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r1.currentLanguageOptions_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setDataArtworks(int r2, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 != 0) goto L14
                r1.ensureDataArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r1.dataArtworks_
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setDataArtworks(int r2, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf, com.apple.android.music.remoteclient.generated.DataArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> r0 = r1.dataArtworksBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureDataArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r1.dataArtworks_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setField(r1, r2)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setField(com.google.protobuf.C4908q.g r1, java.lang.Object r2) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.setField(r1, r2)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.identifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.identifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setInfo(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.info_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setInfoBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.info_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 8
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setLyrics(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder> r0 = r1.lyricsBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r2 = r2.build()
                r1.lyrics_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 64
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setLyrics(com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.LyricsItemProtobuf, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder> r0 = r1.lyricsBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.lyrics_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 64
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setMetadata(com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.Builder r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder> r0 = r1.metadataBuilder_
                if (r0 != 0) goto Lb
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r2 = r2.build()
                r1.metadata_ = r2
                goto L12
            Lb:
                com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r2 = r2.build()
                r0.i(r2)
            L12:
                int r2 = r1.bitField0_
                r2 = r2 | 2
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setMetadata(com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r2) {
                r1 = this;
                com.google.protobuf.C0<com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder> r0 = r1.metadataBuilder_
                if (r0 != 0) goto La
                r2.getClass()
                r1.metadata_ = r2
                goto Ld
            La:
                r0.i(r2)
            Ld:
                int r2 = r1.bitField0_
                r2 = r2 | 2
                r1.bitField0_ = r2
                r1.onChanged()
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setParentIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.parentIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setParentIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.parentIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 256(0x100, float:3.59E-43)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setQueueIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.queueIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setQueueIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.queueIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 1024(0x400, float:1.435E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setRemoteArtworks(int r2, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 != 0) goto L14
                r1.ensureRemoteArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r1.remoteArtworks_
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setRemoteArtworks(int r2, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf$Builder, com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> r0 = r1.remoteArtworksBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureRemoteArtworksIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r1.remoteArtworks_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.I.b
        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setRepeatedField(r1, r2, r3)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        @Override // com.google.protobuf.I.b
        /* JADX INFO: renamed from: setRepeatedField */
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a mo31setRepeatedField(com.google.protobuf.C4908q.g r1, int r2, java.lang.Object r3) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.setRepeatedField(r1, r2, r3)
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setRequestIdentifier(java.lang.String r1) {
                r0 = this;
                r1.getClass()
                r0.requestIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setRequestIdentifierBytes(com.google.protobuf.AbstractC4890h r1) {
                r0 = this;
                r1.getClass()
                r0.requestIdentifier_ = r1
                int r1 = r0.bitField0_
                r1 = r1 | 2048(0x800, float:2.87E-42)
                r0.bitField0_ = r1
                r0.onChanged()
                return r0
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setSections(int r2, com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto L14
                r1.ensureSectionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.sections_
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = r3.build()
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L14:
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3 = r3.build()
                r0.t(r2, r3)
                return r1
        }

        public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setSections(int r2, com.apple.android.music.remoteclient.generated.ContentItemProtobuf r3) {
                r1 = this;
                com.google.protobuf.z0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf, com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder, com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> r0 = r1.sectionsBuilder_
                if (r0 != 0) goto L13
                r3.getClass()
                r1.ensureSectionsIsMutable()
                java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r1.sections_
                r0.set(r2, r3)
                r1.onChanged()
                return r1
            L13:
                r0.t(r2, r3)
                return r1
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public final com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.google.protobuf.I$b r0 = super.setUnknownFields(r1)
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder) r0
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.I.b setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }

        @Override // com.google.protobuf.I.b, com.google.protobuf.InterfaceC4883d0.a
        public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a setUnknownFields(com.google.protobuf.M0 r1) {
                r0 = this;
                com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.setUnknownFields(r1)
                return r0
        }
    }

    static {
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = new com.apple.android.music.remoteclient.generated.ContentItemProtobuf
            r0.<init>()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf.DEFAULT_INSTANCE = r0
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.ContentItemProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER = r0
            return
    }

    private ContentItemProtobuf() {
            r3 = this;
            r3.<init>()
            java.lang.String r0 = ""
            r3.identifier_ = r0
            com.google.protobuf.h$h r1 = com.google.protobuf.AbstractC4890h.f55854b
            r3.artworkData_ = r1
            r3.info_ = r0
            r3.parentIdentifier_ = r0
            r3.ancestorIdentifier_ = r0
            r3.queueIdentifier_ = r0
            r3.requestIdentifier_ = r0
            r2 = 0
            r3.artworkDataWidth_ = r2
            r3.artworkDataHeight_ = r2
            r3.associatedParticipantIdentifier_ = r0
            r2 = -1
            r3.memoizedIsInitialized = r2
            r3.identifier_ = r0
            r3.artworkData_ = r1
            r3.info_ = r0
            java.util.List r1 = java.util.Collections.EMPTY_LIST
            r3.availableLanguageOptions_ = r1
            r3.currentLanguageOptions_ = r1
            r3.sections_ = r1
            r3.parentIdentifier_ = r0
            r3.ancestorIdentifier_ = r0
            r3.queueIdentifier_ = r0
            r3.requestIdentifier_ = r0
            r3.associatedParticipantIdentifier_ = r0
            com.google.protobuf.P r0 = com.google.protobuf.P.f55801c
            r3.availableArtworkFormats_ = r0
            r3.availableRemoteArtworkFormats_ = r0
            r3.dataArtworks_ = r1
            r3.remoteArtworks_ = r1
            return
    }

    public /* synthetic */ ContentItemProtobuf(com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private ContentItemProtobuf(com.google.protobuf.I.b<?> r2) {
            r1 = this;
            r1.<init>(r2)
            java.lang.String r2 = ""
            r1.identifier_ = r2
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.f55854b
            r1.artworkData_ = r0
            r1.info_ = r2
            r1.parentIdentifier_ = r2
            r1.ancestorIdentifier_ = r2
            r1.queueIdentifier_ = r2
            r1.requestIdentifier_ = r2
            r0 = 0
            r1.artworkDataWidth_ = r0
            r1.artworkDataHeight_ = r0
            r1.associatedParticipantIdentifier_ = r2
            r2 = -1
            r1.memoizedIsInitialized = r2
            return
    }

    public static /* bridge */ /* synthetic */ void A(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, java.lang.Object r1) {
            r0.identifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void B(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, java.lang.Object r1) {
            r0.info_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void C(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1) {
            r0.lyrics_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void D(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1) {
            r0.metadata_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void E(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, java.lang.Object r1) {
            r0.parentIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void F(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, java.lang.Object r1) {
            r0.queueIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void G(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, java.util.List r1) {
            r0.remoteArtworks_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void H(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, java.lang.Object r1) {
            r0.requestIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void I(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, java.util.List r1) {
            r0.sections_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ java.lang.Object a(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            java.lang.Object r0 = r0.ancestorIdentifier_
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

    public static /* synthetic */ boolean access$300() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* synthetic */ boolean access$400() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* synthetic */ boolean access$500() {
            boolean r0 = com.google.protobuf.I.alwaysUseFieldBuilders
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object b(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            java.lang.Object r0 = r0.associatedParticipantIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q c(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            com.google.protobuf.Q r0 = r0.availableArtworkFormats_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List d(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r0.availableLanguageOptions_
            return r0
    }

    public static /* bridge */ /* synthetic */ com.google.protobuf.Q e(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            com.google.protobuf.Q r0 = r0.availableRemoteArtworkFormats_
            return r0
    }

    public static /* bridge */ /* synthetic */ int f(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            int r0 = r0.bitField0_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List g(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r0.currentLanguageOptions_
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf getDefaultInstance() {
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.DEFAULT_INSTANCE
            return r0
    }

    public static final com.google.protobuf.C4908q.b getDescriptor() {
            com.google.protobuf.q$b r0 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_ContentItemProtobuf_descriptor
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List h(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r0.dataArtworks_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object i(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            java.lang.Object r0 = r0.identifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object j(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            java.lang.Object r0 = r0.info_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object k(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            java.lang.Object r0 = r0.parentIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object l(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            java.lang.Object r0 = r0.queueIdentifier_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.List m(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r0.remoteArtworks_
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Object n(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            java.lang.Object r0 = r0.requestIdentifier_
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder newBuilder() {
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder newBuilder(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1) {
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.DEFAULT_INSTANCE
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.toBuilder()
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r1 = r0.mergeFrom(r1)
            return r1
    }

    public static /* bridge */ /* synthetic */ java.util.List o(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0) {
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.sections_
            return r0
    }

    public static /* bridge */ /* synthetic */ void p(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, java.lang.Object r1) {
            r0.ancestorIdentifier_ = r1
            return
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf parseDelimitedFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf parseDelimitedFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseDelimitedWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf parseFrom(com.google.protobuf.AbstractC4890h r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf parseFrom(com.google.protobuf.AbstractC4892i r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf parseFrom(java.io.InputStream r1) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf parseFrom(java.io.InputStream r1, com.google.protobuf.C4919x r2) throws java.io.IOException {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            com.google.protobuf.d0 r1 = com.google.protobuf.I.parseWithIOException(r0, r1, r2)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf parseFrom(java.nio.ByteBuffer r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf parseFrom(java.nio.ByteBuffer r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf parseFrom(byte[] r1) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.ContentItemProtobuf parseFrom(byte[] r1, com.google.protobuf.C4919x r2) throws com.google.protobuf.L {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            java.lang.Object r1 = r0.parseFrom(r1, r2)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r1
            return r1
    }

    public static com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> parser() {
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            return r0
    }

    public static /* bridge */ /* synthetic */ void q(int r0, com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1) {
            r1.artworkDataHeight_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void r(int r0, com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1) {
            r1.artworkDataWidth_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void s(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, com.google.protobuf.AbstractC4890h r1) {
            r0.artworkData_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void t(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, java.lang.Object r1) {
            r0.associatedParticipantIdentifier_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void u(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, com.google.protobuf.Q r1) {
            r0.availableArtworkFormats_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void v(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, java.util.List r1) {
            r0.availableLanguageOptions_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void w(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, com.google.protobuf.Q r1) {
            r0.availableRemoteArtworkFormats_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void x(int r0, com.apple.android.music.remoteclient.generated.ContentItemProtobuf r1) {
            r1.bitField0_ = r0
            return
    }

    public static /* bridge */ /* synthetic */ void y(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, java.util.List r1) {
            r0.currentLanguageOptions_ = r1
            return
    }

    public static /* bridge */ /* synthetic */ void z(com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0, java.util.List r1) {
            r0.dataArtworks_ = r1
            return
    }

    @Override // com.google.protobuf.AbstractC4876a
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.remoteclient.generated.ContentItemProtobuf
            if (r1 != 0) goto Ld
            boolean r4 = super.equals(r5)
            return r4
        Ld:
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r5 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r5
            boolean r1 = r4.hasIdentifier()
            boolean r2 = r5.hasIdentifier()
            r3 = 0
            if (r1 == r2) goto L1b
            return r3
        L1b:
            boolean r1 = r4.hasIdentifier()
            if (r1 == 0) goto L30
            java.lang.String r1 = r4.getIdentifier()
            java.lang.String r2 = r5.getIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L30
            return r3
        L30:
            boolean r1 = r4.hasMetadata()
            boolean r2 = r5.hasMetadata()
            if (r1 == r2) goto L3b
            return r3
        L3b:
            boolean r1 = r4.hasMetadata()
            if (r1 == 0) goto L50
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1 = r4.getMetadata()
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r2 = r5.getMetadata()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L50
            return r3
        L50:
            boolean r1 = r4.hasArtworkData()
            boolean r2 = r5.hasArtworkData()
            if (r1 == r2) goto L5b
            return r3
        L5b:
            boolean r1 = r4.hasArtworkData()
            if (r1 == 0) goto L70
            com.google.protobuf.h r1 = r4.getArtworkData()
            com.google.protobuf.h r2 = r5.getArtworkData()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L70
            return r3
        L70:
            boolean r1 = r4.hasInfo()
            boolean r2 = r5.hasInfo()
            if (r1 == r2) goto L7b
            return r3
        L7b:
            boolean r1 = r4.hasInfo()
            if (r1 == 0) goto L90
            java.lang.String r1 = r4.getInfo()
            java.lang.String r2 = r5.getInfo()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L90
            return r3
        L90:
            java.util.List r1 = r4.getAvailableLanguageOptionsList()
            java.util.List r2 = r5.getAvailableLanguageOptionsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L9f
            return r3
        L9f:
            java.util.List r1 = r4.getCurrentLanguageOptionsList()
            java.util.List r2 = r5.getCurrentLanguageOptionsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lae
            return r3
        Lae:
            boolean r1 = r4.hasLyrics()
            boolean r2 = r5.hasLyrics()
            if (r1 == r2) goto Lb9
            return r3
        Lb9:
            boolean r1 = r4.hasLyrics()
            if (r1 == 0) goto Lce
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = r4.getLyrics()
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r2 = r5.getLyrics()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lce
            return r3
        Lce:
            java.util.List r1 = r4.getSectionsList()
            java.util.List r2 = r5.getSectionsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Ldd
            return r3
        Ldd:
            boolean r1 = r4.hasParentIdentifier()
            boolean r2 = r5.hasParentIdentifier()
            if (r1 == r2) goto Le8
            return r3
        Le8:
            boolean r1 = r4.hasParentIdentifier()
            if (r1 == 0) goto Lfd
            java.lang.String r1 = r4.getParentIdentifier()
            java.lang.String r2 = r5.getParentIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto Lfd
            return r3
        Lfd:
            boolean r1 = r4.hasAncestorIdentifier()
            boolean r2 = r5.hasAncestorIdentifier()
            if (r1 == r2) goto L108
            return r3
        L108:
            boolean r1 = r4.hasAncestorIdentifier()
            if (r1 == 0) goto L11d
            java.lang.String r1 = r4.getAncestorIdentifier()
            java.lang.String r2 = r5.getAncestorIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L11d
            return r3
        L11d:
            boolean r1 = r4.hasQueueIdentifier()
            boolean r2 = r5.hasQueueIdentifier()
            if (r1 == r2) goto L128
            return r3
        L128:
            boolean r1 = r4.hasQueueIdentifier()
            if (r1 == 0) goto L13d
            java.lang.String r1 = r4.getQueueIdentifier()
            java.lang.String r2 = r5.getQueueIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L13d
            return r3
        L13d:
            boolean r1 = r4.hasRequestIdentifier()
            boolean r2 = r5.hasRequestIdentifier()
            if (r1 == r2) goto L148
            return r3
        L148:
            boolean r1 = r4.hasRequestIdentifier()
            if (r1 == 0) goto L15d
            java.lang.String r1 = r4.getRequestIdentifier()
            java.lang.String r2 = r5.getRequestIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L15d
            return r3
        L15d:
            boolean r1 = r4.hasArtworkDataWidth()
            boolean r2 = r5.hasArtworkDataWidth()
            if (r1 == r2) goto L168
            return r3
        L168:
            boolean r1 = r4.hasArtworkDataWidth()
            if (r1 == 0) goto L179
            int r1 = r4.getArtworkDataWidth()
            int r2 = r5.getArtworkDataWidth()
            if (r1 == r2) goto L179
            return r3
        L179:
            boolean r1 = r4.hasArtworkDataHeight()
            boolean r2 = r5.hasArtworkDataHeight()
            if (r1 == r2) goto L184
            return r3
        L184:
            boolean r1 = r4.hasArtworkDataHeight()
            if (r1 == 0) goto L195
            int r1 = r4.getArtworkDataHeight()
            int r2 = r5.getArtworkDataHeight()
            if (r1 == r2) goto L195
            return r3
        L195:
            boolean r1 = r4.hasAssociatedParticipantIdentifier()
            boolean r2 = r5.hasAssociatedParticipantIdentifier()
            if (r1 == r2) goto L1a0
            return r3
        L1a0:
            boolean r1 = r4.hasAssociatedParticipantIdentifier()
            if (r1 == 0) goto L1b5
            java.lang.String r1 = r4.getAssociatedParticipantIdentifier()
            java.lang.String r2 = r5.getAssociatedParticipantIdentifier()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1b5
            return r3
        L1b5:
            com.google.protobuf.w0 r1 = r4.getAvailableArtworkFormatsList()
            com.google.protobuf.w0 r2 = r5.getAvailableArtworkFormatsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1c4
            return r3
        L1c4:
            com.google.protobuf.w0 r1 = r4.getAvailableRemoteArtworkFormatsList()
            com.google.protobuf.w0 r2 = r5.getAvailableRemoteArtworkFormatsList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1d3
            return r3
        L1d3:
            java.util.List r1 = r4.getDataArtworksList()
            java.util.List r2 = r5.getDataArtworksList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1e2
            return r3
        L1e2:
            java.util.List r1 = r4.getRemoteArtworksList()
            java.util.List r2 = r5.getRemoteArtworksList()
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L1f1
            return r3
        L1f1:
            com.google.protobuf.M0 r4 = r4.getUnknownFields()
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L200
            return r3
        L200:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.lang.String getAncestorIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.ancestorIdentifier_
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
            r2.ancestorIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getAncestorIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.ancestorIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.ancestorIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getArtworkData() {
            r0 = this;
            com.google.protobuf.h r0 = r0.artworkData_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getArtworkDataHeight() {
            r0 = this;
            int r0 = r0.artworkDataHeight_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getArtworkDataWidth() {
            r0 = this;
            int r0 = r0.artworkDataWidth_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.lang.String getAssociatedParticipantIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.associatedParticipantIdentifier_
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
            r2.associatedParticipantIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getAssociatedParticipantIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.associatedParticipantIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.associatedParticipantIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.lang.String getAvailableArtworkFormats(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.availableArtworkFormats_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getAvailableArtworkFormatsBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.availableArtworkFormats_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getAvailableArtworkFormatsCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.availableArtworkFormats_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.google.protobuf.w0 getAvailableArtworkFormatsList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.availableArtworkFormats_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getAvailableArtworkFormatsList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getAvailableArtworkFormatsList()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf getAvailableLanguageOptions(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r0.availableLanguageOptions_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getAvailableLanguageOptionsCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r0.availableLanguageOptions_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> getAvailableLanguageOptionsList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r0.availableLanguageOptions_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder getAvailableLanguageOptionsOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r0.availableLanguageOptions_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobufOrBuilder> getAvailableLanguageOptionsOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r0 = r0.availableLanguageOptions_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.lang.String getAvailableRemoteArtworkFormats(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.availableRemoteArtworkFormats_
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getAvailableRemoteArtworkFormatsBytes(int r1) {
            r0 = this;
            com.google.protobuf.Q r0 = r0.availableRemoteArtworkFormats_
            com.google.protobuf.h r0 = r0.t(r1)
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getAvailableRemoteArtworkFormatsCount() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.availableRemoteArtworkFormats_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.google.protobuf.w0 getAvailableRemoteArtworkFormatsList() {
            r0 = this;
            com.google.protobuf.Q r0 = r0.availableRemoteArtworkFormats_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public /* bridge */ /* synthetic */ java.util.List getAvailableRemoteArtworkFormatsList() {
            r0 = this;
            com.google.protobuf.w0 r0 = r0.getAvailableRemoteArtworkFormatsList()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf getCurrentLanguageOptions(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r0.currentLanguageOptions_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getCurrentLanguageOptionsCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r0.currentLanguageOptions_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> getCurrentLanguageOptionsList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r0.currentLanguageOptions_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder getCurrentLanguageOptionsOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r0.currentLanguageOptions_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.LanguageOptionProtobufOrBuilder> getCurrentLanguageOptionsOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r0 = r0.currentLanguageOptions_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DataArtworkProtobuf getDataArtworks(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r0.dataArtworks_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.DataArtworkProtobuf r0 = (com.apple.android.music.remoteclient.generated.DataArtworkProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getDataArtworksCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r0.dataArtworks_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> getDataArtworksList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r0.dataArtworks_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder getDataArtworksOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r0.dataArtworks_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.DataArtworkProtobufOrBuilder> getDataArtworksOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r0 = r0.dataArtworks_
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ContentItemProtobuf getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.DEFAULT_INSTANCE
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4891h0, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0 getDefaultInstanceForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = r0.getDefaultInstanceForType()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.lang.String getIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.identifier_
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
            r2.identifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.identifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.identifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.lang.String getInfo() {
            r2 = this;
            java.lang.Object r0 = r2.info_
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
            r2.info_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getInfoBytes() {
            r2 = this;
            java.lang.Object r0 = r2.info_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.info_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.LyricsItemProtobuf getLyrics() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = r0.lyrics_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.LyricsItemProtobufOrBuilder getLyricsOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = r0.lyrics_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r0 = com.apple.android.music.remoteclient.generated.LyricsItemProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf getMetadata() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = r0.metadata_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobufOrBuilder getMetadataOrBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = r0.metadata_
            if (r0 != 0) goto L8
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf.getDefaultInstance()
        L8:
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.lang.String getParentIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.parentIdentifier_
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
            r2.parentIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getParentIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.parentIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.parentIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4889g0
    public com.google.protobuf.InterfaceC4912s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> getParserForType() {
            r0 = this;
            com.google.protobuf.s0<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.PARSER
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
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

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf getRemoteArtworks(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r0.remoteArtworks_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf r0 = (com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getRemoteArtworksCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r0.remoteArtworks_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> getRemoteArtworksList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r0.remoteArtworks_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder getRemoteArtworksOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r0.remoteArtworks_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.RemoteArtworkProtobufOrBuilder> getRemoteArtworksOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r0 = r0.remoteArtworks_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.lang.String getRequestIdentifier() {
            r2 = this;
            java.lang.Object r0 = r2.requestIdentifier_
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
            r2.requestIdentifier_ = r1
        L1c:
            return r1
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.google.protobuf.AbstractC4890h getRequestIdentifierBytes() {
            r2 = this;
            java.lang.Object r0 = r2.requestIdentifier_
            boolean r1 = r0 instanceof java.lang.String
            if (r1 == 0) goto Lf
            java.lang.String r0 = (java.lang.String) r0
            com.google.protobuf.h$h r0 = com.google.protobuf.AbstractC4890h.g(r0)
            r2.requestIdentifier_ = r0
            return r0
        Lf:
            com.google.protobuf.h r0 = (com.google.protobuf.AbstractC4890h) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ContentItemProtobuf getSections(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.sections_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobuf) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public int getSectionsCount() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.sections_
            int r0 = r0.size()
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> getSectionsList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.sections_
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder getSectionsOrBuilder(int r1) {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.sections_
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder r0 = (com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder) r0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public java.util.List<? extends com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder> getSectionsOrBuilderList() {
            r0 = this;
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = r0.sections_
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public int getSerializedSize() {
            r7 = this;
            int r0 = r7.memoizedSize
            r1 = -1
            if (r0 == r1) goto L6
            return r0
        L6:
            int r0 = r7.bitField0_
            r1 = 1
            r0 = r0 & r1
            r2 = 0
            if (r0 == 0) goto L14
            java.lang.Object r0 = r7.identifier_
            int r0 = com.google.protobuf.I.computeStringSize(r1, r0)
            goto L15
        L14:
            r0 = r2
        L15:
            int r1 = r7.bitField0_
            r3 = 2
            r1 = r1 & r3
            if (r1 == 0) goto L24
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1 = r7.getMetadata()
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r0 = r0 + r1
        L24:
            int r1 = r7.bitField0_
            r4 = 4
            r1 = r1 & r4
            if (r1 == 0) goto L32
            r1 = 3
            com.google.protobuf.h r5 = r7.artworkData_
            int r1 = com.google.protobuf.AbstractC4896k.c(r1, r5)
            int r0 = r0 + r1
        L32:
            int r1 = r7.bitField0_
            r5 = 8
            r1 = r1 & r5
            if (r1 == 0) goto L40
            java.lang.Object r1 = r7.info_
            int r1 = com.google.protobuf.I.computeStringSize(r4, r1)
            int r0 = r0 + r1
        L40:
            r1 = r2
        L41:
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r4 = r7.availableLanguageOptions_
            int r4 = r4.size()
            if (r1 >= r4) goto L5a
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r4 = r7.availableLanguageOptions_
            java.lang.Object r4 = r4.get(r1)
            com.google.protobuf.g0 r4 = (com.google.protobuf.InterfaceC4889g0) r4
            r6 = 5
            int r4 = com.google.protobuf.AbstractC4896k.o(r6, r4)
            int r0 = r0 + r4
            int r1 = r1 + 1
            goto L41
        L5a:
            r1 = r2
        L5b:
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r4 = r7.currentLanguageOptions_
            int r4 = r4.size()
            if (r1 >= r4) goto L74
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r4 = r7.currentLanguageOptions_
            java.lang.Object r4 = r4.get(r1)
            com.google.protobuf.g0 r4 = (com.google.protobuf.InterfaceC4889g0) r4
            r6 = 6
            int r4 = com.google.protobuf.AbstractC4896k.o(r6, r4)
            int r0 = r0 + r4
            int r1 = r1 + 1
            goto L5b
        L74:
            int r1 = r7.bitField0_
            r1 = r1 & 16
            if (r1 == 0) goto L84
            r1 = 7
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r4 = r7.getLyrics()
            int r1 = com.google.protobuf.AbstractC4896k.o(r1, r4)
            int r0 = r0 + r1
        L84:
            r1 = r2
        L85:
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r4 = r7.sections_
            int r4 = r4.size()
            if (r1 >= r4) goto L9d
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r4 = r7.sections_
            java.lang.Object r4 = r4.get(r1)
            com.google.protobuf.g0 r4 = (com.google.protobuf.InterfaceC4889g0) r4
            int r4 = com.google.protobuf.AbstractC4896k.o(r5, r4)
            int r0 = r0 + r4
            int r1 = r1 + 1
            goto L85
        L9d:
            int r1 = r7.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto Lac
            r1 = 9
            java.lang.Object r4 = r7.parentIdentifier_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r4)
            int r0 = r0 + r1
        Lac:
            int r1 = r7.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto Lbb
            r1 = 10
            java.lang.Object r4 = r7.ancestorIdentifier_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r4)
            int r0 = r0 + r1
        Lbb:
            int r1 = r7.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto Lca
            r1 = 11
            java.lang.Object r4 = r7.queueIdentifier_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r4)
            int r0 = r0 + r1
        Lca:
            int r1 = r7.bitField0_
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto Ld9
            r1 = 12
            java.lang.Object r4 = r7.requestIdentifier_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r4)
            int r0 = r0 + r1
        Ld9:
            int r1 = r7.bitField0_
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto Le8
            r1 = 13
            int r4 = r7.artworkDataWidth_
            int r1 = com.google.protobuf.AbstractC4896k.k(r1, r4)
            int r0 = r0 + r1
        Le8:
            int r1 = r7.bitField0_
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto Lf7
            r1 = 14
            int r4 = r7.artworkDataHeight_
            int r1 = com.google.protobuf.AbstractC4896k.k(r1, r4)
            int r0 = r0 + r1
        Lf7:
            int r1 = r7.bitField0_
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L106
            r1 = 15
            java.lang.Object r4 = r7.associatedParticipantIdentifier_
            int r1 = com.google.protobuf.I.computeStringSize(r1, r4)
            int r0 = r0 + r1
        L106:
            r1 = r2
            r4 = r1
        L108:
            com.google.protobuf.Q r5 = r7.availableArtworkFormats_
            int r5 = r5.size()
            if (r1 >= r5) goto L11e
            com.google.protobuf.Q r5 = r7.availableArtworkFormats_
            java.lang.Object r5 = r5.C(r1)
            int r5 = com.google.protobuf.I.computeStringSizeNoTag(r5)
            int r4 = r4 + r5
            int r1 = r1 + 1
            goto L108
        L11e:
            int r0 = r0 + r4
            com.google.protobuf.w0 r1 = r7.getAvailableArtworkFormatsList()
            int r1 = r1.size()
            int r1 = r1 * r3
            int r1 = r1 + r0
            r0 = r2
            r4 = r0
        L12b:
            com.google.protobuf.Q r5 = r7.availableRemoteArtworkFormats_
            int r5 = r5.size()
            if (r0 >= r5) goto L141
            com.google.protobuf.Q r5 = r7.availableRemoteArtworkFormats_
            java.lang.Object r5 = r5.C(r0)
            int r5 = com.google.protobuf.I.computeStringSizeNoTag(r5)
            int r4 = r4 + r5
            int r0 = r0 + 1
            goto L12b
        L141:
            int r1 = r1 + r4
            com.google.protobuf.w0 r0 = r7.getAvailableRemoteArtworkFormatsList()
            int r0 = r0.size()
            int r0 = r0 * r3
            int r0 = r0 + r1
            r1 = r2
        L14d:
            java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r3 = r7.dataArtworks_
            int r3 = r3.size()
            if (r1 >= r3) goto L167
            java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r3 = r7.dataArtworks_
            java.lang.Object r3 = r3.get(r1)
            com.google.protobuf.g0 r3 = (com.google.protobuf.InterfaceC4889g0) r3
            r4 = 18
            int r3 = com.google.protobuf.AbstractC4896k.o(r4, r3)
            int r0 = r0 + r3
            int r1 = r1 + 1
            goto L14d
        L167:
            java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r1 = r7.remoteArtworks_
            int r1 = r1.size()
            if (r2 >= r1) goto L181
            java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r1 = r7.remoteArtworks_
            java.lang.Object r1 = r1.get(r2)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r3 = 19
            int r1 = com.google.protobuf.AbstractC4896k.o(r3, r1)
            int r0 = r0 + r1
            int r2 = r2 + 1
            goto L167
        L181:
            com.google.protobuf.M0 r1 = r7.getUnknownFields()
            int r1 = r1.getSerializedSize()
            int r1 = r1 + r0
            r7.memoizedSize = r1
            return r1
    }

    @Override // com.google.protobuf.I, com.google.protobuf.InterfaceC4895j0, com.apple.android.music.remoteclient.generated.AdjustVolumeMessageProtobufOrBuilder
    public final com.google.protobuf.M0 getUnknownFields() {
            r0 = this;
            com.google.protobuf.M0 r0 = r0.unknownFields
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasAncestorIdentifier() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasArtworkData() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasArtworkDataHeight() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasArtworkDataWidth() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasAssociatedParticipantIdentifier() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasIdentifier() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasInfo() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasLyrics() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasMetadata() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasParentIdentifier() {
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

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasQueueIdentifier() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L8
            r0 = 1
            return r0
        L8:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.remoteclient.generated.ContentItemProtobufOrBuilder
    public boolean hasRequestIdentifier() {
            r0 = this;
            int r0 = r0.bitField0_
            r0 = r0 & 256(0x100, float:3.59E-43)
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
            boolean r1 = r4.hasIdentifier()
            r2 = 53
            if (r1 == 0) goto L27
            r1 = 37
            r3 = 1
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L27:
            boolean r1 = r4.hasMetadata()
            if (r1 == 0) goto L3d
            r1 = 37
            r3 = 2
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r1 = r4.getMetadata()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L3d:
            boolean r1 = r4.hasArtworkData()
            if (r1 == 0) goto L53
            r1 = 37
            r3 = 3
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.h r1 = r4.getArtworkData()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L53:
            boolean r1 = r4.hasInfo()
            if (r1 == 0) goto L69
            r1 = 37
            r3 = 4
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getInfo()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L69:
            int r1 = r4.getAvailableLanguageOptionsCount()
            if (r1 <= 0) goto L7f
            r1 = 37
            r3 = 5
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getAvailableLanguageOptionsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L7f:
            int r1 = r4.getCurrentLanguageOptionsCount()
            if (r1 <= 0) goto L95
            r1 = 37
            r3 = 6
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getCurrentLanguageOptionsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L95:
            boolean r1 = r4.hasLyrics()
            if (r1 == 0) goto Lab
            r1 = 37
            r3 = 7
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r1 = r4.getLyrics()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lab:
            int r1 = r4.getSectionsCount()
            if (r1 <= 0) goto Lc2
            r1 = 37
            r3 = 8
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getSectionsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lc2:
            boolean r1 = r4.hasParentIdentifier()
            if (r1 == 0) goto Ld9
            r1 = 37
            r3 = 9
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getParentIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Ld9:
            boolean r1 = r4.hasAncestorIdentifier()
            if (r1 == 0) goto Lf0
            r1 = 37
            r3 = 10
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getAncestorIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        Lf0:
            boolean r1 = r4.hasQueueIdentifier()
            if (r1 == 0) goto L107
            r1 = 37
            r3 = 11
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getQueueIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L107:
            boolean r1 = r4.hasRequestIdentifier()
            if (r1 == 0) goto L11e
            r1 = 37
            r3 = 12
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getRequestIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L11e:
            boolean r1 = r4.hasArtworkDataWidth()
            if (r1 == 0) goto L131
            r1 = 37
            r3 = 13
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.getArtworkDataWidth()
            int r0 = r0 + r1
        L131:
            boolean r1 = r4.hasArtworkDataHeight()
            if (r1 == 0) goto L144
            r1 = 37
            r3 = 14
            int r0 = H4.b.a(r0, r1, r3, r2)
            int r1 = r4.getArtworkDataHeight()
            int r0 = r0 + r1
        L144:
            boolean r1 = r4.hasAssociatedParticipantIdentifier()
            if (r1 == 0) goto L15b
            r1 = 37
            r3 = 15
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.lang.String r1 = r4.getAssociatedParticipantIdentifier()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L15b:
            int r1 = r4.getAvailableArtworkFormatsCount()
            if (r1 <= 0) goto L172
            r1 = 37
            r3 = 16
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r4.getAvailableArtworkFormatsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L172:
            int r1 = r4.getAvailableRemoteArtworkFormatsCount()
            if (r1 <= 0) goto L189
            r1 = 37
            r3 = 17
            int r0 = H4.b.a(r0, r1, r3, r2)
            com.google.protobuf.w0 r1 = r4.getAvailableRemoteArtworkFormatsList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L189:
            int r1 = r4.getDataArtworksCount()
            if (r1 <= 0) goto L1a0
            r1 = 37
            r3 = 18
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getDataArtworksList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1a0:
            int r1 = r4.getRemoteArtworksCount()
            if (r1 <= 0) goto L1b7
            r1 = 37
            r3 = 19
            int r0 = H4.b.a(r0, r1, r3, r2)
            java.util.List r1 = r4.getRemoteArtworksList()
            int r1 = r1.hashCode()
            int r0 = r0 + r1
        L1b7:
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
            com.google.protobuf.I$f r2 = com.apple.android.music.remoteclient.generated.MRContentItemProto.internal_static_ContentItemProtobuf_fieldAccessorTable
            java.lang.Class<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.class
            java.lang.Class<com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder> r1 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder.class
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
    public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = newBuilder()
            return r0
    }

    @Override // com.google.protobuf.I
    public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder newBuilderForType(com.google.protobuf.I.c r2) {
            r1 = this;
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r1 = new com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder
            r0 = 0
            r1.<init>(r2, r0)
            return r1
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a newBuilderForType(com.google.protobuf.I.c r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.newBuilderForType(r1)
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a newBuilderForType() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.newBuilderForType()
            return r0
    }

    @Override // com.google.protobuf.I
    public java.lang.Object newInstance(com.google.protobuf.I.g r1) {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = new com.apple.android.music.remoteclient.generated.ContentItemProtobuf
            r0.<init>()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public com.apple.android.music.remoteclient.generated.ContentItemProtobuf.Builder toBuilder() {
            r2 = this;
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf r0 = com.apple.android.music.remoteclient.generated.ContentItemProtobuf.DEFAULT_INSTANCE
            r1 = 0
            if (r2 != r0) goto Lb
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r2 = new com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder
            r2.<init>(r1)
            return r2
        Lb:
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = new com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder
            r0.<init>(r1)
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r2 = r0.mergeFrom(r2)
            return r2
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4883d0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.InterfaceC4889g0, com.google.protobuf.InterfaceC4883d0
    public /* bridge */ /* synthetic */ com.google.protobuf.InterfaceC4889g0.a toBuilder() {
            r0 = this;
            com.apple.android.music.remoteclient.generated.ContentItemProtobuf$Builder r0 = r0.toBuilder()
            return r0
    }

    @Override // com.google.protobuf.I, com.google.protobuf.AbstractC4876a, com.google.protobuf.InterfaceC4889g0
    public void writeTo(com.google.protobuf.AbstractC4896k r6) throws java.io.IOException {
            r5 = this;
            int r0 = r5.bitField0_
            r1 = 1
            r0 = r0 & r1
            if (r0 == 0) goto Lb
            java.lang.Object r0 = r5.identifier_
            com.google.protobuf.I.writeString(r6, r1, r0)
        Lb:
            int r0 = r5.bitField0_
            r1 = 2
            r0 = r0 & r1
            if (r0 == 0) goto L18
            com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf r0 = r5.getMetadata()
            r6.J(r1, r0)
        L18:
            int r0 = r5.bitField0_
            r1 = 4
            r0 = r0 & r1
            if (r0 == 0) goto L24
            r0 = 3
            com.google.protobuf.h r2 = r5.artworkData_
            r6.z(r0, r2)
        L24:
            int r0 = r5.bitField0_
            r2 = 8
            r0 = r0 & r2
            if (r0 == 0) goto L30
            java.lang.Object r0 = r5.info_
            com.google.protobuf.I.writeString(r6, r1, r0)
        L30:
            r0 = 0
            r1 = r0
        L32:
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r3 = r5.availableLanguageOptions_
            int r3 = r3.size()
            if (r1 >= r3) goto L49
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionGroupProtobuf> r3 = r5.availableLanguageOptions_
            java.lang.Object r3 = r3.get(r1)
            com.google.protobuf.g0 r3 = (com.google.protobuf.InterfaceC4889g0) r3
            r4 = 5
            r6.J(r4, r3)
            int r1 = r1 + 1
            goto L32
        L49:
            r1 = r0
        L4a:
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r3 = r5.currentLanguageOptions_
            int r3 = r3.size()
            if (r1 >= r3) goto L61
            java.util.List<com.apple.android.music.remoteclient.generated.LanguageOptionProtobuf> r3 = r5.currentLanguageOptions_
            java.lang.Object r3 = r3.get(r1)
            com.google.protobuf.g0 r3 = (com.google.protobuf.InterfaceC4889g0) r3
            r4 = 6
            r6.J(r4, r3)
            int r1 = r1 + 1
            goto L4a
        L61:
            int r1 = r5.bitField0_
            r3 = 16
            r1 = r1 & r3
            if (r1 == 0) goto L70
            r1 = 7
            com.apple.android.music.remoteclient.generated.LyricsItemProtobuf r4 = r5.getLyrics()
            r6.J(r1, r4)
        L70:
            r1 = r0
        L71:
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r4 = r5.sections_
            int r4 = r4.size()
            if (r1 >= r4) goto L87
            java.util.List<com.apple.android.music.remoteclient.generated.ContentItemProtobuf> r4 = r5.sections_
            java.lang.Object r4 = r4.get(r1)
            com.google.protobuf.g0 r4 = (com.google.protobuf.InterfaceC4889g0) r4
            r6.J(r2, r4)
            int r1 = r1 + 1
            goto L71
        L87:
            int r1 = r5.bitField0_
            r1 = r1 & 32
            if (r1 == 0) goto L94
            r1 = 9
            java.lang.Object r2 = r5.parentIdentifier_
            com.google.protobuf.I.writeString(r6, r1, r2)
        L94:
            int r1 = r5.bitField0_
            r1 = r1 & 64
            if (r1 == 0) goto La1
            r1 = 10
            java.lang.Object r2 = r5.ancestorIdentifier_
            com.google.protobuf.I.writeString(r6, r1, r2)
        La1:
            int r1 = r5.bitField0_
            r1 = r1 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto Lae
            r1 = 11
            java.lang.Object r2 = r5.queueIdentifier_
            com.google.protobuf.I.writeString(r6, r1, r2)
        Lae:
            int r1 = r5.bitField0_
            r1 = r1 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto Lbb
            r1 = 12
            java.lang.Object r2 = r5.requestIdentifier_
            com.google.protobuf.I.writeString(r6, r1, r2)
        Lbb:
            int r1 = r5.bitField0_
            r1 = r1 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto Lc8
            r1 = 13
            int r2 = r5.artworkDataWidth_
            r6.H(r1, r2)
        Lc8:
            int r1 = r5.bitField0_
            r1 = r1 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto Ld5
            r1 = 14
            int r2 = r5.artworkDataHeight_
            r6.H(r1, r2)
        Ld5:
            int r1 = r5.bitField0_
            r1 = r1 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto Le2
            r1 = 15
            java.lang.Object r2 = r5.associatedParticipantIdentifier_
            com.google.protobuf.I.writeString(r6, r1, r2)
        Le2:
            r1 = r0
        Le3:
            com.google.protobuf.Q r2 = r5.availableArtworkFormats_
            int r2 = r2.size()
            if (r1 >= r2) goto Lf7
            com.google.protobuf.Q r2 = r5.availableArtworkFormats_
            java.lang.Object r2 = r2.C(r1)
            com.google.protobuf.I.writeString(r6, r3, r2)
            int r1 = r1 + 1
            goto Le3
        Lf7:
            r1 = r0
        Lf8:
            com.google.protobuf.Q r2 = r5.availableRemoteArtworkFormats_
            int r2 = r2.size()
            if (r1 >= r2) goto L10e
            com.google.protobuf.Q r2 = r5.availableRemoteArtworkFormats_
            java.lang.Object r2 = r2.C(r1)
            r3 = 17
            com.google.protobuf.I.writeString(r6, r3, r2)
            int r1 = r1 + 1
            goto Lf8
        L10e:
            r1 = r0
        L10f:
            java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r2 = r5.dataArtworks_
            int r2 = r2.size()
            if (r1 >= r2) goto L127
            java.util.List<com.apple.android.music.remoteclient.generated.DataArtworkProtobuf> r2 = r5.dataArtworks_
            java.lang.Object r2 = r2.get(r1)
            com.google.protobuf.g0 r2 = (com.google.protobuf.InterfaceC4889g0) r2
            r3 = 18
            r6.J(r3, r2)
            int r1 = r1 + 1
            goto L10f
        L127:
            java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r1 = r5.remoteArtworks_
            int r1 = r1.size()
            if (r0 >= r1) goto L13f
            java.util.List<com.apple.android.music.remoteclient.generated.RemoteArtworkProtobuf> r1 = r5.remoteArtworks_
            java.lang.Object r1 = r1.get(r0)
            com.google.protobuf.g0 r1 = (com.google.protobuf.InterfaceC4889g0) r1
            r2 = 19
            r6.J(r2, r1)
            int r0 = r0 + 1
            goto L127
        L13f:
            com.google.protobuf.M0 r5 = r5.getUnknownFields()
            r5.writeTo(r6)
            return
    }
}
