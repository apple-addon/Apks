package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8899I {

    /* JADX INFO: renamed from: b */
    public static final a f31065b = new a();

    /* JADX INFO: renamed from: a */
    public final c f31066a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC8906P {
        @Override // androidx.datastore.preferences.protobuf.InterfaceC8906P
        /* JADX INFO: renamed from: a */
        public final InterfaceC8905O mo11734a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC8906P
        /* JADX INFO: renamed from: b */
        public final boolean mo11735b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.I$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31067a;

        static {
            int[] iArr = new int[EnumC8919b0.values().length];
            f31067a = iArr;
            try {
                iArr[EnumC8919b0.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.I$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements InterfaceC8906P {

        /* JADX INFO: renamed from: a */
        public InterfaceC8906P[] f31068a;

        @Override // androidx.datastore.preferences.protobuf.InterfaceC8906P
        /* JADX INFO: renamed from: a */
        public final InterfaceC8905O mo11734a(Class<?> cls) {
            for (InterfaceC8906P interfaceC8906P : this.f31068a) {
                if (interfaceC8906P.mo11735b(cls)) {
                    return interfaceC8906P.mo11734a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
        }

        @Override // androidx.datastore.preferences.protobuf.InterfaceC8906P
        /* JADX INFO: renamed from: b */
        public final boolean mo11735b(Class<?> cls) {
            for (InterfaceC8906P interfaceC8906P : this.f31068a) {
                if (interfaceC8906P.mo11735b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C8899I() {
        C8921c0 c8921c0 = C8921c0.f31102c;
        InterfaceC8906P interfaceC8906P = f31065b;
        try {
            interfaceC8906P = (InterfaceC8906P) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
        }
        InterfaceC8906P[] interfaceC8906PArr = {C8956v.f31219a, interfaceC8906P};
        c cVar = new c();
        cVar.f31068a = interfaceC8906PArr;
        Charset charset = C8959y.f31224a;
        this.f31066a = cVar;
    }
}
