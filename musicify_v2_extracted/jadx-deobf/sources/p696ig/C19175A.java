package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19175A extends AbstractC17774w<C19175A, b> implements InterfaceC17723Q {
    private static final C19175A DEFAULT_INSTANCE;
    public static final int OUTPUT_PREFIX_TYPE_FIELD_NUMBER = 3;
    private static volatile InterfaceC17730Y<C19175A> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int outputPrefixType_;
    private String typeUrl_ = "";
    private AbstractC17746h value_ = AbstractC17746h.f56916b;

    /* JADX INFO: renamed from: ig.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61420a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61420a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61420a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61420a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61420a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61420a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61420a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61420a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.A$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19175A, b> implements InterfaceC17723Q {
        public b() {
            super(C19175A.DEFAULT_INSTANCE);
        }
    }

    static {
        C19175A c19175a = new C19175A();
        DEFAULT_INSTANCE = c19175a;
        AbstractC17774w.m23001o(C19175A.class, c19175a);
    }

    /* JADX INFO: renamed from: q */
    public static void m25396q(C19175A c19175a, String str) {
        c19175a.getClass();
        c19175a.typeUrl_ = str;
    }

    /* JADX INFO: renamed from: r */
    public static void m25397r(C19175A c19175a, AbstractC17746h.f fVar) {
        c19175a.getClass();
        c19175a.value_ = fVar;
    }

    /* JADX INFO: renamed from: s */
    public static void m25398s(C19175A c19175a, EnumC19183I enumC19183I) {
        c19175a.getClass();
        c19175a.outputPrefixType_ = enumC19183I.getNumber();
    }

    /* JADX INFO: renamed from: t */
    public static C19175A m25399t() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static b m25400x() {
        return DEFAULT_INSTANCE.m23002h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61420a[fVar.ordinal()]) {
            case 1:
                return new C19175A();
            case 2:
                return new b();
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "outputPrefixType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19175A> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19175A.class) {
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
    public final EnumC19183I m25401u() {
        EnumC19183I enumC19183IM25457a = EnumC19183I.m25457a(this.outputPrefixType_);
        return enumC19183IM25457a == null ? EnumC19183I.UNRECOGNIZED : enumC19183IM25457a;
    }

    /* JADX INFO: renamed from: v */
    public final String m25402v() {
        return this.typeUrl_;
    }

    /* JADX INFO: renamed from: w */
    public final AbstractC17746h m25403w() {
        return this.value_;
    }
}
