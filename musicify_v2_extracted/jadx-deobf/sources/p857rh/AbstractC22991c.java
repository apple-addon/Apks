package p857rh;

import java.util.HashMap;
import p802oh.EnumC21221h;

/* JADX INFO: renamed from: rh.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC22991c extends AbstractC22995g {

    /* JADX INFO: renamed from: rh.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f76870a;

        static {
            int[] iArr = new int[EnumC21221h.values().length];
            f76870a = iArr;
            try {
                iArr[EnumC21221h.ES256.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f76870a[EnumC21221h.ES384.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f76870a[EnumC21221h.ES512.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put(EnumC21221h.ES256, "secp256r1");
        map.put(EnumC21221h.ES384, "secp384r1");
        map.put(EnumC21221h.ES512, "secp521r1");
    }
}
