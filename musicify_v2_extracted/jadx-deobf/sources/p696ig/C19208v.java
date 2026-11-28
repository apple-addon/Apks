package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17746h;
import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.C17760o;
import com.google.crypto.tink.shaded.protobuf.C17777z;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19208v extends AbstractC17774w<C19208v, b> implements InterfaceC17723Q {
    private static final C19208v DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    public static final int PARAMS_FIELD_NUMBER = 2;
    private static volatile InterfaceC17730Y<C19208v> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC17746h keyValue_ = AbstractC17746h.f56916b;
    private C19210x params_;
    private int version_;

    /* JADX INFO: renamed from: ig.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61451a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61451a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61451a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61451a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61451a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61451a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61451a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61451a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19208v, b> implements InterfaceC17723Q {
        public b() {
            super(C19208v.DEFAULT_INSTANCE);
        }
    }

    static {
        C19208v c19208v = new C19208v();
        DEFAULT_INSTANCE = c19208v;
        AbstractC17774w.m23001o(C19208v.class, c19208v);
    }

    /* JADX INFO: renamed from: q */
    public static void m25568q(C19208v c19208v) {
        c19208v.version_ = 0;
    }

    /* JADX INFO: renamed from: r */
    public static void m25569r(C19208v c19208v, C19210x c19210x) {
        c19208v.getClass();
        c19210x.getClass();
        c19208v.params_ = c19210x;
    }

    /* JADX INFO: renamed from: s */
    public static void m25570s(C19208v c19208v, AbstractC17746h.f fVar) {
        c19208v.getClass();
        c19208v.keyValue_ = fVar;
    }

    /* JADX INFO: renamed from: t */
    public static C19208v m25571t() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: renamed from: x */
    public static b m25572x() {
        return DEFAULT_INSTANCE.m23002h();
    }

    /* JADX INFO: renamed from: y */
    public static C19208v m25573y(AbstractC17746h abstractC17746h, C17760o c17760o) throws C17777z {
        return (C19208v) AbstractC17774w.m22999m(DEFAULT_INSTANCE, abstractC17746h, c17760o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61451a[fVar.ordinal()]) {
            case 1:
                return new C19208v();
            case 2:
                return new b();
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"version_", "params_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19208v> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19208v.class) {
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
    public final AbstractC17746h m25574u() {
        return this.keyValue_;
    }

    /* JADX INFO: renamed from: v */
    public final C19210x m25575v() {
        C19210x c19210x = this.params_;
        return c19210x == null ? C19210x.m25581p() : c19210x;
    }

    /* JADX INFO: renamed from: w */
    public final int m25576w() {
        return this.version_;
    }
}
