package com.apple.android.music.remoteclient.generated;

import com.google.protobuf.C17949K;
import com.google.protobuf.C18007q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public enum NowPlayingClientVisibility implements C17949K.c {
    Undefined(0),
    AlwaysVisible(1),
    VisibleWhenBackgrounded(2),
    NeverVisible(3);

    public static final int AlwaysVisible_VALUE = 1;
    public static final int NeverVisible_VALUE = 3;
    public static final int Undefined_VALUE = 0;
    public static final int VisibleWhenBackgrounded_VALUE = 2;
    private final int value;
    private static final C17949K.d<NowPlayingClientVisibility> internalValueMap = new C17949K.d<NowPlayingClientVisibility>() { // from class: com.apple.android.music.remoteclient.generated.NowPlayingClientVisibility.1
        /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
        public NowPlayingClientVisibility m32395findValueByNumber(int i10) {
            return NowPlayingClientVisibility.forNumber(i10);
        }
    };
    private static final NowPlayingClientVisibility[] VALUES = values();

    NowPlayingClientVisibility(int i10) {
        this.value = i10;
    }

    public static NowPlayingClientVisibility forNumber(int i10) {
        if (i10 == 0) {
            return Undefined;
        }
        if (i10 == 1) {
            return AlwaysVisible;
        }
        if (i10 == 2) {
            return VisibleWhenBackgrounded;
        }
        if (i10 != 3) {
            return null;
        }
        return NeverVisible;
    }

    public static final C18007q.e getDescriptor() {
        return MRNowPlayingPlayerPathProto.getDescriptor().m23974p().get(1);
    }

    public static C17949K.d<NowPlayingClientVisibility> internalGetValueMap() {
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
    public static NowPlayingClientVisibility valueOf(int i10) {
        return forNumber(i10);
    }

    public static NowPlayingClientVisibility valueOf(C18007q.f fVar) {
        if (fVar.f57912d == getDescriptor()) {
            return VALUES[fVar.f57909a];
        }
        throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
    }
}
