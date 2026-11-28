package p187ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC4871w;
import com.google.crypto.tink.shaded.protobuf.C4873y;
import com.google.crypto.tink.shaded.protobuf.Q;
import com.google.crypto.tink.shaded.protobuf.Y;
import com.google.crypto.tink.shaded.protobuf.c0;
import com.google.crypto.tink.shaded.protobuf.d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class J extends AbstractC4871w<J, b> implements Q {
    public static final int CONFIG_NAME_FIELD_NUMBER = 1;
    private static final J DEFAULT_INSTANCE;
    public static final int ENTRY_FIELD_NUMBER = 2;
    private static volatile Y<J> PARSER;
    private String configName_ = "";
    private C4873y.d<B> entry_ = c0.f55420d;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59860a;

        static {
            int[] iArr = new int[AbstractC4871w.f.values().length];
            f59860a = iArr;
            try {
                iArr[AbstractC4871w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59860a[AbstractC4871w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59860a[AbstractC4871w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59860a[AbstractC4871w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59860a[AbstractC4871w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59860a[AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f59860a[AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4871w.a<J, b> implements Q {
    }

    static {
        J j10 = new J();
        DEFAULT_INSTANCE = j10;
        AbstractC4871w.o(J.class, j10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final Object i(AbstractC4871w.f fVar) {
        Y bVar;
        switch (a.f59860a[fVar.ordinal()]) {
            case 1:
                return new J();
            case 2:
                return new b(DEFAULT_INSTANCE);
            case 3:
                return new d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"configName_", "entry_", B.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<J> y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (J.class) {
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
}
