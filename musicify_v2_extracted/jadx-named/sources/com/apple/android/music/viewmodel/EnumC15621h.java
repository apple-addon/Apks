package com.apple.android.music.viewmodel;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: com.apple.android.music.viewmodel.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC15621h {
    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private static final /* synthetic */ EnumC15621h[] $VALUES;
    public static final EnumC15621h AUTO;
    public static final EnumC15621h DARK;
    public static final EnumC15621h LIGHT;

    static {
        EnumC15621h enumC15621h = new EnumC15621h("AUTO", 0);
        AUTO = enumC15621h;
        EnumC15621h enumC15621h2 = new EnumC15621h("LIGHT", 1);
        LIGHT = enumC15621h2;
        EnumC15621h enumC15621h3 = new EnumC15621h("DARK", 2);
        DARK = enumC15621h3;
        EnumC15621h[] enumC15621hArr = {enumC15621h, enumC15621h2, enumC15621h3};
        $VALUES = enumC15621hArr;
        $ENTRIES = C17167h0.m21477e(enumC15621hArr);
    }

    public EnumC15621h() {
        throw null;
    }

    public static EnumC15621h valueOf(String str) {
        return (EnumC15621h) Enum.valueOf(EnumC15621h.class, str);
    }

    public static EnumC15621h[] values() {
        return (EnumC15621h[]) $VALUES.clone();
    }
}
