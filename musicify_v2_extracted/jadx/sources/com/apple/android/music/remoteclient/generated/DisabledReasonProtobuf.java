package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C4908q;
import com.google.protobuf.K;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum DisabledReasonProtobuf implements K.c {
    Unknown(0),
    AdPlayback(1),
    SkipLimitReached(2),
    InvalidAdRanges(3);

    public static final int AdPlayback_VALUE = 1;
    public static final int InvalidAdRanges_VALUE = 3;
    public static final int SkipLimitReached_VALUE = 2;
    public static final int Unknown_VALUE = 0;
    private final int value;
    private static final K.d<DisabledReasonProtobuf> internalValueMap = new K.d<DisabledReasonProtobuf>() { // from class: com.apple.android.music.remoteclient.generated.DisabledReasonProtobuf.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public DisabledReasonProtobuf m66findValueByNumber(int i10) {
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

    public static final C4908q.e getDescriptor() {
        return MRDisabledReasonProto.getDescriptor().p().get(0);
    }

    public static K.d<DisabledReasonProtobuf> internalGetValueMap() {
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
    public static DisabledReasonProtobuf valueOf(int i10) {
        return forNumber(i10);
    }

    public static DisabledReasonProtobuf valueOf(C4908q.f fVar) {
        if (fVar.f56416d == getDescriptor()) {
            return VALUES[fVar.f56413a];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}
