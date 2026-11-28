package p001A0;

import bi.C10083v;
import de.AbstractC18125f;
import java.util.Arrays;
import java.util.List;
import la.C20236f0;
import ni.InterfaceC20884b;
import p035Bd.C0354c;
import p129G.C1477b;
import p151H0.C1859o;
import p274N0.C3785a;
import p274N0.C3787c;
import p274N0.C3788d;
import p803oi.InterfaceC21222a;
import p984z0.C25565a;
import p984z0.C25609o1;
import p984z0.InterfaceC25571c;

/* JADX INFO: renamed from: A0.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0013h extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public AbstractC0009d[] f66b;

    /* JADX INFO: renamed from: c */
    public int f67c;

    /* JADX INFO: renamed from: d */
    public int[] f68d;

    /* JADX INFO: renamed from: e */
    public int f69e;

    /* JADX INFO: renamed from: f */
    public Object[] f70f;

    /* JADX INFO: renamed from: g */
    public int f71g;

    /* JADX INFO: renamed from: A0.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a */
        public int f72a;

        /* JADX INFO: renamed from: b */
        public int f73b;

        /* JADX INFO: renamed from: c */
        public int f74c;

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final int m51a(int i10) {
            return C0013h.this.f68d[this.f73b + i10];
        }

        /* JADX INFO: renamed from: b */
        public final <T> T m52b(int i10) {
            return (T) C0013h.this.f70f[this.f74c + i10];
        }
    }

    /* JADX INFO: renamed from: A0.h$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC20884b
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static final <T> void m53a(C0013h c0013h, int i10, T t9) {
            c0013h.f70f[(c0013h.f71g - c0013h.f66b[c0013h.f67c - 1].f24b) + i10] = t9;
        }

        /* JADX INFO: renamed from: b */
        public static final <T, U> void m54b(C0013h c0013h, int i10, T t9, int i11, U u9) {
            int i12 = c0013h.f71g - c0013h.f66b[c0013h.f67c - 1].f24b;
            Object[] objArr = c0013h.f70f;
            objArr[i10 + i12] = t9;
            objArr[i12 + i11] = u9;
        }

        /* JADX INFO: renamed from: c */
        public static final void m55c(C0013h c0013h, Object obj, Object obj2, Object obj3) {
            int i10 = c0013h.f71g - c0013h.f66b[c0013h.f67c - 1].f24b;
            Object[] objArr = c0013h.f70f;
            objArr[i10] = obj;
            objArr[i10 + 1] = obj2;
            objArr[i10 + 2] = obj3;
        }
    }

    public C0013h() {
        super(1);
        this.f66b = new AbstractC0009d[16];
        this.f68d = new int[16];
        this.f70f = new Object[16];
    }

    /* JADX INFO: renamed from: h1 */
    public final void m46h1() {
        this.f67c = 0;
        this.f69e = 0;
        Arrays.fill(this.f70f, 0, this.f71g, (Object) null);
        this.f71g = 0;
    }

    /* JADX INFO: renamed from: i1 */
    public final void m47i1(InterfaceC25571c interfaceC25571c, C25609o1 c25609o1, C1859o c1859o, InterfaceC0010e interfaceC0010e) {
        if (m49k1()) {
            a aVar = new a();
            while (true) {
                C0013h c0013h = C0013h.this;
                AbstractC0009d abstractC0009d = c0013h.f66b[aVar.f72a];
                final C25565a c25565aMo43b = abstractC0009d.mo43b(aVar);
                InterfaceC25571c interfaceC25571c2 = interfaceC25571c;
                final C25609o1 c25609o2 = c25609o1;
                C1859o c1859o2 = c1859o;
                final InterfaceC0010e interfaceC0010e2 = interfaceC0010e;
                try {
                    abstractC0009d.mo42a(aVar, interfaceC25571c2, c25609o2, c1859o2, interfaceC0010e2);
                    int i10 = aVar.f72a;
                    int i11 = c0013h.f67c;
                    if (i10 < i11) {
                        AbstractC0009d abstractC0009d2 = c0013h.f66b[i10];
                        aVar.f73b += abstractC0009d2.f23a;
                        aVar.f74c += abstractC0009d2.f24b;
                        int i12 = i10 + 1;
                        aVar.f72a = i12;
                        if (i12 >= i11) {
                            break;
                        }
                        interfaceC25571c = interfaceC25571c2;
                        c25609o1 = c25609o2;
                        c1859o = c1859o2;
                        interfaceC0010e = interfaceC0010e2;
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    if (interfaceC0010e2 == null) {
                        throw th2;
                    }
                    C1477b.m2541o(th2, new InterfaceC21222a() { // from class: A0.f
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            C25609o1 c25609o3 = c25609o2;
                            C25565a c25565a = c25565aMo43b;
                            if (c25565a != null) {
                                c25609o3.m31871a(c25609o3.m31873c(c25565a) - c25609o3.f88017t);
                            }
                            List listM5773a = C3787c.m5773a(c25609o3, null, c25609o3.f88017t, null);
                            C3788d c3788d = (C3788d) C10083v.m14457m0(listM5773a);
                            Integer num = c3788d != null ? c3788d.f12800b : null;
                            List<C3788d> listMo44d = interfaceC0010e2.mo44d(num);
                            if (num != null && !listMo44d.isEmpty()) {
                                listMo44d = C10083v.m14465u0(C10083v.m14440V(listMo44d, 1), C0354c.m568l(new C3788d(((C3788d) C10083v.m14446b0(listMo44d)).f12799a, null, num)));
                            }
                            return new C3785a(C10083v.m14465u0(listMo44d, listM5773a));
                        }
                    });
                    throw th2;
                }
            }
        }
        m46h1();
    }

    /* JADX INFO: renamed from: j1 */
    public final boolean m48j1() {
        return this.f67c == 0;
    }

    /* JADX INFO: renamed from: k1 */
    public final boolean m49k1() {
        return this.f67c != 0;
    }

    /* JADX INFO: renamed from: l1 */
    public final void m50l1(AbstractC0009d abstractC0009d) {
        int i10 = this.f67c;
        AbstractC0009d[] abstractC0009dArr = this.f66b;
        if (i10 == abstractC0009dArr.length) {
            AbstractC0009d[] abstractC0009dArr2 = new AbstractC0009d[(i10 > 1024 ? 1024 : i10) + i10];
            System.arraycopy(abstractC0009dArr, 0, abstractC0009dArr2, 0, i10);
            this.f66b = abstractC0009dArr2;
        }
        int i11 = this.f69e + abstractC0009d.f23a;
        int[] iArr = this.f68d;
        int length = iArr.length;
        if (i11 > length) {
            int i12 = (length > 1024 ? 1024 : length) + length;
            if (i12 >= i11) {
                i11 = i12;
            }
            int[] iArr2 = new int[i11];
            C20236f0.m26724f(0, 0, length, iArr, iArr2);
            this.f68d = iArr2;
        }
        int i13 = this.f71g;
        int i14 = abstractC0009d.f24b;
        int i15 = i13 + i14;
        Object[] objArr = this.f70f;
        int length2 = objArr.length;
        if (i15 > length2) {
            int i16 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i16 >= i15) {
                i15 = i16;
            }
            Object[] objArr2 = new Object[i15];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.f70f = objArr2;
        }
        AbstractC0009d[] abstractC0009dArr3 = this.f66b;
        int i17 = this.f67c;
        this.f67c = i17 + 1;
        abstractC0009dArr3[i17] = abstractC0009d;
        this.f69e += abstractC0009d.f23a;
        this.f71g += i14;
    }
}
