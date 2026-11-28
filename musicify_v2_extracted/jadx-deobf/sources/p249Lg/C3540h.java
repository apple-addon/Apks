package p249Lg;

import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import p187Ig.C2397b;
import p187Ig.InterfaceC2399d;
import p208Jg.InterfaceC2920b;

/* JADX INFO: renamed from: Lg.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3540h {

    /* JADX INFO: renamed from: a */
    public final HashMap f11885a;

    /* JADX INFO: renamed from: b */
    public final HashMap f11886b;

    /* JADX INFO: renamed from: c */
    public final C3539g f11887c;

    /* JADX INFO: renamed from: Lg.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC2920b<a> {

        /* JADX INFO: renamed from: d */
        public static final C3539g f11888d = new C3539g();

        /* JADX INFO: renamed from: a */
        public final HashMap f11889a = new HashMap();

        /* JADX INFO: renamed from: b */
        public final HashMap f11890b = new HashMap();

        /* JADX INFO: renamed from: c */
        public final C3539g f11891c = f11888d;

        @Override // p208Jg.InterfaceC2920b
        /* JADX INFO: renamed from: a */
        public final InterfaceC2920b mo4746a(Class cls, InterfaceC2399d interfaceC2399d) {
            this.f11889a.put(cls, interfaceC2399d);
            this.f11890b.remove(cls);
            return this;
        }
    }

    public C3540h(HashMap map, HashMap map2, C3539g c3539g) {
        this.f11885a = map;
        this.f11886b = map2;
        this.f11887c = c3539g;
    }

    /* JADX INFO: renamed from: a */
    public final void m5471a(Object obj, OutputStream outputStream) throws IOException {
        HashMap map = this.f11886b;
        HashMap map2 = this.f11885a;
        C3538f c3538f = new C3538f(outputStream, map2, map, this.f11887c);
        if (obj == null) {
            return;
        }
        InterfaceC2399d interfaceC2399d = (InterfaceC2399d) map2.get(obj.getClass());
        if (interfaceC2399d != null) {
            interfaceC2399d.encode(obj, c3538f);
        } else {
            throw new C2397b("No encoder for " + obj.getClass());
        }
    }
}
