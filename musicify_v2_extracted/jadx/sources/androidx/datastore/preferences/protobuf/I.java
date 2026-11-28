package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f30611b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f30612a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements P {
        @Override // androidx.datastore.preferences.protobuf.P
        public final O a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.P
        public final boolean b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30613a;

        static {
            int[] iArr = new int[b0.values().length];
            f30613a = iArr;
            try {
                iArr[b0.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements P {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public P[] f30614a;

        @Override // androidx.datastore.preferences.protobuf.P
        public final O a(Class<?> cls) {
            for (P p8 : this.f30614a) {
                if (p8.b(cls)) {
                    return p8.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
        }

        @Override // androidx.datastore.preferences.protobuf.P
        public final boolean b(Class<?> cls) {
            for (P p8 : this.f30614a) {
                if (p8.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public I() {
        c0 c0Var = c0.f30647c;
        P p8 = f30611b;
        try {
            p8 = (P) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
        }
        P[] pArr = {C2848v.f30763a, p8};
        c cVar = new c();
        cVar.f30614a = pArr;
        Charset charset = C2851y.f30768a;
        this.f30612a = cVar;
    }
}
