package com.apple.android.music.remoteclient.generated;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final enum SleepTimerStopModeProtobuf extends java.lang.Enum<com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf> implements com.google.protobuf.K.c {
    private static final /* synthetic */ com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf[] $VALUES = null;
    public static final com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf SleepTimerStopModeProtobuf_ChapterEnd = null;
    public static final int SleepTimerStopModeProtobuf_ChapterEnd_VALUE = 2;
    public static final com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf SleepTimerStopModeProtobuf_ItemEnd = null;
    public static final int SleepTimerStopModeProtobuf_ItemEnd_VALUE = 3;
    public static final com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf SleepTimerStopModeProtobuf_Off = null;
    public static final int SleepTimerStopModeProtobuf_Off_VALUE = 0;
    public static final com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf SleepTimerStopModeProtobuf_Time = null;
    public static final int SleepTimerStopModeProtobuf_Time_VALUE = 1;
    private static final com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf[] VALUES = null;
    private static final com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf> internalValueMap = null;
    private final int value;


    private static /* synthetic */ com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf[] $values() {
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_Off
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r1 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_Time
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r2 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_ChapterEnd
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r3 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_ItemEnd
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf[] r0 = new com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf[]{r0, r1, r2, r3}
            return r0
    }

    static {
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = new com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf
            java.lang.String r1 = "SleepTimerStopModeProtobuf_Off"
            r2 = 0
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_Off = r0
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = new com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf
            java.lang.String r1 = "SleepTimerStopModeProtobuf_Time"
            r2 = 1
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_Time = r0
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = new com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf
            java.lang.String r1 = "SleepTimerStopModeProtobuf_ChapterEnd"
            r2 = 2
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_ChapterEnd = r0
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = new com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf
            java.lang.String r1 = "SleepTimerStopModeProtobuf_ItemEnd"
            r2 = 3
            r0.<init>(r1, r2, r2)
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_ItemEnd = r0
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf[] r0 = $values()
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.$VALUES = r0
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf$1 r0 = new com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf$1
            r0.<init>()
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.internalValueMap = r0
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf[] r0 = values()
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.VALUES = r0
            return
    }

    private SleepTimerStopModeProtobuf(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.value = r3
            return
    }

    public static com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf forNumber(int r1) {
            if (r1 == 0) goto L16
            r0 = 1
            if (r1 == r0) goto L13
            r0 = 2
            if (r1 == r0) goto L10
            r0 = 3
            if (r1 == r0) goto Ld
            r1 = 0
            return r1
        Ld:
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r1 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_ItemEnd
            return r1
        L10:
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r1 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_ChapterEnd
            return r1
        L13:
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r1 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_Time
            return r1
        L16:
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r1 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.SleepTimerStopModeProtobuf_Off
            return r1
    }

    public static final com.google.protobuf.C4908q.e getDescriptor() {
            com.google.protobuf.q$h r0 = com.apple.android.music.remoteclient.generated.MRSleepTimerStopModeProto.getDescriptor()
            java.util.List r0 = r0.p()
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            com.google.protobuf.q$e r0 = (com.google.protobuf.C4908q.e) r0
            return r0
    }

    public static com.google.protobuf.K.d<com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf> internalGetValueMap() {
            com.google.protobuf.K$d<com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf> r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.internalValueMap
            return r0
    }

    @java.lang.Deprecated
    public static com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf valueOf(int r0) {
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r0 = forNumber(r0)
            return r0
    }

    public static com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf valueOf(com.google.protobuf.C4908q.f r2) {
            com.google.protobuf.q$e r0 = r2.f56416d
            com.google.protobuf.q$e r1 = getDescriptor()
            if (r0 != r1) goto Lf
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf[] r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.VALUES
            int r2 = r2.f56413a
            r2 = r0[r2]
            return r2
        Lf:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "EnumValueDescriptor is not for this type."
            r2.<init>(r0)
            throw r2
    }

    public static com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf> r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf r1 = (com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf) r1
            return r1
    }

    public static com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf[] values() {
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf[] r0 = com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf[] r0 = (com.apple.android.music.remoteclient.generated.SleepTimerStopModeProtobuf[]) r0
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
