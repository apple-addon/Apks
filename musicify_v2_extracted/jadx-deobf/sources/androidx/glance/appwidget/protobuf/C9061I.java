package androidx.glance.appwidget.protobuf;

import com.google.android.exoplayer2.util.Log;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p195J3.C2454F;
import p195J3.C2495e;

/* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9061I extends AbstractC9082c<Long> implements RandomAccess, InterfaceC9081b0 {

    /* JADX INFO: renamed from: b */
    public long[] f31692b;

    /* JADX INFO: renamed from: c */
    public int f31693c;

    static {
        new C9061I(new long[0], 0, false);
    }

    public C9061I() {
        this(new long[10], 0, true);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long jLongValue = ((Long) obj).longValue();
        m12472d();
        if (i10 < 0 || i10 > (i11 = this.f31693c)) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31693c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
        long[] jArr = this.f31692b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[C2454F.m3863a(i11, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f31692b, i10, jArr2, i10 + 1, this.f31693c - i10);
            this.f31692b = jArr2;
        }
        this.f31692b[i10] = jLongValue;
        this.f31693c++;
        ((AbstractList) this).modCount++;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        m12472d();
        Charset charset = C9123z.f31854a;
        collection.getClass();
        if (!(collection instanceof C9061I)) {
            return super.addAll(collection);
        }
        C9061I c9061i = (C9061I) collection;
        int i10 = c9061i.f31693c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f31693c;
        if (Log.LOG_LEVEL_OFF - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f31692b;
        if (i12 > jArr.length) {
            this.f31692b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c9061i.f31692b, 0, this.f31692b, this.f31693c, c9061i.f31693c);
        this.f31693c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: e */
    public final void m12391e(long j10) {
        m12472d();
        int i10 = this.f31693c;
        long[] jArr = this.f31692b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[C2454F.m3863a(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f31692b = jArr2;
        }
        long[] jArr3 = this.f31692b;
        int i11 = this.f31693c;
        this.f31693c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9061I)) {
            return super.equals(obj);
        }
        C9061I c9061i = (C9061I) obj;
        if (this.f31693c != c9061i.f31693c) {
            return false;
        }
        long[] jArr = c9061i.f31692b;
        for (int i10 = 0; i10 < this.f31693c; i10++) {
            if (this.f31692b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public final void m12392f(int i10) {
        if (i10 < 0 || i10 >= this.f31693c) {
            StringBuilder sbM3981c = C2495e.m3981c(i10, "Index:", ", Size:");
            sbM3981c.append(this.f31693c);
            throw new IndexOutOfBoundsException(sbM3981c.toString());
        }
    }

    /* JADX INFO: renamed from: g */
    public final long m12393g(int i10) {
        m12392f(i10);
        return this.f31692b[i10];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Long.valueOf(m12393g(i10));
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iM12765b = 1;
        for (int i10 = 0; i10 < this.f31693c; i10++) {
            iM12765b = (iM12765b * 31) + C9123z.m12765b(this.f31692b[i10]);
        }
        return iM12765b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i10 = this.f31693c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f31692b[i11] == jLongValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.glance.appwidget.protobuf.C9123z.e
    /* JADX INFO: renamed from: k */
    public final C9123z.e mo12394k(int i10) {
        if (i10 >= this.f31693c) {
            return new C9061I(Arrays.copyOf(this.f31692b, i10), this.f31693c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.glance.appwidget.protobuf.AbstractC9082c, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        m12472d();
        m12392f(i10);
        long[] jArr = this.f31692b;
        long j10 = jArr[i10];
        int i11 = this.f31693c;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f31693c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        m12472d();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f31692b;
        System.arraycopy(jArr, i11, jArr, i10, this.f31693c - i11);
        this.f31693c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        m12472d();
        m12392f(i10);
        long[] jArr = this.f31692b;
        long j10 = jArr[i10];
        jArr[i10] = jLongValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f31693c;
    }

    public C9061I(long[] jArr, int i10, boolean z10) {
        super(z10);
        this.f31692b = jArr;
        this.f31693c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m12391e(((Long) obj).longValue());
        return true;
    }
}
