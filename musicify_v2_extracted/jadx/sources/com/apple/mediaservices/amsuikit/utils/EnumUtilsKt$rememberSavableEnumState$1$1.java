package com.apple.mediaservices.amsuikit.utils;

import C4.f;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import p308oi.a;
import p506z0.InterfaceC7000t0;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = BR.hideTitle)
public final class EnumUtilsKt$rememberSavableEnumState$1$1<T> implements a<InterfaceC7000t0<T>> {

    /* JADX INFO: Incorrect field signature: TT; */
    final /* synthetic */ Enum $initialState;

    /* JADX WARN: Incorrect types in method signature: (TT;)V */
    public EnumUtilsKt$rememberSavableEnumState$1$1(Enum r10) {
        this.$initialState = r10;
    }

    @Override // p308oi.a
    public final InterfaceC7000t0<T> invoke() {
        return f.h(this.$initialState);
    }
}
