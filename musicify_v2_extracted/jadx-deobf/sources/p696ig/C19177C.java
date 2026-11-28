package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17737c0;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17776y;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;
import java.util.List;

/* JADX INFO: renamed from: ig.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19177C extends AbstractC17774w<C19177C, b> implements InterfaceC17723Q {
    private static final C19177C DEFAULT_INSTANCE;
    public static final int KEY_FIELD_NUMBER = 2;
    private static volatile InterfaceC17730Y<C19177C> PARSER = null;
    public static final int PRIMARY_KEY_ID_FIELD_NUMBER = 1;
    private C17776y.d<c> key_ = C17737c0.f56894d;
    private int primaryKeyId_;

    /* JADX INFO: renamed from: ig.C$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61422a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61422a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61422a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61422a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61422a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61422a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61422a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61422a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.C$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19177C, b> implements InterfaceC17723Q {
        public b() {
            super(C19177C.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: ig.C$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC17774w<c, a> implements InterfaceC17723Q {
        private static final c DEFAULT_INSTANCE;
        public static final int KEY_DATA_FIELD_NUMBER = 1;
        public static final int KEY_ID_FIELD_NUMBER = 3;
        public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 4;
        private static volatile InterfaceC17730Y<c> PARSER = null;
        public static final int STATUS_FIELD_NUMBER = 2;
        private C19211y keyData_;
        private int keyId_;
        private int outputPrefixType_;
        private int status_;

        /* JADX INFO: renamed from: ig.C$c$a */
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
        public static void m25414q(c cVar, C19211y c19211y) {
            cVar.getClass();
            cVar.keyData_ = c19211y;
        }

        /* JADX INFO: renamed from: r */
        public static void m25415r(c cVar, EnumC19183I enumC19183I) {
            cVar.getClass();
            cVar.outputPrefixType_ = enumC19183I.getNumber();
        }

        /* JADX INFO: renamed from: s */
        public static void m25416s(c cVar, EnumC19212z enumC19212z) {
            cVar.getClass();
            cVar.status_ = enumC19212z.getNumber();
        }

        /* JADX INFO: renamed from: t */
        public static void m25417t(c cVar, int i10) {
            cVar.keyId_ = i10;
        }

        /* JADX INFO: renamed from: z */
        public static a m25418z() {
            return DEFAULT_INSTANCE.m23002h();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
        /* JADX INFO: renamed from: i */
        public final Object mo23003i(AbstractC17774w.f fVar) {
            InterfaceC17730Y bVar;
            switch (a.f61422a[fVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a();
                case 3:
                    return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\t\u0002\f\u0003\u000b\u0004\f", new Object[]{"keyData_", "status_", "keyId_", "outputPrefixType_"});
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
        public final C19211y m25419u() {
            C19211y c19211y = this.keyData_;
            return c19211y == null ? C19211y.m25588t() : c19211y;
        }

        /* JADX INFO: renamed from: v */
        public final int m25420v() {
            return this.keyId_;
        }

        /* JADX INFO: renamed from: w */
        public final EnumC19183I m25421w() {
            EnumC19183I enumC19183IM25457a = EnumC19183I.m25457a(this.outputPrefixType_);
            return enumC19183IM25457a == null ? EnumC19183I.UNRECOGNIZED : enumC19183IM25457a;
        }

        /* JADX INFO: renamed from: x */
        public final EnumC19212z m25422x() {
            EnumC19212z enumC19212z;
            int i10 = this.status_;
            if (i10 == 0) {
                enumC19212z = EnumC19212z.UNKNOWN_STATUS;
            } else if (i10 == 1) {
                enumC19212z = EnumC19212z.ENABLED;
            } else if (i10 != 2) {
                enumC19212z = i10 != 3 ? null : EnumC19212z.DESTROYED;
            } else {
                enumC19212z = EnumC19212z.DISABLED;
            }
            return enumC19212z == null ? EnumC19212z.UNRECOGNIZED : enumC19212z;
        }

        /* JADX INFO: renamed from: y */
        public final boolean m25423y() {
            return this.keyData_ != null;
        }
    }

    static {
        C19177C c19177c = new C19177C();
        DEFAULT_INSTANCE = c19177c;
        AbstractC17774w.m23001o(C19177C.class, c19177c);
    }

    /* JADX INFO: renamed from: q */
    public static void m25405q(C19177C c19177c, int i10) {
        c19177c.primaryKeyId_ = i10;
    }

    /* JADX INFO: renamed from: r */
    public static void m25406r(C19177C c19177c, c cVar) {
        c19177c.getClass();
        if (!c19177c.key_.mo22690j()) {
            C17776y.d<c> dVar = c19177c.key_;
            int size = dVar.size();
            c19177c.key_ = dVar.mo22604k(size == 0 ? 10 : size * 2);
        }
        c19177c.key_.add(cVar);
    }

    /* JADX INFO: renamed from: w */
    public static b m25407w() {
        return DEFAULT_INSTANCE.m23002h();
    }

    /* JADX INFO: renamed from: x */
    public static C19177C m25408x(byte[] bArr, C17760o c17760o) throws C17777z {
        return (C19177C) AbstractC17774w.m23000n(DEFAULT_INSTANCE, bArr, c17760o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61422a[fVar.ordinal()]) {
            case 1:
                return new C19177C();
            case 2:
                return new b();
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"primaryKeyId_", "key_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19177C> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19177C.class) {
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
    public final c m25409s(int i10) {
        return this.key_.get(i10);
    }

    /* JADX INFO: renamed from: t */
    public final int m25410t() {
        return this.key_.size();
    }

    /* JADX INFO: renamed from: u */
    public final List<c> m25411u() {
        return this.key_;
    }

    /* JADX INFO: renamed from: v */
    public final int m25412v() {
        return this.primaryKeyId_;
    }
}
