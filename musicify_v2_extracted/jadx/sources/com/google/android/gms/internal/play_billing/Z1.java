package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class Z1 extends AbstractMap {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f54064g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f54065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f54067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f54068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Y1 f54069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Map f54070f;

    public Z1() {
        Map map = Collections.EMPTY_MAP;
        this.f54067c = map;
        this.f54070f = map;
    }

    public void a() {
        if (this.f54068d) {
            return;
        }
        this.f54067c = this.f54067c.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f54067c);
        this.f54070f = this.f54070f.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(this.f54070f);
        this.f54068d = true;
    }

    public final Set b() {
        return this.f54067c.isEmpty() ? Collections.EMPTY_SET : this.f54067c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final Object put(InterfaceC4766g1 interfaceC4766g1, Object obj) {
        j();
        int iF = f(interfaceC4766g1);
        if (iF >= 0) {
            return ((W1) this.f54065a[iF]).setValue(obj);
        }
        j();
        if (this.f54065a == null) {
            this.f54065a = new Object[16];
        }
        int i10 = -(iF + 1);
        if (i10 >= 16) {
            return i().put(interfaceC4766g1, obj);
        }
        if (this.f54066b == 16) {
            W1 w10 = (W1) this.f54065a[15];
            this.f54066b = 15;
            i().put(w10.f54052a, w10.f54053b);
        }
        Object[] objArr = this.f54065a;
        int length = objArr.length;
        System.arraycopy(objArr, i10, objArr, i10 + 1, 15 - i10);
        this.f54065a[i10] = new W1(this, interfaceC4766g1, obj);
        this.f54066b++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        j();
        if (this.f54066b != 0) {
            this.f54065a = null;
            this.f54066b = 0;
        }
        if (this.f54067c.isEmpty()) {
            return;
        }
        this.f54067c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        InterfaceC4766g1 interfaceC4766g1 = (InterfaceC4766g1) obj;
        return f(interfaceC4766g1) >= 0 || this.f54067c.containsKey(interfaceC4766g1);
    }

    public final W1 d(int i10) {
        if (i10 < this.f54066b) {
            return (W1) this.f54065a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        if (this.f54069e == null) {
            this.f54069e = new Y1(this);
        }
        return this.f54069e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z1)) {
            return super.equals(obj);
        }
        Z1 z10 = (Z1) obj;
        int size = size();
        if (size == z10.size()) {
            int i10 = this.f54066b;
            if (i10 != z10.f54066b) {
                return entrySet().equals(z10.entrySet());
            }
            for (int i11 = 0; i11 < i10; i11++) {
                if (d(i11).equals(z10.d(i11))) {
                }
            }
            if (i10 != size) {
                return this.f54067c.equals(z10.f54067c);
            }
            return true;
        }
        return false;
    }

    public final int f(InterfaceC4766g1 interfaceC4766g1) {
        int i10 = this.f54066b;
        int i11 = i10 - 1;
        int i12 = 0;
        if (i11 >= 0) {
            int iCompareTo = interfaceC4766g1.compareTo(((W1) this.f54065a[i11]).f54052a);
            if (iCompareTo > 0) {
                return -(i10 + 1);
            }
            if (iCompareTo == 0) {
                return i11;
            }
        }
        while (i12 <= i11) {
            int i13 = (i12 + i11) / 2;
            int iCompareTo2 = interfaceC4766g1.compareTo(((W1) this.f54065a[i13]).f54052a);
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
        InterfaceC4766g1 interfaceC4766g1 = (InterfaceC4766g1) obj;
        int iF = f(interfaceC4766g1);
        return iF >= 0 ? ((W1) this.f54065a[iF]).f54053b : this.f54067c.get(interfaceC4766g1);
    }

    public final Object h(int i10) {
        j();
        Object[] objArr = this.f54065a;
        Object obj = ((W1) objArr[i10]).f54053b;
        System.arraycopy(objArr, i10 + 1, objArr, i10, (this.f54066b - i10) - 1);
        this.f54066b--;
        if (!this.f54067c.isEmpty()) {
            Iterator it = i().entrySet().iterator();
            Object[] objArr2 = this.f54065a;
            int i11 = this.f54066b;
            Map.Entry entry = (Map.Entry) it.next();
            objArr2[i11] = new W1(this, (InterfaceC4766g1) entry.getKey(), entry.getValue());
            this.f54066b++;
            it.remove();
        }
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int i10 = this.f54066b;
        int iHashCode = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            iHashCode += this.f54065a[i11].hashCode();
        }
        return this.f54067c.size() > 0 ? this.f54067c.hashCode() + iHashCode : iHashCode;
    }

    public final SortedMap i() {
        j();
        if (this.f54067c.isEmpty() && !(this.f54067c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f54067c = treeMap;
            this.f54070f = treeMap.descendingMap();
        }
        return (SortedMap) this.f54067c;
    }

    public final void j() {
        if (this.f54068d) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        j();
        InterfaceC4766g1 interfaceC4766g1 = (InterfaceC4766g1) obj;
        int iF = f(interfaceC4766g1);
        if (iF >= 0) {
            return h(iF);
        }
        if (this.f54067c.isEmpty()) {
            return null;
        }
        return this.f54067c.remove(interfaceC4766g1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f54067c.size() + this.f54066b;
    }
}
