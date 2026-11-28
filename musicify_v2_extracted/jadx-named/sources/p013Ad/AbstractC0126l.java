package p013Ad;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import md.C20652a;
import p798od.AbstractC21189g;
import p798od.AbstractC21205w;
import p798od.InterfaceC21193k;
import p915vd.AbstractC23742d;

/* JADX INFO: renamed from: Ad.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0126l extends AbstractC21189g implements InterfaceC21193k {

    /* JADX INFO: renamed from: k */
    public static final C0127m f403k = C0127m.f409g;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: g */
    public final AbstractC21189g f404g;

    /* JADX INFO: renamed from: h */
    public final AbstractC21189g[] f405h;

    /* JADX INFO: renamed from: j */
    public final C0127m f406j;

    public AbstractC0126l(Class<?> cls, C0127m c0127m, AbstractC21189g abstractC21189g, AbstractC21189g[] abstractC21189gArr, int i10, Object obj, Object obj2, boolean z10) {
        super(cls, i10, obj, obj2, z10);
        this.f406j = c0127m == null ? f403k : c0127m;
        this.f404g = abstractC21189g;
        this.f405h = abstractC21189gArr;
    }

    /* JADX INFO: renamed from: H1 */
    public static void m284H1(Class cls, StringBuilder sb2) {
        if (!cls.isPrimitive()) {
            sb2.append('L');
            String name = cls.getName();
            int length = name.length();
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = name.charAt(i10);
                if (cCharAt == '.') {
                    cCharAt = '/';
                }
                sb2.append(cCharAt);
            }
            return;
        }
        if (cls == Boolean.TYPE) {
            sb2.append('Z');
            return;
        }
        if (cls == Byte.TYPE) {
            sb2.append('B');
            return;
        }
        if (cls == Short.TYPE) {
            sb2.append('S');
            return;
        }
        if (cls == Character.TYPE) {
            sb2.append('C');
            return;
        }
        if (cls == Integer.TYPE) {
            sb2.append('I');
            return;
        }
        if (cls == Long.TYPE) {
            sb2.append('J');
            return;
        }
        if (cls == Float.TYPE) {
            sb2.append('F');
        } else if (cls == Double.TYPE) {
            sb2.append('D');
        } else {
            if (cls != Void.TYPE) {
                throw new IllegalStateException("Unrecognized primitive type: ".concat(cls.getName()));
            }
            sb2.append('V');
        }
    }

    @Override // p798od.InterfaceC21193k
    /* JADX INFO: renamed from: F */
    public final void mo285F(AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        abstractC16302f.mo637o0(mo258I1());
    }

    /* JADX INFO: renamed from: I1 */
    public String mo258I1() {
        return this.f69047b.getName();
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: f1 */
    public final String mo286f1() {
        return mo258I1();
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: h1 */
    public final AbstractC21189g mo287h1(int i10) {
        C0127m c0127m = this.f406j;
        if (i10 < 0) {
            c0127m.getClass();
            return null;
        }
        AbstractC21189g[] abstractC21189gArr = c0127m.f411b;
        if (i10 >= abstractC21189gArr.length) {
            return null;
        }
        return abstractC21189gArr[i10];
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: i1 */
    public final int mo288i1() {
        return this.f406j.f411b.length;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: j1 */
    public final AbstractC21189g mo289j1(Class<?> cls) {
        AbstractC21189g abstractC21189gMo289j1;
        AbstractC21189g[] abstractC21189gArr;
        if (cls == this.f69047b) {
            return this;
        }
        if (cls.isInterface() && (abstractC21189gArr = this.f405h) != null) {
            for (AbstractC21189g abstractC21189g : abstractC21189gArr) {
                AbstractC21189g abstractC21189gMo289j2 = abstractC21189g.mo289j1(cls);
                if (abstractC21189gMo289j2 != null) {
                    return abstractC21189gMo289j2;
                }
            }
        }
        AbstractC21189g abstractC21189g2 = this.f404g;
        if (abstractC21189g2 == null || (abstractC21189gMo289j1 = abstractC21189g2.mo289j1(cls)) == null) {
            return null;
        }
        return abstractC21189gMo289j1;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: k1 */
    public C0127m mo281k1() {
        return this.f406j;
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: n1 */
    public final List<AbstractC21189g> mo290n1() {
        AbstractC21189g[] abstractC21189gArr = this.f405h;
        if (abstractC21189gArr == null) {
            return Collections.EMPTY_LIST;
        }
        int length = abstractC21189gArr.length;
        if (length != 0) {
            return length != 1 ? Arrays.asList(abstractC21189gArr) : Collections.singletonList(abstractC21189gArr[0]);
        }
        return Collections.EMPTY_LIST;
    }

    @Override // p798od.InterfaceC21193k
    /* JADX INFO: renamed from: q0 */
    public final void mo291q0(AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        C20652a c20652a = new C20652a(this, EnumC16307k.VALUE_STRING);
        abstractC23742d.mo30095e(abstractC16302f, c20652a);
        mo285F(abstractC16302f, abstractC21205w);
        abstractC23742d.mo30096f(abstractC16302f, c20652a);
    }

    @Override // p798od.AbstractC21189g
    /* JADX INFO: renamed from: r1 */
    public AbstractC21189g mo282r1() {
        return this.f404g;
    }
}
