package com.apple.mediaservices.amsuikit.utils;

import L0.w;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p308oi.p;
import p506z0.InterfaceC7000t0;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = BR.hideTitle)
public final class EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1<T> implements p<w, InterfaceC7000t0<T>, Integer> {
    public static final EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1 INSTANCE = new EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1();

    @Override // p308oi.p
    public final Integer invoke(w Saver, InterfaceC7000t0<T> mutableState) {
        l.g(Saver, "$this$Saver");
        l.g(mutableState, "mutableState");
        Enum r10 = (Enum) mutableState.getValue();
        if (r10 != null) {
            return Integer.valueOf(r10.ordinal());
        }
        return null;
    }
}
