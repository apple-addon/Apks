package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4866q extends AbstractC4865p<AbstractC4871w.d> {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f55517a;

        static {
            int[] iArr = new int[r0.values().length];
            f55517a = iArr;
            try {
                iArr[r0.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55517a[r0.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55517a[r0.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f55517a[r0.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f55517a[r0.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f55517a[r0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f55517a[r0.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f55517a[r0.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f55517a[r0.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f55517a[r0.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f55517a[r0.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f55517a[r0.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f55517a[r0.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f55517a[r0.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f55517a[r0.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f55517a[r0.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f55517a[r0.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f55517a[r0.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4865p
    public final void a(Map.Entry entry) {
        ((AbstractC4871w.d) entry.getKey()).getClass();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4865p
    public final AbstractC4871w.e b(C4864o c4864o, P p8, int i10) {
        c4864o.getClass();
        return c4864o.f55502a.get(new C4864o.a(p8, i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4865p
    public final C4867s<AbstractC4871w.d> c(Object obj) {
        return ((AbstractC4871w.c) obj).extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4865p
    public final C4867s<AbstractC4871w.d> d(Object obj) {
        AbstractC4871w.c cVar = (AbstractC4871w.c) obj;
        C4867s<AbstractC4871w.d> c4867s = cVar.extensions;
        if (c4867s.f55523b) {
            cVar.extensions = c4867s.clone();
        }
        return cVar.extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4865p
    public final boolean e(P p8) {
        return p8 instanceof AbstractC4871w.c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4865p
    public final void f(Object obj) {
        C4867s<AbstractC4871w.d> c4867s = ((AbstractC4871w.c) obj).extensions;
        if (c4867s.f55523b) {
            return;
        }
        c4867s.f55522a.h();
        c4867s.f55523b = true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4865p
    public final Object g(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4865p
    public final void h(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4865p
    public final void i(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC4865p
    public final void j(Map.Entry entry) throws IOException {
        ((AbstractC4871w.d) entry.getKey()).getClass();
        int[] iArr = a.f55517a;
        throw null;
    }
}
