package p187ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC4871w;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4873y;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.Q;
import com.google.crypto.tink.shaded.protobuf.Y;
import com.google.crypto.tink.shaded.protobuf.c0;
import com.google.crypto.tink.shaded.protobuf.d0;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C extends AbstractC4871w<C, b> implements Q {
    private static final C DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile Y<C> PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private C4873y.d<c> key_ = c0.f55420d;
    private int primaryKeyId_;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59854a;

        static {
            int[] iArr = new int[AbstractC4871w.f.values().length];
            f59854a = iArr;
            try {
                iArr[AbstractC4871w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59854a[AbstractC4871w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59854a[AbstractC4871w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59854a[AbstractC4871w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59854a[AbstractC4871w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59854a[AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f59854a[AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4871w.a<C, b> implements Q {
        public b() {
            super(C.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC4871w<c, a> implements Q {
        private static final c DEFAULT_INSTANCE;
        public static final int KEY_DATA_FIELD_NUMBER = 1;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile Y<c> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        private y keyData_;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;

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

        public static void q(c cVar, y yVar) {
            cVar.getClass();
            cVar.keyData_ = yVar;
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

        public static a z() {
            return DEFAULT_INSTANCE.h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
        public final Object i(AbstractC4871w.f fVar) {
            Y bVar;
            switch (a.f59854a[fVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a();
                case 3:
                    return new d0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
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

        public final y u() {
            y yVar = this.keyData_;
            return yVar == null ? y.t() : yVar;
        }

        public final int v() {
            return this.keyId_;
        }

        public final I w() {
            I iA = I.a(this.outputPrefixType_);
            return iA == null ? I.UNRECOGNIZED : iA;
        }

        public final z x() {
            z zVar;
            int i10 = this.status_;
            if (i10 == 0) {
                zVar = z.UNKNOWN_STATUS;
            } else if (i10 == 1) {
                zVar = z.ENABLED;
            } else if (i10 != 2) {
                zVar = i10 != 3 ? null : z.DESTROYED;
            } else {
                zVar = z.DISABLED;
            }
            return zVar == null ? z.UNRECOGNIZED : zVar;
        }

        public final boolean y() {
            return this.keyData_ != null;
        }
    }

    static {
        C c10 = new C();
        DEFAULT_INSTANCE = c10;
        AbstractC4871w.o(C.class, c10);
    }

    public static void q(C c10, int i10) {
        c10.primaryKeyId_ = i10;
    }

    public static void r(C c10, c cVar) {
        c10.getClass();
        if (!c10.key_.j()) {
            C4873y.d<c> dVar = c10.key_;
            int size = dVar.size();
            c10.key_ = dVar.k(size == 0 ? 10 : size * 2);
        }
        c10.key_.add(cVar);
    }

    public static b w() {
        return DEFAULT_INSTANCE.h();
    }

    public static C x(byte[] bArr, C4864o c4864o) throws C4874z {
        return (C) AbstractC4871w.n(DEFAULT_INSTANCE, bArr, c4864o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final Object i(AbstractC4871w.f fVar) {
        Y bVar;
        switch (a.f59854a[fVar.ordinal()]) {
            case 1:
                return new C();
            case 2:
                return new b();
            case 3:
                return new d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<C> y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C.class) {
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

    public final c s(int i10) {
        return this.key_.get(i10);
    }

    public final int t() {
        return this.key_.size();
    }

    public final List<c> u() {
        return this.key_;
    }

    public final int v() {
        return this.primaryKeyId_;
    }
}
