package com.apple.mediaservices.amsuikit.utils;

import L0.s;
import L0.w;
import com.apple.android.music.playback.BR;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a4\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0081\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a6\u0010\b\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003\u0012\u0004\u0012\u00020\u00070\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0080\b¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"", "T", "initialState", "Lz0/t0;", "rememberSavableEnumState", "(Ljava/lang/Enum;Lz0/n;I)Lz0/t0;", "LL0/s;", "", "makeEnumSaver", "()LL0/s;", "AMSUIKit_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class EnumUtilsKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.utils.EnumUtilsKt$makeEnumSaver$1, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = BR.hideTitle)
    public static final class AnonymousClass1<T> implements p<w, InterfaceC7000t0<T>, Integer> {
        public static final AnonymousClass1 INSTANCE = null;

        static {
            l.l();
            throw null;
        }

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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.utils.EnumUtilsKt$makeEnumSaver$2, reason: invalid class name */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = BR.hideTitle)
    public static final class AnonymousClass2<T> implements p308oi.l<Integer, InterfaceC7000t0<T>> {
        public static final AnonymousClass2 INSTANCE = null;

        static {
            l.l();
            throw null;
        }

        @Override // p308oi.l
        public final InterfaceC7000t0<T> invoke(Integer num) {
            if (num == null) {
                return null;
            }
            l.l();
            throw null;
        }
    }

    public static final <T extends Enum<T>> s<InterfaceC7000t0<T>, Integer> makeEnumSaver() {
        l.l();
        throw null;
    }

    public static final <T extends Enum<T>> InterfaceC7000t0<T> rememberSavableEnumState(T t9, InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(-1953594395);
        l.l();
        throw null;
    }
}
