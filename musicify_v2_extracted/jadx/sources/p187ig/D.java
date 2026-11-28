package p187ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC4871w;
import com.google.crypto.tink.shaded.protobuf.C4873y;
import com.google.crypto.tink.shaded.protobuf.Q;
import com.google.crypto.tink.shaded.protobuf.Y;
import com.google.crypto.tink.shaded.protobuf.c0;
import com.google.crypto.tink.shaded.protobuf.d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class D extends AbstractC4871w<D, b> implements Q {
    private static final D DEFAULT_INSTANCE;
    public static final int KEY_INFO_FIELD_NUMBER = 2;
    private static volatile Y<D> PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private C4873y.d<c> keyInfo_ = c0.f55420d;
    private int primaryKeyId_;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59855a;

        static {
            int[] iArr = new int[AbstractC4871w.f.values().length];
            f59855a = iArr;
            try {
                iArr[AbstractC4871w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59855a[AbstractC4871w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59855a[AbstractC4871w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59855a[AbstractC4871w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59855a[AbstractC4871w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59855a[AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f59855a[AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4871w.a<D, b> implements Q {
        public b() {
            super(D.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC4871w<c, a> implements Q {
        private static final c DEFAULT_INSTANCE;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile Y<c> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        public static final int TYPE_URL_FIELD_NUMBER = 1;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;
        private String typeUrl_ = "";

        /* JADX INFO: compiled from: MusicApp */
        public static final class a extends AbstractC4871w.a<c, a> implements Q {
            public a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            AbstractC4871w.o(c.class, cVar);
        }

        public static void q(c cVar, String str) {
            cVar.getClass();
            str.getClass();
            cVar.typeUrl_ = str;
        }

        public static void r(c cVar, I i10) {
            cVar.getClass();
            cVar.outputPrefixType_ = i10.getNumber();
        }

        public static void s(c cVar, z zVar) {
            cVar.getClass();
            cVar.status_ = zVar.getNumber();
        }

        public static void t(c cVar, int i10) {
            cVar.keyId_ = i10;
        }

        public static a v() {
            return DEFAULT_INSTANCE.h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
        public final Object i(AbstractC4871w.f fVar) {
            Y bVar;
            switch (a.f59855a[fVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a();
                case 3:
                    return new d0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"typeUrl_", "status_", "keyId_", "outputPrefixType_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    Y<c> y10 = PARSER;
                    if (y10 != null) {
                        return y10;
                    }
                    synchronized (c.class) {
                        try {
                            bVar = PARSER;
                            if (bVar == null) {
                                bVar = new AbstractC4871w.b();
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

        public final int u() {
            return this.keyId_;
        }
    }

    static {
        D d10 = new D();
        DEFAULT_INSTANCE = d10;
        AbstractC4871w.o(D.class, d10);
    }

    public static void q(D d10, int i10) {
        d10.primaryKeyId_ = i10;
    }

    public static void r(D d10, c cVar) {
        d10.getClass();
        if (!d10.keyInfo_.j()) {
            C4873y.d<c> dVar = d10.keyInfo_;
            int size = dVar.size();
            d10.keyInfo_ = dVar.k(size == 0 ? 10 : size * 2);
        }
        d10.keyInfo_.add(cVar);
    }

    public static b t() {
        return DEFAULT_INSTANCE.h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final Object i(AbstractC4871w.f fVar) {
        Y bVar;
        switch (a.f59855a[fVar.ordinal()]) {
            case 1:
                return new D();
            case 2:
                return new b();
            case 3:
                return new d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "keyInfo_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<D> y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (D.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC4871w.b();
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

    public final c s() {
        return this.keyInfo_.get(0);
    }
}
