package p020ai;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class l {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29110a;

        static {
            int[] iArr = new int[m.values().length];
            try {
                iArr[m.SYNCHRONIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m.PUBLICATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f29110a = iArr;
        }
    }

    public static <T> k<T> a(m mode, p308oi.a<? extends T> initializer) {
        kotlin.jvm.internal.l.g(mode, "mode");
        kotlin.jvm.internal.l.g(initializer, "initializer");
        int i10 = a.f29110a[mode.ordinal()];
        if (i10 == 1) {
            return new t(initializer);
        }
        B b10 = B.f29092a;
        if (i10 == 2) {
            s sVar = new s();
            sVar.f29114a = initializer;
            sVar.f29115b = b10;
            return sVar;
        }
        if (i10 != 3) {
            throw new n();
        }
        F f10 = new F();
        f10.f29097a = initializer;
        f10.f29098b = b10;
        return f10;
    }

    public static t b(p308oi.a initializer) {
        kotlin.jvm.internal.l.g(initializer, "initializer");
        return new t(initializer);
    }
}
