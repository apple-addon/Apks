package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum OriginType extends java.lang.Enum<com.apple.android.music.remoteclient.generated.OriginType> implements com.google.protobuf.K.c {
    private static final /* synthetic */ com.apple.android.music.remoteclient.generated.OriginType[] $VALUES = null;
    public static final com.apple.android.music.remoteclient.generated.OriginType Custom = null;
    public static final int Custom_VALUE = 2;
    public static final com.apple.android.music.remoteclient.generated.OriginType Local = null;
    public static final int Local_VALUE = 1;
    private static final com.apple.android.music.remoteclient.generated.OriginType[] VALUES = null;
    private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.OriginType> internalValueMap = null;
    private final int value;


    private static /* synthetic */ com.apple.android.music.remoteclient.generated.OriginType[] $values() {
            com.apple.android.music.remoteclient.generated.OriginType r0 = com.apple.android.music.remoteclient.generated.OriginType.Local
            com.apple.android.music.remoteclient.generated.OriginType r1 = com.apple.android.music.remoteclient.generated.OriginType.Custom
            com.apple.android.music.remoteclient.generated.OriginType[] r0 = new com.apple.android.music.remoteclient.generated.OriginType[]{r0, r1}
            return r0
    }

    static {
            com.apple.android.music.remoteclient.generated.OriginType r0 = new com.apple.android.music.remoteclient.generated.OriginType
            java.lang.String r1 = "Local"
            r2 = 0
            r3 = 1
            r0.<init>(r1, r2, r3)
            com.apple.android.music.remoteclient.generated.OriginType.Local = r0
            com.apple.android.music.remoteclient.generated.OriginType r0 = new com.apple.android.music.remoteclient.generated.OriginType
            java.lang.String r1 = "Custom"
            r2 = 2
            r0.<init>(r1, r3, r2)
            com.apple.android.music.remoteclient.generated.OriginType.Custom = r0
            com.apple.android.music.remoteclient.generated.OriginType[] r0 = $values()
            com.apple.android.music.remoteclient.generated.OriginType.$VALUES = r0
            com.apple.android.music.remoteclient.generated.OriginType$1 r0 = new com.apple.android.music.remoteclient.generated.OriginType$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.OriginType.internalValueMap = r0
            com.apple.android.music.remoteclient.generated.OriginType[] r0 = values()
            com.apple.android.music.remoteclient.generated.OriginType.VALUES = r0
            return
    }

    private OriginType(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static com.apple.android.music.remoteclient.generated.OriginType forNumber(int r1) {
            r0 = 1
            if (r1 == r0) goto Lb
            r0 = 2
            if (r1 == r0) goto L8
            r1 = 0
            return r1
        L8:
            com.apple.android.music.remoteclient.generated.OriginType r1 = com.apple.android.music.remoteclient.generated.OriginType.Custom
            return r1
        Lb:
            com.apple.android.music.remoteclient.generated.OriginType r1 = com.apple.android.music.remoteclient.generated.OriginType.Local
            return r1
    }

    public static final com.google.protobuf.C4908q.e getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRNowPlayingPlayerPathProto.getDescriptor()
            java.util.List r0 = r0.p()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
            return r0
    }

    public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.OriginType> internalGetValueMap() {
            com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.OriginType> r0 = com.apple.android.music.remoteclient.generated.OriginType.internalValueMap
            return r0
    }

    @java.lang.Deprecated
    public static com.apple.android.music.remoteclient.generated.OriginType valueOf(int r0) {
            com.apple.android.music.remoteclient.generated.OriginType r0 = forNumber(r0)
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.OriginType valueOf(com.google.protobuf.C4908q.f r2) {
            com.google.protobuf.q$e r0 = r2.f56416d
            com.google.protobuf.q$e r1 = getDescriptor()
            if (r0 != r1) goto Lf
            com.apple.android.music.remoteclient.generated.OriginType[] r0 = com.apple.android.music.remoteclient.generated.OriginType.VALUES
            int r2 = r2.f56413a
            r2 = r0[r2]
            return r2
        Lf:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "EnumValueDescriptor is not for this type."
            r2.<init>(r0)
            throw r2
    }

    public static com.apple.android.music.remoteclient.generated.OriginType valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.remoteclient.generated.OriginType> r0 = com.apple.android.music.remoteclient.generated.OriginType.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.remoteclient.generated.OriginType r1 = (com.apple.android.music.remoteclient.generated.OriginType) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.OriginType[] values() {
            com.apple.android.music.remoteclient.generated.OriginType[] r0 = com.apple.android.music.remoteclient.generated.OriginType.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.remoteclient.generated.OriginType[] r0 = (com.apple.android.music.remoteclient.generated.OriginType[]) r0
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
