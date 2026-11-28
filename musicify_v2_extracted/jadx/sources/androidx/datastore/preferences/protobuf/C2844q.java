package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2844q extends AbstractC2843p<AbstractC2849w.d> {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30749a;

        static {
            int[] iArr = new int[q0.values().length];
            f30749a = iArr;
            try {
                iArr[q0.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f30749a[q0.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f30749a[q0.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f30749a[q0.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f30749a[q0.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f30749a[q0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f30749a[q0.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f30749a[q0.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f30749a[q0.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f30749a[q0.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f30749a[q0.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f30749a[q0.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f30749a[q0.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f30749a[q0.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f30749a[q0.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f30749a[q0.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f30749a[q0.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f30749a[q0.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2843p
    public final void a(Map.Entry entry) {
        ((AbstractC2849w.d) entry.getKey()).getClass();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2843p
    public final AbstractC2849w.e b(C2842o c2842o, Q q2, int i10) {
        c2842o.getClass();
        return c2842o.f30737a.get(new C2842o.a(i10, q2));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2843p
    public final C2845s<AbstractC2849w.d> c(Object obj) {
        return ((AbstractC2849w.c) obj).extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2843p
    public final C2845s<AbstractC2849w.d> d(Object obj) {
        AbstractC2849w.c cVar = (AbstractC2849w.c) obj;
        C2845s<AbstractC2849w.d> c2845s = cVar.extensions;
        if (c2845s.f30754b) {
            cVar.extensions = c2845s.clone();
        }
        return cVar.extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2843p
    public final boolean e(Q q2) {
        return q2 instanceof AbstractC2849w.c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2843p
    public final void f(Object obj) {
        ((AbstractC2849w.c) obj).extensions.h();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2843p
    public final Object g(Object obj) throws IOException {
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2843p
    public final void h(Object obj) throws IOException {
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2843p
    public final void i(Object obj) throws IOException {
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2843p
    public final void j(Map.Entry entry) throws IOException {
        ((AbstractC2849w.d) entry.getKey()).getClass();
        int[] iArr = a.f30749a;
        throw null;
    }
}
