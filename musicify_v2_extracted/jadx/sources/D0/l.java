package D0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l<E> extends c<E> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f2486b = new l(new Object[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f2487a;

    public l(Object[] objArr) {
        this.f2487a = objArr;
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f2487a.length;
    }

    @Override // D0.c
    public final c e(int i10, E e10) {
        Object[] objArr = this.f2487a;
        p423ue.a.e(i10, objArr.length);
        if (i10 == objArr.length) {
            return f(e10);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            C5335f0.l(0, i10, 6, objArr, objArr2);
            C5335f0.g(i10 + 1, i10, objArr.length, objArr, objArr2);
            objArr2[i10] = e10;
            return new l(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        C5335f0.g(i10 + 1, i10, objArr.length - 1, objArr, objArrCopyOf);
        objArrCopyOf[i10] = e10;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new f(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // D0.c
    public final c f(E e10) {
        Object[] objArr = this.f2487a;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = e10;
            return new f(objArr, objArr2, objArr.length + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[objArr.length] = e10;
        return new l(objArrCopyOf);
    }

    @Override // D0.c
    public final c g(Collection<? extends E> collection) {
        Object[] objArr = this.f2487a;
        if (collection.size() + objArr.length > 32) {
            h hVarQ = q();
            hVarQ.addAll(collection);
            return hVarQ.f();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        int length = objArr.length;
        Iterator<? extends E> it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new l(objArrCopyOf);
    }

    @Override // java.util.List
    public final E get(int i10) {
        p423ue.a.c(i10, d());
        return (E) this.f2487a[i10];
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final int indexOf(Object obj) {
        return p042bi.n.Y(this.f2487a, obj);
    }

    @Override // p042bi.AbstractC3139c, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f2487a;
        kotlin.jvm.internal.l.g(objArr, "<this>");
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

    @Override // p042bi.AbstractC3139c, java.util.List
    public final ListIterator<E> listIterator(int i10) {
        Object[] objArr = this.f2487a;
        p423ue.a.e(i10, objArr.length);
        return new d(objArr, i10, objArr.length);
    }

    @Override // D0.c
    public final h q() {
        return new h(this, null, this.f2487a, 0);
    }

    @Override // D0.c
    public final c s(b bVar) {
        Object[] objArr = this.f2487a;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z10 = false;
        for (int i10 = 0; i10 < length2; i10++) {
            Object obj = objArr[i10];
            if (((Boolean) bVar.invoke(obj)).booleanValue()) {
                if (!z10) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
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
        return length == 0 ? f2486b : new l(C5335f0.n(objArrCopyOf, 0, length));
    }

    @Override // D0.c
    public final c u(int i10) {
        Object[] objArr = this.f2487a;
        p423ue.a.c(i10, objArr.length);
        if (objArr.length == 1) {
            return f2486b;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        C5335f0.g(i10, i10 + 1, objArr.length, objArr, objArrCopyOf);
        return new l(objArrCopyOf);
    }

    @Override // D0.c
    public final c y(int i10, E e10) {
        Object[] objArr = this.f2487a;
        p423ue.a.c(i10, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
        objArrCopyOf[i10] = e10;
        return new l(objArrCopyOf);
    }
}
