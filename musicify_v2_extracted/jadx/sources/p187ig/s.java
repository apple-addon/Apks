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
public final class s extends AbstractC4871w<s, b> implements Q {
    private static final s DEFAULT_INSTANCE;
    private static volatile Y<s> PARSER;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59881a;

        static {
            int[] iArr = new int[AbstractC4871w.f.values().length];
            f59881a = iArr;
            try {
                iArr[AbstractC4871w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59881a[AbstractC4871w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59881a[AbstractC4871w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59881a[AbstractC4871w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59881a[AbstractC4871w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59881a[AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f59881a[AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4871w.a<s, b> implements Q {
    }

    static {
        s sVar = new s();
        DEFAULT_INSTANCE = sVar;
        AbstractC4871w.o(s.class, sVar);
    }

    public static s p(AbstractC4857h abstractC4857h, C4864o c4864o) throws C4874z {
        return (s) AbstractC4871w.m(DEFAULT_INSTANCE, abstractC4857h, c4864o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final Object i(AbstractC4871w.f fVar) {
        Y bVar;
        switch (a.f59881a[fVar.ordinal()]) {
            case 1:
                return new s();
            case 2:
                return new b(DEFAULT_INSTANCE);
            case 3:
                return new d0(DEFAULT_INSTANCE, "\u0000\u0000", null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<s> y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (s.class) {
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
