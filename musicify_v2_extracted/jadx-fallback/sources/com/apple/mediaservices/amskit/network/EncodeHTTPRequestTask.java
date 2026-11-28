package com.apple.mediaservices.amskit.network;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001:\b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask;", "", "<init>", "()V", "perform", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;", "amsKit", "Lcom/apple/mediaservices/amskit/AMSKit;", "options", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;", "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FPDIInfo", "MescalType", "AnisetteType", "IHTTPMethod", "Encoding", "OptionsBuilder", "Options", "Result", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EncodeHTTPRequestTask {
    public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "None", "V1", "V1_5", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum AnisetteType extends java.lang.Enum<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.Companion Companion = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType None = null;

        /* JADX INFO: renamed from: V1, reason: collision with root package name */
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType f51804V1 = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType V1_5 = null;
        private final byte value;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType$Companion;", "", "<init>", "()V", "fromByte", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;", "value", "", "fromByte$AMSKit_fullRelease", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType fromByte$AMSKit_fullRelease(byte r3) {
                    r2 = this;
                    hi.a r2 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.getEntries()
                    java.util.Iterator r2 = r2.iterator()
                L8:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L1b
                    java.lang.Object r0 = r2.next()
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r0 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType) r0
                    byte r1 = r0.getValue$AMSKit_fullRelease()
                    if (r1 != r3) goto L8
                    return r0
                L1b:
                    java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                    java.lang.String r3 = "Collection contains no element matching the predicate."
                    r2.<init>(r3)
                    throw r2
            }
        }

        private static final /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType[] $values() {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.None
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r1 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.f51804V1
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r2 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.V1_5
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType[] r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType
                java.lang.String r1 = "None"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.None = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType
                java.lang.String r1 = "V1"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.f51804V1 = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType
                java.lang.String r1 = "V1_5"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.V1_5 = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType[] r0 = $values()
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.$ENTRIES = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType$Companion r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.Companion = r0
                return
        }

        private AnisetteType(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType fromByte$AMSKit_fullRelease(byte r1) {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType$Companion r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.Companion
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r1 = r0.fromByte$AMSKit_fullRelease(r1)
                return r1
        }

        public static p169hi.a<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType> r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType r1 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType[] values() {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType[] r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$AnisetteType[] r0 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType[]) r0
                return r0
        }

        public final byte getValue$AMSKit_fullRelease() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\b\t\n\u000b\f\r\u000e\u000fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "", "internal", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "<init>", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "StringEncoding", "MapEncoding", "Utf8String", "Raw", "Json", "Plist", "Percent", "NativeEnum", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class Encoding {
        private final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum internal;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Json;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Json extends com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.MapEncoding {
            public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Json INSTANCE = null;

            static {
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Json r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Json
                    r0.<init>()
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Json.INSTANCE = r0
                    return
            }

            private Json() {
                    r2 = this;
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Json
                    r1 = 0
                    r2.<init>(r0, r1)
                    return
            }

            public boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Json
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    r0 = 916364697(0x369e9d99, float:4.7271137E-6)
                    return r0
            }

            public java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "Json"
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "e", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "<init>", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;)V", "getE$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Json;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Percent;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Plist;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static abstract class MapEncoding extends com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum f51805e;

            private MapEncoding(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum r2) {
                    r1 = this;
                    r0 = 0
                    r1.<init>(r2, r0)
                    r1.f51805e = r2
                    return
            }

            public /* synthetic */ MapEncoding(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum r1, kotlin.jvm.internal.C5263g r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum getE$AMSKit_fullRelease() {
                    r0 = this;
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = r0.f51805e
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue", "()B", "Json", "Plist", "Raw", "Utf8String", "Percent", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final enum NativeEnum extends java.lang.Enum<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum> {
            private static final /* synthetic */ p169hi.a $ENTRIES = null;
            private static final /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum[] $VALUES = null;
            public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum Json = null;
            public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum Percent = null;
            public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum Plist = null;
            public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum Raw = null;
            public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum Utf8String = null;
            private final byte value;

            private static final /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum[] $values() {
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Json
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r1 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Plist
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r2 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Raw
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r3 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Utf8String
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r4 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Percent
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum[] r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum[]{r0, r1, r2, r3, r4}
                    return r0
            }

            static {
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum
                    java.lang.String r1 = "Json"
                    r2 = 0
                    r3 = 1
                    r0.<init>(r1, r2, r3)
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Json = r0
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum
                    java.lang.String r1 = "Plist"
                    r4 = 3
                    r0.<init>(r1, r3, r4)
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Plist = r0
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum
                    java.lang.String r1 = "Raw"
                    r3 = 2
                    r0.<init>(r1, r3, r2)
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Raw = r0
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum
                    java.lang.String r1 = "Utf8String"
                    r2 = 4
                    r0.<init>(r1, r4, r2)
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Utf8String = r0
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum
                    java.lang.String r1 = "Percent"
                    r0.<init>(r1, r2, r3)
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Percent = r0
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum[] r0 = $values()
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.$VALUES = r0
                    hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.$ENTRIES = r0
                    return
            }

            private NativeEnum(java.lang.String r1, int r2, byte r3) {
                    r0 = this;
                    r0.<init>(r1, r2)
                    r0.value = r3
                    return
            }

            public static p169hi.a<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum> getEntries() {
                    hi.a r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.$ENTRIES
                    return r0
            }

            public static com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum valueOf(java.lang.String r1) {
                    java.lang.Class<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum> r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.class
                    java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r1 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum) r1
                    return r1
            }

            public static com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum[] values() {
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum[] r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.$VALUES
                    java.lang.Object r0 = r0.clone()
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum[] r0 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum[]) r0
                    return r0
            }

            public final byte getValue() {
                    r0 = this;
                    byte r0 = r0.value
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Percent;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Percent extends com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.MapEncoding {
            public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Percent INSTANCE = null;

            static {
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Percent r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Percent
                    r0.<init>()
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Percent.INSTANCE = r0
                    return
            }

            private Percent() {
                    r2 = this;
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Percent
                    r1 = 0
                    r2.<init>(r0, r1)
                    return
            }

            public boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Percent
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    r0 = 1240345076(0x49ee29f4, float:1951038.5)
                    return r0
            }

            public java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "Percent"
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Plist;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Plist extends com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.MapEncoding {
            public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Plist INSTANCE = null;

            static {
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Plist r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Plist
                    r0.<init>()
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Plist.INSTANCE = r0
                    return
            }

            private Plist() {
                    r2 = this;
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Plist
                    r1 = 0
                    r2.<init>(r0, r1)
                    return
            }

            public boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Plist
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    r0 = -1652138371(0xffffffff9d865e7d, float:-3.5567203E-21)
                    return r0
            }

            public java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "Plist"
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;", "contentType", "", "<init>", "(Ljava/lang/String;)V", "getContentType", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Raw extends com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.StringEncoding {
            private final java.lang.String contentType;

            public Raw(java.lang.String r3) {
                    r2 = this;
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Raw
                    r1 = 0
                    r2.<init>(r0, r1)
                    r2.contentType = r3
                    return
            }

            public static /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Raw copy$default(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Raw r0, java.lang.String r1, int r2, java.lang.Object r3) {
                    r2 = r2 & 1
                    if (r2 == 0) goto L6
                    java.lang.String r1 = r0.contentType
                L6:
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Raw r0 = r0.copy(r1)
                    return r0
            }

            public final java.lang.String component1() {
                    r0 = this;
                    java.lang.String r0 = r0.contentType
                    return r0
            }

            public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Raw copy(java.lang.String r1) {
                    r0 = this;
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Raw r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Raw
                    r0.<init>(r1)
                    return r0
            }

            public boolean equals(java.lang.Object r4) {
                    r3 = this;
                    r0 = 1
                    if (r3 != r4) goto L4
                    return r0
                L4:
                    boolean r1 = r4 instanceof com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Raw
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Raw r4 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Raw) r4
                    java.lang.String r3 = r3.contentType
                    java.lang.String r4 = r4.contentType
                    boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                    if (r3 != 0) goto L17
                    return r2
                L17:
                    return r0
            }

            public final java.lang.String getContentType() {
                    r0 = this;
                    java.lang.String r0 = r0.contentType
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    java.lang.String r0 = r0.contentType
                    if (r0 != 0) goto L6
                    r0 = 0
                    return r0
                L6:
                    int r0 = r0.hashCode()
                    return r0
            }

            public java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "Raw(contentType="
                    r0.<init>(r1)
                    java.lang.String r2 = r2.contentType
                    r1 = 41
                    java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding;", "e", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "<init>", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;)V", "getE$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$NativeEnum;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Raw;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Utf8String;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static abstract class StringEncoding extends com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum f51806e;

            private StringEncoding(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum r2) {
                    r1 = this;
                    r0 = 0
                    r1.<init>(r2, r0)
                    r1.f51806e = r2
                    return
            }

            public /* synthetic */ StringEncoding(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum r1, kotlin.jvm.internal.C5263g r2) {
                    r0 = this;
                    r0.<init>(r1)
                    return
            }

            public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum getE$AMSKit_fullRelease() {
                    r0 = this;
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = r0.f51806e
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$Utf8String;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Utf8String extends com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.StringEncoding {
            public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Utf8String INSTANCE = null;

            static {
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Utf8String r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Utf8String
                    r0.<init>()
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Utf8String.INSTANCE = r0
                    return
            }

            private Utf8String() {
                    r2 = this;
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum.Utf8String
                    r1 = 0
                    r2.<init>(r0, r1)
                    return
            }

            public boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Utf8String
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    r0 = -264647981(0xfffffffff039cad3, float:-2.299997E29)
                    return r0
            }

            public java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "Utf8String"
                    return r0
            }
        }

        private Encoding(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum r1) {
                r0 = this;
                r0.<init>()
                r0.internal = r1
                return
        }

        public /* synthetic */ Encoding(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum r1, kotlin.jvm.internal.C5263g r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.NativeEnum getInternal$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r0 = r0.internal
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;", "", "buyParams", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "<init>", "(Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "getBuyParams", "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FPDIInfo {
        private final com.apple.mediaservices.amskit.datastorage.AMSAnyMap buyParams;

        public FPDIInfo() {
                r2 = this;
                r0 = 0
                r1 = 1
                r2.<init>(r0, r1, r0)
                return
        }

        public FPDIInfo(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1) {
                r0 = this;
                r0.<init>()
                r0.buyParams = r1
                return
        }

        public /* synthetic */ FPDIInfo(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, int r2, kotlin.jvm.internal.C5263g r3) {
                r0 = this;
                r2 = r2 & 1
                if (r2 == 0) goto L5
                r1 = 0
            L5:
                r0.<init>(r1)
                return
        }

        public static /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.FPDIInfo copy$default(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.FPDIInfo r0, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1, int r2, java.lang.Object r3) {
                r2 = r2 & 1
                if (r2 == 0) goto L6
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r0.buyParams
            L6:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$FPDIInfo r0 = r0.copy(r1)
                return r0
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap component1() {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.buyParams
                return r0
        }

        public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.FPDIInfo copy(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1) {
                r0 = this;
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$FPDIInfo r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$FPDIInfo
                r0.<init>(r1)
                return r0
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.FPDIInfo
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$FPDIInfo r4 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.FPDIInfo) r4
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3 = r3.buyParams
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4 = r4.buyParams
                boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                if (r3 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap getBuyParams() {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.buyParams
                return r0
        }

        public int hashCode() {
                r0 = this;
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.buyParams
                if (r0 != 0) goto L6
                r0 = 0
                return r0
            L6:
                int r0 = r0.hashCode()
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FPDIInfo(buyParams="
                r0.<init>(r1)
                com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r2.buyParams
                r0.append(r2)
                r2 = 41
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue$AMSKit_fullRelease", "()I", "Connect", "Delete", "Get", "Head", "Options", "Patch", "Post", "Put", "Trace", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum IHTTPMethod extends java.lang.Enum<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod Connect = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod Delete = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod Get = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod Head = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod Options = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod Patch = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod Post = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod Put = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod Trace = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod[] $values() {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Connect
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r1 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Delete
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r2 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Get
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r3 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Head
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r4 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Options
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r5 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Patch
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r6 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Post
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r7 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Put
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r8 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Trace
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod[] r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod[]{r0, r1, r2, r3, r4, r5, r6, r7, r8}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod
                java.lang.String r1 = "Connect"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Connect = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod
                java.lang.String r1 = "Delete"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Delete = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod
                java.lang.String r1 = "Get"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Get = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod
                java.lang.String r1 = "Head"
                r2 = 3
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Head = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod
                java.lang.String r1 = "Options"
                r2 = 4
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Options = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod
                java.lang.String r1 = "Patch"
                r2 = 5
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Patch = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod
                java.lang.String r1 = "Post"
                r2 = 6
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Post = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod
                java.lang.String r1 = "Put"
                r2 = 7
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Put = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod
                java.lang.String r1 = "Trace"
                r2 = 8
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Trace = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod[] r0 = $values()
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.$ENTRIES = r0
                return
        }

        private IHTTPMethod(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod> r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r1 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod[] values() {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod[] r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod[] r0 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod[]) r0
                return r0
        }

        public final int getValue$AMSKit_fullRelease() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;", "", "value", "", "<init>", "(Ljava/lang/String;IB)V", "getValue$AMSKit_fullRelease", "()B", "None", "Normal", "Prime", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum MescalType extends java.lang.Enum<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType None = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType Normal = null;
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType Prime = null;
        private final byte value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType[] $values() {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType.None
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType r1 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType.Normal
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType r2 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType.Prime
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType[] r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType
                java.lang.String r1 = "None"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType.None = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType
                java.lang.String r1 = "Normal"
                r2 = 1
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType.Normal = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType
                java.lang.String r1 = "Prime"
                r2 = 2
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType.Prime = r0
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType[] r0 = $values()
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType.$ENTRIES = r0
                return
        }

        private MescalType(java.lang.String r1, int r2, byte r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType> r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType r1 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType[] values() {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType[] r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$MescalType[] r0 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType[]) r0
                return r0
        }

        public final byte getValue$AMSKit_fullRelease() {
                r0 = this;
                byte r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;", "", "native", "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;)V", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Options;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Options {
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options.Companion Companion = null;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        private final com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Options f10native;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0087H¢\u0006\u0004\b\u000e\u0010\u000fJA\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u0014\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options$Companion;", "", "<init>", "()V", "Ljava/net/URL;", "url", "Lcom/apple/mediaservices/amskit/bag/BagService;", "bagService", "Lkotlin/Function1;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;", "", "cb", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;", "build", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Loi/l;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "bundleInfo", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;Loi/l;)Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            private final java.lang.Object build$$forInline(java.net.URL r1, com.apple.mediaservices.amskit.bag.BagService r2, p308oi.l<? super com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder, kotlin.Unit> r3, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options>> r4) {
                    r0 = this;
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder$Companion r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder.Companion
                    java.lang.Object r0 = r0.make(r1, r2, r4)
                    com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
                    boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                    if (r1 == 0) goto L22
                    com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
                    java.lang.Object r0 = r0.getValue()
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r0 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder) r0
                    r3.invoke(r0)
                    com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options r0 = r0.build()
                    com.apple.mediaservices.amskit.bindings.Expected r0 = r1.success(r0)
                    return r0
                L22:
                    boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                    if (r1 == 0) goto L33
                    com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
                    com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
                    com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                    com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r0)
                    return r0
                L33:
                    ai.n r0 = new ai.n
                    r0.<init>()
                    throw r0
            }

            public static /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options build$default(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options.Companion r0, java.net.URL r1, com.apple.mediaservices.amskit.bag.Bag r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, p308oi.l r4, int r5, java.lang.Object r6) {
                    r0 = r5 & 8
                    if (r0 == 0) goto L6
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion$build$3 r4 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion$build$3.INSTANCE
                L6:
                    java.lang.String r0 = "url"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "bag"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "bundleInfo"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "cb"
                    kotlin.jvm.internal.l.g(r4, r0)
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder
                    r0.<init>(r1, r2, r3)
                    r4.invoke(r0)
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options r0 = r0.build()
                    return r0
            }

            public static java.lang.Object build$default(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options.Companion r0, java.net.URL r1, com.apple.mediaservices.amskit.bag.BagService r2, p308oi.l r3, kotlin.coroutines.Continuation r4, int r5, java.lang.Object r6) {
                    r0 = r5 & 4
                    if (r0 == 0) goto L6
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion$build$2 r3 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion$build$2.INSTANCE
                L6:
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder$Companion r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder.Companion
                    java.lang.Object r0 = r0.make(r1, r2, r4)
                    com.apple.mediaservices.amskit.bindings.Expected r0 = (com.apple.mediaservices.amskit.bindings.Expected) r0
                    boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                    if (r1 == 0) goto L28
                    com.apple.mediaservices.amskit.bindings.Expected$Success r0 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r0
                    java.lang.Object r0 = r0.getValue()
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r0 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder) r0
                    r3.invoke(r0)
                    com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options r0 = r0.build()
                    com.apple.mediaservices.amskit.bindings.Expected r0 = r1.success(r0)
                    return r0
                L28:
                    boolean r1 = r0 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                    if (r1 == 0) goto L39
                    com.apple.mediaservices.amskit.bindings.Expected$Failure r0 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r0
                    com.apple.mediaservices.amskit.AMSException r0 = r0.getException()
                    com.apple.mediaservices.amskit.bindings.Expected$Companion r1 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                    com.apple.mediaservices.amskit.bindings.Expected r0 = r1.failure(r0)
                    return r0
                L39:
                    ai.n r0 = new ai.n
                    r0.<init>()
                    throw r0
            }

            public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options build(java.net.URL r1, com.apple.mediaservices.amskit.bag.Bag r2, com.apple.mediaservices.amskit.AndroidBundleInfo r3, p308oi.l<? super com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder, kotlin.Unit> r4) {
                    r0 = this;
                    java.lang.String r0 = "url"
                    kotlin.jvm.internal.l.g(r1, r0)
                    java.lang.String r0 = "bag"
                    kotlin.jvm.internal.l.g(r2, r0)
                    java.lang.String r0 = "bundleInfo"
                    kotlin.jvm.internal.l.g(r3, r0)
                    java.lang.String r0 = "cb"
                    kotlin.jvm.internal.l.g(r4, r0)
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder
                    r0.<init>(r1, r2, r3)
                    r4.invoke(r0)
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options r0 = r0.build()
                    return r0
            }

            public final java.lang.Object build(java.net.URL r5, com.apple.mediaservices.amskit.bag.BagService r6, p308oi.l<? super com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder, kotlin.Unit> r7, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options>> r8) {
                    r4 = this;
                    boolean r0 = r8 instanceof com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion$build$1
                    if (r0 == 0) goto L13
                    r0 = r8
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion$build$1 r0 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion$build$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion$build$1 r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion$build$1
                    r0.<init>(r4, r8)
                L18:
                    java.lang.Object r4 = r0.result
                    fi.a r8 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r0.label
                    r2 = 1
                    if (r1 == 0) goto L34
                    if (r1 != r2) goto L2c
                    java.lang.Object r5 = r0.L$0
                    r7 = r5
                    oi.l r7 = (p308oi.l) r7
                    p020ai.r.b(r4)
                    goto L44
                L2c:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L34:
                    p020ai.r.b(r4)
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder$Companion r4 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder.Companion
                    r0.L$0 = r7
                    r0.label = r2
                    java.lang.Object r4 = r4.make(r5, r6, r0)
                    if (r4 != r8) goto L44
                    return r8
                L44:
                    com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
                    boolean r5 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Success
                    if (r5 == 0) goto L60
                    com.apple.mediaservices.amskit.bindings.Expected$Success r4 = (com.apple.mediaservices.amskit.bindings.Expected.Success) r4
                    java.lang.Object r4 = r4.getValue()
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r4 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder) r4
                    r7.invoke(r4)
                    com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options r4 = r4.build()
                    com.apple.mediaservices.amskit.bindings.Expected r4 = r5.success(r4)
                    return r4
                L60:
                    boolean r5 = r4 instanceof com.apple.mediaservices.amskit.bindings.Expected.Failure
                    if (r5 == 0) goto L71
                    com.apple.mediaservices.amskit.bindings.Expected$Failure r4 = (com.apple.mediaservices.amskit.bindings.Expected.Failure) r4
                    com.apple.mediaservices.amskit.AMSException r4 = r4.getException()
                    com.apple.mediaservices.amskit.bindings.Expected$Companion r5 = com.apple.mediaservices.amskit.bindings.Expected.Companion
                    com.apple.mediaservices.amskit.bindings.Expected r4 = r5.failure(r4)
                    return r4
                L71:
                    ai.n r4 = new ai.n
                    r4.<init>()
                    throw r4
            }
        }

        static {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options.Companion = r0
                return
        }

        public Options(com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Options r2) {
                r1 = this;
                java.lang.String r0 = "native"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.f10native = r2
                return
        }

        public final com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Options getNative$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings$Options r0 = r0.f10native
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 Q2\u00020\u0001:\u0001QB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020%2\u0006\u0010J\u001a\u00020KJ\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020L2\u0006\u0010J\u001a\u00020KJ\u0016\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020M2\u0006\u0010J\u001a\u00020NJ\u0018\u0010O\u001a\u00020H2\u0006\u0010P\u001a\u00020%2\b\u0010\u000f\u001a\u0004\u0018\u00010%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00108G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00168G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00168G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0019\"\u0004\b\u001e\u0010\u001bR$\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u001f8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010&\u001a\u0004\u0018\u00010%2\b\u0010\u000f\u001a\u0004\u0018\u00010%8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010+\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u00168G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR$\u0010/\u001a\u00020.2\u0006\u0010\u000f\u001a\u00020.8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u00105\u001a\u0004\u0018\u0001042\b\u0010\u000f\u001a\u0004\u0018\u0001048G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010;\u001a\u00020:2\u0006\u0010\u000f\u001a\u00020:8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00078G@FX\u0086\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010D\u001a\u0004\u0018\u00010%2\b\u0010\u000f\u001a\u0004\u0018\u00010%8G@FX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010(\"\u0004\bF\u0010*¨\u0006R"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;", "", "nativeOptionsBuilder", "Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/EncodeHTTPRequestTaskOptionsBuilder;)V", "url", "Ljava/net/URL;", "bag", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/Bag;Lcom/apple/mediaservices/amskit/AndroidBundleInfo;)V", "build", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Options;", "value", "Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "account", "getAccount", "()Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "setAccount", "(Lcom/apple/mediaservices/amskit/accounts/MediaAccount;)V", "", "alwaysAddCacheBuster", "getAlwaysAddCacheBuster", "()Z", "setAlwaysAddCacheBuster", "(Z)V", "alwaysSendDeviceGUID", "getAlwaysSendDeviceGUID", "setAlwaysSendDeviceGUID", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;", "anisetteType", "getAnisetteType", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;", "setAnisetteType", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$AnisetteType;)V", "", "cachePolicyHeader", "getCachePolicyHeader", "()Ljava/lang/String;", "setCachePolicyHeader", "(Ljava/lang/String;)V", "ignoreFairPlay", "getIgnoreFairPlay", "setIgnoreFairPlay", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;", "mescalType", "getMescalType", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;", "setMescalType", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$MescalType;)V", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;", "fpdi", "getFpdi", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;", "setFpdi", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$FPDIInfo;)V", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "method", "getMethod", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "setMethod", "(Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;)V", "getUrl", "()Ljava/net/URL;", "setUrl", "(Ljava/net/URL;)V", "userAgentSuffix", "getUserAgentSuffix", "setUserAgentSuffix", "withBody", "", "body", "encoding", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$StringEncoding;", "", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Encoding$MapEncoding;", "withHeader", "key", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class OptionsBuilder {
        public static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder.Companion Companion = null;
        private final com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder nativeOptionsBuilder;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0087@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$OptionsBuilder;", "url", "Ljava/net/URL;", "bagService", "Lcom/apple/mediaservices/amskit/bag/BagService;", "(Ljava/net/URL;Lcom/apple/mediaservices/amskit/bag/BagService;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public static /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder a(com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0) {
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r0 = make$lambda$0(r0)
                    return r0
            }

            private static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder make$lambda$0(com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r2) {
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder
                    kotlin.jvm.internal.l.d(r2)
                    r1 = 0
                    r0.<init>(r2, r1)
                    return r0
            }

            public final java.lang.Object make(java.net.URL r5, com.apple.mediaservices.amskit.bag.BagService r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder>> r7) {
                    r4 = this;
                    boolean r0 = r7 instanceof com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1
                    if (r0 == 0) goto L13
                    r0 = r7
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1 r0 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1 r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder$Companion$make$1
                    r0.<init>(r4, r7)
                L18:
                    java.lang.Object r4 = r0.result
                    fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r0.label
                    r2 = 1
                    if (r1 == 0) goto L2f
                    if (r1 != r2) goto L27
                    p020ai.r.b(r4)
                    goto L64
                L27:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L2f:
                    p020ai.r.b(r4)
                    com.apple.mediaservices.amskit.bindings.AMSURL$Companion r4 = com.apple.mediaservices.amskit.bindings.AMSURL.Companion
                    java.lang.String r5 = r5.toString()
                    java.lang.String r1 = "toString(...)"
                    kotlin.jvm.internal.l.f(r5, r1)
                    com.apple.mediaservices.amskit.bindings.ExpectedAMSURL r4 = r4.parse(r5)
                    com.apple.mediaservices.amskit.bindings.Expected r4 = r4.toExpected()
                    java.lang.Object r4 = r4.getOrThrow()
                    com.apple.mediaservices.amskit.bindings.AMSURL r4 = (com.apple.mediaservices.amskit.bindings.AMSURL) r4
                    java.lang.String r5 = "null cannot be cast to non-null type com.apple.mediaservices.amskit.bag.BagServiceImpl"
                    kotlin.jvm.internal.l.e(r6, r5)
                    com.apple.mediaservices.amskit.bag.BagServiceImpl r6 = (com.apple.mediaservices.amskit.bag.BagServiceImpl) r6
                    com.apple.mediaservices.amskit.bindings.BagService r5 = r6.getBag()
                    com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilderTask r4 = com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder.make(r4, r5)
                    r0.label = r2
                    r5 = 0
                    java.lang.Object r4 = r4.await(r5, r0)
                    if (r4 != r7) goto L64
                    return r7
                L64:
                    com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
                    I.h1 r5 = new I.h1
                    r6 = 4
                    r5.<init>(r6)
                    com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r5)
                    return r4
            }
        }

        static {
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder$Companion r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$OptionsBuilder$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.OptionsBuilder.Companion = r0
                return
        }

        private OptionsBuilder(com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r1) {
                r0 = this;
                r0.<init>()
                r0.nativeOptionsBuilder = r1
                return
        }

        public /* synthetic */ OptionsBuilder(com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r1, kotlin.jvm.internal.C5263g r2) {
                r0 = this;
                r0.<init>(r1)
                return
        }

        public OptionsBuilder(java.net.URL r4, com.apple.mediaservices.amskit.bag.Bag r5, com.apple.mediaservices.amskit.AndroidBundleInfo r6) {
                r3 = this;
                java.lang.String r0 = "url"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "bag"
                kotlin.jvm.internal.l.g(r5, r0)
                java.lang.String r0 = "bundleInfo"
                kotlin.jvm.internal.l.g(r6, r0)
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0 = new com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder
                com.apple.mediaservices.amskit.bindings.AMSURL$Companion r1 = com.apple.mediaservices.amskit.bindings.AMSURL.Companion
                java.lang.String r4 = r4.toString()
                java.lang.String r2 = "toString(...)"
                kotlin.jvm.internal.l.f(r4, r2)
                com.apple.mediaservices.amskit.bindings.ExpectedAMSURL r4 = r1.parse(r4)
                com.apple.mediaservices.amskit.bindings.Expected r4 = r4.toExpected()
                java.lang.Object r4 = r4.getOrThrow()
                com.apple.mediaservices.amskit.bindings.AMSURL r4 = (com.apple.mediaservices.amskit.bindings.AMSURL) r4
                com.apple.mediaservices.amskit.bag.BagImpl r5 = (com.apple.mediaservices.amskit.bag.BagImpl) r5
                com.apple.mediaservices.amskit.bindings.IBag r5 = r5.getBag()
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r1 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r6 = r1.invoke(r6)
                r0.<init>(r4, r5, r6)
                r3.<init>(r0)
                return
        }

        public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options build() {
                r2 = this;
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Options
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r2 = r2.nativeOptionsBuilder
                com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings$Options r2 = r2.build()
                java.lang.String r1 = "build(...)"
                kotlin.jvm.internal.l.f(r2, r1)
                r0.<init>(r2)
                return r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.accounts.MediaAccount getAccount() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final boolean getAlwaysAddCacheBuster() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final boolean getAlwaysSendDeviceGUID() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType getAnisetteType() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getCachePolicyHeader() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.FPDIInfo getFpdi() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final boolean getIgnoreFairPlay() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType getMescalType() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod getMethod() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.net.URL getUrl() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        @p020ai.InterfaceC2824d
        public final java.lang.String getUserAgentSuffix() {
                r0 = this;
                ai.o r0 = new ai.o
                r0.<init>()
                throw r0
        }

        public final void setAccount(com.apple.mediaservices.amskit.accounts.MediaAccount r1) {
                r0 = this;
                if (r1 == 0) goto Lc
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0 = r0.nativeOptionsBuilder
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1 = r1.getInternal$AMSKit_fullRelease()
                r0.withAccount(r1)
                return
            Lc:
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0 = r0.nativeOptionsBuilder
                com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.setAccountToNull(r0)
                return
        }

        public final void setAlwaysAddCacheBuster(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0 = r0.nativeOptionsBuilder
                r0.withAlwaysAddCacheBuster(r1)
                return
        }

        public final void setAlwaysSendDeviceGUID(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0 = r0.nativeOptionsBuilder
                r0.withAlwaysSendDeviceGUID(r1)
                return
        }

        public final void setAnisetteType(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnisetteType r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r1 = r1.nativeOptionsBuilder
                byte r2 = r2.getValue$AMSKit_fullRelease()
                r1.withAnisetteType(r2)
                return
        }

        public final void setCachePolicyHeader(java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0 = r0.nativeOptionsBuilder
                r0.withCachePolicyHeader(r1)
                return
        }

        public final void setFpdi(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.FPDIInfo r1) {
                r0 = this;
                if (r1 != 0) goto Ld
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0 = r0.nativeOptionsBuilder
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$Optional r1 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$Optional
                r1.<init>()
                r0.withFairPlayProviderIdentity(r1)
                return
            Ld:
                r1.getBuyParams()
                com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1 = new com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl
                r1.<init>()
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0 = r0.nativeOptionsBuilder
                r0.withFairPlayProviderIdentity(r1)
                return
        }

        public final void setIgnoreFairPlay(boolean r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0 = r0.nativeOptionsBuilder
                r0.withIgnoreFairPlay(r1)
                return
        }

        public final void setMescalType(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.MescalType r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r1 = r1.nativeOptionsBuilder
                byte r2 = r2.getValue$AMSKit_fullRelease()
                r1.withMescalType(r2)
                return
        }

        public final void setMethod(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod r2) {
                r1 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r1 = r1.nativeOptionsBuilder
                int r2 = r2.getValue$AMSKit_fullRelease()
                r1.withMethod(r2)
                return
        }

        public final void setUrl(java.net.URL r3) {
                r2 = this;
                java.lang.String r0 = "value"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.bindings.AMSURL$Companion r0 = com.apple.mediaservices.amskit.bindings.AMSURL.Companion
                java.lang.String r3 = r3.toString()
                java.lang.String r1 = "toString(...)"
                kotlin.jvm.internal.l.f(r3, r1)
                com.apple.mediaservices.amskit.bindings.ExpectedAMSURL r3 = r0.parse(r3)
                com.apple.mediaservices.amskit.bindings.Expected r3 = r3.toExpected()
                java.lang.Object r3 = r3.getOrThrow()
                com.apple.mediaservices.amskit.bindings.AMSURL r3 = (com.apple.mediaservices.amskit.bindings.AMSURL) r3
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r2 = r2.nativeOptionsBuilder
                r2.withURL(r3)
                return
        }

        public final void setUserAgentSuffix(java.lang.String r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0 = r0.nativeOptionsBuilder
                r0.withUserAgentSuffix(r1)
                return
        }

        public final void withBody(com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2, com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.MapEncoding r3) {
                r1 = this;
                java.lang.String r0 = "body"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.String r0 = "encoding"
                kotlin.jvm.internal.l.g(r3, r0)
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r1 = r1.nativeOptionsBuilder
                com.apple.mediaservices.amskit.datastorage.AMSAny r0 = new com.apple.mediaservices.amskit.datastorage.AMSAny
                r0.<init>(r2)
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r2 = r0.getInternal$AMSKit_fullRelease()
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r3 = r3.getInternal$AMSKit_fullRelease()
                byte r3 = r3.getValue()
                r1.withBody(r2, r3)
                return
        }

        public final void withBody(java.lang.String r3, com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.StringEncoding r4) {
                r2 = this;
                java.lang.String r0 = "body"
                kotlin.jvm.internal.l.g(r3, r0)
                java.lang.String r0 = "encoding"
                kotlin.jvm.internal.l.g(r4, r0)
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0 = r2.nativeOptionsBuilder
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl$Companion r1 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.Companion
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r3 = r1.fromString(r3)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r1 = r4.getInternal$AMSKit_fullRelease()
                byte r1 = r1.getValue()
                r0.withBody(r3, r1)
                boolean r3 = r4 instanceof com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Raw
                if (r3 == 0) goto L2e
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r2 = r2.nativeOptionsBuilder
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Raw r4 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Raw) r4
                java.lang.String r3 = r4.getContentType()
                java.lang.String r4 = "Content-Type"
                r2.withHeader(r4, r3)
            L2e:
                return
        }

        public final void withBody(byte[] r4, com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.StringEncoding r5) {
                r3 = this;
                java.lang.String r0 = "body"
                kotlin.jvm.internal.l.g(r4, r0)
                java.lang.String r0 = "encoding"
                kotlin.jvm.internal.l.g(r5, r0)
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r0 = r3.nativeOptionsBuilder
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl$Companion r1 = com.apple.mediaservices.amskit.datastorage.AMSAnyImpl.Companion
                int r2 = r4.length
                com.apple.mediaservices.amskit.datastorage.AMSAnyImpl r4 = r1.fromDataBuffer(r4, r2)
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$NativeEnum r1 = r5.getInternal$AMSKit_fullRelease()
                byte r1 = r1.getValue()
                r0.withBody(r4, r1)
                boolean r4 = r5 instanceof com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Raw
                if (r4 == 0) goto L2f
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r3 = r3.nativeOptionsBuilder
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Encoding$Raw r5 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Encoding.Raw) r5
                java.lang.String r4 = r5.getContentType()
                java.lang.String r5 = "Content-Type"
                r3.withHeader(r5, r4)
            L2f:
                return
        }

        public final void withHeader(java.lang.String r2, java.lang.String r3) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder r1 = r1.nativeOptionsBuilder
                r1.withHeader(r2, r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b0\b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0011\u0010$\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0014\u0010#R\u0011\u0010(\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$Result;", "", "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;", "native", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;)V", "", "key", "LFj/i;", "getHeader", "(Ljava/lang/String;)LFj/i;", "Lkotlin/Pair;", "getAllHeaders", "()LFj/i;", "", "array", "", "offset", "length", "", "getBody", "([BII)V", "Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/EncodeHttpRequestBindings$Result;", "", "bodySize", "J", "getBodySize", "()J", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "method", "Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "getMethod", "()Lcom/apple/mediaservices/amskit/network/EncodeHTTPRequestTask$IHTTPMethod;", "()[B", "body", "Ljava/net/URL;", "getUrl", "()Ljava/net/URL;", "url", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Result {
        private final long bodySize;
        private final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod method;

        /* JADX INFO: renamed from: native, reason: not valid java name */
        private final com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Result f11native;

        public Result(com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Result r3) {
                r2 = this;
                java.lang.String r0 = "native"
                kotlin.jvm.internal.l.g(r3, r0)
                r2.<init>()
                r2.f11native = r3
                int r0 = r3.getBodySize()
                long r0 = (long) r0
                r2.bodySize = r0
                int r3 = r3.getMethod()
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Connect
                int r1 = r0.getValue$AMSKit_fullRelease()
                if (r3 != r1) goto L1e
                goto L65
            L1e:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Delete
                int r1 = r0.getValue$AMSKit_fullRelease()
                if (r3 != r1) goto L27
                goto L65
            L27:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Get
                int r1 = r0.getValue$AMSKit_fullRelease()
                if (r3 != r1) goto L30
                goto L65
            L30:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Head
                int r1 = r0.getValue$AMSKit_fullRelease()
                if (r3 != r1) goto L39
                goto L65
            L39:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Options
                int r1 = r0.getValue$AMSKit_fullRelease()
                if (r3 != r1) goto L42
                goto L65
            L42:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Patch
                int r1 = r0.getValue$AMSKit_fullRelease()
                if (r3 != r1) goto L4b
                goto L65
            L4b:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Post
                int r1 = r0.getValue$AMSKit_fullRelease()
                if (r3 != r1) goto L54
                goto L65
            L54:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Put
                int r1 = r0.getValue$AMSKit_fullRelease()
                if (r3 != r1) goto L5d
                goto L65
            L5d:
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod.Trace
                int r1 = r0.getValue$AMSKit_fullRelease()
                if (r3 != r1) goto L68
            L65:
                r2.method = r0
                return
            L68:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Invalid method should never occur "
                r0.<init>(r1)
                r0.append(r3)
                java.lang.String r3 = r0.toString()
                java.lang.String r3 = r3.toString()
                r2.<init>(r3)
                throw r2
        }

        public final Fj.i<kotlin.Pair<java.lang.String, java.lang.String>> getAllHeaders() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings$Result r0 = r0.f11native
                com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r0 = r0.getHeaders()
                Fj.i r0 = r0.asSequence()
                return r0
        }

        public final void getBody(byte[] r2, int r3, int r4) {
                r1 = this;
                java.lang.String r0 = "array"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings$Result r1 = r1.f11native
                org.bytedeco.javacpp.BytePointer r1 = r1.getBody()
                r1.get(r2, r3, r4)     // Catch: java.lang.Throwable -> L12
                r1.close()
                return
            L12:
                r2 = move-exception
                throw r2     // Catch: java.lang.Throwable -> L14
            L14:
                r3 = move-exception
                N5.b0.b(r1, r2)
                throw r3
        }

        public final byte[] getBody() {
                r2 = this;
                com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings$Result r0 = r2.f11native
                int r0 = r0.getBodySize()
                byte[] r0 = new byte[r0]
                com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings$Result r2 = r2.f11native
                org.bytedeco.javacpp.BytePointer r2 = r2.getBody()
                r2.get(r0)     // Catch: java.lang.Throwable -> L15
                r2.close()
                return r0
            L15:
                r0 = move-exception
                throw r0     // Catch: java.lang.Throwable -> L17
            L17:
                r1 = move-exception
                N5.b0.b(r2, r0)
                throw r1
        }

        public final long getBodySize() {
                r2 = this;
                long r0 = r2.bodySize
                return r0
        }

        public final Fj.i<java.lang.String> getHeader(java.lang.String r2) {
                r1 = this;
                java.lang.String r0 = "key"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings$Result r1 = r1.f11native
                com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap r1 = r1.getHeaders()
                Fj.i r1 = r1.asSequence(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.IHTTPMethod getMethod() {
                r0 = this;
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$IHTTPMethod r0 = r0.method
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Result getNative$AMSKit_fullRelease() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings$Result r0 = r0.f11native
                return r0
        }

        public final java.net.URL getUrl() {
                r1 = this;
                java.net.URL r0 = new java.net.URL
                com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings$Result r1 = r1.f11native
                java.lang.String r1 = r1.getURL()
                r0.<init>(r1)
                return r0
        }
    }

    /* JADX INFO: renamed from: com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$perform$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @p150gi.e(c = "com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask", f = "EncodeHTTPRequestTask.kt", l = {330}, m = "perform")
    public static final class AnonymousClass1 extends p150gi.c {
        int label;
        /* synthetic */ java.lang.Object result;
        final /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask this$0;

        public AnonymousClass1(com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask r1, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnonymousClass1> r2) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.result = r2
                int r2 = r1.label
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.label = r2
                com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask r2 = r1.this$0
                r0 = 0
                java.lang.Object r1 = r2.perform(r0, r0, r1)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask
            r0.<init>()
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.INSTANCE = r0
            return
    }

    private EncodeHTTPRequestTask() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Result a(com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Result r0) {
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Result r0 = perform$lambda$0(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Result perform$lambda$0(com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.Result r1) {
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Result r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$Result
            kotlin.jvm.internal.l.d(r1)
            r0.<init>(r1)
            return r0
    }

    public final java.lang.Object perform(com.apple.mediaservices.amskit.AMSKit r5, com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Options r6, kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.Result>> r7) {
            r4 = this;
            boolean r0 = r7 instanceof com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$perform$1 r0 = (com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$perform$1 r0 = new com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask$perform$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r4 = r0.result
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L2f
            if (r1 != r2) goto L27
            p020ai.r.b(r4)
            goto L4a
        L27:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2f:
            p020ai.r.b(r4)
            com.apple.mediaservices.amskit.bindings.Session r4 = r5.getSessionOrThrow()
            com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings r5 = com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings.INSTANCE
            com.apple.mediaservices.amskit.bindings.EncodeHttpRequestBindings$Options r6 = r6.getNative$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.bindings.EncodeHttpRequestResultTask r4 = r5.perform(r4, r6)
            r0.label = r2
            r5 = 0
            java.lang.Object r4 = r4.await(r5, r0)
            if (r4 != r7) goto L4a
            return r7
        L4a:
            com.apple.mediaservices.amskit.bindings.Expected r4 = (com.apple.mediaservices.amskit.bindings.Expected) r4
            I.g1 r5 = new I.g1
            r6 = 7
            r5.<init>(r6)
            com.apple.mediaservices.amskit.bindings.Expected r4 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r4, r5)
            return r4
    }
}
