package com.google.android.gms.internal.cast;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class x7 extends AbstractMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f53368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f53369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f53370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f53371d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile w7 f53372e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f53373f;

    public x7() {
        Map map = Collections.EMPTY_MAP;
        this.f53370c = map;
        this.f53373f = map;
    }

    public void a() {
        if (this.f53371d) {
            return;
        }
        this.f53370c = this.f53370c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f53370c);
        this.f53373f = this.f53373f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f53373f);
        this.f53371d = true;
    }

    public final u7 b(int i10) {
        if (i10 < this.f53369b) {
            return (u7) this.f53368a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    public final Set c() {
        return this.f53370c.isEmpty() ? Collections.EMPTY_SET : this.f53370c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        i();
        if (this.f53369b != 0) {
            this.f53368a = null;
            this.f53369b = 0;
        }
        if (this.f53370c.isEmpty()) {
            return;
        }
        this.f53370c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return h(comparable) >= 0 || this.f53370c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        i();
        int iH = h(comparable);
        if (iH >= 0) {
            return ((u7) this.f53368a[iH]).setValue(obj);
        }
        i();
        if (this.f53368a == null) {
            this.f53368a = new Object[16];
        }
        int i10 = -(iH + 1);
        if (i10 >= 16) {
            return j().put(comparable, obj);
        }
        if (this.f53369b == 16) {
            u7 u7Var = (u7) this.f53368a[15];
            this.f53369b = 15;
            j().put(u7Var.f53328a, u7Var.f53329b);
        }
        Object[] objArr = this.f53368a;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.f53368a[i10] = new u7(this, comparable, obj);
        this.f53369b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f53372e == null) {
            this.f53372e = new w7(this);
        }
        return this.f53372e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x7)) {
            return super.equals(obj);
        }
        x7 x7Var = (x7) obj;
        int size = size();
        if (size == x7Var.size()) {
            int i10 = this.f53369b;
            if (i10 != x7Var.f53369b) {
                return entrySet().equals(x7Var.entrySet());
            }
            for (int i11 = 0; i11 < i10; i11++) {
                if (b(i11).equals(x7Var.b(i11))) {
                }
            }
            if (i10 != size) {
                return this.f53370c.equals(x7Var.f53370c);
            }
            return true;
        }
        return false;
    }

    public final Object f(int i10) {
        i();
        Object[] objArr = this.f53368a;
        Object obj = ((u7) objArr[i10]).f53329b;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f53369b - i10) - 1);
        this.f53369b--;
        if (!this.f53370c.isEmpty()) {
            Iterator it = j().entrySet().iterator();
            Object[] objArr2 = this.f53368a;
            int i11 = this.f53369b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i11] = new u7(this, (Comparable) entry.getKey(), entry.getValue());
            this.f53369b++;
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iH = h(comparable);
        return iH >= 0 ? ((u7) this.f53368a[iH]).f53329b : this.f53370c.get(comparable);
    }

    public final int h(Comparable comparable) {
        int i10 = this.f53369b;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int iCompareTo = comparable.compareTo(((u7) this.f53368a[i11]).f53328a);
            if (iCompareTo > 0) {
                return -(i10 + 1);
            }
            if (iCompareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int iCompareTo2 = comparable.compareTo(((u7) this.f53368a[i13]).f53328a);
            if (iCompareTo2 < 0) {
                i11 = i13 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i13;
                }
                i12 = i13 + 1;
            }
        }
        return -(i12 + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f53369b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f53368a[i11].hashCode();
        }
        return this.f53370c.size() > 0 ? this.f53370c.hashCode() + iHashCode : iHashCode;
    }

    public final void i() {
        if (this.f53371d) {
            throw new UnsupportedOperationException();
        }
    }

    public final SortedMap j() {
        i();
        if (this.f53370c.isEmpty() && !(this.f53370c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f53370c = treeMap;
            this.f53373f = treeMap.descendingMap();
        }
        return (SortedMap) this.f53370c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        i();
        Comparable comparable = (Comparable) obj;
        int iH = h(comparable);
        if (iH >= 0) {
            return f(iH);
        }
        if (this.f53370c.isEmpty()) {
            return null;
        }
        return this.f53370c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f53370c.size() + this.f53369b;
    }
}
