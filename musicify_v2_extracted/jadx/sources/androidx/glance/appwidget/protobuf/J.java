package androidx.glance.appwidget.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f31231b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f31232a;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Q {
        @Override // androidx.glance.appwidget.protobuf.Q
        public final P a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.glance.appwidget.protobuf.Q
        public final boolean b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31233a;

        static {
            int[] iArr = new int[c0.values().length];
            f31233a = iArr;
            try {
                iArr[c0.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Q[] f31234a;

        @Override // androidx.glance.appwidget.protobuf.Q
        public final P a(Class<?> cls) {
            for (Q q2 : this.f31234a) {
                if (q2.b(cls)) {
                    return q2.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
        }

        @Override // androidx.glance.appwidget.protobuf.Q
        public final boolean b(Class<?> cls) {
            for (Q q2 : this.f31234a) {
                if (q2.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public J() {
        d0 d0Var = d0.f31265c;
        Q q2 = f31231b;
        try {
            q2 = (Q) Class.forName("androidx.glance.appwidget.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
        }
        Q[] qArr = {C2899w.f31383a, q2};
        c cVar = new c();
        cVar.f31234a = qArr;
        Charset charset = C2902z.f31389a;
        this.f31232a = cVar;
    }
}
