package com.google.android.gms.internal.cast;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.x7 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C16913x7 extends AbstractMap {

    /* JADX INFO: renamed from: a */
    public Object[] f54809a;

    /* JADX INFO: renamed from: b */
    public int f54810b;

    /* JADX INFO: renamed from: c */
    public Map f54811c;

    /* JADX INFO: renamed from: d */
    public boolean f54812d;

    /* JADX INFO: renamed from: e */
    public volatile C16904w7 f54813e;

    /* JADX INFO: renamed from: f */
    public Map f54814f;

    public C16913x7() {
        Map map = Collections.EMPTY_MAP;
        this.f54811c = map;
        this.f54814f = map;
    }

    /* JADX INFO: renamed from: a */
    public void mo20705a() {
        if (this.f54812d) {
            return;
        }
        this.f54811c = this.f54811c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f54811c);
        this.f54814f = this.f54814f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f54814f);
        this.f54812d = true;
    }

    /* JADX INFO: renamed from: b */
    public final C16886u7 m20721b(int i10) {
        if (i10 < this.f54810b) {
            return (C16886u7) this.f54809a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    /* JADX INFO: renamed from: c */
    public final Set m20722c() {
        return this.f54811c.isEmpty() ? Collections.EMPTY_SET : this.f54811c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m20726i();
        if (this.f54810b != 0) {
            this.f54809a = null;
            this.f54810b = 0;
        }
        if (this.f54811c.isEmpty()) {
            return;
        }
        this.f54811c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return m20725h(comparable) >= 0 || this.f54811c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Object put(Comparable comparable, Object obj) {
        m20726i();
        int iM20725h = m20725h(comparable);
        if (iM20725h >= 0) {
            return ((C16886u7) this.f54809a[iM20725h]).setValue(obj);
        }
        m20726i();
        if (this.f54809a == null) {
            this.f54809a = new Object[16];
        }
        int i10 = -(iM20725h + 1);
        if (i10 >= 16) {
            return m20727j().put(comparable, obj);
        }
        if (this.f54810b == 16) {
            C16886u7 c16886u7 = (C16886u7) this.f54809a[15];
            this.f54810b = 15;
            m20727j().put(c16886u7.f54769a, c16886u7.f54770b);
        }
        Object[] objArr = this.f54809a;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.f54809a[i10] = new C16886u7(this, comparable, obj);
        this.f54810b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f54813e == null) {
            this.f54813e = new C16904w7(this);
        }
        return this.f54813e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16913x7)) {
            return super.equals(obj);
        }
        C16913x7 c16913x7 = (C16913x7) obj;
        int size = size();
        if (size == c16913x7.size()) {
            int i10 = this.f54810b;
            if (i10 != c16913x7.f54810b) {
                return entrySet().equals(c16913x7.entrySet());
            }
            for (int i11 = 0; i11 < i10; i11++) {
                if (m20721b(i11).equals(c16913x7.m20721b(i11))) {
                }
            }
            if (i10 != size) {
                return this.f54811c.equals(c16913x7.f54811c);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final Object m20724f(int i10) {
        m20726i();
        Object[] objArr = this.f54809a;
        Object obj = ((C16886u7) objArr[i10]).f54770b;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f54810b - i10) - 1);
        this.f54810b--;
        if (!this.f54811c.isEmpty()) {
            Iterator it = m20727j().entrySet().iterator();
            Object[] objArr2 = this.f54809a;
            int i11 = this.f54810b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i11] = new C16886u7(this, (Comparable) entry.getKey(), entry.getValue());
            this.f54810b++;
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iM20725h = m20725h(comparable);
        return iM20725h >= 0 ? ((C16886u7) this.f54809a[iM20725h]).f54770b : this.f54811c.get(comparable);
    }

    /* JADX INFO: renamed from: h */
    public final int m20725h(Comparable comparable) {
        int i10 = this.f54810b;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int iCompareTo = comparable.compareTo(((C16886u7) this.f54809a[i11]).f54769a);
            if (iCompareTo > 0) {
                return -(i10 + 1);
            }
            if (iCompareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int iCompareTo2 = comparable.compareTo(((C16886u7) this.f54809a[i13]).f54769a);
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
        int i10 = this.f54810b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f54809a[i11].hashCode();
        }
        return this.f54811c.size() > 0 ? this.f54811c.hashCode() + iHashCode : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final void m20726i() {
        if (this.f54812d) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: j */
    public final SortedMap m20727j() {
        m20726i();
        if (this.f54811c.isEmpty() && !(this.f54811c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f54811c = treeMap;
            this.f54814f = treeMap.descendingMap();
        }
        return (SortedMap) this.f54811c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m20726i();
        Comparable comparable = (Comparable) obj;
        int iM20725h = m20725h(comparable);
        if (iM20725h >= 0) {
            return m20724f(iM20725h);
        }
        if (this.f54811c.isEmpty()) {
            return null;
        }
        return this.f54811c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f54811c.size() + this.f54810b;
    }
}
