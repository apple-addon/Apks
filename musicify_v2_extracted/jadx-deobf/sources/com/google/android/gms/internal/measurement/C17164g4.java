package com.google.android.gms.internal.measurement;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17164g4<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f55199g = 0;

    /* JADX INFO: renamed from: a */
    public Object[] f55200a;

    /* JADX INFO: renamed from: b */
    public int f55201b;

    /* JADX INFO: renamed from: c */
    public Map<K, V> f55202c;

    /* JADX INFO: renamed from: d */
    public boolean f55203d;

    /* JADX INFO: renamed from: e */
    public volatile C17192k4 f55204e;

    /* JADX INFO: renamed from: f */
    public Map<K, V> f55205f;

    public C17164g4() {
        Map<K, V> map = Collections.EMPTY_MAP;
        this.f55202c = map;
        this.f55205f = map;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:21:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0030 A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final int m21466a(K k10) {
        int i10;
        int i11;
        int i12;
        int iCompareTo;
        int i13 = this.f55201b;
        int i14 = i13 - 1;
        if (i14 < 0) {
            i10 = 0;
            while (i10 <= i14) {
                i12 = (i10 + i14) / 2;
                iCompareTo = k10.compareTo(((C17185j4) this.f55200a[i12]).f55233a);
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
            int iCompareTo2 = k10.compareTo(((C17185j4) this.f55200a[i14]).f55233a);
            if (iCompareTo2 > 0) {
                i11 = i13 + 1;
            } else {
                if (iCompareTo2 == 0) {
                    return i14;
                }
                i10 = 0;
                while (i10 <= i14) {
                    i12 = (i10 + i14) / 2;
                    iCompareTo = k10.compareTo(((C17185j4) this.f55200a[i12]).f55233a);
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

    /* JADX INFO: renamed from: b */
    public final C17185j4 m21467b(int i10) {
        if (i10 < this.f55201b) {
            return (C17185j4) this.f55200a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final V put(K k10, V v9) {
        m21473j();
        int iM21466a = m21466a(k10);
        if (iM21466a >= 0) {
            return (V) ((C17185j4) this.f55200a[iM21466a]).setValue(v9);
        }
        m21473j();
        if (this.f55200a == null) {
            this.f55200a = new Object[16];
        }
        int i10 = -(iM21466a + 1);
        if (i10 >= 16) {
            return m21472i().put(k10, v9);
        }
        int i11 = this.f55201b;
        if (i11 == 16) {
            C17185j4 c17185j4 = (C17185j4) this.f55200a[15];
            this.f55201b = i11 - 1;
            m21472i().put(c17185j4.f55233a, c17185j4.f55234b);
        }
        Object[] objArr = this.f55200a;
        System.arraycopy(objArr, i10, objArr, i10 + 1, (objArr.length - i10) - 1);
        this.f55200a[i10] = new C17185j4(this, k10, v9);
        this.f55201b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m21473j();
        if (this.f55201b != 0) {
            this.f55200a = null;
            this.f55201b = 0;
        }
        if (this.f55202c.isEmpty()) {
            return;
        }
        this.f55202c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m21466a(comparable) >= 0 || this.f55202c.containsKey(comparable);
    }

    /* JADX INFO: renamed from: d */
    public final V m21469d(int i10) {
        m21473j();
        Object[] objArr = this.f55200a;
        V v9 = (V) ((C17185j4) objArr[i10]).f55234b;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f55201b - i10) - 1);
        this.f55201b--;
        if (!this.f55202c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = m21472i().entrySet().iterator();
            Object[] objArr2 = this.f55200a;
            int i11 = this.f55201b;
            Map.Entry<K, V> next = it.next();
            objArr2[i11] = new C17185j4(this, next.getKey(), next.getValue());
            this.f55201b++;
            it.remove();
        }
        return v9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.f55204e == null) {
            this.f55204e = new C17192k4(this);
        }
        return this.f55204e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17164g4)) {
            return super.equals(obj);
        }
        C17164g4 c17164g4 = (C17164g4) obj;
        int size = size();
        if (size == c17164g4.size()) {
            int i10 = this.f55201b;
            if (i10 != c17164g4.f55201b) {
                return entrySet().equals(c17164g4.entrySet());
            }
            for (int i11 = 0; i11 < i10; i11++) {
                if (m21467b(i11).equals(c17164g4.m21467b(i11))) {
                }
            }
            if (i10 != size) {
                return this.f55202c.equals(c17164g4.f55202c);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Set m21470f() {
        return this.f55202c.isEmpty() ? Collections.EMPTY_SET : this.f55202c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM21466a = m21466a(comparable);
        return iM21466a >= 0 ? (V) ((C17185j4) this.f55200a[iM21466a]).f55234b : this.f55202c.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public void mo21471h() {
        if (this.f55203d) {
            return;
        }
        this.f55202c = this.f55202c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f55202c);
        this.f55205f = this.f55205f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f55205f);
        this.f55203d = true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f55201b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f55200a[i11].hashCode();
        }
        return this.f55202c.size() > 0 ? this.f55202c.hashCode() + iHashCode : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final SortedMap<K, V> m21472i() {
        m21473j();
        if (this.f55202c.isEmpty() && !(this.f55202c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f55202c = treeMap;
            this.f55205f = treeMap.descendingMap();
        }
        return (SortedMap) this.f55202c;
    }

    /* JADX INFO: renamed from: j */
    public final void m21473j() {
        if (this.f55203d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        m21473j();
        Comparable comparable = (Comparable) obj;
        int iM21466a = m21466a(comparable);
        if (iM21466a >= 0) {
            return m21469d(iM21466a);
        }
        if (this.f55202c.isEmpty()) {
            return null;
        }
        return this.f55202c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f55202c.size() + this.f55201b;
    }
}
