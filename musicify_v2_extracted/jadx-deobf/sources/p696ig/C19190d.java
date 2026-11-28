package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19190d extends AbstractC17774w<C19190d, b> implements InterfaceC17723Q {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final C19190d DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile InterfaceC17730Y<C19190d> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C19192f aesCtrKey_;
    private C19208v hmacKey_;
    private int version_;

    /* JADX INFO: renamed from: ig.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61434a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61434a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61434a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61434a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61434a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61434a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61434a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61434a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19190d, b> implements InterfaceC17723Q {
        public b() {
            super(C19190d.DEFAULT_INSTANCE);
        }
    }

    static {
        C19190d c19190d = new C19190d();
        DEFAULT_INSTANCE = c19190d;
        AbstractC17774w.m23001o(C19190d.class, c19190d);
    }

    /* JADX INFO: renamed from: q */
    public static void m25481q(C19190d c19190d) {
        c19190d.version_ = 0;
    }

    /* JADX INFO: renamed from: r */
    public static void m25482r(C19190d c19190d, C19192f c19192f) {
        c19190d.getClass();
        c19192f.getClass();
        c19190d.aesCtrKey_ = c19192f;
    }

    /* JADX INFO: renamed from: s */
    public static void m25483s(C19190d c19190d, C19208v c19208v) {
        c19190d.getClass();
        c19208v.getClass();
        c19190d.hmacKey_ = c19208v;
    }

    /* JADX INFO: renamed from: w */
    public static b m25484w() {
        return DEFAULT_INSTANCE.m23002h();
    }

    /* JADX INFO: renamed from: x */
    public static C19190d m25485x(AbstractC17746h abstractC17746h, C17760o c17760o) throws C17777z {
        return (C19190d) AbstractC17774w.m22999m(DEFAULT_INSTANCE, abstractC17746h, c17760o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61434a[fVar.ordinal()]) {
            case 1:
                return new C19190d();
            case 2:
                return new b();
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"version_", "aesCtrKey_", "hmacKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19190d> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19190d.class) {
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

    /* JADX INFO: renamed from: t */
    public final C19192f m25486t() {
        C19192f c19192f = this.aesCtrKey_;
        return c19192f == null ? C19192f.m25496t() : c19192f;
    }

    /* JADX INFO: renamed from: u */
    public final C19208v m25487u() {
        C19208v c19208v = this.hmacKey_;
        return c19208v == null ? C19208v.m25571t() : c19208v;
    }

    /* JADX INFO: renamed from: v */
    public final int m25488v() {
        return this.version_;
    }
}
