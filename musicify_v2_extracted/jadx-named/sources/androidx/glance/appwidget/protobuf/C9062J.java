package androidx.glance.appwidget.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9062J {

    /* JADX INFO: renamed from: b */
    public static final a f31694b = new a();

    /* JADX INFO: renamed from: a */
    public final c f31695a;

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC9069Q {
        @Override // androidx.glance.appwidget.protobuf.InterfaceC9069Q
        /* JADX INFO: renamed from: a */
        public final InterfaceC9068P mo12395a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.glance.appwidget.protobuf.InterfaceC9069Q
        /* JADX INFO: renamed from: b */
        public final boolean mo12396b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.J$b */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31696a;

        static {
            int[] iArr = new int[EnumC9083c0.values().length];
            f31696a = iArr;
            try {
                iArr[EnumC9083c0.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.J$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements InterfaceC9069Q {

        /* JADX INFO: renamed from: a */
        public InterfaceC9069Q[] f31697a;

        @Override // androidx.glance.appwidget.protobuf.InterfaceC9069Q
        /* JADX INFO: renamed from: a */
        public final InterfaceC9068P mo12395a(Class<?> cls) {
            for (InterfaceC9069Q interfaceC9069Q : this.f31697a) {
                if (interfaceC9069Q.mo12396b(cls)) {
                    return interfaceC9069Q.mo12395a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
        }

        @Override // androidx.glance.appwidget.protobuf.InterfaceC9069Q
        /* JADX INFO: renamed from: b */
        public final boolean mo12396b(Class<?> cls) {
            for (InterfaceC9069Q interfaceC9069Q : this.f31697a) {
                if (interfaceC9069Q.mo12396b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public C9062J() {
        C9085d0 c9085d0 = C9085d0.f31729c;
        InterfaceC9069Q interfaceC9069Q = f31694b;
        try {
            interfaceC9069Q = (InterfaceC9069Q) Class.forName("androidx.glance.appwidget.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
        }
        InterfaceC9069Q[] interfaceC9069QArr = {C9120w.f31848a, interfaceC9069Q};
        c cVar = new c();
        cVar.f31697a = interfaceC9069QArr;
        Charset charset = C9123z.f31854a;
        this.f31695a = cVar;
    }
}
