package bi;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.C19981l;
import p118F9.C1357c;
import p195J3.C2495e;
import p195J3.C2521r;

/* JADX INFO: renamed from: bi.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10059K<T> extends AbstractC10064c<T> implements RandomAccess {

    /* JADX INFO: renamed from: a */
    public final Object[] f36781a;

    /* JADX INFO: renamed from: b */
    public final int f36782b;

    /* JADX INFO: renamed from: c */
    public int f36783c;

    /* JADX INFO: renamed from: d */
    public int f36784d;

    /* JADX INFO: renamed from: bi.K$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC10063b<T> {

        /* JADX INFO: renamed from: c */
        public int f36785c;

        /* JADX INFO: renamed from: d */
        public int f36786d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C10059K<T> f36787e;

        public a(C10059K<T> c10059k) {
            this.f36787e = c10059k;
            this.f36785c = c10059k.f36784d;
            this.f36786d = c10059k.f36783c;
        }

        @Override // bi.AbstractC10063b
        /* JADX INFO: renamed from: a */
        public final void mo334a() {
            int i10 = this.f36785c;
            if (i10 == 0) {
                this.f36796a = 2;
                return;
            }
            C10059K<T> c10059k = this.f36787e;
            Object[] objArr = c10059k.f36781a;
            int i11 = this.f36786d;
            this.f36797b = (T) objArr[i11];
            this.f36796a = 1;
            this.f36786d = (i11 + 1) % c10059k.f36782b;
            this.f36785c = i10 - 1;
        }
    }

    public C10059K(int i10, Object[] objArr) {
        this.f36781a = objArr;
        if (i10 < 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i10 <= objArr.length) {
            this.f36782b = objArr.length;
            this.f36784d = i10;
        } else {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbM3981c.append(objArr.length);
            throw new IllegalArgumentException(sbM3981c.toString().toString());
        }
    }

    @Override // bi.AbstractC10062a
    /* JADX INFO: renamed from: d */
    public final int mo822d() {
        return this.f36784d;
    }

    /* JADX INFO: renamed from: e */
    public final void m14332e(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "n shouldn't be negative but it is ").toString());
        }
        if (i10 > this.f36784d) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbM3981c.append(this.f36784d);
            throw new IllegalArgumentException(sbM3981c.toString().toString());
        }
        if (i10 > 0) {
            int i11 = this.f36783c;
            int i12 = this.f36782b;
            int i13 = (i11 + i10) % i12;
            Object[] objArr = this.f36781a;
            if (i11 > i13) {
                Arrays.fill(objArr, i11, i12, (Object) null);
                Arrays.fill(objArr, 0, i13, (Object) null);
            } else {
                Arrays.fill(objArr, i11, i13, (Object) null);
            }
            this.f36783c = i13;
            this.f36784d -= i10;
        }
    }

    @Override // java.util.List
    public final T get(int i10) {
        int iMo822d = mo822d();
        if (i10 < 0 || i10 >= iMo822d) {
            throw new IndexOutOfBoundsException(C2521r.m4025d(i10, iMo822d, "index: ", ", size: "));
        }
        return (T) this.f36781a[(this.f36783c + i10) % this.f36782b];
    }

    @Override // bi.AbstractC10064c, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<T> iterator() {
        return new a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo822d()]);
    }

    @Override // bi.AbstractC10062a, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] array) {
        Object[] objArr;
        C19981l.m26525g(array, "array");
        int length = array.length;
        int i10 = this.f36784d;
        if (length < i10) {
            array = (T[]) Arrays.copyOf(array, i10);
            C19981l.m26524f(array, "copyOf(...)");
        }
        int i11 = this.f36784d;
        int i12 = this.f36783c;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            objArr = this.f36781a;
            if (i14 >= i11 || i12 >= this.f36782b) {
                break;
            }
            array[i14] = objArr[i12];
            i14++;
            i12++;
        }
        while (i14 < i11) {
            array[i14] = objArr[i13];
            i14++;
            i13++;
        }
        if (i11 < array.length) {
            array[i11] = null;
        }
        return array;
    }
}
