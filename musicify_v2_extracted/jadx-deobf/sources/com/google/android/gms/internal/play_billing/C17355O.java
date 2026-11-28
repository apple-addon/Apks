package com.google.android.gms.internal.play_billing;

import java.util.Arrays;
import java.util.Objects;
import p067D1.C0748c;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17355O extends AbstractC17323G {

    /* JADX INFO: renamed from: g */
    public static final C17355O f55431g = new C17355O(0, null, new Object[0]);

    /* JADX INFO: renamed from: d */
    public final transient Object f55432d;

    /* JADX INFO: renamed from: e */
    public final transient Object[] f55433e;

    /* JADX INFO: renamed from: f */
    public final transient int f55434f;

    public C17355O(int i10, Object obj, Object[] objArr) {
        this.f55432d = obj;
        this.f55433e = objArr;
        this.f55434f = i10;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x019c  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX INFO: renamed from: a */
    public static C17355O m21870a(int i10, Object[] objArr, C17319F c17319f) {
        int i11;
        boolean z10;
        char c10;
        ?? r10;
        char c11;
        short[] sArr;
        int i12;
        boolean z11;
        ?? r17;
        boolean z12;
        ?? r11;
        Object[] objArr2;
        C17315E c17315e;
        boolean z13;
        int i13 = i10;
        Object[] objArrCopyOf = objArr;
        if (i13 == 0) {
            return f55431g;
        }
        int i14 = 1;
        C17315E c17315e2 = null;
        ?? r12 = 0;
        C17315E c17315e3 = null;
        C17315E c17315e4 = null;
        boolean z14 = false;
        if (i13 == 1) {
            Objects.requireNonNull(objArrCopyOf[0]);
            Objects.requireNonNull(objArrCopyOf[1]);
            return new C17355O(1, null, objArrCopyOf);
        }
        C17487r.m22147b(i13, objArrCopyOf.length >> 1);
        int iM21820s = AbstractC17327H.m21820s(i13);
        char c12 = 2;
        if (i13 != 1) {
            int i15 = iM21820s - 1;
            if (iM21820s <= 128) {
                byte[] bArr = new byte[iM21820s];
                Arrays.fill(bArr, (byte) -1);
                int i16 = 0;
                int i17 = 0;
                while (i16 < i13) {
                    int i18 = i17 + i17;
                    int i19 = i16 + i16;
                    Object obj = objArrCopyOf[i19];
                    Objects.requireNonNull(obj);
                    Object obj2 = objArrCopyOf[i19 ^ i14];
                    Objects.requireNonNull(obj2);
                    int iM1384y = C0748c.m1384y(obj.hashCode());
                    while (true) {
                        int i20 = iM1384y & i15;
                        i12 = i14;
                        z11 = z14;
                        int i21 = bArr[i20] & 255;
                        if (i21 == 255) {
                            bArr[i20] = (byte) i18;
                            if (i17 < i16) {
                                objArrCopyOf[i18] = obj;
                                objArrCopyOf[i18 ^ 1] = obj2;
                            }
                            i17++;
                            break;
                        }
                        if (obj.equals(objArrCopyOf[i21 == true ? 1 : 0])) {
                            int i22 = ~i21;
                            Object obj3 = objArrCopyOf[i22 == true ? 1 : 0];
                            Objects.requireNonNull(obj3);
                            c17315e3 = new C17315E(obj, obj2, obj3);
                            objArrCopyOf[i22 == true ? 1 : 0] = obj2;
                            break;
                        }
                        iM1384y = i20 + 1;
                        i14 = i12;
                        z14 = z11;
                    }
                    i16++;
                    i14 = i12;
                    z14 = z11;
                }
                i11 = i14;
                z10 = z14;
                if (i17 == i13) {
                    r12 = bArr;
                    z13 = z10;
                } else {
                    sArr = new Object[3];
                    sArr[z10 ? 1 : 0] = bArr;
                    sArr[i11] = Integer.valueOf(i17);
                    sArr[2] = c17315e3;
                    r12 = sArr;
                    z13 = z10;
                }
            } else {
                i11 = 1;
                z10 = false;
                if (iM21820s <= 32768) {
                    sArr = new short[iM21820s];
                    Arrays.fill(sArr, (short) -1);
                    int i23 = 0;
                    for (int i24 = 0; i24 < i13; i24++) {
                        int i25 = i23 + i23;
                        int i26 = i24 + i24;
                        Object obj4 = objArrCopyOf[i26];
                        Objects.requireNonNull(obj4);
                        Object obj5 = objArrCopyOf[i26 ^ 1];
                        Objects.requireNonNull(obj5);
                        int iM1384y2 = C0748c.m1384y(obj4.hashCode());
                        while (true) {
                            int i27 = iM1384y2 & i15;
                            char c13 = (char) sArr[i27];
                            if (c13 == 65535) {
                                sArr[i27] = (short) i25;
                                if (i23 < i24) {
                                    objArrCopyOf[i25] = obj4;
                                    objArrCopyOf[i25 ^ 1] = obj5;
                                }
                                i23++;
                                break;
                            }
                            if (obj4.equals(objArrCopyOf[c13])) {
                                int i28 = c13 ^ 1;
                                Object obj6 = objArrCopyOf[i28 == true ? 1 : 0];
                                Objects.requireNonNull(obj6);
                                C17315E c17315e5 = new C17315E(obj4, obj5, obj6);
                                objArrCopyOf[i28 == true ? 1 : 0] = obj5;
                                c17315e4 = c17315e5;
                                break;
                            }
                            iM1384y2 = i27 + 1;
                        }
                    }
                    if (i23 == i13) {
                        r12 = sArr;
                        z13 = z10;
                    } else {
                        r12 = new Object[]{sArr, Integer.valueOf(i23), c17315e4};
                        z13 = z10;
                    }
                } else {
                    int[] iArr = new int[iM21820s];
                    Arrays.fill(iArr, -1);
                    int i29 = 0;
                    int i30 = 0;
                    while (i29 < i13) {
                        int i31 = i30 + i30;
                        int i32 = i29 + i29;
                        Object obj7 = objArrCopyOf[i32];
                        Objects.requireNonNull(obj7);
                        Object obj8 = objArrCopyOf[i32 ^ 1];
                        Objects.requireNonNull(obj8);
                        int iM1384y3 = C0748c.m1384y(obj7.hashCode());
                        while (true) {
                            int i33 = iM1384y3 & i15;
                            int i34 = iArr[i33];
                            if (i34 == -1) {
                                iArr[i33] = i31;
                                if (i30 < i29) {
                                    objArrCopyOf[i31] = obj7;
                                    objArrCopyOf[i31 ^ 1] = obj8;
                                }
                                i30++;
                                c11 = c12;
                                break;
                            }
                            c11 = c12;
                            if (obj7.equals(objArrCopyOf[i34])) {
                                int i35 = i34 ^ 1;
                                Object obj9 = objArrCopyOf[i35];
                                Objects.requireNonNull(obj9);
                                C17315E c17315e6 = new C17315E(obj7, obj8, obj9);
                                objArrCopyOf[i35] = obj8;
                                c17315e2 = c17315e6;
                                break;
                            }
                            iM1384y3 = i33 + 1;
                            c12 = c11;
                        }
                        i29++;
                        c12 = c11;
                    }
                    c10 = c12;
                    if (i30 == i13) {
                        r10 = iArr;
                        r17 = z10;
                    } else {
                        Object[] objArr3 = new Object[3];
                        objArr3[0] = iArr;
                        objArr3[1] = Integer.valueOf(i30);
                        objArr3[c10] = c17315e2;
                        r10 = objArr3;
                        r17 = z10;
                    }
                }
            }
            z12 = r10 instanceof Object[];
            r11 = r10;
            if (z12) {
                objArr2 = (Object[]) r10;
                c17315e = (C17315E) objArr2[c10];
                if (c17319f != null) {
                    throw c17315e.m21808a();
                }
                c17319f.f55395c = c17315e;
                Object obj10 = objArr2[r17];
                int iIntValue = ((Integer) objArr2[i11]).intValue();
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue + iIntValue);
                r11 = obj10;
                i13 = iIntValue;
            }
            return new C17355O(i13, r11, objArrCopyOf);
        }
        Objects.requireNonNull(objArrCopyOf[0]);
        Objects.requireNonNull(objArrCopyOf[1]);
        i13 = 1;
        i11 = 1;
        z13 = false;
        c10 = 2;
        r10 = r12;
        r17 = z13;
        z12 = r10 instanceof Object[];
        r11 = r10;
        if (z12) {
            objArr2 = (Object[]) r10;
            c17315e = (C17315E) objArr2[c10];
            if (c17319f != null) {
                throw c17315e.m21808a();
            }
            c17319f.f55395c = c17315e;
            Object obj11 = objArr2[r17];
            int iIntValue2 = ((Integer) objArr2[i11]).intValue();
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, iIntValue2 + iIntValue2);
            r11 = obj11;
            i13 = iIntValue2;
        }
        return new C17355O(i13, r11, objArrCopyOf);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003  */
    @Override // com.google.android.gms.internal.play_billing.AbstractC17323G, java.util.Map
    public final Object get(Object obj) {
        Object obj2;
        if (obj == null) {
            obj2 = null;
        } else {
            int i10 = this.f55434f;
            Object[] objArr = this.f55433e;
            if (i10 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    obj2 = objArr[1];
                    Objects.requireNonNull(obj2);
                } else {
                    obj2 = null;
                }
            } else {
                Object obj4 = this.f55432d;
                if (obj4 == null) {
                    obj2 = null;
                } else if (obj4 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj4;
                    int length = bArr.length - 1;
                    int iM1384y = C0748c.m1384y(obj.hashCode());
                    while (true) {
                        int i11 = iM1384y & length;
                        int i12 = bArr[i11] & 255;
                        if (i12 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i12])) {
                            obj2 = objArr[i12 ^ 1];
                        } else {
                            iM1384y = i11 + 1;
                        }
                    }
                    obj2 = null;
                } else if (obj4 instanceof short[]) {
                    short[] sArr = (short[]) obj4;
                    int length2 = sArr.length - 1;
                    int iM1384y2 = C0748c.m1384y(obj.hashCode());
                    while (true) {
                        int i13 = iM1384y2 & length2;
                        char c10 = (char) sArr[i13];
                        if (c10 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[c10])) {
                            obj2 = objArr[c10 ^ 1];
                        } else {
                            iM1384y2 = i13 + 1;
                        }
                    }
                    obj2 = null;
                } else {
                    int[] iArr = (int[]) obj4;
                    int length3 = iArr.length - 1;
                    int iM1384y3 = C0748c.m1384y(obj.hashCode());
                    while (true) {
                        int i14 = iM1384y3 & length3;
                        int i15 = iArr[i14];
                        if (i15 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i15])) {
                            obj2 = objArr[i15 ^ 1];
                        } else {
                            iM1384y3 = i14 + 1;
                        }
                    }
                    obj2 = null;
                }
            }
        }
        if (obj2 == null) {
            return null;
        }
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f55434f;
    }
}
