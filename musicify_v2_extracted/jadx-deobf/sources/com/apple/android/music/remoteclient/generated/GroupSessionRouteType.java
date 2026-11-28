package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C17949K;
import com.google.protobuf.C18007q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum GroupSessionRouteType implements C17949K.c {
    GroupSessionRouteTypeUnknown(0),
    GroupSessionRouteTypeCarKit(1),
    GroupSessionRouteTypeCarPlay(2),
    GroupSessionRouteTypeSpeaker(5),
    GroupSessionRouteTypeHomePod(8),
    GroupSessionRouteTypeAppleTV(11);

    public static final int GroupSessionRouteTypeAppleTV_VALUE = 11;
    public static final int GroupSessionRouteTypeCarKit_VALUE = 1;
    public static final int GroupSessionRouteTypeCarPlay_VALUE = 2;
    public static final int GroupSessionRouteTypeHomePod_VALUE = 8;
    public static final int GroupSessionRouteTypeSpeaker_VALUE = 5;
    public static final int GroupSessionRouteTypeUnknown_VALUE = 0;
    private final int value;
    private static final C17949K.d<GroupSessionRouteType> internalValueMap = new C17949K.d<GroupSessionRouteType>() { // from class: com.apple.android.music.remoteclient.generated.GroupSessionRouteType.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public GroupSessionRouteType m32380findValueByNumber(int i10) {
            return GroupSessionRouteType.forNumber(i10);
        }
    };
    private static final GroupSessionRouteType[] VALUES = values();

    GroupSessionRouteType(int i10) {
        this.value = i10;
    }

    public static GroupSessionRouteType forNumber(int i10) {
        if (i10 == 0) {
            return GroupSessionRouteTypeUnknown;
        }
        if (i10 == 1) {
            return GroupSessionRouteTypeCarKit;
        }
        if (i10 == 2) {
            return GroupSessionRouteTypeCarPlay;
        }
        if (i10 == 5) {
            return GroupSessionRouteTypeSpeaker;
        }
        if (i10 == 8) {
            return GroupSessionRouteTypeHomePod;
        }
        if (i10 != 11) {
            return null;
        }
        return GroupSessionRouteTypeAppleTV;
    }

    public static final C18007q.e getDescriptor() {
        return MRUserIdentityProto.getDescriptor().m23974p().get(0);
    }

    public static C17949K.d<GroupSessionRouteType> internalGetValueMap() {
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
    public static GroupSessionRouteType valueOf(int i10) {
        return forNumber(i10);
    }

    public static GroupSessionRouteType valueOf(C18007q.f fVar) {
        if (fVar.f57912d == getDescriptor()) {
            return VALUES[fVar.f57909a];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}
