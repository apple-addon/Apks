package com.apple.mediaservices.amsuikit.utils;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
public final class EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1<T> implements p308oi.p<L0.w, p506z0.InterfaceC7000t0<T>, java.lang.Integer> {
    public static final com.apple.mediaservices.amsuikit.utils.EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1 INSTANCE = null;

    static {
            com.apple.mediaservices.amsuikit.utils.EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1 r0 = new com.apple.mediaservices.amsuikit.utils.EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1
            r0.<init>()
            com.apple.mediaservices.amsuikit.utils.EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1.INSTANCE = r0
            return
    }

    public EnumUtilsKt$rememberSavableEnumState$$inlined$makeEnumSaver$1() {
            r0 = this;
            r0.<init>()
            return
    }

    public final java.lang.Integer invoke(L0.w r1, p506z0.InterfaceC7000t0<T> r2) {
            r0 = this;
            java.lang.String r0 = "$this$Saver"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "mutableState"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Object r0 = r2.getValue()
            java.lang.Enum r0 = (java.lang.Enum) r0
            if (r0 == 0) goto L1b
            int r0 = r0.ordinal()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            return r0
        L1b:
            r0 = 0
            return r0
    }

    @Override // p308oi.p
    public /* bridge */ /* synthetic */ java.lang.Integer invoke(L0.w r1, java.lang.Object r2) {
            r0 = this;
            L0.w r1 = (L0.w) r1
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Integer r0 = r0.invoke(r1, r2)
            return r0
    }
}
