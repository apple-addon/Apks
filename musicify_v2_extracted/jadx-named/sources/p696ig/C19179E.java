package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19179E extends AbstractC17774w<C19179E, b> implements InterfaceC17723Q {
    private static final C19179E DEFAULT_INSTANCE;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC17730Y<C19179E> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C19180F params_;
    private int version_;

    /* JADX INFO: renamed from: ig.E$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61424a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61424a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61424a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61424a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61424a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61424a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61424a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61424a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.E$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19179E, b> implements InterfaceC17723Q {
        public b() {
            super(C19179E.DEFAULT_INSTANCE);
        }
    }

    static {
        C19179E c19179e = new C19179E();
        DEFAULT_INSTANCE = c19179e;
        AbstractC17774w.m23001o(C19179E.class, c19179e);
    }

    /* JADX INFO: renamed from: q */
    public static void m25437q(C19179E c19179e) {
        c19179e.version_ = 0;
    }

    /* JADX INFO: renamed from: r */
    public static void m25438r(C19179E c19179e, C19180F c19180f) {
        c19179e.getClass();
        c19180f.getClass();
        c19179e.params_ = c19180f;
    }

    /* JADX INFO: renamed from: u */
    public static b m25439u() {
        return DEFAULT_INSTANCE.m23002h();
    }

    /* JADX INFO: renamed from: v */
    public static C19179E m25440v(AbstractC17746h abstractC17746h, C17760o c17760o) throws C17777z {
        return (C19179E) AbstractC17774w.m22999m(DEFAULT_INSTANCE, abstractC17746h, c17760o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61424a[fVar.ordinal()]) {
            case 1:
                return new C19179E();
            case 2:
                return new b();
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\t", new Object[]{"version_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19179E> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19179E.class) {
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

    /* JADX INFO: renamed from: s */
    public final C19180F m25441s() {
        C19180F c19180f = this.params_;
        return c19180f == null ? C19180F.m25443p() : c19180f;
    }

    /* JADX INFO: renamed from: t */
    public final int m25442t() {
        return this.version_;
    }
}
