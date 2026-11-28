package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17737c0;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.C17776y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19178D extends AbstractC17774w<C19178D, b> implements InterfaceC17723Q {
    private static final C19178D DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile InterfaceC17730Y<C19178D> PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private C17776y.d<c> keyInfo_ = C17737c0.f56894d;
    private int primaryKeyId_;

    /* JADX INFO: renamed from: ig.D$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61423a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61423a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61423a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61423a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61423a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61423a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61423a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61423a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.D$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19178D, b> implements InterfaceC17723Q {
        public b() {
            super(C19178D.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: ig.D$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC17774w<c, a> implements InterfaceC17723Q {
        private static final c DEFAULT_INSTANCE;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile InterfaceC17730Y<c> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        public static final int TYPE_URL_FIELD_NUMBER = 1;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;
        private String typeUrl_ = "";

        /* JADX INFO: renamed from: ig.D$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC17774w.a<c, a> implements InterfaceC17723Q {
            public a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            AbstractC17774w.m23001o(c.class, cVar);
        }

        /* JADX INFO: renamed from: q */
        public static void m25430q(c cVar, String str) {
            cVar.getClass();
            str.getClass();
            cVar.typeUrl_ = str;
        }

        /* JADX INFO: renamed from: r */
        public static void m25431r(c cVar, EnumC19183I enumC19183I) {
            cVar.getClass();
            cVar.outputPrefixType_ = enumC19183I.getNumber();
        }

        /* JADX INFO: renamed from: s */
        public static void m25432s(c cVar, EnumC19212z enumC19212z) {
            cVar.getClass();
            cVar.status_ = enumC19212z.getNumber();
        }

        /* JADX INFO: renamed from: t */
        public static void m25433t(c cVar, int i10) {
            cVar.keyId_ = i10;
        }

        /* JADX INFO: renamed from: v */
        public static a m25434v() {
            return DEFAULT_INSTANCE.m23002h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
        /* JADX INFO: renamed from: i */
        public final Object mo23003i(AbstractC17774w.f fVar) {
            InterfaceC17730Y bVar;
            switch (a.f61423a[fVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a();
                case 3:
                    return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    InterfaceC17730Y<c> interfaceC17730Y = PARSER;
                    if (interfaceC17730Y != null) {
                        return interfaceC17730Y;
                    }
                    synchronized (c.class) {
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
        public final int m25435u() {
            return this.keyId_;
        }
    }

    static {
        C19178D c19178d = new C19178D();
        DEFAULT_INSTANCE = c19178d;
        AbstractC17774w.m23001o(C19178D.class, c19178d);
    }

    /* JADX INFO: renamed from: q */
    public static void m25425q(C19178D c19178d, int i10) {
        c19178d.primaryKeyId_ = i10;
    }

    /* JADX INFO: renamed from: r */
    public static void m25426r(C19178D c19178d, c cVar) {
        c19178d.getClass();
        if (!c19178d.keyInfo_.mo22690j()) {
            C17776y.d<c> dVar = c19178d.keyInfo_;
            int size = dVar.size();
            c19178d.keyInfo_ = dVar.mo22604k(size == 0 ? 10 : size * 2);
        }
        c19178d.keyInfo_.add(cVar);
    }

    /* JADX INFO: renamed from: t */
    public static b m25427t() {
        return DEFAULT_INSTANCE.m23002h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61423a[fVar.ordinal()]) {
            case 1:
                return new C19178D();
            case 2:
                return new b();
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "keyInfo_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19178D> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19178D.class) {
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
    public final c m25428s() {
        return this.keyInfo_.get(0);
    }
}
