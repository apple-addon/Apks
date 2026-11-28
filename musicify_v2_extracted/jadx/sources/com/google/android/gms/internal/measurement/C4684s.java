package com.google.android.gms.internal.measurement;

import J3.C1334e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4684s implements InterfaceC4671q, Iterable<InterfaceC4671q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53873a;

    public C4684s(String str) {
        if (str == null) {
            throw new IllegalArgumentException("StringValue cannot be null.");
        }
        this.f53873a = str;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q c() {
        return new C4684s(this.f53873a);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Double d() {
        String str = this.f53873a;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final String e() {
        return this.f53873a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4684s) {
            return this.f53873a.equals(((C4684s) obj).f53873a);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Boolean f() {
        return Boolean.valueOf(!this.f53873a.isEmpty());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final Iterator<InterfaceC4671q> g() {
        return new C4705v(this);
    }

    public final int hashCode() {
        return this.f53873a.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC4671q> iterator() {
        return new C4698u(this);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x016d A[PHI: r0
      0x016d: PHI (r0v6 java.lang.String) = (r0v4 java.lang.String), (r0v5 java.lang.String), (r0v7 java.lang.String) binds: [B:106:0x016b, B:102:0x015c, B:98:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.InterfaceC4671q
    public final InterfaceC4671q r(String str, C4646m2 c4646m2, ArrayList arrayList) {
        String str2;
        String str3;
        String str4;
        byte b10;
        byte b11;
        int i10;
        int i11;
        int i12;
        C4646m2 c4646m3;
        if ("charAt".equals(str) || "concat".equals(str) || "hasOwnProperty".equals(str) || "indexOf".equals(str) || "lastIndexOf".equals(str) || "match".equals(str) || "replace".equals(str) || "search".equals(str) || "slice".equals(str) || "split".equals(str) || "substring".equals(str) || "toLowerCase".equals(str) || "toLocaleLowerCase".equals(str) || "toString".equals(str) || "toUpperCase".equals(str) || "toLocaleUpperCase".equals(str)) {
            str2 = "trim";
        } else {
            str2 = "trim";
            if (!str2.equals(str)) {
                throw new IllegalArgumentException(str.concat(" is not a String function"));
            }
        }
        String strE = "undefined";
        String str5 = this.f53873a;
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
                C4735z1.e(1, str3, arrayList);
                InterfaceC4671q interfaceC4671qA = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0));
                if (!"length".equals(interfaceC4671qA.e())) {
                    double dDoubleValue = interfaceC4671qA.d().doubleValue();
                    if (dDoubleValue != Math.floor(dDoubleValue) || (i10 = (int) dDoubleValue) < 0 || i10 >= str5.length()) {
                        return InterfaceC4671q.f53846D;
                    }
                }
                return InterfaceC4671q.f53845C;
            case 1:
                C4735z1.e(0, "toString", arrayList);
                return this;
            case 2:
                C4735z1.e(0, "toLocaleLowerCase", arrayList);
                return new C4684s(str5.toLowerCase());
            case 3:
                C4735z1.m(1, str4, arrayList);
                int iA = !arrayList.isEmpty() ? (int) C4735z1.a(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue()) : 0;
                return (iA < 0 || iA >= str5.length()) ? InterfaceC4671q.f53847E : new C4684s(String.valueOf(str5.charAt(iA)));
            case 4:
                if (!arrayList.isEmpty()) {
                    StringBuilder sb2 = new StringBuilder(str5);
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        sb2.append(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(i13)).e());
                    }
                    return new C4684s(sb2.toString());
                }
                return this;
            case 5:
                C4735z1.e(0, "toLowerCase", arrayList);
                return new C4684s(str5.toLowerCase(Locale.ENGLISH));
            case 6:
                C4735z1.m(1, "search", arrayList);
                Matcher matcher = Pattern.compile(arrayList.isEmpty() ? "undefined" : c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).e()).matcher(str5);
                return matcher.find() ? new C4622j(Double.valueOf(matcher.start())) : new C4622j(Double.valueOf(-1.0d));
            case 7:
                C4735z1.e(0, "toLocaleUpperCase", arrayList);
                return new C4684s(str5.toUpperCase());
            case 8:
                C4735z1.m(2, "lastIndexOf", arrayList);
                String strE2 = arrayList.size() > 0 ? c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).e() : "undefined";
                double dDoubleValue2 = arrayList.size() < 2 ? Double.NaN : c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue();
                return new C4622j(Double.valueOf(str5.lastIndexOf(strE2, (int) (Double.isNaN(dDoubleValue2) ? Double.POSITIVE_INFINITY : C4735z1.a(dDoubleValue2)))));
            case 9:
                C4735z1.e(0, "toUpperCase", arrayList);
                return new C4684s(str5.toUpperCase(Locale.ENGLISH));
            case 10:
                C4735z1.e(0, "toUpperCase", arrayList);
                return new C4684s(str5.trim());
            case 11:
                C4735z1.m(1, "match", arrayList);
                Matcher matcher2 = Pattern.compile(arrayList.size() <= 0 ? "" : c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).e()).matcher(str5);
                return matcher2.find() ? new C4601g(new C4684s(matcher2.group())) : InterfaceC4671q.w;
            case 12:
                C4735z1.m(2, "slice", arrayList);
                double dA = C4735z1.a(!arrayList.isEmpty() ? c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue() : 0.0d);
                int iMax = (int) (dA < 0.0d ? Math.max(((double) str5.length()) + dA, 0.0d) : Math.min(dA, str5.length()));
                double dA2 = C4735z1.a(arrayList.size() > 1 ? c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue() : str5.length());
                return new C4684s(str5.substring(iMax, Math.max(0, ((int) (dA2 < 0.0d ? Math.max(((double) str5.length()) + dA2, 0.0d) : Math.min(dA2, str5.length()))) - iMax) + iMax));
            case 13:
                C4735z1.m(2, "split", arrayList);
                if (str5.length() == 0) {
                    return new C4601g(this);
                }
                ArrayList arrayList2 = new ArrayList();
                if (arrayList.isEmpty()) {
                    arrayList2.add(this);
                } else {
                    String strE3 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).e();
                    long jI = arrayList.size() > 1 ? ((long) C4735z1.i(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue())) & 4294967295L : 2147483647L;
                    if (jI == 0) {
                        return new C4601g();
                    }
                    String[] strArrSplit = str5.split(Pattern.quote(strE3), ((int) jI) + 1);
                    int length = strArrSplit.length;
                    if (!strE3.isEmpty() || strArrSplit.length <= 0) {
                        i11 = 0;
                    } else {
                        boolean zIsEmpty = strArrSplit[0].isEmpty();
                        i11 = zIsEmpty;
                        if (strArrSplit[strArrSplit.length - 1].isEmpty()) {
                            length = strArrSplit.length - 1;
                            i11 = zIsEmpty;
                        }
                    }
                    if (strArrSplit.length > jI) {
                        length--;
                    }
                    while (i11 < length) {
                        arrayList2.add(new C4684s(strArrSplit[i11]));
                        i11++;
                    }
                }
                return new C4601g(arrayList2);
            case 14:
                C4735z1.m(2, "substring", arrayList);
                int iA2 = !arrayList.isEmpty() ? (int) C4735z1.a(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).d().doubleValue()) : 0;
                int iA3 = arrayList.size() > 1 ? (int) C4735z1.a(c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1)).d().doubleValue()) : str5.length();
                int iMin = Math.min(Math.max(iA2, 0), str5.length());
                int iMin2 = Math.min(Math.max(iA3, 0), str5.length());
                return new C4684s(str5.substring(Math.min(iMin, iMin2), Math.max(iMin, iMin2)));
            case 15:
                C4735z1.m(2, "replace", arrayList);
                InterfaceC4671q interfaceC4671qA2 = InterfaceC4671q.f53848v;
                if (!arrayList.isEmpty()) {
                    strE = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(0)).e();
                    if (arrayList.size() > 1) {
                        interfaceC4671qA2 = c4646m2.f53817b.a(c4646m2, (InterfaceC4671q) arrayList.get(1));
                    }
                }
                String str6 = strE;
                int iIndexOf = str5.indexOf(str6);
                if (iIndexOf >= 0) {
                    if (interfaceC4671qA2 instanceof AbstractC4643m) {
                        i12 = 0;
                        interfaceC4671qA2 = ((AbstractC4643m) interfaceC4671qA2).a(c4646m2, Arrays.asList(new C4684s(str6), new C4622j(Double.valueOf(iIndexOf)), this));
                    } else {
                        i12 = 0;
                    }
                    return new C4684s(C1334e.a(str5.substring(i12, iIndexOf), interfaceC4671qA2.e(), str5.substring(str6.length() + iIndexOf)));
                }
                return this;
            case 16:
                C4735z1.m(2, "indexOf", arrayList);
                if (arrayList.size() <= 0) {
                    c4646m3 = c4646m2;
                } else {
                    c4646m3 = c4646m2;
                    strE = c4646m3.f53817b.a(c4646m3, (InterfaceC4671q) arrayList.get(0)).e();
                }
                return new C4622j(Double.valueOf(str5.indexOf(strE, (int) C4735z1.a(arrayList.size() < 2 ? 0.0d : c4646m3.f53817b.a(c4646m3, (InterfaceC4671q) arrayList.get(1)).d().doubleValue()))));
            default:
                throw new IllegalArgumentException("Command not supported");
        }
    }

    public final String toString() {
        return J3.B.a(new StringBuilder("\""), this.f53873a, "\"");
    }
}
