package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import p674hd.InterfaceC18939i;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p954xd.InterfaceC25105h;

/* JADX INFO: renamed from: zd.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25840v extends AbstractC25812T<Number> implements InterfaceC25105h {

    /* JADX INFO: renamed from: c */
    public static final C25840v f89390c = new C25840v(Number.class);

    /* JADX INFO: renamed from: zd.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f89391a;

        static {
            int[] iArr = new int[InterfaceC18939i.c.values().length];
            f89391a = iArr;
            try {
                iArr[InterfaceC18939i.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // p954xd.InterfaceC25105h
    /* JADX INFO: renamed from: a */
    public final AbstractC21194l<?> mo31215a(AbstractC21205w abstractC21205w, InterfaceC21185c interfaceC21185c) throws C21191i {
        InterfaceC18939i.d dVarM32210k = AbstractC25813U.m32210k(abstractC21205w, interfaceC21185c, this.f89335a);
        return (dVarM32210k == null || a.f89391a[dVarM32210k.f60764b.ordinal()] != 1) ? this : C25816X.f89336c;
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Number number = (Number) obj;
        if (number instanceof BigDecimal) {
            abstractC16302f.mo645x((BigDecimal) number);
            return;
        }
        if (number instanceof BigInteger) {
            abstractC16302f.mo646z((BigInteger) number);
            return;
        }
        if (number instanceof Long) {
            abstractC16302f.mo642v(number.longValue());
            return;
        }
        if (number instanceof Double) {
            abstractC16302f.mo639r(number.doubleValue());
            return;
        }
        if (number instanceof Float) {
            abstractC16302f.mo640t(number.floatValue());
        } else if ((number instanceof Integer) || (number instanceof Byte) || (number instanceof Short)) {
            abstractC16302f.mo641u(number.intValue());
        } else {
            abstractC16302f.mo644w(number.toString());
        }
    }
}
