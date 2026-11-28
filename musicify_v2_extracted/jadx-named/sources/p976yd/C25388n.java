package p976yd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import p013Ad.C0128n;
import p035Bd.C0358g;
import p674hd.InterfaceC18939i;
import p798od.AbstractC21183a;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p898ud.AbstractC23492g;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;
import p996zd.AbstractC25813U;
import p996zd.AbstractC25819a;

/* JADX INFO: renamed from: yd.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25388n extends AbstractC25819a<String[]> {

    /* JADX INFO: renamed from: f */
    public static final C25388n f87144f;

    /* JADX INFO: renamed from: e */
    public final AbstractC21194l<Object> f87145e;

    static {
        C0128n.f433c.getClass();
        C0128n.m300i(String.class);
        f87144f = new C25388n();
    }

    public C25388n() {
        super(String[].class);
        this.f87145e = null;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    @Override // p996zd.AbstractC25819a, p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        AbstractC21194l<Object> abstractC21194lMo27984x;
        Object objMo27907c;
        if (interfaceC21185c != null) {
            AbstractC21183a abstractC21183aM29121c = abstractC21205w.f69085a.m29121c();
            AbstractC23492g abstractC23492gMo27931a = interfaceC21185c.mo27931a();
            if (abstractC23492gMo27931a == null || (objMo27907c = abstractC21183aM29121c.mo27907c(abstractC23492gMo27931a)) == null) {
                abstractC21194lMo27984x = null;
            } else {
                abstractC21194lMo27984x = abstractC21205w.mo27984x(abstractC23492gMo27931a, objMo27907c);
            }
        } else {
            abstractC21194lMo27984x = null;
        }
        InterfaceC18939i.a aVar = InterfaceC18939i.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED;
        InterfaceC18939i.d dVarM32210k = AbstractC25813U.m32210k(abstractC21205w, interfaceC21185c, String[].class);
        Boolean boolM25141b = dVarM32210k != null ? dVarM32210k.m25141b(aVar) : null;
        AbstractC21194l<Object> abstractC21194l = this.f87145e;
        if (abstractC21194lMo27984x == null) {
            abstractC21194lMo27984x = abstractC21194l;
        }
        AbstractC21194l<Object> abstractC21194lM32209j = AbstractC25813U.m32209j(abstractC21205w, interfaceC21185c, abstractC21194lMo27984x);
        if (abstractC21194lM32209j == null) {
            abstractC21194lM32209j = abstractC21205w.m27973m(String.class, interfaceC21185c);
        }
        AbstractC21194l<Object> abstractC21194l2 = C0358g.m589m(abstractC21194lM32209j) ? null : abstractC21194lM32209j;
        return (abstractC21194l2 == abstractC21194l && boolM25141b == this.f89339d) ? this : new C25388n(this, interfaceC21185c, abstractC21194l2, boolM25141b);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        return ((String[]) obj).length == 0;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r0 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        String[] strArr = (String[]) obj;
        if (strArr.length == 1) {
            Boolean bool = this.f89339d;
            if (bool == null) {
                if (!abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
            }
            mo31407r(strArr, abstractC16302f, abstractC21205w);
            return;
        }
        abstractC16302f.mo627e0();
        mo31407r(strArr, abstractC16302f, abstractC21205w);
        abstractC16302f.mo632l();
    }

    @Override // p996zd.AbstractC25819a
    /* JADX INFO: renamed from: q */
    public final AbstractC21194l<?> mo31406q(InterfaceC21185c interfaceC21185c, Boolean bool) {
        return new C25388n(this, interfaceC21185c, this.f87145e, bool);
    }

    @Override // p996zd.AbstractC25819a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void mo31407r(String[] strArr, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        int length = strArr.length;
        if (length == 0) {
            return;
        }
        int i10 = 0;
        AbstractC21194l<Object> abstractC21194l = this.f87145e;
        if (abstractC21194l == null) {
            while (i10 < length) {
                String str = strArr[i10];
                if (str == null) {
                    abstractC16302f.mo638p();
                } else {
                    abstractC16302f.mo637o0(str);
                }
                i10++;
            }
            return;
        }
        int length2 = strArr.length;
        while (i10 < length2) {
            String str2 = strArr[i10];
            if (str2 == null) {
                abstractC21205w.m27968h(abstractC16302f);
            } else {
                abstractC21194l.mo27947f(str2, abstractC16302f, abstractC21205w);
            }
            i10++;
        }
    }

    public C25388n(C25388n c25388n, InterfaceC21185c interfaceC21185c, AbstractC21194l<?> abstractC21194l, Boolean bool) {
        super(c25388n, interfaceC21185c, bool);
        this.f87145e = abstractC21194l;
    }

    @Override // p954xd.AbstractC25104g
    /* JADX INFO: renamed from: o */
    public final AbstractC25104g<?> mo31214o(AbstractC23742d abstractC23742d) {
        return this;
    }
}
