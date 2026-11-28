package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C17949K;
import com.google.protobuf.C18007q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum OriginType implements C17949K.c {
    Local(1),
    Custom(2);

    public static final int Custom_VALUE = 2;
    public static final int Local_VALUE = 1;
    private final int value;
    private static final C17949K.d<OriginType> internalValueMap = new C17949K.d<OriginType>() { // from class: com.apple.android.music.remoteclient.generated.OriginType.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public OriginType m32402findValueByNumber(int i10) {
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

    public static final C18007q.e getDescriptor() {
        return MRNowPlayingPlayerPathProto.getDescriptor().m23974p().get(0);
    }

    public static C17949K.d<OriginType> internalGetValueMap() {
        return internalValueMap;
    }

    public final C18007q.e getDescriptorForType() {
        return getDescriptor();
    }

    @Override // com.google.protobuf.C17949K.c
    public final int getNumber() {
        return this.value;
    }

    public final C18007q.f getValueDescriptor() {
        return getDescriptor().m23958q().get(ordinal());
    }

    @Deprecated
    public static OriginType valueOf(int i10) {
        return forNumber(i10);
    }

    public static OriginType valueOf(C18007q.f fVar) {
        if (fVar.f57912d == getDescriptor()) {
            return VALUES[fVar.f57909a];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}
