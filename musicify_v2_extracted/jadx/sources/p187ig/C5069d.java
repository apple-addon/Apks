package p187ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.AbstractC4871w;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.Q;
import com.google.crypto.tink.shaded.protobuf.Y;
import com.google.crypto.tink.shaded.protobuf.d0;

/* JADX INFO: renamed from: ig.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5069d extends AbstractC4871w<C5069d, b> implements Q {
    public static final int AES_CTR_KEY_FIELD_NUMBER = 2;
    private static final C5069d DEFAULT_INSTANCE;
    public static final int HMAC_KEY_FIELD_NUMBER = 3;
    private static volatile Y<C5069d> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private C5071f aesCtrKey_;
    private v hmacKey_;
    private int version_;

    /* JADX INFO: renamed from: ig.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59866a;

        static {
            int[] iArr = new int[AbstractC4871w.f.values().length];
            f59866a = iArr;
            try {
                iArr[AbstractC4871w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59866a[AbstractC4871w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59866a[AbstractC4871w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59866a[AbstractC4871w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59866a[AbstractC4871w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59866a[AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f59866a[AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4871w.a<C5069d, b> implements Q {
        public b() {
            super(C5069d.DEFAULT_INSTANCE);
        }
    }

    static {
        C5069d c5069d = new C5069d();
        DEFAULT_INSTANCE = c5069d;
        AbstractC4871w.o(C5069d.class, c5069d);
    }

    public static void q(C5069d c5069d) {
        c5069d.version_ = 0;
    }

    public static void r(C5069d c5069d, C5071f c5071f) {
        c5069d.getClass();
        c5071f.getClass();
        c5069d.aesCtrKey_ = c5071f;
    }

    public static void s(C5069d c5069d, v vVar) {
        c5069d.getClass();
        vVar.getClass();
        c5069d.hmacKey_ = vVar;
    }

    public static b w() {
        return DEFAULT_INSTANCE.h();
    }

    public static C5069d x(AbstractC4857h abstractC4857h, C4864o c4864o) throws C4874z {
        return (C5069d) AbstractC4871w.m(DEFAULT_INSTANCE, abstractC4857h, c4864o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final Object i(AbstractC4871w.f fVar) {
        Y bVar;
        switch (a.f59866a[fVar.ordinal()]) {
            case 1:
                return new C5069d();
            case 2:
                return new b();
            case 3:
                return new d0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\t", new Object[]{"version_", "aesCtrKey_", "hmacKey_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<C5069d> y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C5069d.class) {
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

    public final C5071f t() {
        C5071f c5071f = this.aesCtrKey_;
        return c5071f == null ? C5071f.t() : c5071f;
    }

    public final v u() {
        v vVar = this.hmacKey_;
        return vVar == null ? v.t() : vVar;
    }

    public final int v() {
        return this.version_;
    }
}
