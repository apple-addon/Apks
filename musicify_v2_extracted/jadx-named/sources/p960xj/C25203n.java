package p960xj;

import ai.C8537n;
import p903uj.EnumC23596p0;

/* JADX INFO: renamed from: xj.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25203n {

    /* JADX INFO: renamed from: xj.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f85999a;

        static {
            int[] iArr = new int[EnumC23596p0.values().length];
            try {
                iArr[EnumC23596p0.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC23596p0.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC23596p0.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f85999a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final EnumC25206q m31311a(EnumC23596p0 enumC23596p0) {
        int i10 = a.f85999a[enumC23596p0.ordinal()];
        if (i10 == 1) {
            return EnumC25206q.INV;
        }
        if (i10 == 2) {
            return EnumC25206q.IN;
        }
        if (i10 == 3) {
            return EnumC25206q.OUT;
        }
        throw new C8537n();
    }
}
