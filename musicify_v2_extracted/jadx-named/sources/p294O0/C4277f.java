package p294O0;

import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: O0.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4277f implements InterfaceC4280i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i f14541a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4280i f14542b;

    /* JADX INFO: renamed from: O0.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21237p<String, InterfaceC4280i.b, String> {

        /* JADX INFO: renamed from: a */
        public static final a f14543a = new a(2);

        @Override // p803oi.InterfaceC21237p
        public final String invoke(String str, InterfaceC4280i.b bVar) {
            String str2 = str;
            InterfaceC4280i.b bVar2 = bVar;
            if (str2.length() == 0) {
                return bVar2.toString();
            }
            return str2 + ", " + bVar2;
        }
    }

    public C4277f(InterfaceC4280i interfaceC4280i, InterfaceC4280i interfaceC4280i2) {
        this.f14541a = interfaceC4280i;
        this.f14542b = interfaceC4280i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p294O0.InterfaceC4280i
    /* JADX INFO: renamed from: b */
    public final <R> R mo6431b(R r10, InterfaceC21237p<? super R, ? super InterfaceC4280i.b, ? extends R> interfaceC21237p) {
        return (R) this.f14542b.mo6431b(this.f14541a.mo6431b(r10, interfaceC21237p), interfaceC21237p);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C4277f)) {
            return false;
        }
        C4277f c4277f = (C4277f) obj;
        return C19981l.m26521c(this.f14541a, c4277f.f14541a) && C19981l.m26521c(this.f14542b, c4277f.f14542b);
    }

    public final int hashCode() {
        return (this.f14542b.hashCode() * 31) + this.f14541a.hashCode();
    }

    @Override // p294O0.InterfaceC4280i
    /* JADX INFO: renamed from: l */
    public final boolean mo6432l(InterfaceC21233l<? super InterfaceC4280i.b, Boolean> interfaceC21233l) {
        return this.f14541a.mo6432l(interfaceC21233l) && this.f14542b.mo6432l(interfaceC21233l);
    }

    public final String toString() {
        return C1787a.m3020f(new StringBuilder("["), (String) mo6431b("", a.f14543a), ']');
    }
}
