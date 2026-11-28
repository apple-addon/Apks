package p371Re;

import com.google.android.gms.internal.measurement.C17196l1;
import com.google.android.gms.internal.measurement.C17210n1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import ne.C20856m;

/* JADX INFO: renamed from: Re.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5260d {

    /* JADX INFO: renamed from: a */
    public final String f18021a;

    /* JADX INFO: renamed from: b */
    public final int f18022b;

    /* JADX INFO: renamed from: c */
    public Boolean f18023c;

    /* JADX INFO: renamed from: d */
    public Boolean f18024d;

    /* JADX INFO: renamed from: e */
    public Long f18025e;

    /* JADX INFO: renamed from: f */
    public Long f18026f;

    public AbstractC5260d(String str, int i10) {
        this.f18021a = str;
        this.f18022b = i10;
    }

    /* JADX INFO: renamed from: b */
    public static Boolean m7714b(long j10, C17196l1 c17196l1) {
        try {
            return m7717e(new BigDecimal(j10), c17196l1, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static Boolean m7715c(Boolean bool, boolean z10) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: d */
    public static Boolean m7716d(String str, C17210n1 c17210n1, C5315m0 c5315m0) {
        List<String> listM21618x;
        C20856m.m27427h(c17210n1);
        if (str != null && c17210n1.m21614B() && c17210n1.m21616u() != C17210n1.b.UNKNOWN_MATCH_TYPE) {
            C17210n1.b bVarM21616u = c17210n1.m21616u();
            C17210n1.b bVar = C17210n1.b.IN_LIST;
            if (bVarM21616u != bVar ? c17210n1.m21613A() : c17210n1.m21615t() != 0) {
                C17210n1.b bVarM21616u2 = c17210n1.m21616u();
                boolean zM21619y = c17210n1.m21619y();
                String strM21617w = (zM21619y || bVarM21616u2 == C17210n1.b.REGEXP || bVarM21616u2 == bVar) ? c17210n1.m21617w() : c17210n1.m21617w().toUpperCase(Locale.ENGLISH);
                if (c17210n1.m21615t() == 0) {
                    listM21618x = null;
                } else {
                    listM21618x = c17210n1.m21618x();
                    if (!zM21619y) {
                        ArrayList arrayList = new ArrayList(listM21618x.size());
                        Iterator<String> it = listM21618x.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().toUpperCase(Locale.ENGLISH));
                        }
                        listM21618x = Collections.unmodifiableList(arrayList);
                    }
                }
                C17210n1.b bVar2 = C17210n1.b.REGEXP;
                String str2 = bVarM21616u2 == bVar2 ? strM21617w : null;
                if (bVarM21616u2 != C17210n1.b.IN_LIST ? strM21617w != null : listM21618x != null && !listM21618x.isEmpty()) {
                    if (!zM21619y && bVarM21616u2 != bVar2) {
                        str = str.toUpperCase(Locale.ENGLISH);
                    }
                    switch (C5373v4.f18403a[bVarM21616u2.ordinal()]) {
                        case 1:
                            if (str2 != null) {
                                try {
                                    return Boolean.valueOf(Pattern.compile(str2, zM21619y ? 0 : 66).matcher(str).matches());
                                } catch (PatternSyntaxException unused) {
                                    c5315m0.f18227j.m7867a(str2, "Invalid regular expression in REGEXP audience filter. expression");
                                }
                            }
                            break;
                        case 2:
                            return Boolean.valueOf(str.startsWith(strM21617w));
                        case 3:
                            return Boolean.valueOf(str.endsWith(strM21617w));
                        case 4:
                            return Boolean.valueOf(str.contains(strM21617w));
                        case 5:
                            return Boolean.valueOf(str.equals(strM21617w));
                        case 6:
                            if (listM21618x != null) {
                                return Boolean.valueOf(listM21618x.contains(str));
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
    /* JADX INFO: renamed from: e */
    public static Boolean m7717e(BigDecimal bigDecimal, C17196l1 c17196l1, double d10) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        int i10;
        boolean z10;
        C20856m.m27427h(c17196l1);
        if (c17196l1.m21583z() && c17196l1.m21578t() != C17196l1.b.UNKNOWN_COMPARISON_TYPE) {
            C17196l1.b bVarM21578t = c17196l1.m21578t();
            C17196l1.b bVar = C17196l1.b.BETWEEN;
            if (bVarM21578t != bVar ? c17196l1.m21574A() : c17196l1.m21577D() && c17196l1.m21576C()) {
                C17196l1.b bVarM21578t2 = c17196l1.m21578t();
                try {
                    if (c17196l1.m21578t() == bVar) {
                        if (C5301j4.m7763S(c17196l1.m21581x()) && C5301j4.m7763S(c17196l1.m21580w())) {
                            BigDecimal bigDecimal5 = new BigDecimal(c17196l1.m21581x());
                            bigDecimal4 = new BigDecimal(c17196l1.m21580w());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                            if (bVarM21578t2 == bVar ? bigDecimal2 != null : bigDecimal3 != null) {
                                i10 = C5373v4.f18404b[bVarM21578t2.ordinal()];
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
                    } else if (C5301j4.m7763S(c17196l1.m21579v())) {
                        bigDecimal2 = new BigDecimal(c17196l1.m21579v());
                        bigDecimal3 = null;
                        bigDecimal4 = null;
                        if (bVarM21578t2 == bVar) {
                            i10 = C5373v4.f18404b[bVarM21578t2.ordinal()];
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
                            i10 = C5373v4.f18404b[bVarM21578t2.ordinal()];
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

    /* JADX INFO: renamed from: a */
    public abstract int mo7648a();

    /* JADX INFO: renamed from: f */
    public abstract boolean mo7649f();

    /* JADX INFO: renamed from: g */
    public abstract boolean mo7650g();
}
