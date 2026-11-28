package p042bi;

import F9.c;
import J3.C1334e;
import J3.r;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K<T> extends AbstractC3139c<T> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f36220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36223d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC3138b<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f36224c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f36225d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ K<T> f36226e;

        public a(K<T> k10) {
            this.f36226e = k10;
            this.f36224c = k10.f36223d;
            this.f36225d = k10.f36222c;
        }

        @Override // p042bi.AbstractC3138b
        public final void a() {
            int i10 = this.f36224c;
            if (i10 == 0) {
                this.f36235a = 2;
                return;
            }
            K<T> k10 = this.f36226e;
            Object[] objArr = k10.f36220a;
            int i11 = this.f36225d;
            this.f36236b = (T) objArr[i11];
            this.f36235a = 1;
            this.f36225d = (i11 + 1) % k10.f36221b;
            this.f36224c = i10 - 1;
        }
    }

    public K(int i10, Object[] objArr) {
        this.f36220a = objArr;
        if (i10 < 0) {
            throw new IllegalArgumentException(c.a(i10, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i10 <= objArr.length) {
            this.f36221b = objArr.length;
            this.f36223d = i10;
        } else {
            StringBuilder sbC = C1334e.c(i10, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbC.append(objArr.length);
            throw new IllegalArgumentException(sbC.toString().toString());
        }
    }

    @Override // p042bi.AbstractC3137a
    public final int d() {
        return this.f36223d;
    }

    public final void e(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(c.a(i10, "n shouldn't be negative but it is ").toString());
        }
        if (i10 > this.f36223d) {
            StringBuilder sbC = C1334e.c(i10, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbC.append(this.f36223d);
            throw new IllegalArgumentException(sbC.toString().toString());
        }
        if (i10 > 0) {
            int i11 = this.f36222c;
            int i12 = this.f36221b;
            int i13 = (i11 + i10) % i12;
            Object[] objArr = this.f36220a;
            if (i11 > i13) {
                Arrays.fill(objArr, i11, i12, (Object) null);
                Arrays.fill(objArr, 0, i13, (Object) null);
            } else {
                Arrays.fill(objArr, i11, i13, (Object) null);
            }
            this.f36222c = i13;
            this.f36223d -= i10;
        }
    }

    @Override // java.util.List
    public final T get(int i10) {
        int iD = d();
        if (i10 < 0 || i10 >= iD) {
            throw new IndexOutOfBoundsException(r.d(i10, iD, "index: ", ", size: "));
        }
        return (T) this.f36220a[(this.f36222c + i10) % this.f36221b];
    }

    @Override // p042bi.AbstractC3139c, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<T> iterator() {
        return new a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[d()]);
    }

    @Override // p042bi.AbstractC3137a, java.util.Collection, java.util.List
    public final <T> T[] toArray(T[] array) {
        Object[] objArr;
        l.g(array, "array");
        int length = array.length;
        int i10 = this.f36223d;
        if (length < i10) {
            array = (T[]) Arrays.copyOf(array, i10);
            l.f(array, "copyOf(...)");
        }
        int i11 = this.f36223d;
        int i12 = this.f36222c;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            objArr = this.f36220a;
            if (i14 >= i11 || i12 >= this.f36221b) {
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
