package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19195i extends AbstractC17774w<C19195i, b> implements InterfaceC17723Q {
    private static final C19195i DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC17730Y<C19195i> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC17746h keyValue_ = AbstractC17746h.f56916b;
    private C19197k params_;
    private int version_;

    /* JADX INFO: renamed from: ig.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61439a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61439a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61439a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61439a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61439a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61439a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61439a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61439a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.i$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19195i, b> implements InterfaceC17723Q {
        public b() {
            super(C19195i.DEFAULT_INSTANCE);
        }
    }

    static {
        C19195i c19195i = new C19195i();
        DEFAULT_INSTANCE = c19195i;
        AbstractC17774w.m23001o(C19195i.class, c19195i);
    }

    /* JADX INFO: renamed from: q */
    public static void m25507q(C19195i c19195i) {
        c19195i.version_ = 0;
    }

    /* JADX INFO: renamed from: r */
    public static void m25508r(C19195i c19195i, C19197k c19197k) {
        c19195i.getClass();
        c19197k.getClass();
        c19195i.params_ = c19197k;
    }

    /* JADX INFO: renamed from: s */
    public static void m25509s(C19195i c19195i, AbstractC17746h.f fVar) {
        c19195i.getClass();
        c19195i.keyValue_ = fVar;
    }

    /* JADX INFO: renamed from: w */
    public static b m25510w() {
        return DEFAULT_INSTANCE.m23002h();
    }

    /* JADX INFO: renamed from: x */
    public static C19195i m25511x(AbstractC17746h abstractC17746h, C17760o c17760o) throws C17777z {
        return (C19195i) AbstractC17774w.m22999m(DEFAULT_INSTANCE, abstractC17746h, c17760o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61439a[fVar.ordinal()]) {
            case 1:
                return new C19195i();
            case 2:
                return new b();
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19195i> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19195i.class) {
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
    public final AbstractC17746h m25512t() {
        return this.keyValue_;
    }

    /* JADX INFO: renamed from: u */
    public final C19197k m25513u() {
        C19197k c19197k = this.params_;
        return c19197k == null ? C19197k.m25518p() : c19197k;
    }

    /* JADX INFO: renamed from: v */
    public final int m25514v() {
        return this.version_;
    }
}
