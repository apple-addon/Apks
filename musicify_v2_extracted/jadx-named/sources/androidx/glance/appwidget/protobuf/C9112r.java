package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9112r extends AbstractC9110q<AbstractC9121x.d> {

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31834a;

        static {
            int[] iArr = new int[EnumC9113r0.values().length];
            f31834a = iArr;
            try {
                iArr[EnumC9113r0.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31834a[EnumC9113r0.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31834a[EnumC9113r0.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31834a[EnumC9113r0.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31834a[EnumC9113r0.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31834a[EnumC9113r0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f31834a[EnumC9113r0.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f31834a[EnumC9113r0.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f31834a[EnumC9113r0.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f31834a[EnumC9113r0.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f31834a[EnumC9113r0.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f31834a[EnumC9113r0.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f31834a[EnumC9113r0.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f31834a[EnumC9113r0.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f31834a[EnumC9113r0.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f31834a[EnumC9113r0.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f31834a[EnumC9113r0.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f31834a[EnumC9113r0.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9110q
    /* JADX INFO: renamed from: a */
    public final void mo12716a(Map.Entry entry) {
        ((AbstractC9121x.d) entry.getKey()).getClass();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9110q
    /* JADX INFO: renamed from: b */
    public final AbstractC9121x.e mo12717b(C9108p c9108p, InterfaceC9070S interfaceC9070S, int i10) {
        c9108p.getClass();
        return c9108p.f31822a.get(new C9108p.a(i10, interfaceC9070S));
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9110q
    /* JADX INFO: renamed from: c */
    public final C9116t<AbstractC9121x.d> mo12718c(Object obj) {
        return ((AbstractC9121x.c) obj).extensions;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9110q
    /* JADX INFO: renamed from: d */
    public final C9116t<AbstractC9121x.d> mo12719d(Object obj) {
        AbstractC9121x.c cVar = (AbstractC9121x.c) obj;
        C9116t<AbstractC9121x.d> c9116t = cVar.extensions;
        if (c9116t.f31839b) {
            cVar.extensions = c9116t.clone();
        }
        return cVar.extensions;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9110q
    /* JADX INFO: renamed from: e */
    public final boolean mo12720e(InterfaceC9070S interfaceC9070S) {
        return interfaceC9070S instanceof AbstractC9121x.c;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9110q
    /* JADX INFO: renamed from: f */
    public final void mo12721f(Object obj) {
        ((AbstractC9121x.c) obj).extensions.m12741g();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9110q
    /* JADX INFO: renamed from: g */
    public final Object mo12722g(Object obj) throws IOException {
        throw null;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9110q
    /* JADX INFO: renamed from: h */
    public final void mo12723h(Object obj) throws IOException {
        throw null;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9110q
    /* JADX INFO: renamed from: i */
    public final void mo12724i(Object obj) throws IOException {
        throw null;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9110q
    /* JADX INFO: renamed from: j */
    public final void mo12725j(Map.Entry entry) throws IOException {
        ((AbstractC9121x.d) entry.getKey()).getClass();
        int[] iArr = a.f31834a;
        throw null;
    }
}
