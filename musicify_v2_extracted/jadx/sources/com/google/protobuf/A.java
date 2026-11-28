package com.google.protobuf;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends AbstractC4920y<H.c> {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55612a;

        static {
            int[] iArr = new int[T0.b.values().length];
            f55612a = iArr;
            try {
                iArr[T0.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55612a[T0.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55612a[T0.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55612a[T0.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55612a[T0.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55612a[T0.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f55612a[T0.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f55612a[T0.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f55612a[T0.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f55612a[T0.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f55612a[T0.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f55612a[T0.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f55612a[T0.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f55612a[T0.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f55612a[T0.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f55612a[T0.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f55612a[T0.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f55612a[T0.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final int a(Map.Entry<?, ?> entry) {
        ((H.c) entry.getKey()).getClass();
        return 0;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final Object b(C4919x c4919x, InterfaceC4889g0 interfaceC4889g0, int i10) {
        c4919x.getClass();
        return c4919x.f56481a.get(new C4919x.a(i10, interfaceC4889g0));
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final D<H.c> c(Object obj) {
        return ((H.b) obj).f55699d;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final D<H.c> d(Object obj) {
        H.b bVar = (H.b) obj;
        D<H.c> d10 = bVar.f55699d;
        if (d10.f55638b) {
            bVar.f55699d = d10.clone();
        }
        return bVar.f55699d;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final boolean e(InterfaceC4889g0 interfaceC4889g0) {
        return interfaceC4889g0 instanceof H.b;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final void f(Object obj) {
        ((H.b) obj).f55699d.q();
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final Object g(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final void h(y0 y0Var, Object obj, C4919x c4919x, D<H.c> d10) throws IOException {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final void i(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final void j(U0 u9, Map.Entry<?, ?> entry) throws IOException {
        ((H.c) entry.getKey()).getClass();
        int[] iArr = a.f55612a;
        throw null;
    }
}
