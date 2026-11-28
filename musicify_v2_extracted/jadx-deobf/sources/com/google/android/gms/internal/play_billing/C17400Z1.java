package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.Z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17400Z1 extends AbstractMap {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f55509g = 0;

    /* JADX INFO: renamed from: a */
    public Object[] f55510a;

    /* JADX INFO: renamed from: b */
    public int f55511b;

    /* JADX INFO: renamed from: c */
    public Map f55512c;

    /* JADX INFO: renamed from: d */
    public boolean f55513d;

    /* JADX INFO: renamed from: e */
    public volatile C17396Y1 f55514e;

    /* JADX INFO: renamed from: f */
    public Map f55515f;

    public C17400Z1() {
        Map map = Collections.EMPTY_MAP;
        this.f55512c = map;
        this.f55515f = map;
    }

    /* JADX INFO: renamed from: a */
    public void mo21962a() {
        if (this.f55513d) {
            return;
        }
        this.f55512c = this.f55512c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f55512c);
        this.f55515f = this.f55515f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f55515f);
        this.f55513d = true;
    }

    /* JADX INFO: renamed from: b */
    public final Set m22019b() {
        return this.f55512c.isEmpty() ? Collections.EMPTY_SET : this.f55512c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object put(InterfaceC17434g1 interfaceC17434g1, Object obj) {
        m22025j();
        int iM22022f = m22022f(interfaceC17434g1);
        if (iM22022f >= 0) {
            return ((C17388W1) this.f55510a[iM22022f]).setValue(obj);
        }
        m22025j();
        if (this.f55510a == null) {
            this.f55510a = new Object[16];
        }
        int i10 = -(iM22022f + 1);
        if (i10 >= 16) {
            return m22024i().put(interfaceC17434g1, obj);
        }
        if (this.f55511b == 16) {
            C17388W1 c17388w1 = (C17388W1) this.f55510a[15];
            this.f55511b = 15;
            m22024i().put(c17388w1.f55497a, c17388w1.f55498b);
        }
        Object[] objArr = this.f55510a;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.f55510a[i10] = new C17388W1(this, interfaceC17434g1, obj);
        this.f55511b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        m22025j();
        if (this.f55511b != 0) {
            this.f55510a = null;
            this.f55511b = 0;
        }
        if (this.f55512c.isEmpty()) {
            return;
        }
        this.f55512c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        InterfaceC17434g1 interfaceC17434g1 = (InterfaceC17434g1) obj;
        return m22022f(interfaceC17434g1) >= 0 || this.f55512c.containsKey(interfaceC17434g1);
    }

    /* JADX INFO: renamed from: d */
    public final C17388W1 m22021d(int i10) {
        if (i10 < this.f55511b) {
            return (C17388W1) this.f55510a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f55514e == null) {
            this.f55514e = new C17396Y1(this);
        }
        return this.f55514e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17400Z1)) {
            return super.equals(obj);
        }
        C17400Z1 c17400z1 = (C17400Z1) obj;
        int size = size();
        if (size == c17400z1.size()) {
            int i10 = this.f55511b;
            if (i10 != c17400z1.f55511b) {
                return entrySet().equals(c17400z1.entrySet());
            }
            for (int i11 = 0; i11 < i10; i11++) {
                if (m22021d(i11).equals(c17400z1.m22021d(i11))) {
                }
            }
            if (i10 != size) {
                return this.f55512c.equals(c17400z1.f55512c);
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final int m22022f(InterfaceC17434g1 interfaceC17434g1) {
        int i10 = this.f55511b;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int iCompareTo = interfaceC17434g1.compareTo(((C17388W1) this.f55510a[i11]).f55497a);
            if (iCompareTo > 0) {
                return -(i10 + 1);
            }
            if (iCompareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int iCompareTo2 = interfaceC17434g1.compareTo(((C17388W1) this.f55510a[i13]).f55497a);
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
    public final Object get(Object obj) {
        InterfaceC17434g1 interfaceC17434g1 = (InterfaceC17434g1) obj;
        int iM22022f = m22022f(interfaceC17434g1);
        return iM22022f >= 0 ? ((C17388W1) this.f55510a[iM22022f]).f55498b : this.f55512c.get(interfaceC17434g1);
    }

    /* JADX INFO: renamed from: h */
    public final Object m22023h(int i10) {
        m22025j();
        Object[] objArr = this.f55510a;
        Object obj = ((C17388W1) objArr[i10]).f55498b;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f55511b - i10) - 1);
        this.f55511b--;
        if (!this.f55512c.isEmpty()) {
            Iterator it = m22024i().entrySet().iterator();
            Object[] objArr2 = this.f55510a;
            int i11 = this.f55511b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i11] = new C17388W1(this, (InterfaceC17434g1) entry.getKey(), entry.getValue());
            this.f55511b++;
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f55511b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f55510a[i11].hashCode();
        }
        return this.f55512c.size() > 0 ? this.f55512c.hashCode() + iHashCode : iHashCode;
    }

    /* JADX INFO: renamed from: i */
    public final SortedMap m22024i() {
        m22025j();
        if (this.f55512c.isEmpty() && !(this.f55512c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f55512c = treeMap;
            this.f55515f = treeMap.descendingMap();
        }
        return (SortedMap) this.f55512c;
    }

    /* JADX INFO: renamed from: j */
    public final void m22025j() {
        if (this.f55513d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        m22025j();
        InterfaceC17434g1 interfaceC17434g1 = (InterfaceC17434g1) obj;
        int iM22022f = m22022f(interfaceC17434g1);
        if (iM22022f >= 0) {
            return m22023h(iM22022f);
        }
        if (this.f55512c.isEmpty()) {
            return null;
        }
        return this.f55512c.remove(interfaceC17434g1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f55512c.size() + this.f55511b;
    }
}
