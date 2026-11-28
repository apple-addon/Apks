package com.apple.mediaservices.amsuikit.utils;

import com.apple.android.music.playback.C13449BR;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p234L0.InterfaceC3426s;
import p234L0.InterfaceC3430w;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a4\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\u0081\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a6\u0010\b\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0003\u0012\u0004\u0012\u00020\u00070\u0006\"\u0010\b\u0000\u0010\u0001\u0018\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0080\b¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m26487d2 = {"", "T", "initialState", "Lz0/t0;", "rememberSavableEnumState", "(Ljava/lang/Enum;Lz0/n;I)Lz0/t0;", "LL0/s;", "", "makeEnumSaver", "()LL0/s;", "AMSUIKit_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EnumUtilsKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.utils.EnumUtilsKt$makeEnumSaver$1 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = C13449BR.hideTitle)
    public static final class C162631<T> implements InterfaceC21237p<InterfaceC3430w, InterfaceC25623t0<T>, Integer> {
        public static final C162631 INSTANCE = null;

        static {
            C19981l.m26530l();
            throw null;
        }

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

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.apple.mediaservices.amsuikit.utils.EnumUtilsKt$makeEnumSaver$2 */
    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = C13449BR.hideTitle)
    public static final class C162642<T> implements InterfaceC21233l<Integer, InterfaceC25623t0<T>> {
        public static final C162642 INSTANCE = null;

        static {
            C19981l.m26530l();
            throw null;
        }

        @Override // p803oi.InterfaceC21233l
        public final InterfaceC25623t0<T> invoke(Integer num) {
            if (num == null) {
                return null;
            }
            C19981l.m26530l();
            throw null;
        }
    }

    public static final <T extends Enum<T>> InterfaceC3426s<InterfaceC25623t0<T>, Integer> makeEnumSaver() {
        C19981l.m26530l();
        throw null;
    }

    public static final <T extends Enum<T>> InterfaceC25623t0<T> rememberSavableEnumState(T t9, InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-1953594395);
        C19981l.m26530l();
        throw null;
    }
}
