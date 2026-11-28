package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C17949K;
import com.google.protobuf.C18007q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum DisabledReasonProtobuf implements C17949K.c {
    Unknown(0),
    AdPlayback(1),
    SkipLimitReached(2),
    InvalidAdRanges(3);

    public static final int AdPlayback_VALUE = 1;
    public static final int InvalidAdRanges_VALUE = 3;
    public static final int SkipLimitReached_VALUE = 2;
    public static final int Unknown_VALUE = 0;
    private final int value;
    private static final C17949K.d<DisabledReasonProtobuf> internalValueMap = new C17949K.d<DisabledReasonProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public DisabledReasonProtobuf m32371findValueByNumber(int i10) {
            return DisabledReasonProtobuf.forNumber(i10);
        }
    };
    private static final DisabledReasonProtobuf[] VALUES = values();

    DisabledReasonProtobuf(int i10) {
        this.value = i10;
    }

    public static DisabledReasonProtobuf forNumber(int i10) {
        if (i10 == 0) {
            return Unknown;
        }
        if (i10 == 1) {
            return AdPlayback;
        }
        if (i10 == 2) {
            return SkipLimitReached;
        }
        if (i10 != 3) {
            return null;
        }
        return InvalidAdRanges;
    }

    public static final C18007q.e getDescriptor() {
        return MRDisabledReasonProto.getDescriptor().m23974p().get(0);
    }

    public static C17949K.d<DisabledReasonProtobuf> internalGetValueMap() {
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
    public static DisabledReasonProtobuf valueOf(int i10) {
        return forNumber(i10);
    }

    public static DisabledReasonProtobuf valueOf(C18007q.f fVar) {
        if (fVar.f57912d == getDescriptor()) {
            return VALUES[fVar.f57909a];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}
