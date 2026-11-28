package androidx.recyclerview.widget;

import java.util.ArrayList;
import p922w2.C24288c;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9432a {

    /* JADX INFO: renamed from: d */
    public final C9381C f33881d;

    /* JADX INFO: renamed from: a */
    public final C24288c f33878a = new C24288c(30);

    /* JADX INFO: renamed from: b */
    public final ArrayList<a> f33879b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public final ArrayList<a> f33880c = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public int f33883f = 0;

    /* JADX INFO: renamed from: e */
    public final C9454w f33882e = new C9454w(this);

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f33884a;

        /* JADX INFO: renamed from: b */
        public int f33885b;

        /* JADX INFO: renamed from: c */
        public Object f33886c;

        /* JADX INFO: renamed from: d */
        public int f33887d;

        public final boolean equals(Object obj) {
            if (this != obj) {
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                int i10 = this.f33884a;
                if (i10 != aVar.f33884a) {
                    return false;
                }
                if (i10 != 8 || Math.abs(this.f33887d - this.f33885b) != 1 || this.f33887d != aVar.f33885b || this.f33885b != aVar.f33887d) {
                    if (this.f33887d != aVar.f33887d || this.f33885b != aVar.f33885b) {
                        return false;
                    }
                    Object obj2 = this.f33886c;
                    if (obj2 != null) {
                        if (!obj2.equals(aVar.f33886c)) {
                            return false;
                        }
                    } else if (aVar.f33886c != null) {
                        return false;
                    }
                }
            }
            return true;
        }

        public final int hashCode() {
            return (((this.f33884a * 31) + this.f33885b) * 31) + this.f33887d;
        }

        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append("[");
            int i10 = this.f33884a;
            if (i10 == 1) {
                str = "add";
            } else if (i10 == 2) {
                str = "rm";
            } else if (i10 != 4) {
                str = i10 != 8 ? "??" : "mv";
            } else {
                str = "up";
            }
            sb2.append(str);
            sb2.append(",s:");
            sb2.append(this.f33885b);
            sb2.append("c:");
            sb2.append(this.f33887d);
            sb2.append(",p:");
            sb2.append(this.f33886c);
            sb2.append("]");
            return sb2.toString();
        }
    }

    public C9432a(C9381C c9381c) {
        this.f33881d = c9381c;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13692a(int i10) {
        ArrayList<a> arrayList = this.f33880c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            a aVar = arrayList.get(i11);
            int i12 = aVar.f33884a;
            if (i12 != 8) {
                if (i12 == 1) {
                    int i13 = aVar.f33885b;
                    int i14 = aVar.f33887d + i13;
                    while (i13 < i14) {
                        if (m13697f(i13, i11 + 1) == i10) {
                            return true;
                        }
                        i13++;
                    }
                } else {
                    continue;
                }
            } else {
                if (m13697f(aVar.f33887d, i11 + 1) == i10) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final void m13693b() {
        ArrayList<a> arrayList = this.f33880c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f33881d.m13298a(arrayList.get(i10));
        }
        m13702k(arrayList);
        this.f33883f = 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m13694c() {
        m13693b();
        ArrayList<a> arrayList = this.f33879b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = arrayList.get(i10);
            int i11 = aVar.f33884a;
            C9381C c9381c = this.f33881d;
            if (i11 == 1) {
                c9381c.m13298a(aVar);
                c9381c.m13301d(aVar.f33885b, aVar.f33887d);
            } else if (i11 == 2) {
                c9381c.m13298a(aVar);
                int i12 = aVar.f33885b;
                int i13 = aVar.f33887d;
                RecyclerView recyclerView = c9381c.f33547a;
                recyclerView.m13461W(i12, i13, true);
                recyclerView.f33650N0 = true;
                recyclerView.f33645K0.f33810c += i13;
            } else if (i11 == 4) {
                c9381c.m13298a(aVar);
                c9381c.m13300c(aVar.f33885b, aVar.f33887d, aVar.f33886c);
            } else if (i11 == 8) {
                c9381c.m13298a(aVar);
                c9381c.m13302e(aVar.f33885b, aVar.f33887d);
            }
        }
        m13702k(arrayList);
        this.f33883f = 0;
    }

    /* JADX INFO: renamed from: d */
    public final void m13695d(a aVar) {
        int i10;
        int i11 = aVar.f33884a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM13703l = m13703l(aVar.f33885b, i11);
        int i12 = aVar.f33885b;
        int i13 = aVar.f33884a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + aVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < aVar.f33887d; i15++) {
            int iM13703l2 = m13703l((i10 * i15) + aVar.f33885b, aVar.f33884a);
            int i16 = aVar.f33884a;
            if (i16 == 2 ? iM13703l2 != iM13703l : !(i16 == 4 && iM13703l2 == iM13703l + 1)) {
                a aVarM13699h = m13699h(i16, iM13703l, i14, aVar.f33886c);
                m13696e(aVarM13699h, i12);
                aVarM13699h.f33886c = null;
                this.f33878a.mo30513b(aVarM13699h);
                if (aVar.f33884a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                iM13703l = iM13703l2;
            } else {
                i14++;
            }
        }
        Object obj = aVar.f33886c;
        aVar.f33886c = null;
        this.f33878a.mo30513b(aVar);
        if (i14 > 0) {
            a aVarM13699h2 = m13699h(aVar.f33884a, iM13703l, i14, obj);
            m13696e(aVarM13699h2, i12);
            aVarM13699h2.f33886c = null;
            this.f33878a.mo30513b(aVarM13699h2);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m13696e(a aVar, int i10) {
        C9381C c9381c = this.f33881d;
        c9381c.m13298a(aVar);
        int i11 = aVar.f33884a;
        if (i11 != 2) {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            c9381c.m13300c(i10, aVar.f33887d, aVar.f33886c);
        } else {
            int i12 = aVar.f33887d;
            RecyclerView recyclerView = c9381c.f33547a;
            recyclerView.m13461W(i10, i12, true);
            recyclerView.f33650N0 = true;
            recyclerView.f33645K0.f33810c += i12;
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m13697f(int i10, int i11) {
        ArrayList<a> arrayList = this.f33880c;
        int size = arrayList.size();
        while (i11 < size) {
            a aVar = arrayList.get(i11);
            int i12 = aVar.f33884a;
            if (i12 == 8) {
                int i13 = aVar.f33885b;
                if (i13 == i10) {
                    i10 = aVar.f33887d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (aVar.f33887d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = aVar.f33885b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = aVar.f33887d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += aVar.f33887d;
                }
            }
            i11++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m13698g() {
        return this.f33879b.size() > 0;
    }

    /* JADX INFO: renamed from: h */
    public final a m13699h(int i10, int i11, int i12, Object obj) {
        a aVar = (a) this.f33878a.mo30512a();
        if (aVar != null) {
            aVar.f33884a = i10;
            aVar.f33885b = i11;
            aVar.f33887d = i12;
            aVar.f33886c = obj;
            return aVar;
        }
        a aVar2 = new a();
        aVar2.f33884a = i10;
        aVar2.f33885b = i11;
        aVar2.f33887d = i12;
        aVar2.f33886c = obj;
        return aVar2;
    }

    /* JADX INFO: renamed from: i */
    public final void m13700i(a aVar) {
        this.f33880c.add(aVar);
        int i10 = aVar.f33884a;
        C9381C c9381c = this.f33881d;
        if (i10 == 1) {
            c9381c.m13301d(aVar.f33885b, aVar.f33887d);
            return;
        }
        if (i10 == 2) {
            int i11 = aVar.f33885b;
            int i12 = aVar.f33887d;
            RecyclerView recyclerView = c9381c.f33547a;
            recyclerView.m13461W(i11, i12, false);
            recyclerView.f33650N0 = true;
            return;
        }
        if (i10 == 4) {
            c9381c.m13300c(aVar.f33885b, aVar.f33887d, aVar.f33886c);
        } else if (i10 == 8) {
            c9381c.m13302e(aVar.f33885b, aVar.f33887d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + aVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0188  */
    /* JADX WARN: Code duplicated, block: B:105:0x018c  */
    /* JADX WARN: Code duplicated, block: B:184:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x0191 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x008a  */
    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    /* JADX WARN: Code duplicated, block: B:40:0x009a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0122  */
    /* JADX WARN: Code duplicated, block: B:77:0x0124  */
    /* JADX WARN: Code duplicated, block: B:79:0x012a  */
    /* JADX WARN: Code duplicated, block: B:82:0x0135  */
    /* JADX WARN: Code duplicated, block: B:85:0x0140  */
    /* JADX WARN: Code duplicated, block: B:88:0x014b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0151  */
    /* JADX WARN: Code duplicated, block: B:90:0x0153  */
    /* JADX WARN: Code duplicated, block: B:92:0x0159  */
    /* JADX WARN: Code duplicated, block: B:95:0x0164  */
    /* JADX WARN: Code duplicated, block: B:98:0x016f  */
    /* JADX INFO: renamed from: j */
    public final void m13701j() {
        byte b10;
        boolean z10;
        byte b11;
        a aVarM13699h;
        int i10;
        int i11;
        int i12;
        a aVarM13699h2;
        boolean z11;
        boolean z12;
        a aVarM13699h3;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        ArrayList<a> arrayList = this.f33879b;
        C9454w c9454w = this.f33882e;
        c9454w.getClass();
        while (true) {
            int size = arrayList.size() - 1;
            boolean z13 = false;
            while (true) {
                b10 = -1;
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (arrayList.get(size).f33884a != 8) {
                    z13 = true;
                } else if (z13) {
                    break;
                }
                size--;
            }
            if (size == -1) {
                break;
            }
            int i21 = size + 1;
            a aVar = arrayList.get(size);
            a aVar2 = arrayList.get(i21);
            int i22 = aVar2.f33884a;
            if (i22 != 1) {
                C9432a c9432a = c9454w.f34115a;
                if (i22 == 2) {
                    int i23 = aVar.f33885b;
                    int i24 = aVar.f33887d;
                    if (i23 < i24) {
                        z12 = aVar2.f33885b == i23 && aVar2.f33887d == i24 - i23;
                        z11 = false;
                    } else if (aVar2.f33885b == i24 + 1 && aVar2.f33887d == i23 - i24) {
                        z12 = true;
                        z11 = true;
                    } else {
                        z11 = true;
                        z12 = false;
                    }
                    int i25 = aVar2.f33885b;
                    if (i24 < i25) {
                        aVar2.f33885b = i25 - 1;
                    } else {
                        int i26 = aVar2.f33887d;
                        if (i24 < i25 + i26) {
                            aVar2.f33887d = i26 - 1;
                            aVar.f33884a = 2;
                            aVar.f33887d = 1;
                            if (aVar2.f33887d == 0) {
                                arrayList.remove(i21);
                                aVar2.f33886c = null;
                                c9432a.f33878a.mo30513b(aVar2);
                            }
                        }
                    }
                    int i27 = aVar.f33885b;
                    int i28 = aVar2.f33885b;
                    if (i27 <= i28) {
                        aVar2.f33885b = i28 + 1;
                    } else {
                        int i29 = i28 + aVar2.f33887d;
                        if (i27 < i29) {
                            aVarM13699h3 = c9432a.m13699h(2, i27 + 1, i29 - i27, null);
                            aVar2.f33887d = aVar.f33885b - aVar2.f33885b;
                        }
                        if (z12) {
                            arrayList.set(size, aVar2);
                            arrayList.remove(i21);
                            aVar.f33886c = null;
                            c9432a.f33878a.mo30513b(aVar);
                        } else {
                            if (z11) {
                                if (aVarM13699h3 != null) {
                                    i19 = aVar.f33885b;
                                    if (i19 > aVarM13699h3.f33885b) {
                                        aVar.f33885b = i19 - aVarM13699h3.f33887d;
                                    }
                                    i20 = aVar.f33887d;
                                    if (i20 > aVarM13699h3.f33885b) {
                                        aVar.f33887d = i20 - aVarM13699h3.f33887d;
                                    }
                                }
                                i17 = aVar.f33885b;
                                if (i17 > aVar2.f33885b) {
                                    aVar.f33885b = i17 - aVar2.f33887d;
                                }
                                i18 = aVar.f33887d;
                                if (i18 > aVar2.f33885b) {
                                    aVar.f33887d = i18 - aVar2.f33887d;
                                }
                            } else {
                                if (aVarM13699h3 != null) {
                                    i15 = aVar.f33885b;
                                    if (i15 >= aVarM13699h3.f33885b) {
                                        aVar.f33885b = i15 - aVarM13699h3.f33887d;
                                    }
                                    i16 = aVar.f33887d;
                                    if (i16 >= aVarM13699h3.f33885b) {
                                        aVar.f33887d = i16 - aVarM13699h3.f33887d;
                                    }
                                }
                                i13 = aVar.f33885b;
                                if (i13 >= aVar2.f33885b) {
                                    aVar.f33885b = i13 - aVar2.f33887d;
                                }
                                i14 = aVar.f33887d;
                                if (i14 >= aVar2.f33885b) {
                                    aVar.f33887d = i14 - aVar2.f33887d;
                                }
                            }
                            arrayList.set(size, aVar2);
                            if (aVar.f33885b != aVar.f33887d) {
                                arrayList.set(i21, aVar);
                            } else {
                                arrayList.remove(i21);
                            }
                            if (aVarM13699h3 != null) {
                                arrayList.add(size, aVarM13699h3);
                            }
                        }
                    }
                    aVarM13699h3 = null;
                    if (z12) {
                        arrayList.set(size, aVar2);
                        arrayList.remove(i21);
                        aVar.f33886c = null;
                        c9432a.f33878a.mo30513b(aVar);
                    } else {
                        if (z11) {
                            if (aVarM13699h3 != null) {
                                i19 = aVar.f33885b;
                                if (i19 > aVarM13699h3.f33885b) {
                                    aVar.f33885b = i19 - aVarM13699h3.f33887d;
                                }
                                i20 = aVar.f33887d;
                                if (i20 > aVarM13699h3.f33885b) {
                                    aVar.f33887d = i20 - aVarM13699h3.f33887d;
                                }
                            }
                            i17 = aVar.f33885b;
                            if (i17 > aVar2.f33885b) {
                                aVar.f33885b = i17 - aVar2.f33887d;
                            }
                            i18 = aVar.f33887d;
                            if (i18 > aVar2.f33885b) {
                                aVar.f33887d = i18 - aVar2.f33887d;
                            }
                        } else {
                            if (aVarM13699h3 != null) {
                                i15 = aVar.f33885b;
                                if (i15 >= aVarM13699h3.f33885b) {
                                    aVar.f33885b = i15 - aVarM13699h3.f33887d;
                                }
                                i16 = aVar.f33887d;
                                if (i16 >= aVarM13699h3.f33885b) {
                                    aVar.f33887d = i16 - aVarM13699h3.f33887d;
                                }
                            }
                            i13 = aVar.f33885b;
                            if (i13 >= aVar2.f33885b) {
                                aVar.f33885b = i13 - aVar2.f33887d;
                            }
                            i14 = aVar.f33887d;
                            if (i14 >= aVar2.f33885b) {
                                aVar.f33887d = i14 - aVar2.f33887d;
                            }
                        }
                        arrayList.set(size, aVar2);
                        if (aVar.f33885b != aVar.f33887d) {
                            arrayList.set(i21, aVar);
                        } else {
                            arrayList.remove(i21);
                        }
                        if (aVarM13699h3 != null) {
                            arrayList.add(size, aVarM13699h3);
                        }
                    }
                } else if (i22 == 4) {
                    int i30 = aVar.f33887d;
                    int i31 = aVar2.f33885b;
                    if (i30 < i31) {
                        aVar2.f33885b = i31 - 1;
                    } else {
                        int i32 = aVar2.f33887d;
                        if (i30 < i31 + i32) {
                            aVar2.f33887d = i32 - 1;
                            aVarM13699h = c9432a.m13699h(4, aVar.f33885b, 1, aVar2.f33886c);
                        }
                        i10 = aVar.f33885b;
                        i11 = aVar2.f33885b;
                        if (i10 <= i11) {
                            aVar2.f33885b = i11 + 1;
                        } else {
                            i12 = i11 + aVar2.f33887d;
                            if (i10 < i12) {
                                int i33 = i12 - i10;
                                aVarM13699h2 = c9432a.m13699h(4, i10 + 1, i33, aVar2.f33886c);
                                aVar2.f33887d -= i33;
                            }
                            arrayList.set(i21, aVar);
                            if (aVar2.f33887d > 0) {
                                arrayList.set(size, aVar2);
                            } else {
                                arrayList.remove(size);
                                aVar2.f33886c = null;
                                c9432a.f33878a.mo30513b(aVar2);
                            }
                            if (aVarM13699h != null) {
                                arrayList.add(size, aVarM13699h);
                            }
                            if (aVarM13699h2 != null) {
                                arrayList.add(size, aVarM13699h2);
                            }
                        }
                        aVarM13699h2 = null;
                        arrayList.set(i21, aVar);
                        if (aVar2.f33887d > 0) {
                            arrayList.set(size, aVar2);
                        } else {
                            arrayList.remove(size);
                            aVar2.f33886c = null;
                            c9432a.f33878a.mo30513b(aVar2);
                        }
                        if (aVarM13699h != null) {
                            arrayList.add(size, aVarM13699h);
                        }
                        if (aVarM13699h2 != null) {
                            arrayList.add(size, aVarM13699h2);
                        }
                    }
                    aVarM13699h = null;
                    i10 = aVar.f33885b;
                    i11 = aVar2.f33885b;
                    if (i10 <= i11) {
                        aVar2.f33885b = i11 + 1;
                    } else {
                        i12 = i11 + aVar2.f33887d;
                        if (i10 < i12) {
                            int i34 = i12 - i10;
                            aVarM13699h2 = c9432a.m13699h(4, i10 + 1, i34, aVar2.f33886c);
                            aVar2.f33887d -= i34;
                        }
                        arrayList.set(i21, aVar);
                        if (aVar2.f33887d > 0) {
                            arrayList.set(size, aVar2);
                        } else {
                            arrayList.remove(size);
                            aVar2.f33886c = null;
                            c9432a.f33878a.mo30513b(aVar2);
                        }
                        if (aVarM13699h != null) {
                            arrayList.add(size, aVarM13699h);
                        }
                        if (aVarM13699h2 != null) {
                            arrayList.add(size, aVarM13699h2);
                        }
                    }
                    aVarM13699h2 = null;
                    arrayList.set(i21, aVar);
                    if (aVar2.f33887d > 0) {
                        arrayList.set(size, aVar2);
                    } else {
                        arrayList.remove(size);
                        aVar2.f33886c = null;
                        c9432a.f33878a.mo30513b(aVar2);
                    }
                    if (aVarM13699h != null) {
                        arrayList.add(size, aVarM13699h);
                    }
                    if (aVarM13699h2 != null) {
                        arrayList.add(size, aVarM13699h2);
                    }
                }
            } else {
                int i35 = aVar.f33887d;
                int i36 = aVar2.f33885b;
                int i37 = i35 < i36 ? -1 : 0;
                int i38 = aVar.f33885b;
                if (i38 < i36) {
                    i37++;
                }
                if (i36 <= i38) {
                    aVar.f33885b = i38 + aVar2.f33887d;
                }
                int i39 = aVar2.f33885b;
                if (i39 <= i35) {
                    aVar.f33887d = i35 + aVar2.f33887d;
                }
                aVar2.f33885b = i39 + i37;
                arrayList.set(size, aVar2);
                arrayList.set(i21, aVar);
            }
        }
        int size2 = arrayList.size();
        int i40 = 0;
        while (i40 < size2) {
            a aVarM13699h4 = arrayList.get(i40);
            int i41 = aVarM13699h4.f33884a;
            if (i41 != 1) {
                C9381C c9381c = this.f33881d;
                if (i41 == 2) {
                    int i42 = aVarM13699h4.f33885b;
                    int i43 = aVarM13699h4.f33887d + i42;
                    int i44 = i42;
                    int i45 = 0;
                    byte b12 = -1;
                    while (i44 < i43) {
                        if (c9381c.m13299b(i44) != null || m13692a(i44)) {
                            if (b12 == 0) {
                                m13695d(m13699h(2, i42, i45, null));
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            b11 = 1;
                        } else {
                            if (b12 == 1) {
                                m13700i(m13699h(2, i42, i45, null));
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            b11 = 0;
                        }
                        if (z10) {
                            i44 -= i45;
                            i43 -= i45;
                            i45 = 1;
                        } else {
                            i45++;
                        }
                        i44++;
                        b12 = b11;
                    }
                    if (i45 != aVarM13699h4.f33887d) {
                        aVarM13699h4.f33886c = null;
                        this.f33878a.mo30513b(aVarM13699h4);
                        aVarM13699h4 = m13699h(2, i42, i45, null);
                    }
                    if (b12 == 0) {
                        m13695d(aVarM13699h4);
                    } else {
                        m13700i(aVarM13699h4);
                    }
                } else if (i41 == 4) {
                    int i46 = aVarM13699h4.f33885b;
                    int i47 = aVarM13699h4.f33887d + i46;
                    int i48 = i46;
                    int i49 = 0;
                    while (i46 < i47) {
                        if (c9381c.m13299b(i46) != null || m13692a(i46)) {
                            if (b10 == 0) {
                                m13695d(m13699h(4, i48, i49, aVarM13699h4.f33886c));
                                i48 = i46;
                                i49 = 0;
                            }
                            b10 = 1;
                        } else {
                            if (b10 == 1) {
                                m13700i(m13699h(4, i48, i49, aVarM13699h4.f33886c));
                                i48 = i46;
                                i49 = 0;
                            }
                            b10 = 0;
                        }
                        i49++;
                        i46++;
                    }
                    if (i49 != aVarM13699h4.f33887d) {
                        Object obj = aVarM13699h4.f33886c;
                        aVarM13699h4.f33886c = null;
                        this.f33878a.mo30513b(aVarM13699h4);
                        aVarM13699h4 = m13699h(4, i48, i49, obj);
                    }
                    if (b10 == 0) {
                        m13695d(aVarM13699h4);
                    } else {
                        m13700i(aVarM13699h4);
                    }
                } else if (i41 == 8) {
                    m13700i(aVarM13699h4);
                }
            } else {
                m13700i(aVarM13699h4);
            }
            i40++;
            b10 = -1;
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: k */
    public final void m13702k(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) arrayList.get(i10);
            aVar.f33886c = null;
            this.f33878a.mo30513b(aVar);
        }
        arrayList.clear();
    }

    /* JADX INFO: renamed from: l */
    public final int m13703l(int i10, int i11) {
        int i12;
        int i13;
        ArrayList<a> arrayList = this.f33880c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            a aVar = arrayList.get(size);
            int i14 = aVar.f33884a;
            if (i14 == 8) {
                int i15 = aVar.f33885b;
                int i16 = aVar.f33887d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            aVar.f33885b = i15 + 1;
                            aVar.f33887d = i16 + 1;
                        } else if (i11 == 2) {
                            aVar.f33885b = i15 - 1;
                            aVar.f33887d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        aVar.f33887d = i16 + 1;
                    } else if (i11 == 2) {
                        aVar.f33887d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        aVar.f33885b = i15 + 1;
                    } else if (i11 == 2) {
                        aVar.f33885b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = aVar.f33885b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= aVar.f33887d;
                    } else if (i14 == 2) {
                        i10 += aVar.f33887d;
                    }
                } else if (i11 == 1) {
                    aVar.f33885b = i17 + 1;
                } else if (i11 == 2) {
                    aVar.f33885b = i17 - 1;
                }
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            a aVar2 = arrayList.get(size2);
            if (aVar2.f33884a == 8) {
                int i18 = aVar2.f33887d;
                if (i18 == aVar2.f33885b || i18 < 0) {
                    arrayList.remove(size2);
                    aVar2.f33886c = null;
                    this.f33878a.mo30513b(aVar2);
                }
            } else if (aVar2.f33887d <= 0) {
                arrayList.remove(size2);
                aVar2.f33886c = null;
                this.f33878a.mo30513b(aVar2);
            }
        }
        return i10;
    }
}
