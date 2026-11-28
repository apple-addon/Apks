package p187ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.AbstractC4871w;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.Q;
import com.google.crypto.tink.shaded.protobuf.Y;
import com.google.crypto.tink.shaded.protobuf.d0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends AbstractC4871w<o, b> implements Q {
    private static final o DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    private static volatile Y<o> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private int keySize_;
    private int version_;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59877a;

        static {
            int[] iArr = new int[AbstractC4871w.f.values().length];
            f59877a = iArr;
            try {
                iArr[AbstractC4871w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59877a[AbstractC4871w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59877a[AbstractC4871w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59877a[AbstractC4871w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59877a[AbstractC4871w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59877a[AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f59877a[AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4871w.a<o, b> implements Q {
    }

    static {
        o oVar = new o();
        DEFAULT_INSTANCE = oVar;
        AbstractC4871w.o(o.class, oVar);
    }

    public static o q(AbstractC4857h abstractC4857h, C4864o c4864o) throws C4874z {
        return (o) AbstractC4871w.m(DEFAULT_INSTANCE, abstractC4857h, c4864o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final Object i(AbstractC4871w.f fVar) {
        Y bVar;
        switch (a.f59877a[fVar.ordinal()]) {
            case 1:
                return new o();
            case 2:
                return new b(DEFAULT_INSTANCE);
            case 3:
                return new d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"version_", "keySize_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<o> y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (o.class) {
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

    public final int p() {
        return this.keySize_;
    }
}
