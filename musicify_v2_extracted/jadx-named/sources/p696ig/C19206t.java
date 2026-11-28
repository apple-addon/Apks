package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19206t extends AbstractC17774w<C19206t, b> implements InterfaceC17723Q {
    private static final C19206t DEFAULT_INSTANCE;
    public static final int ENCRYPTED_KEYSET_FIELD_NUMBER = 2;
    public static final int KEYSET_INFO_FIELD_NUMBER = 3;
    private static volatile InterfaceC17730Y<C19206t> PARSER;
    private AbstractC17746h encryptedKeyset_ = AbstractC17746h.f56916b;
    private C19178D keysetInfo_;

    /* JADX INFO: renamed from: ig.t$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61450a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61450a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61450a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61450a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61450a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61450a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61450a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61450a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.t$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19206t, b> implements InterfaceC17723Q {
        public b() {
            super(C19206t.DEFAULT_INSTANCE);
        }
    }

    static {
        C19206t c19206t = new C19206t();
        DEFAULT_INSTANCE = c19206t;
        AbstractC17774w.m23001o(C19206t.class, c19206t);
    }

    /* JADX INFO: renamed from: q */
    public static void m25562q(C19206t c19206t, AbstractC17746h.f fVar) {
        c19206t.getClass();
        c19206t.encryptedKeyset_ = fVar;
    }

    /* JADX INFO: renamed from: r */
    public static void m25563r(C19206t c19206t, C19178D c19178d) {
        c19206t.getClass();
        c19206t.keysetInfo_ = c19178d;
    }

    /* JADX INFO: renamed from: t */
    public static b m25564t() {
        return DEFAULT_INSTANCE.m23002h();
    }

    /* JADX INFO: renamed from: u */
    public static C19206t m25565u(byte[] bArr, C17760o c17760o) throws C17777z {
        return (C19206t) AbstractC17774w.m23000n(DEFAULT_INSTANCE, bArr, c17760o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61450a[fVar.ordinal()]) {
            case 1:
                return new C19206t();
            case 2:
                return new b();
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\n\u0003\t", new Object[]{"encryptedKeyset_", "keysetInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19206t> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19206t.class) {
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
    public final AbstractC17746h m25566s() {
        return this.encryptedKeyset_;
    }
}
