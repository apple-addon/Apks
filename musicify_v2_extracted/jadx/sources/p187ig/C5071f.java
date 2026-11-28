package p187ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.AbstractC4871w;
import com.google.crypto.tink.shaded.protobuf.Q;
import com.google.crypto.tink.shaded.protobuf.Y;
import com.google.crypto.tink.shaded.protobuf.d0;

/* JADX INFO: renamed from: ig.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5071f extends AbstractC4871w<C5071f, b> implements Q {
    private static final C5071f DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile Y<C5071f> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC4857h keyValue_ = AbstractC4857h.f55442b;
    private C5073h params_;
    private int version_;

    /* JADX INFO: renamed from: ig.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59868a;

        static {
            int[] iArr = new int[AbstractC4871w.f.values().length];
            f59868a = iArr;
            try {
                iArr[AbstractC4871w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59868a[AbstractC4871w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59868a[AbstractC4871w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59868a[AbstractC4871w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59868a[AbstractC4871w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59868a[AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f59868a[AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4871w.a<C5071f, b> implements Q {
        public b() {
            super(C5071f.DEFAULT_INSTANCE);
        }
    }

    static {
        C5071f c5071f = new C5071f();
        DEFAULT_INSTANCE = c5071f;
        AbstractC4871w.o(C5071f.class, c5071f);
    }

    public static void q(C5071f c5071f) {
        c5071f.version_ = 0;
    }

    public static void r(C5071f c5071f, C5073h c5073h) {
        c5071f.getClass();
        c5073h.getClass();
        c5071f.params_ = c5073h;
    }

    public static void s(C5071f c5071f, AbstractC4857h.f fVar) {
        c5071f.getClass();
        c5071f.keyValue_ = fVar;
    }

    public static C5071f t() {
        return DEFAULT_INSTANCE;
    }

    public static b x() {
        return DEFAULT_INSTANCE.h();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final Object i(AbstractC4871w.f fVar) {
        Y bVar;
        switch (a.f59868a[fVar.ordinal()]) {
            case 1:
                return new C5071f();
            case 2:
                return new b();
            case 3:
                return new d0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<C5071f> y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C5071f.class) {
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

    public final AbstractC4857h u() {
        return this.keyValue_;
    }

    public final C5073h v() {
        C5073h c5073h = this.params_;
        return c5073h == null ? C5073h.p() : c5073h;
    }

    public final int w() {
        return this.version_;
    }
}
