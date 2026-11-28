package p696ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC17774w;
import com.google.crypto.tink.shaded.protobuf.C17739d0;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17723Q;
import com.google.crypto.tink.shaded.protobuf.InterfaceC17730Y;

/* JADX INFO: renamed from: ig.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19193g extends AbstractC17774w<C19193g, b> implements InterfaceC17723Q {
    private static final C19193g DEFAULT_INSTANCE;
    public static final int KEY_SIZE_FIELD_NUMBER = 2;
    public static final int PARAMS_FIELD_NUMBER = 1;
    private static volatile InterfaceC17730Y<C19193g> PARSER;
    private int keySize_;
    private C19194h params_;

    /* JADX INFO: renamed from: ig.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f61437a;

        static {
            int[] iArr = new int[AbstractC17774w.f.values().length];
            f61437a = iArr;
            try {
                iArr[AbstractC17774w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f61437a[AbstractC17774w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f61437a[AbstractC17774w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f61437a[AbstractC17774w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f61437a[AbstractC17774w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f61437a[AbstractC17774w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f61437a[AbstractC17774w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC17774w.a<C19193g, b> implements InterfaceC17723Q {
    }

    static {
        C19193g c19193g = new C19193g();
        DEFAULT_INSTANCE = c19193g;
        AbstractC17774w.m23001o(C19193g.class, c19193g);
    }

    /* JADX INFO: renamed from: p */
    public static C19193g m25501p() {
        return DEFAULT_INSTANCE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17774w
    /* JADX INFO: renamed from: i */
    public final Object mo23003i(AbstractC17774w.f fVar) {
        InterfaceC17730Y bVar;
        switch (a.f61437a[fVar.ordinal()]) {
            case 1:
                return new C19193g();
            case 2:
                return new b(DEFAULT_INSTANCE);
            case 3:
                return new C17739d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\u000b", new Object[]{"params_", "keySize_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC17730Y<C19193g> interfaceC17730Y = PARSER;
                if (interfaceC17730Y != null) {
                    return interfaceC17730Y;
                }
                synchronized (C19193g.class) {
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

    /* JADX INFO: renamed from: q */
    public final int m25502q() {
        return this.keySize_;
    }

    /* JADX INFO: renamed from: r */
    public final C19194h m25503r() {
        C19194h c19194h = this.params_;
        return c19194h == null ? C19194h.m25504p() : c19194h;
    }
}
