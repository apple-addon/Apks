package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8948q extends AbstractC8946p<AbstractC8957w.d> {

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31205a;

        static {
            int[] iArr = new int[EnumC8949q0.values().length];
            f31205a = iArr;
            try {
                iArr[EnumC8949q0.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31205a[EnumC8949q0.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f31205a[EnumC8949q0.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f31205a[EnumC8949q0.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f31205a[EnumC8949q0.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f31205a[EnumC8949q0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f31205a[EnumC8949q0.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f31205a[EnumC8949q0.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f31205a[EnumC8949q0.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f31205a[EnumC8949q0.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f31205a[EnumC8949q0.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f31205a[EnumC8949q0.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f31205a[EnumC8949q0.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f31205a[EnumC8949q0.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f31205a[EnumC8949q0.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f31205a[EnumC8949q0.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f31205a[EnumC8949q0.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f31205a[EnumC8949q0.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8946p
    /* JADX INFO: renamed from: a */
    public final void mo12038a(Map.Entry entry) {
        ((AbstractC8957w.d) entry.getKey()).getClass();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8946p
    /* JADX INFO: renamed from: b */
    public final AbstractC8957w.e mo12039b(C8944o c8944o, InterfaceC8907Q interfaceC8907Q, int i10) {
        c8944o.getClass();
        return c8944o.f31193a.get(new C8944o.a(i10, interfaceC8907Q));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8946p
    /* JADX INFO: renamed from: c */
    public final C8952s<AbstractC8957w.d> mo12040c(Object obj) {
        return ((AbstractC8957w.c) obj).extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8946p
    /* JADX INFO: renamed from: d */
    public final C8952s<AbstractC8957w.d> mo12041d(Object obj) {
        AbstractC8957w.c cVar = (AbstractC8957w.c) obj;
        C8952s<AbstractC8957w.d> c8952s = cVar.extensions;
        if (c8952s.f31210b) {
            cVar.extensions = c8952s.clone();
        }
        return cVar.extensions;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8946p
    /* JADX INFO: renamed from: e */
    public final boolean mo12042e(InterfaceC8907Q interfaceC8907Q) {
        return interfaceC8907Q instanceof AbstractC8957w.c;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8946p
    /* JADX INFO: renamed from: f */
    public final void mo12043f(Object obj) {
        ((AbstractC8957w.c) obj).extensions.m12062h();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8946p
    /* JADX INFO: renamed from: g */
    public final Object mo12044g(Object obj) throws IOException {
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8946p
    /* JADX INFO: renamed from: h */
    public final void mo12045h(Object obj) throws IOException {
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8946p
    /* JADX INFO: renamed from: i */
    public final void mo12046i(Object obj) throws IOException {
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC8946p
    /* JADX INFO: renamed from: j */
    public final void mo12047j(Map.Entry entry) throws IOException {
        ((AbstractC8957w.d) entry.getKey()).getClass();
        int[] iArr = a.f31205a;
        throw null;
    }
}
