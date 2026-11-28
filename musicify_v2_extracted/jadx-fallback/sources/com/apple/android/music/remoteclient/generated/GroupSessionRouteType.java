package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum GroupSessionRouteType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.GroupSessionRouteType> implements com.google.protobuf.K.c {
    private static final /* synthetic */ com.apple.android.music.remoteclient.generated.GroupSessionRouteType[] $VALUES = null;
    public static final com.apple.android.music.remoteclient.generated.GroupSessionRouteType GroupSessionRouteTypeAppleTV = null;
    public static final int GroupSessionRouteTypeAppleTV_VALUE = 11;
    public static final com.apple.android.music.remoteclient.generated.GroupSessionRouteType GroupSessionRouteTypeCarKit = null;
    public static final int GroupSessionRouteTypeCarKit_VALUE = 1;
    public static final com.apple.android.music.remoteclient.generated.GroupSessionRouteType GroupSessionRouteTypeCarPlay = null;
    public static final int GroupSessionRouteTypeCarPlay_VALUE = 2;
    public static final com.apple.android.music.remoteclient.generated.GroupSessionRouteType GroupSessionRouteTypeHomePod = null;
    public static final int GroupSessionRouteTypeHomePod_VALUE = 8;
    public static final com.apple.android.music.remoteclient.generated.GroupSessionRouteType GroupSessionRouteTypeSpeaker = null;
    public static final int GroupSessionRouteTypeSpeaker_VALUE = 5;
    public static final com.apple.android.music.remoteclient.generated.GroupSessionRouteType GroupSessionRouteTypeUnknown = null;
    public static final int GroupSessionRouteTypeUnknown_VALUE = 0;
    private static final com.apple.android.music.remoteclient.generated.GroupSessionRouteType[] VALUES = null;
    private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.GroupSessionRouteType> internalValueMap = null;
    private final int value;


    private static /* synthetic */ com.apple.android.music.remoteclient.generated.GroupSessionRouteType[] $values() {
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r0 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeUnknown
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r1 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeCarKit
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r2 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeCarPlay
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r3 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeSpeaker
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r4 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeHomePod
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r5 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeAppleTV
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType[] r0 = new com.apple.android.music.remoteclient.generated.GroupSessionRouteType[]{r0, r1, r2, r3, r4, r5}
            return r0
    }

    static {
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r0 = new com.apple.android.music.remoteclient.generated.GroupSessionRouteType
            java.lang.String r1 = "GroupSessionRouteTypeUnknown"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeUnknown = r0
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r0 = new com.apple.android.music.remoteclient.generated.GroupSessionRouteType
            java.lang.String r1 = "GroupSessionRouteTypeCarKit"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeCarKit = r0
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r0 = new com.apple.android.music.remoteclient.generated.GroupSessionRouteType
            java.lang.String r1 = "GroupSessionRouteTypeCarPlay"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeCarPlay = r0
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r0 = new com.apple.android.music.remoteclient.generated.GroupSessionRouteType
            java.lang.String r1 = "GroupSessionRouteTypeSpeaker"
            r2 = 3
            r3 = 5
            r0.<init>(r1, r2, r3)
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeSpeaker = r0
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r0 = new com.apple.android.music.remoteclient.generated.GroupSessionRouteType
            r1 = 4
            r2 = 8
            java.lang.String r4 = "GroupSessionRouteTypeHomePod"
            r0.<init>(r4, r1, r2)
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeHomePod = r0
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r0 = new com.apple.android.music.remoteclient.generated.GroupSessionRouteType
            java.lang.String r1 = "GroupSessionRouteTypeAppleTV"
            r2 = 11
            r0.<init>(r1, r3, r2)
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeAppleTV = r0
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType[] r0 = $values()
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType.$VALUES = r0
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType$1 r0 = new com.apple.android.music.remoteclient.generated.GroupSessionRouteType$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType.internalValueMap = r0
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType[] r0 = values()
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType.VALUES = r0
            return
    }

    private GroupSessionRouteType(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static com.apple.android.music.remoteclient.generated.GroupSessionRouteType forNumber(int r1) {
            if (r1 == 0) goto L24
            r0 = 1
            if (r1 == r0) goto L21
            r0 = 2
            if (r1 == r0) goto L1e
            r0 = 5
            if (r1 == r0) goto L1b
            r0 = 8
            if (r1 == r0) goto L18
            r0 = 11
            if (r1 == r0) goto L15
            r1 = 0
            return r1
        L15:
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r1 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeAppleTV
            return r1
        L18:
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r1 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeHomePod
            return r1
        L1b:
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r1 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeSpeaker
            return r1
        L1e:
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r1 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeCarPlay
            return r1
        L21:
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r1 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeCarKit
            return r1
        L24:
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r1 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.GroupSessionRouteTypeUnknown
            return r1
    }

    public static final com.google.protobuf.C4908q.e getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRUserIdentityProto.getDescriptor()
            java.util.List r0 = r0.p()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
            return r0
    }

    public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.GroupSessionRouteType> internalGetValueMap() {
            com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.GroupSessionRouteType> r0 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.internalValueMap
            return r0
    }

    @java.lang.Deprecated
    public static com.apple.android.music.remoteclient.generated.GroupSessionRouteType valueOf(int r0) {
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r0 = forNumber(r0)
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.GroupSessionRouteType valueOf(com.google.protobuf.C4908q.f r2) {
            com.google.protobuf.q$e r0 = r2.f56416d
            com.google.protobuf.q$e r1 = getDescriptor()
            if (r0 != r1) goto Lf
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType[] r0 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.VALUES
            int r2 = r2.f56413a
            r2 = r0[r2]
            return r2
        Lf:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "EnumValueDescriptor is not for this type."
            r2.<init>(r0)
            throw r2
    }

    public static com.apple.android.music.remoteclient.generated.GroupSessionRouteType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.remoteclient.generated.GroupSessionRouteType> r0 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType r1 = (com.apple.android.music.remoteclient.generated.GroupSessionRouteType) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.GroupSessionRouteType[] values() {
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType[] r0 = com.apple.android.music.remoteclient.generated.GroupSessionRouteType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.remoteclient.generated.GroupSessionRouteType[] r0 = (com.apple.android.music.remoteclient.generated.GroupSessionRouteType[]) r0
            return r0
    }

    public final com.google.protobuf.C4908q.e getDescriptorForType() {
            r0 = this;
            com.google.protobuf.q$e r0 = getDescriptor()
            return r0
    }

    @Override // com.google.protobuf.K.c
    public final int getNumber() {
            r0 = this;
            int r0 = r0.value
            return r0
    }

    public final com.google.protobuf.C4908q.f getValueDescriptor() {
            r1 = this;
            com.google.protobuf.q$e r0 = getDescriptor()
            java.util.List r0 = r0.q()
            int r1 = r1.ordinal()
            java.lang.Object r1 = r0.get(r1)
            com.google.protobuf.q$f r1 = (com.google.protobuf.C4908q.f) r1
            return r1
    }
}
