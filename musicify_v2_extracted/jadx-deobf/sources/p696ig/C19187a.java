package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19187a extends AbstractC17774w<C19187a, b> implements InterfaceC17723Q {
    private static final C19187a DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 3;
    private static volatile InterfaceC17730Y<C19187a> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC17746h keyValue_ = AbstractC17746h.f56916b;
    private C19189c params_;
    private int version_;

    /* JADX INFO: renamed from: ig.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61431a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61431a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61431a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61431a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61431a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61431a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61431a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61431a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19187a, b> implements InterfaceC17723Q {
        public b() {
            super(C19187a.DEFAULT_INSTANCE);
        }
    }

    static {
        C19187a c19187a = new C19187a();
        DEFAULT_INSTANCE = c19187a;
        AbstractC17774w.m23001o(C19187a.class, c19187a);
    }

    /* JADX INFO: renamed from: q */
    public static void m25467q(C19187a c19187a) {
        c19187a.version_ = 0;
    }

    /* JADX INFO: renamed from: r */
    public static void m25468r(C19187a c19187a, AbstractC17746h.f fVar) {
        c19187a.getClass();
        c19187a.keyValue_ = fVar;
    }

    /* JADX INFO: renamed from: s */
    public static void m25469s(C19187a c19187a, C19189c c19189c) {
        c19187a.getClass();
        c19189c.getClass();
        c19187a.params_ = c19189c;
    }

    /* JADX INFO: renamed from: w */
    public static b m25470w() {
        return DEFAULT_INSTANCE.m23002h();
    }

    /* JADX INFO: renamed from: x */
    public static C19187a m25471x(AbstractC17746h abstractC17746h, C17760o c17760o) throws C17777z {
        return (C19187a) AbstractC17774w.m22999m(DEFAULT_INSTANCE, abstractC17746h, c17760o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61431a[fVar.ordinal()]) {
            case 1:
                return new C19187a();
            case 2:
                return new b();
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\n\u0003\t", new Object[]{"version_", "keyValue_", "params_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19187a> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19187a.class) {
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
    public final AbstractC17746h m25472t() {
        return this.keyValue_;
    }

    /* JADX INFO: renamed from: u */
    public final C19189c m25473u() {
        C19189c c19189c = this.params_;
        return c19189c == null ? C19189c.m25478p() : c19189c;
    }

    /* JADX INFO: renamed from: v */
    public final int m25474v() {
        return this.version_;
    }
}
