package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19200n extends AbstractC17774w<C19200n, b> implements InterfaceC17723Q {
    private static final C19200n DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile InterfaceC17730Y<C19200n> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC17746h keyValue_ = AbstractC17746h.f56916b;
    private int version_;

    /* JADX INFO: renamed from: ig.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61444a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61444a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61444a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61444a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61444a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61444a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61444a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61444a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19200n, b> implements InterfaceC17723Q {
        public b() {
            super(C19200n.DEFAULT_INSTANCE);
        }
    }

    static {
        C19200n c19200n = new C19200n();
        DEFAULT_INSTANCE = c19200n;
        AbstractC17774w.m23001o(C19200n.class, c19200n);
    }

    /* JADX INFO: renamed from: q */
    public static void m25533q(C19200n c19200n) {
        c19200n.version_ = 0;
    }

    /* JADX INFO: renamed from: r */
    public static void m25534r(C19200n c19200n, AbstractC17746h.f fVar) {
        c19200n.getClass();
        c19200n.keyValue_ = fVar;
    }

    /* JADX INFO: renamed from: u */
    public static b m25535u() {
        return DEFAULT_INSTANCE.m23002h();
    }

    /* JADX INFO: renamed from: v */
    public static C19200n m25536v(AbstractC17746h abstractC17746h, C17760o c17760o) throws C17777z {
        return (C19200n) AbstractC17774w.m22999m(DEFAULT_INSTANCE, abstractC17746h, c17760o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61444a[fVar.ordinal()]) {
            case 1:
                return new C19200n();
            case 2:
                return new b();
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19200n> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19200n.class) {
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
    public final AbstractC17746h m25537s() {
        return this.keyValue_;
    }

    /* JADX INFO: renamed from: t */
    public final int m25538t() {
        return this.version_;
    }
}
