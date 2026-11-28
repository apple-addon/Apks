package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.C17776y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19211y extends AbstractC17774w<C19211y, b> implements InterfaceC17723Q {
    private static final C19211y DEFAULT_INSTANCE;
    public static final int KEY_MATERIAL_TYPE_FIELD_NUMBER = 3;
    private static volatile InterfaceC17730Y<C19211y> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int keyMaterialType_;
    private String typeUrl_ = "";
    private AbstractC17746h value_ = AbstractC17746h.f56916b;

    /* JADX INFO: renamed from: ig.y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61454a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61454a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61454a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61454a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61454a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61454a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61454a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61454a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19211y, b> implements InterfaceC17723Q {
        public b() {
            super(C19211y.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: renamed from: ig.y$c */
    /* JADX INFO: compiled from: MusicApp */
    public enum c implements C17776y.a {
        UNKNOWN_KEYMATERIAL(0),
        SYMMETRIC(1),
        ASYMMETRIC_PRIVATE(2),
        ASYMMETRIC_PUBLIC(3),
        REMOTE(4),
        UNRECOGNIZED(-1);

        public static final int ASYMMETRIC_PRIVATE_VALUE = 2;
        public static final int ASYMMETRIC_PUBLIC_VALUE = 3;
        public static final int REMOTE_VALUE = 4;
        public static final int SYMMETRIC_VALUE = 1;
        public static final int UNKNOWN_KEYMATERIAL_VALUE = 0;
        private static final C17776y.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: ig.y$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements C17776y.b<c> {
        }

        c(int i10) {
            this.value = i10;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.C17776y.a
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
    }

    static {
        C19211y c19211y = new C19211y();
        DEFAULT_INSTANCE = c19211y;
        AbstractC17774w.m23001o(C19211y.class, c19211y);
    }

    /* JADX INFO: renamed from: q */
    public static void m25585q(C19211y c19211y, String str) {
        c19211y.getClass();
        str.getClass();
        c19211y.typeUrl_ = str;
    }

    /* JADX INFO: renamed from: r */
    public static void m25586r(C19211y c19211y, AbstractC17746h abstractC17746h) {
        c19211y.getClass();
        abstractC17746h.getClass();
        c19211y.value_ = abstractC17746h;
    }

    /* JADX INFO: renamed from: s */
    public static void m25587s(C19211y c19211y, c cVar) {
        c19211y.getClass();
        c19211y.keyMaterialType_ = cVar.getNumber();
    }

    /* JADX INFO: renamed from: t */
    public static C19211y m25588t() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static b m25589x() {
        return DEFAULT_INSTANCE.m23002h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61454a[fVar.ordinal()]) {
            case 1:
                return new C19211y();
            case 2:
                return new b();
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"typeUrl_", "value_", "keyMaterialType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19211y> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19211y.class) {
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
    public final c m25590u() {
        c cVar;
        int i10 = this.keyMaterialType_;
        if (i10 == 0) {
            cVar = c.UNKNOWN_KEYMATERIAL;
        } else if (i10 == 1) {
            cVar = c.SYMMETRIC;
        } else if (i10 == 2) {
            cVar = c.ASYMMETRIC_PRIVATE;
        } else if (i10 != 3) {
            cVar = i10 != 4 ? null : c.REMOTE;
        } else {
            cVar = c.ASYMMETRIC_PUBLIC;
        }
        return cVar == null ? c.UNRECOGNIZED : cVar;
    }

    /* JADX INFO: renamed from: v */
    public final String m25591v() {
        return this.typeUrl_;
    }

    /* JADX INFO: renamed from: w */
    public final AbstractC17746h m25592w() {
        return this.value_;
    }
}
