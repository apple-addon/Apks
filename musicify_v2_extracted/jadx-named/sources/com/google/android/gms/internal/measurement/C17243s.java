package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p195J3.C2446B;
import p195J3.C2495e;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17243s implements InterfaceC17229q, Iterable<InterfaceC17229q> {

    /* JADX INFO: renamed from: a */
    public final String f55318a;

    public C17243s(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f55318a = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: c */
    public final InterfaceC17229q mo21454c() {
        return new C17243s(this.f55318a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: d */
    public final Double mo21455d() {
        String str = this.f55318a;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: e */
    public final String mo21456e() {
        return this.f55318a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17243s) {
            return this.f55318a.equals(((C17243s) obj).f55318a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: f */
    public final Boolean mo21457f() {
        return Boolean.valueOf(!this.f55318a.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: g */
    public final Iterator<InterfaceC17229q> mo21458g() {
        return new C17264v(this);
    }

    public final int hashCode() {
        return this.f55318a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC17229q> iterator() {
        return new C17257u(this);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x016d A[PHI: r0
      0x016d: PHI (r0v6 java.lang.String) = (r0v4 java.lang.String), (r0v5 java.lang.String), (r0v7 java.lang.String) binds: [B:106:0x016b, B:102:0x015c, B:98:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC17229q
    /* JADX INFO: renamed from: r */
    public final InterfaceC17229q mo21461r(String str, C17204m2 c17204m2, ArrayList arrayList) {
        String str2;
        String str3;
        String str4;
        byte b10;
        byte b11;
        int i10;
        int i11;
        int i12;
        C17204m2 c17204m3;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "trim";
        } else {
            str2 = "trim";
            if (!str2.equals(str)) {
                throw new IllegalArgumentException(str.concat(" is not a String function"));
            }
        }
        String strMo21456e = "undefined";
        String str5 = this.f55318a;
        switch (str.hashCode()) {
            case -1789698943:
                str3 = r0;
                str4 = "charAt";
                b10 = str.equals(str3) ? (byte) 0 : (byte) -1;
                break;
            case -1776922004:
                str4 = "charAt";
                if (str.equals("toString")) {
                    str3 = r0;
                    b10 = 1;
                } else {
                    b10 = -1;
                    str3 = r0;
                }
                break;
            case -1464939364:
                str4 = "charAt";
                if (str.equals("toLocaleLowerCase")) {
                    str3 = r0;
                    b10 = 2;
                } else {
                    b10 = -1;
                    str3 = r0;
                }
                break;
            case -1361633751:
                str4 = "charAt";
                if (str.equals(str4)) {
                    str3 = r0;
                    b10 = 3;
                } else {
                    b10 = -1;
                    str3 = r0;
                }
                break;
            case -1354795244:
                if (str.equals("concat")) {
                    b11 = 4;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -1137582698:
                if (str.equals("toLowerCase")) {
                    b11 = 5;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -906336856:
                if (str.equals("search")) {
                    b11 = 6;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -726908483:
                if (str.equals("toLocaleUpperCase")) {
                    b11 = 7;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -467511597:
                if (str.equals("lastIndexOf")) {
                    b11 = 8;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case -399551817:
                if (str.equals("toUpperCase")) {
                    b11 = 9;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 3568674:
                if (str.equals(str2)) {
                    b11 = 10;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 103668165:
                if (str.equals("match")) {
                    b11 = 11;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 109526418:
                if (str.equals("slice")) {
                    b11 = 12;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 109648666:
                if (str.equals("split")) {
                    b11 = 13;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 530542161:
                if (str.equals("substring")) {
                    b11 = 14;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 1094496948:
                if (str.equals("replace")) {
                    b11 = 15;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            case 1943291465:
                if (str.equals("indexOf")) {
                    b11 = 16;
                    b10 = b11;
                } else {
                    b10 = -1;
                }
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
            default:
                b10 = -1;
                str3 = "hasOwnProperty";
                str4 = "charAt";
                break;
        }
        switch (b10) {
            case 0:
                C17294z1.m21759e(1, str3, arrayList);
                InterfaceC17229q interfaceC17229qM20744a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0));
                if (!"length".equals(interfaceC17229qM20744a.mo21456e())) {
                    double dDoubleValue = interfaceC17229qM20744a.mo21455d().doubleValue();
                    if (dDoubleValue != Math.floor(dDoubleValue) || (i10 = (int) dDoubleValue) < 0 || i10 >= str5.length()) {
                        return InterfaceC17229q.f55290D;
                    }
                }
                return InterfaceC17229q.f55289C;
            case 1:
                C17294z1.m21759e(0, "toString", arrayList);
                return this;
            case 2:
                C17294z1.m21759e(0, "toLocaleLowerCase", arrayList);
                return new C17243s(str5.toLowerCase());
            case 3:
                C17294z1.m21767m(1, str4, arrayList);
                int iM21755a = !arrayList.isEmpty() ? (int) C17294z1.m21755a(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue()) : 0;
                return (iM21755a < 0 || iM21755a >= str5.length()) ? InterfaceC17229q.f55291E : new C17243s(String.valueOf(str5.charAt(iM21755a)));
            case 4:
                if (!arrayList.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder(str5);
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        sb2.append(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(i13)).mo21456e());
                    }
                    return new C17243s(sb2.toString());
                }
                return this;
            case 5:
                C17294z1.m21759e(0, "toLowerCase", arrayList);
                return new C17243s(str5.toLowerCase(Locale.ENGLISH));
            case 6:
                C17294z1.m21767m(1, "search", arrayList);
                Matcher matcher = Pattern.compile(arrayList.isEmpty() ? "undefined" : c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21456e()).matcher(str5);
                return matcher.find() ? new C17180j(Double.valueOf(matcher.start())) : new C17180j(Double.valueOf(-1.0d));
            case 7:
                C17294z1.m21759e(0, "toLocaleUpperCase", arrayList);
                return new C17243s(str5.toUpperCase());
            case 8:
                C17294z1.m21767m(2, "lastIndexOf", arrayList);
                String strMo21456e2 = arrayList.size() > 0 ? c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21456e() : "undefined";
                double dDoubleValue2 = arrayList.size() < 2 ? Double.NaN : c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue();
                return new C17180j(Double.valueOf(str5.lastIndexOf(strMo21456e2, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : C17294z1.m21755a(dDoubleValue2)))));
            case 9:
                C17294z1.m21759e(0, "toUpperCase", arrayList);
                return new C17243s(str5.toUpperCase(Locale.ENGLISH));
            case 10:
                C17294z1.m21759e(0, "toUpperCase", arrayList);
                return new C17243s(str5.trim());
            case 11:
                C17294z1.m21767m(1, "match", arrayList);
                Matcher matcher2 = Pattern.compile(arrayList.size() <= 0 ? "" : c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21456e()).matcher(str5);
                return matcher2.find() ? new C17159g(new C17243s(matcher2.group())) : InterfaceC17229q.f55293w;
            case 12:
                C17294z1.m21767m(2, "slice", arrayList);
                double dM21755a = C17294z1.m21755a(!arrayList.isEmpty() ? c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue() : 0.0d);
                int iMax = (int) (dM21755a < 0.0d ? Math.max(((double) str5.length()) + dM21755a, 0.0d) : Math.min(dM21755a, str5.length()));
                double dM21755a2 = C17294z1.m21755a(arrayList.size() > 1 ? c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue() : str5.length());
                return new C17243s(str5.substring(iMax, Math.max(0, ((int) (dM21755a2 < 0.0d ? Math.max(((double) str5.length()) + dM21755a2, 0.0d) : Math.min(dM21755a2, str5.length()))) - iMax) + iMax));
            case 13:
                C17294z1.m21767m(2, "split", arrayList);
                if (str5.length() == 0) {
                    return new C17159g(this);
                }
                ArrayList arrayList2 = new ArrayList();
                if (arrayList.isEmpty()) {
                    arrayList2.add(this);
                } else {
                    String strMo21456e3 = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21456e();
                    long jM21763i = arrayList.size() > 1 ? ((long) C17294z1.m21763i(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue())) & 4294967295L : 2147483647L;
                    if (jM21763i == 0) {
                        return new C17159g();
                    }
                    String[] strArrSplit = str5.split(Pattern.quote(strMo21456e3), ((int) jM21763i) + 1);
                    int length = strArrSplit.length;
                    if (!strMo21456e3.isEmpty() || strArrSplit.length <= 0) {
                        i11 = 0;
                    } else {
                        boolean zIsEmpty = strArrSplit[0].isEmpty();
                        i11 = zIsEmpty;
                        if (strArrSplit[strArrSplit.length - 1].isEmpty()) {
                            length = strArrSplit.length - 1;
                            i11 = zIsEmpty;
                        }
                    }
                    if (strArrSplit.length > jM21763i) {
                        length--;
                    }
                    while (i11 < length) {
                        arrayList2.add(new C17243s(strArrSplit[i11]));
                        i11++;
                    }
                }
                return new C17159g(arrayList2);
            case 14:
                C17294z1.m21767m(2, "substring", arrayList);
                int iM21755a2 = !arrayList.isEmpty() ? (int) C17294z1.m21755a(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21455d().doubleValue()) : 0;
                int iM21755a3 = arrayList.size() > 1 ? (int) C17294z1.m21755a(c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue()) : str5.length();
                int iMin = Math.min(Math.max(iM21755a2, 0), str5.length());
                int iMin2 = Math.min(Math.max(iM21755a3, 0), str5.length());
                return new C17243s(str5.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
            case 15:
                C17294z1.m21767m(2, "replace", arrayList);
                InterfaceC17229q interfaceC17229qMo21220a = InterfaceC17229q.f55292v;
                if (!arrayList.isEmpty()) {
                    strMo21456e = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(0)).mo21456e();
                    if (arrayList.size() > 1) {
                        interfaceC17229qMo21220a = c17204m2.f55261b.m20744a(c17204m2, (InterfaceC17229q) arrayList.get(1));
                    }
                }
                String str6 = strMo21456e;
                int iIndexOf = str5.indexOf(str6);
                if (iIndexOf >= 0) {
                    if (interfaceC17229qMo21220a instanceof AbstractC17201m) {
                        i12 = 0;
                        interfaceC17229qMo21220a = ((AbstractC17201m) interfaceC17229qMo21220a).mo21220a(c17204m2, Arrays.asList(new C17243s(str6), new C17180j(Double.valueOf(iIndexOf)), this));
                    } else {
                        i12 = 0;
                    }
                    return new C17243s(C2495e.m3980a(str5.substring(i12, iIndexOf), interfaceC17229qMo21220a.mo21456e(), str5.substring(str6.length() + iIndexOf)));
                }
                return this;
            case 16:
                C17294z1.m21767m(2, "indexOf", arrayList);
                if (arrayList.size() <= 0) {
                    c17204m3 = c17204m2;
                } else {
                    c17204m3 = c17204m2;
                    strMo21456e = c17204m3.f55261b.m20744a(c17204m3, (InterfaceC17229q) arrayList.get(0)).mo21456e();
                }
                return new C17180j(Double.valueOf(str5.indexOf(strMo21456e, (int) C17294z1.m21755a(arrayList.size() < 2 ? 0.0d : c17204m3.f55261b.m20744a(c17204m3, (InterfaceC17229q) arrayList.get(1)).mo21455d().doubleValue()))));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final String toString() {
        return C2446B.m3847a(new StringBuilder("\""), this.f55318a, "\"");
    }
}
