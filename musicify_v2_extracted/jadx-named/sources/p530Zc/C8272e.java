package p530Zc;

import java.util.ArrayList;
import p183Ic.InterfaceC2367l;

/* JADX INFO: renamed from: Zc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8272e {

    /* JADX INFO: renamed from: a */
    public final ArrayList f28731a = new ArrayList();

    /* JADX INFO: renamed from: Zc.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> {

        /* JADX INFO: renamed from: a */
        public final Class<T> f28732a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC2367l<T> f28733b;

        public a(Class<T> cls, InterfaceC2367l<T> interfaceC2367l) {
            this.f28732a = cls;
            this.f28733b = interfaceC2367l;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /* JADX INFO: renamed from: a */
    public final synchronized <Z> InterfaceC2367l<Z> m10810a(Class<Z> cls) {
        int size = this.f28731a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) this.f28731a.get(i10);
            if (aVar.f28732a.isAssignableFrom((Class<?>) cls)) {
                return aVar.f28733b;
            }
        }
        return null;
    }
}
