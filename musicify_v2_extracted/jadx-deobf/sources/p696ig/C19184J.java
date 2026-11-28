package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17737c0;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.C17776y;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class C19184J extends AbstractC17774w<C19184J, b> implements InterfaceC17723Q {
    public static final int CONFIG_NAME_FIELD_NUMBER = 1;
    private static final C19184J DEFAULT_INSTANCE;
    public static final int ENTRY_FIELD_NUMBER = 2;
    private static volatile InterfaceC17730Y<C19184J> PARSER;
    private String configName_ = "";
    private C17776y.d<C19176B> entry_ = C17737c0.f56894d;

    /* JADX INFO: renamed from: ig.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61428a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61428a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61428a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61428a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61428a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61428a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61428a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61428a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.J$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19184J, b> implements InterfaceC17723Q {
    }

    static {
        C19184J c19184j = new C19184J();
        DEFAULT_INSTANCE = c19184j;
        AbstractC17774w.m23001o(C19184J.class, c19184j);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61428a[fVar.ordinal()]) {
            case 1:
                return new C19184J();
            case 2:
                return new b(DEFAULT_INSTANCE);
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"configName_", "entry_", C19176B.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19184J> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19184J.class) {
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
}
