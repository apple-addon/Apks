package ai;

import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: ai.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C8535l {

    /* JADX INFO: renamed from: ai.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f29524a;

        static {
            int[] iArr = new int[EnumC8536m.values().length];
            try {
                iArr[EnumC8536m.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC8536m.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC8536m.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f29524a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static <T> InterfaceC8534k<T> m11030a(EnumC8536m mode, InterfaceC21222a<? extends T> initializer) {
        C19981l.m26525g(mode, "mode");
        C19981l.m26525g(initializer, "initializer");
        int i10 = a.f29524a[mode.ordinal()];
        if (i10 == 1) {
            return new C8543t(initializer);
        }
        C8519B c8519b = C8519B.f29506a;
        if (i10 == 2) {
            C8542s c8542s = new C8542s();
            c8542s.f29528a = initializer;
            c8542s.f29529b = c8519b;
            return c8542s;
        }
        if (i10 != 3) {
            throw new C8537n();
        }
        C8523F c8523f = new C8523F();
        c8523f.f29511a = initializer;
        c8523f.f29512b = c8519b;
        return c8523f;
    }

    /* JADX INFO: renamed from: b */
    public static C8543t m11031b(InterfaceC21222a initializer) {
        C19981l.m26525g(initializer, "initializer");
        return new C8543t(initializer);
    }
}
