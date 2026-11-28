package p108F;

import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p195J3.C2495e;
import p803oi.InterfaceC21233l;
import p902ui.C23535f;
import p902ui.C23539j;

/* JADX INFO: renamed from: F.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1189P<E> {

    /* JADX INFO: renamed from: a */
    public Object[] f3536a;

    /* JADX INFO: renamed from: b */
    public int f3537b;

    /* JADX INFO: renamed from: F.P$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<E, CharSequence> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC1189P<E> f3538a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC1189P<E> abstractC1189P) {
            super(1);
            this.f3538a = abstractC1189P;
        }

        @Override // p803oi.InterfaceC21233l
        public final CharSequence invoke(Object obj) {
            return obj == this.f3538a ? "(this)" : String.valueOf(obj);
        }
    }

    /* JADX INFO: renamed from: a */
    public final E m2060a() {
        if (!m2063d()) {
            return (E) this.f3536a[0];
        }
        C0911a.m1581n("ObjectList is empty.");
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final E m2061b(int i10) {
        if (i10 >= 0 && i10 < this.f3537b) {
            return (E) this.f3536a[i10];
        }
        m2065f(i10);
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final int m2062c(E e10) {
        int i10 = 0;
        if (e10 == null) {
            Object[] objArr = this.f3536a;
            int i11 = this.f3537b;
            while (i10 < i11) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        Object[] objArr2 = this.f3536a;
        int i12 = this.f3537b;
        while (i10 < i12) {
            if (e10.equals(objArr2[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m2063d() {
        return this.f3537b == 0;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m2064e() {
        return this.f3537b != 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC1189P) {
            AbstractC1189P abstractC1189P = (AbstractC1189P) obj;
            int i10 = abstractC1189P.f3537b;
            int i11 = this.f3537b;
            if (i10 == i11) {
                Object[] objArr = this.f3536a;
                Object[] objArr2 = abstractC1189P.f3536a;
                C23535f c23535fM29866n = C23539j.m29866n(0, i11);
                int i12 = c23535fM29866n.f78732a;
                int i13 = c23535fM29866n.f78733b;
                if (i12 > i13) {
                    return true;
                }
                while (C19981l.m26521c(objArr[i12], objArr2[i12])) {
                    if (i12 == i13) {
                        return true;
                    }
                    i12++;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m2065f(int i10) {
        StringBuilder sbM3981c = C2495e.m3981c(i10, "Index ", " must be in 0..");
        sbM3981c.append(this.f3537b - 1);
        C0911a.m1580m(sbM3981c.toString());
        throw null;
    }

    public final int hashCode() {
        Object[] objArr = this.f3536a;
        int i10 = this.f3537b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        a aVar = new a(this);
        StringBuilder sb2 = new StringBuilder("[");
        Object[] objArr = this.f3536a;
        int i10 = this.f3537b;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                String string = sb2.toString();
                C19981l.m26524f(string, "toString(...)");
                return string;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append((CharSequence) aVar.invoke(obj));
        }
        sb2.append((CharSequence) "]");
        String string2 = sb2.toString();
        C19981l.m26524f(string2, "toString(...)");
        return string2;
    }
}
