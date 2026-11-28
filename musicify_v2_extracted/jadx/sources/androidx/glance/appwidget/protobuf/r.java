package androidx.glance.appwidget.protobuf;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r extends AbstractC2894q<AbstractC2900x.d> {

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31369a;

        static {
            int[] iArr = new int[r0.values().length];
            f31369a = iArr;
            try {
                iArr[r0.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31369a[r0.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31369a[r0.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31369a[r0.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31369a[r0.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31369a[r0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f31369a[r0.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f31369a[r0.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f31369a[r0.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f31369a[r0.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f31369a[r0.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f31369a[r0.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f31369a[r0.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f31369a[r0.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f31369a[r0.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f31369a[r0.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f31369a[r0.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f31369a[r0.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2894q
    public final void a(Map.Entry entry) {
        ((AbstractC2900x.d) entry.getKey()).getClass();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2894q
    public final AbstractC2900x.e b(C2893p c2893p, S s10, int i10) {
        c2893p.getClass();
        return c2893p.f31357a.get(new C2893p.a(i10, s10));
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2894q
    public final C2896t<AbstractC2900x.d> c(Object obj) {
        return ((AbstractC2900x.c) obj).extensions;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2894q
    public final C2896t<AbstractC2900x.d> d(Object obj) {
        AbstractC2900x.c cVar = (AbstractC2900x.c) obj;
        C2896t<AbstractC2900x.d> c2896t = cVar.extensions;
        if (c2896t.f31374b) {
            cVar.extensions = c2896t.clone();
        }
        return cVar.extensions;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2894q
    public final boolean e(S s10) {
        return s10 instanceof AbstractC2900x.c;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2894q
    public final void f(Object obj) {
        ((AbstractC2900x.c) obj).extensions.g();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2894q
    public final Object g(Object obj) throws IOException {
        throw null;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2894q
    public final void h(Object obj) throws IOException {
        throw null;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2894q
    public final void i(Object obj) throws IOException {
        throw null;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC2894q
    public final void j(Map.Entry entry) throws IOException {
        ((AbstractC2900x.d) entry.getKey()).getClass();
        int[] iArr = a.f31369a;
        throw null;
    }
}
