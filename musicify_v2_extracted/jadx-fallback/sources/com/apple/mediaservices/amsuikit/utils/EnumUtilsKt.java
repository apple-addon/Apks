package com.apple.mediaservices.amsuikit.utils;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a4\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0081\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a6\u0010\b\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003\u0012\u0004\u0012\u00020\u00070\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0080\b¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "T", "initialState", "Lz0/t0;", "rememberSavableEnumState", "(Ljava/lang/Enum;Lz0/n;I)Lz0/t0;", "LL0/s;", "", "makeEnumSaver", "()LL0/s;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EnumUtilsKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.utils.EnumUtilsKt$makeEnumSaver$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    public static final class AnonymousClass1<T> implements p308oi.p<L0.w, p506z0.InterfaceC7000t0<T>, java.lang.Integer> {
        public static final com.apple.mediaservices.amsuikit.utils.EnumUtilsKt.AnonymousClass1 INSTANCE = null;

        static {
                kotlin.jvm.internal.l.l()
                r0 = 0
                throw r0
        }

        public AnonymousClass1() {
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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.utils.EnumUtilsKt$makeEnumSaver$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(k = 3, mv = {2, 1, 0}, xi = 176)
    public static final class AnonymousClass2<T> implements p308oi.l<java.lang.Integer, p506z0.InterfaceC7000t0<T>> {
        public static final com.apple.mediaservices.amsuikit.utils.EnumUtilsKt.AnonymousClass2 INSTANCE = null;

        static {
                kotlin.jvm.internal.l.l()
                r0 = 0
                throw r0
        }

        public AnonymousClass2() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // p308oi.l
        public /* bridge */ /* synthetic */ java.lang.Object invoke(java.lang.Integer r1) {
                r0 = this;
                java.lang.Integer r1 = (java.lang.Integer) r1
                z0.t0 r0 = r0.invoke2(r1)
                return r0
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final p506z0.InterfaceC7000t0<T> invoke2(java.lang.Integer r1) {
                r0 = this;
                r0 = 0
                if (r1 != 0) goto L4
                return r0
            L4:
                kotlin.jvm.internal.l.l()
                throw r0
        }
    }

    public static final <T extends java.lang.Enum<T>> L0.s<p506z0.InterfaceC7000t0<T>, java.lang.Integer> makeEnumSaver() {
            kotlin.jvm.internal.l.l()
            r0 = 0
            throw r0
    }

    public static final <T extends java.lang.Enum<T>> p506z0.InterfaceC7000t0<T> rememberSavableEnumState(T r0, p506z0.InterfaceC6988n r1, int r2) {
            r0 = -1953594395(0xffffffff8b8e83e5, float:-5.4894863E-32)
            r1.P(r0)
            kotlin.jvm.internal.l.l()
            r0 = 0
            throw r0
    }
}
