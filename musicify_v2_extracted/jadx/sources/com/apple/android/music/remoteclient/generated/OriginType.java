package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C4908q;
import com.google.protobuf.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum OriginType implements K.c {
    Local(1),
    Custom(2);

    public static final int Custom_VALUE = 2;
    public static final int Local_VALUE = 1;
    private final int value;
    private static final K.d<OriginType> internalValueMap = new K.d<OriginType>() { // from class: com.apple.android.music.remoteclient.generated.OriginType.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public OriginType m97findValueByNumber(int i10) {
            return OriginType.forNumber(i10);
        }
    };
    private static final OriginType[] VALUES = values();

    OriginType(int i10) {
        this.value = i10;
    }

    public static OriginType forNumber(int i10) {
        if (i10 == 1) {
            return Local;
        }
        if (i10 != 2) {
            return null;
        }
        return Custom;
    }

    public static final C4908q.e getDescriptor() {
        return MRNowPlayingPlayerPathProto.getDescriptor().p().get(0);
    }

    public static K.d<OriginType> internalGetValueMap() {
        return internalValueMap;
    }

    public final C4908q.e getDescriptorForType() {
        return getDescriptor();
    }

    @Override // com.google.protobuf.K.c
    public final int getNumber() {
        return this.value;
    }

    public final C4908q.f getValueDescriptor() {
        return getDescriptor().q().get(ordinal());
    }

    @Deprecated
    public static OriginType valueOf(int i10) {
        return forNumber(i10);
    }

    public static OriginType valueOf(C4908q.f fVar) {
        if (fVar.f56416d == getDescriptor()) {
            return VALUES[fVar.f56413a];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}
