package com.google.protobuf;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17929A extends AbstractC18023y<AbstractC17943H.c> {

    /* JADX INFO: renamed from: com.google.protobuf.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f57088a;

        static {
            int[] iArr = new int[C17967T0.b.values().length];
            f57088a = iArr;
            try {
                iArr[C17967T0.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57088a[C17967T0.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57088a[C17967T0.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57088a[C17967T0.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57088a[C17967T0.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57088a[C17967T0.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f57088a[C17967T0.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f57088a[C17967T0.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f57088a[C17967T0.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f57088a[C17967T0.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f57088a[C17967T0.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f57088a[C17967T0.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f57088a[C17967T0.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f57088a[C17967T0.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f57088a[C17967T0.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f57088a[C17967T0.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f57088a[C17967T0.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f57088a[C17967T0.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: a */
    public final int mo23075a(Map.Entry<?, ?> entry) {
        ((AbstractC17943H.c) entry.getKey()).getClass();
        return 0;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: b */
    public final Object mo23076b(C18021x c18021x, InterfaceC17988g0 interfaceC17988g0, int i10) {
        c18021x.getClass();
        return c18021x.f57978a.get(new C18021x.a(i10, interfaceC17988g0));
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: c */
    public final C17935D<AbstractC17943H.c> mo23077c(Object obj) {
        return ((AbstractC17943H.b) obj).f57176d;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: d */
    public final C17935D<AbstractC17943H.c> mo23078d(Object obj) {
        AbstractC17943H.b bVar = (AbstractC17943H.b) obj;
        C17935D<AbstractC17943H.c> c17935d = bVar.f57176d;
        if (c17935d.f57115b) {
            bVar.f57176d = c17935d.clone();
        }
        return bVar.f57176d;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: e */
    public final boolean mo23079e(InterfaceC17988g0 interfaceC17988g0) {
        return interfaceC17988g0 instanceof AbstractC17943H.b;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: f */
    public final void mo23080f(Object obj) {
        ((AbstractC17943H.b) obj).f57176d.m23175q();
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: g */
    public final Object mo23081g(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: h */
    public final void mo23082h(InterfaceC18024y0 interfaceC18024y0, Object obj, C18021x c18021x, C17935D<AbstractC17943H.c> c17935d) throws IOException {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: i */
    public final void mo23083i(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: j */
    public final void mo23084j(InterfaceC17969U0 interfaceC17969U0, Map.Entry<?, ?> entry) throws IOException {
        ((AbstractC17943H.c) entry.getKey()).getClass();
        int[] iArr = a.f57088a;
        throw null;
    }
}
