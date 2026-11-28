package p066D0;

import bi.C10075n;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p899ue.C23512a;

/* JADX INFO: renamed from: D0.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0742l<E> extends AbstractC0733c<E> {

    /* JADX INFO: renamed from: b */
    public static final C0742l f2485b = new C0742l(new Object[0]);

    /* JADX INFO: renamed from: a */
    public final Object[] f2486a;

    public C0742l(Object[] objArr) {
        this.f2486a = objArr;
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f2486a.length;
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: e */
    public final AbstractC0733c mo1299e(int i10, E e10) {
        Object[] objArr = this.f2486a;
        C23512a.m29825e(i10, objArr.length);
        if (i10 == objArr.length) {
            return mo1300f(e10);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            C20236f0.m26730l(0, i10, 6, objArr, objArr2);
            C20236f0.m26725g(i10 + 1, i10, objArr.length, objArr, objArr2);
            objArr2[i10] = e10;
            return new C0742l(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        C20236f0.m26725g(i10 + 1, i10, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i10] = e10;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new C0736f(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: f */
    public final AbstractC0733c mo1300f(E e10) {
        Object[] objArr = this.f2486a;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = e10;
            return new C0736f(objArr, objArr2, objArr.length + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[objArr.length] = e10;
        return new C0742l(objArrCopyOf);
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: g */
    public final AbstractC0733c mo1301g(Collection<? extends E> collection) {
        Object[] objArr = this.f2486a;
        if (collection.size() + objArr.length > 32) {
            C0738h c0738hMo1302q = mo1302q();
            c0738hMo1302q.addAll(collection);
            return c0738hMo1302q.m1341f();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        int length = objArr.length;
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new C0742l(objArrCopyOf);
    }

    @Override // java.util.List
    public final E get(int i10) {
        C23512a.m29823c(i10, mo822d());
        return (E) this.f2486a[i10];
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final int indexOf(Object obj) {
        return C10075n.m14365Y(this.f2486a, obj);
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f2486a;
        C19981l.m26525g(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i10 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i10 >= 0) {
                        length = i10;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i11 = length2 - 1;
                    if (obj.equals(objArr[length2])) {
                        return length2;
                    }
                    if (i11 < 0) {
                        break;
                    }
                    length2 = i11;
                }
            }
        }
        return -1;
    }

    @Override // bi.AbstractC10064c, java.util.List
    public final ListIterator<E> listIterator(int i10) {
        Object[] objArr = this.f2486a;
        C23512a.m29825e(i10, objArr.length);
        return new C0734d(objArr, i10, objArr.length);
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: q */
    public final C0738h mo1302q() {
        return new C0738h(this, null, this.f2486a, 0);
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: s */
    public final AbstractC0733c mo1303s(C0732b c0732b) {
        Object[] objArr = this.f2486a;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z10 = false;
        for (int i10 = 0; i10 < length2; i10++) {
            Object obj = objArr[i10];
            if (((Boolean) c0732b.invoke(obj)).booleanValue()) {
                if (!z10) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    C19981l.m26524f(objArrCopyOf, "copyOf(...)");
                    z10 = true;
                    length = i10;
                }
            } else if (z10) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? f2485b : new C0742l(C20236f0.m26732n(objArrCopyOf, 0, length));
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: u */
    public final AbstractC0733c mo1304u(int i10) {
        Object[] objArr = this.f2486a;
        C23512a.m29823c(i10, objArr.length);
        if (objArr.length == 1) {
            return f2485b;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        C20236f0.m26725g(i10, i10 + 1, objArr.length, objArr, objArrCopyOf);
        return new C0742l(objArrCopyOf);
    }

    @Override // p066D0.AbstractC0733c
    /* JADX INFO: renamed from: y */
    public final AbstractC0733c mo1305y(int i10, E e10) {
        Object[] objArr = this.f2486a;
        C23512a.m29823c(i10, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        C19981l.m26524f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = e10;
        return new C0742l(objArrCopyOf);
    }
}
