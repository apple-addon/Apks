package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17764q extends AbstractC17762p<AbstractC17774w.d> {

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f56991a;

        static {
            int[] iArr = new int[EnumC17767r0.values().length];
            f56991a = iArr;
            try {
                iArr[EnumC17767r0.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56991a[EnumC17767r0.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56991a[EnumC17767r0.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f56991a[EnumC17767r0.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f56991a[EnumC17767r0.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f56991a[EnumC17767r0.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f56991a[EnumC17767r0.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f56991a[EnumC17767r0.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f56991a[EnumC17767r0.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f56991a[EnumC17767r0.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f56991a[EnumC17767r0.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f56991a[EnumC17767r0.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f56991a[EnumC17767r0.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f56991a[EnumC17767r0.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f56991a[EnumC17767r0.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f56991a[EnumC17767r0.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f56991a[EnumC17767r0.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f56991a[EnumC17767r0.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17762p
    /* JADX INFO: renamed from: a */
    public final void mo22928a(Map.Entry entry) {
        ((AbstractC17774w.d) entry.getKey()).getClass();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17762p
    /* JADX INFO: renamed from: b */
    public final AbstractC17774w.e mo22929b(C17760o c17760o, InterfaceC17722P interfaceC17722P, int i10) {
        c17760o.getClass();
        return c17760o.f56976a.get(new C17760o.a(interfaceC17722P, i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17762p
    /* JADX INFO: renamed from: c */
    public final C17768s<AbstractC17774w.d> mo22930c(Object obj) {
        return ((AbstractC17774w.c) obj).extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17762p
    /* JADX INFO: renamed from: d */
    public final C17768s<AbstractC17774w.d> mo22931d(Object obj) {
        AbstractC17774w.c cVar = (AbstractC17774w.c) obj;
        C17768s<AbstractC17774w.d> c17768s = cVar.extensions;
        if (c17768s.f56997b) {
            cVar.extensions = c17768s.clone();
        }
        return cVar.extensions;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17762p
    /* JADX INFO: renamed from: e */
    public final boolean mo22932e(InterfaceC17722P interfaceC17722P) {
        return interfaceC17722P instanceof AbstractC17774w.c;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17762p
    /* JADX INFO: renamed from: f */
    public final void mo22933f(Object obj) {
        C17768s<AbstractC17774w.d> c17768s = ((AbstractC17774w.c) obj).extensions;
        if (c17768s.f56997b) {
            return;
        }
        c17768s.f56996a.mo22807h();
        c17768s.f56997b = true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17762p
    /* JADX INFO: renamed from: g */
    public final Object mo22934g(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17762p
    /* JADX INFO: renamed from: h */
    public final void mo22935h(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17762p
    /* JADX INFO: renamed from: i */
    public final void mo22936i(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC17762p
    /* JADX INFO: renamed from: j */
    public final void mo22937j(Map.Entry entry) throws IOException {
        ((AbstractC17774w.d) entry.getKey()).getClass();
        int[] iArr = a.f56991a;
        throw null;
    }
}
