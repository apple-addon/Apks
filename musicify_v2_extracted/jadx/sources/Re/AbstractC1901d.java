package Re;

import com.google.android.gms.internal.measurement.C4638l1;
import com.google.android.gms.internal.measurement.C4652n1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1901d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f17792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f17793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f17794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Long f17795f;

    public AbstractC1901d(String str, int i10) {
        this.f17790a = str;
        this.f17791b = i10;
    }

    public static Boolean b(long j10, C4638l1 c4638l1) {
        try {
            return e(new BigDecimal(j10), c4638l1, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static Boolean c(Boolean bool, boolean z10) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Boolean d(String str, C4652n1 c4652n1, C1947m0 c1947m0) {
        List<String> listX;
        C5538m.h(c4652n1);
        if (str != null && c4652n1.B() && c4652n1.u() != C4652n1.b.UNKNOWN_MATCH_TYPE) {
            C4652n1.b bVarU = c4652n1.u();
            C4652n1.b bVar = C4652n1.b.IN_LIST;
            if (bVarU != bVar ? c4652n1.A() : c4652n1.t() != 0) {
                C4652n1.b bVarU2 = c4652n1.u();
                boolean zY = c4652n1.y();
                String strW = (zY || bVarU2 == C4652n1.b.REGEXP || bVarU2 == bVar) ? c4652n1.w() : c4652n1.w().toUpperCase(Locale.ENGLISH);
                if (c4652n1.t() == 0) {
                    listX = null;
                } else {
                    listX = c4652n1.x();
                    if (!zY) {
                        ArrayList arrayList = new ArrayList(listX.size());
                        Iterator<String> it = listX.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
                        }
                        listX = Collections.unmodifiableList(arrayList);
                    }
                }
                C4652n1.b bVar2 = C4652n1.b.REGEXP;
                String str2 = bVarU2 == bVar2 ? strW : null;
                if (bVarU2 != C4652n1.b.IN_LIST ? strW != null : listX != null && !listX.isEmpty()) {
                    if (!zY && bVarU2 != bVar2) {
                        str = str.toUpperCase(Locale.ENGLISH);
                    }
                    switch (v4.f18168a[bVarU2.ordinal()]) {
                        case 1:
                            if (str2 != null) {
                                try {
                                    return Boolean.valueOf(Pattern.compile(str2, zY ? 0 : 66).matcher(str).matches());
                                } catch (PatternSyntaxException unused) {
                                    c1947m0.f17994j.a(str2, "Invalid regular expression in REGEXP audience filter. expression");
                                }
                            }
                            break;
                        case 2:
                            return Boolean.valueOf(str.startsWith(strW));
                        case 3:
                            return Boolean.valueOf(str.endsWith(strW));
                        case 4:
                            return Boolean.valueOf(str.contains(strW));
                        case 5:
                            return Boolean.valueOf(str.equals(strW));
                        case 6:
                            if (listX != null) {
                                return Boolean.valueOf(listX.contains(str));
                            }
                            break;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Code duplicated, block: B:74:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x010d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0113  */
    public static Boolean e(BigDecimal bigDecimal, C4638l1 c4638l1, double d10) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        int i10;
        boolean z10;
        C5538m.h(c4638l1);
        if (c4638l1.z() && c4638l1.t() != C4638l1.b.UNKNOWN_COMPARISON_TYPE) {
            C4638l1.b bVarT = c4638l1.t();
            C4638l1.b bVar = C4638l1.b.BETWEEN;
            if (bVarT != bVar ? c4638l1.A() : c4638l1.D() && c4638l1.C()) {
                C4638l1.b bVarT2 = c4638l1.t();
                try {
                    if (c4638l1.t() == bVar) {
                        if (j4.S(c4638l1.x()) && j4.S(c4638l1.w())) {
                            BigDecimal bigDecimal5 = new BigDecimal(c4638l1.x());
                            bigDecimal4 = new BigDecimal(c4638l1.w());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                            if (bVarT2 == bVar ? bigDecimal2 != null : bigDecimal3 != null) {
                                i10 = v4.f18169b[bVarT2.ordinal()];
                                z10 = false;
                                if (i10 != 1) {
                                    if (i10 != 2) {
                                        if (i10 != 3) {
                                            if (i10 == 4 && bigDecimal3 != null) {
                                                if (bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0) {
                                                    z10 = true;
                                                }
                                                return Boolean.valueOf(z10);
                                            }
                                        } else if (bigDecimal2 != null) {
                                            if (d10 == 0.0d) {
                                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                            }
                                            if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d10).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d10).multiply(new BigDecimal(2)))) < 0) {
                                                z10 = true;
                                            }
                                            return Boolean.valueOf(z10);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                                }
                            }
                        }
                    } else if (j4.S(c4638l1.v())) {
                        bigDecimal2 = new BigDecimal(c4638l1.v());
                        bigDecimal3 = null;
                        bigDecimal4 = null;
                        if (bVarT2 == bVar) {
                            i10 = v4.f18169b[bVarT2.ordinal()];
                            z10 = false;
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    if (i10 != 3) {
                                        if (i10 == 4) {
                                            if (bigDecimal.compareTo(bigDecimal3) >= 0) {
                                                z10 = true;
                                            }
                                            return Boolean.valueOf(z10);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d10 == 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                        }
                                        if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d10).multiply(new BigDecimal(2)))) > 0) {
                                            z10 = true;
                                        }
                                        return Boolean.valueOf(z10);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        } else {
                            i10 = v4.f18169b[bVarT2.ordinal()];
                            z10 = false;
                            if (i10 != 1) {
                                if (i10 != 2) {
                                    if (i10 != 3) {
                                        if (i10 == 4) {
                                            if (bigDecimal.compareTo(bigDecimal3) >= 0) {
                                                z10 = true;
                                            }
                                            return Boolean.valueOf(z10);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d10 == 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                        }
                                        if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d10).multiply(new BigDecimal(2)))) > 0) {
                                            z10 = true;
                                        }
                                        return Boolean.valueOf(z10);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    public abstract int a();

    public abstract boolean f();

    public abstract boolean g();
}
