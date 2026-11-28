package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19192f extends AbstractC17774w<C19192f, b> implements InterfaceC17723Q {
    private static final C19192f DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC17730Y<C19192f> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC17746h keyValue_ = AbstractC17746h.f56916b;
    private C19194h params_;
    private int version_;

    /* JADX INFO: renamed from: ig.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61436a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61436a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61436a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61436a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61436a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61436a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61436a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61436a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19192f, b> implements InterfaceC17723Q {
        public b() {
            super(C19192f.DEFAULT_INSTANCE);
        }
    }

    static {
        C19192f c19192f = new C19192f();
        DEFAULT_INSTANCE = c19192f;
        AbstractC17774w.m23001o(C19192f.class, c19192f);
    }

    /* JADX INFO: renamed from: q */
    public static void m25493q(C19192f c19192f) {
        c19192f.version_ = 0;
    }

    /* JADX INFO: renamed from: r */
    public static void m25494r(C19192f c19192f, C19194h c19194h) {
        c19192f.getClass();
        c19194h.getClass();
        c19192f.params_ = c19194h;
    }

    /* JADX INFO: renamed from: s */
    public static void m25495s(C19192f c19192f, AbstractC17746h.f fVar) {
        c19192f.getClass();
        c19192f.keyValue_ = fVar;
    }

    /* JADX INFO: renamed from: t */
    public static C19192f m25496t() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static b m25497x() {
        return DEFAULT_INSTANCE.m23002h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61436a[fVar.ordinal()]) {
            case 1:
                return new C19192f();
            case 2:
                return new b();
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19192f> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19192f.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC17774w.b();
                            PARSER = bVar;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC17746h m25498u() {
        return this.keyValue_;
    }

    /* JADX INFO: renamed from: v */
    public final C19194h m25499v() {
        C19194h c19194h = this.params_;
        return c19194h == null ? C19194h.m25504p() : c19194h;
    }

    /* JADX INFO: renamed from: w */
    public final int m25500w() {
        return this.version_;
    }
}
