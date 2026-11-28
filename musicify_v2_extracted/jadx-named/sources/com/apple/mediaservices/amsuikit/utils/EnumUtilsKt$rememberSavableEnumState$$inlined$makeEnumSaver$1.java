package com.apple.mediaservices.amsuikit.utils;

import com.apple.android.music.playback.C13449BR;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p234L0.InterfaceC3430w;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = C13449BR.hideTitle)
public final class EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1<T> implements InterfaceC21237p<InterfaceC3430w, InterfaceC25623t0<T>, Integer> {
    public static final EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1 INSTANCE = new EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1();

    @Override // p803oi.InterfaceC21237p
    public final Integer invoke(InterfaceC3430w Saver, InterfaceC25623t0<T> mutableState) {
        C19981l.m26525g(Saver, "$this$Saver");
        C19981l.m26525g(mutableState, "mutableState");
        Enum r10 = (Enum) mutableState.getValue();
        if (r10 != null) {
            return Integer.valueOf(r10.ordinal());
        }
        return null;
    }
}
