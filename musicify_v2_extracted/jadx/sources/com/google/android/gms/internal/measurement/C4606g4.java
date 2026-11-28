package com.google.android.gms.internal.measurement;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4606g4<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f53755g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f53756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f53757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map<K, V> f53758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f53759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile C4634k4 f53760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map<K, V> f53761f;

    public C4606g4() {
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f53758c = map;
        this.f53761f = map;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:21:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0030 A[SYNTHETIC] */
    public final int a(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int i13 = this.f53757b;
        int i14 = i13 - 1;
        if (i14 < 0) {
            i10 = 0;
            while (i10 <= i14) {
                i12 = (i10 + i14) / 2;
                iCompareTo = k10.compareTo(((C4627j4) this.f53756a[i12]).f53789a);
                if (iCompareTo < 0) {
                    i14 = i12 - 1;
                } else {
                    if (iCompareTo > 0) {
                        return i12;
                    }
                    i10 = i12 + 1;
                }
            }
            i11 = i10 + 1;
        } else {
            int iCompareTo2 = k10.compareTo(((C4627j4) this.f53756a[i14]).f53789a);
            if (iCompareTo2 > 0) {
                i11 = i13 + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i14;
                }
                i10 = 0;
                while (i10 <= i14) {
                    i12 = (i10 + i14) / 2;
                    iCompareTo = k10.compareTo(((C4627j4) this.f53756a[i12]).f53789a);
                    if (iCompareTo < 0) {
                        i14 = i12 - 1;
                    } else {
                        if (iCompareTo > 0) {
                            return i12;
                        }
                        i10 = i12 + 1;
                    }
                }
                i11 = i10 + 1;
            }
        }
        return -i11;
    }

    public final C4627j4 b(int i10) {
        if (i10 < this.f53757b) {
            return (C4627j4) this.f53756a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v9) {
        j();
        int iA = a(k10);
        if (iA >= 0) {
            return (V) ((C4627j4) this.f53756a[iA]).setValue(v9);
        }
        j();
        if (this.f53756a == null) {
            this.f53756a = new Object[16];
        }
        int i10 = -(iA + 1);
        if (i10 >= 16) {
            return i().put(k10, v9);
        }
        int i11 = this.f53757b;
        if (i11 == 16) {
            C4627j4 c4627j4 = (C4627j4) this.f53756a[15];
            this.f53757b = i11 - 1;
            i().put(c4627j4.f53789a, c4627j4.f53790b);
        }
        Object[] objArr = this.f53756a;
        System.arraycopy(objArr, i10, objArr, i10 + 1, (objArr.length - i10) - 1);
        this.f53756a[i10] = new C4627j4(this, k10, v9);
        this.f53757b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        j();
        if (this.f53757b != 0) {
            this.f53756a = null;
            this.f53757b = 0;
        }
        if (this.f53758c.isEmpty()) {
            return;
        }
        this.f53758c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f53758c.containsKey(comparable);
    }

    public final V d(int i10) {
        j();
        Object[] objArr = this.f53756a;
        V v9 = (V) ((C4627j4) objArr[i10]).f53790b;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f53757b - i10) - 1);
        this.f53757b--;
        if (!this.f53758c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = i().entrySet().iterator();
            Object[] objArr2 = this.f53756a;
            int i11 = this.f53757b;
            Map.Entry<K, V> next = it.next();
            objArr2[i11] = new C4627j4(this, next.getKey(), next.getValue());
            this.f53757b++;
            it.remove();
        }
        return v9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f53760e == null) {
            this.f53760e = new C4634k4(this);
        }
        return this.f53760e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4606g4)) {
            return super.equals(obj);
        }
        C4606g4 c4606g4 = (C4606g4) obj;
        int size = size();
        if (size == c4606g4.size()) {
            int i10 = this.f53757b;
            if (i10 != c4606g4.f53757b) {
                return entrySet().equals(c4606g4.entrySet());
            }
            for (int i11 = 0; i11 < i10; i11++) {
                if (b(i11).equals(c4606g4.b(i11))) {
                }
            }
            if (i10 != size) {
                return this.f53758c.equals(c4606g4.f53758c);
            }
            return true;
        }
        return false;
    }

    public final Set f() {
        return this.f53758c.isEmpty() ? Collections.EMPTY_SET : this.f53758c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? (V) ((C4627j4) this.f53756a[iA]).f53790b : this.f53758c.get(comparable);
    }

    public void h() {
        if (this.f53759d) {
            return;
        }
        this.f53758c = this.f53758c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f53758c);
        this.f53761f = this.f53761f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f53761f);
        this.f53759d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f53757b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f53756a[i11].hashCode();
        }
        return this.f53758c.size() > 0 ? this.f53758c.hashCode() + iHashCode : iHashCode;
    }

    public final SortedMap<K, V> i() {
        j();
        if (this.f53758c.isEmpty() && !(this.f53758c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f53758c = treeMap;
            this.f53761f = treeMap.descendingMap();
        }
        return (SortedMap) this.f53758c;
    }

    public final void j() {
        if (this.f53759d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        j();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return d(iA);
        }
        if (this.f53758c.isEmpty()) {
            return null;
        }
        return this.f53758c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f53758c.size() + this.f53757b;
    }
}
