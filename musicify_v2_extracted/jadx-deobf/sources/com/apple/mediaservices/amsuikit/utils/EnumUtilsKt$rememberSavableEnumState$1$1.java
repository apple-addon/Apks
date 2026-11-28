package com.apple.mediaservices.amsuikit.utils;

import com.apple.android.music.playback.C13449BR;
import kotlin.Metadata;
import p048C4.C0558f;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = C13449BR.hideTitle)
public final class EnumUtilsKt$rememberSavableEnumState$1$1<T> implements InterfaceC21222a<InterfaceC25623t0<T>> {

    /* JADX INFO: Incorrect field signature: TT; */
    final /* synthetic */ Enum $initialState;

    /* JADX WARN: Incorrect types in method signature: (TT;)V */
    public EnumUtilsKt$rememberSavableEnumState$1$1(Enum r10) {
        this.$initialState = r10;
    }

    @Override // p803oi.InterfaceC21222a
    public final InterfaceC25623t0<T> invoke() {
        return C0558f.m1093h(this.$initialState);
    }
}
