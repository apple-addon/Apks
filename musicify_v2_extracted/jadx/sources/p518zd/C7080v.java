package p518zd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import p164hd.InterfaceC5015i;
import p303od.c;
import p303od.i;
import p303od.l;
import p303od.w;
import p478xd.h;

/* JADX INFO: renamed from: zd.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p323pd.a
public final class C7080v extends T<Number> implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C7080v f87441c = new C7080v(Number.class);

    /* JADX INFO: renamed from: zd.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87442a;

        static {
            int[] iArr = new int[InterfaceC5015i.c.values().length];
            f87442a = iArr;
            try {
                iArr[InterfaceC5015i.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // p478xd.h
    public final l<?> a(w wVar, c cVar) throws i {
        InterfaceC5015i.d dVarK = U.k(wVar, cVar, this.f87388a);
        return (dVarK == null || a.f87442a[dVarK.f59204b.ordinal()] != 1) ? this : X.f87389c;
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        Number number = (Number) obj;
        if (number instanceof BigDecimal) {
            fVar.x((BigDecimal) number);
            return;
        }
        if (number instanceof BigInteger) {
            fVar.z((BigInteger) number);
            return;
        }
        if (number instanceof Long) {
            fVar.v(number.longValue());
            return;
        }
        if (number instanceof Double) {
            fVar.r(number.doubleValue());
            return;
        }
        if (number instanceof Float) {
            fVar.t(number.floatValue());
        } else if ((number instanceof Integer) || (number instanceof Byte) || (number instanceof Short)) {
            fVar.u(number.intValue());
        } else {
            fVar.w(number.toString());
        }
    }
}
