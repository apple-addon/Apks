package p367rh;

import java.util.HashMap;
import p307oh.h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c extends g {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f75144a;

        static {
            int[] iArr = new int[h.values().length];
            f75144a = iArr;
            try {
                iArr[h.ES256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f75144a[h.ES384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f75144a[h.ES512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(h.ES256, "secp256r1");
        map.put(h.ES384, "secp384r1");
        map.put(h.ES512, "secp521r1");
    }
}
