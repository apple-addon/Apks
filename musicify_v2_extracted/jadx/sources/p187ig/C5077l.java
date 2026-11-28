package p187ig;

import com.google.crypto.tink.shaded.protobuf.AbstractC4857h;
import com.google.crypto.tink.shaded.protobuf.AbstractC4871w;
import com.google.crypto.tink.shaded.protobuf.C4864o;
import com.google.crypto.tink.shaded.protobuf.C4874z;
import com.google.crypto.tink.shaded.protobuf.Q;
import com.google.crypto.tink.shaded.protobuf.Y;
import com.google.crypto.tink.shaded.protobuf.d0;

/* JADX INFO: renamed from: ig.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5077l extends AbstractC4871w<C5077l, b> implements Q {
    private static final C5077l DEFAULT_INSTANCE;
    public static final int KEY_VALUE_FIELD_NUMBER = 3;
    private static volatile Y<C5077l> PARSER = null;
    public static final int VERSION_FIELD_NUMBER = 1;
    private AbstractC4857h keyValue_ = AbstractC4857h.f55442b;
    private int version_;

    /* JADX INFO: renamed from: ig.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f59874a;

        static {
            int[] iArr = new int[AbstractC4871w.f.values().length];
            f59874a = iArr;
            try {
                iArr[AbstractC4871w.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59874a[AbstractC4871w.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59874a[AbstractC4871w.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59874a[AbstractC4871w.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59874a[AbstractC4871w.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59874a[AbstractC4871w.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f59874a[AbstractC4871w.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: renamed from: ig.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC4871w.a<C5077l, b> implements Q {
        public b() {
            super(C5077l.DEFAULT_INSTANCE);
        }
    }

    static {
        C5077l c5077l = new C5077l();
        DEFAULT_INSTANCE = c5077l;
        AbstractC4871w.o(C5077l.class, c5077l);
    }

    public static void q(C5077l c5077l) {
        c5077l.version_ = 0;
    }

    public static void r(C5077l c5077l, AbstractC4857h.f fVar) {
        c5077l.getClass();
        c5077l.keyValue_ = fVar;
    }

    public static b u() {
        return DEFAULT_INSTANCE.h();
    }

    public static C5077l v(AbstractC4857h abstractC4857h, C4864o c4864o) throws C4874z {
        return (C5077l) AbstractC4871w.m(DEFAULT_INSTANCE, abstractC4857h, c4864o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4871w
    public final Object i(AbstractC4871w.f fVar) {
        Y bVar;
        switch (a.f59874a[fVar.ordinal()]) {
            case 1:
                return new C5077l();
            case 2:
                return new b();
            case 3:
                return new d0(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001\u000b\u0003\n", new Object[]{"version_", "keyValue_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Y<C5077l> y10 = PARSER;
                if (y10 != null) {
                    return y10;
                }
                synchronized (C5077l.class) {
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

    public final AbstractC4857h s() {
        return this.keyValue_;
    }

    public final int t() {
        return this.version_;
    }
}
