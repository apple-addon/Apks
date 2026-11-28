package p920w0;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.C19981l;
import p902ui.C23535f;
import p941x0.C24785L;
import p941x0.C24792T;

/* JADX INFO: renamed from: w0.E0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23893E0 {

    /* JADX INFO: renamed from: a */
    public final C23535f f79855a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24042Z3 f79856b;

    /* JADX INFO: renamed from: c */
    public final C24792T f79857c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23914H0 f79858d;

    /* JADX INFO: renamed from: e */
    public final String f79859e;

    /* JADX INFO: renamed from: f */
    public final String f79860f;

    /* JADX INFO: renamed from: g */
    public final String f79861g;

    /* JADX INFO: renamed from: h */
    public final String f79862h;

    /* JADX INFO: renamed from: i */
    public Long f79863i;

    /* JADX INFO: renamed from: j */
    public Long f79864j;

    public C23893E0(C23535f c23535f, InterfaceC24042Z3 interfaceC24042Z3, C24792T c24792t, InterfaceC23914H0 interfaceC23914H0, String str, String str2, String str3, String str4) {
        this.f79855a = c23535f;
        this.f79856b = interfaceC24042Z3;
        this.f79857c = c24792t;
        this.f79858d = interfaceC23914H0;
        this.f79859e = str;
        this.f79860f = str2;
        this.f79861g = str3;
        this.f79862h = str4;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0093  */
    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
    /* JADX WARN: Code duplicated, block: B:25:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public final String m30282a(C24785L c24785l, int i10, Locale locale) {
        Long l;
        long jLongValue;
        if (c24785l == null) {
            String upperCase = this.f79857c.f84405a.toUpperCase(Locale.ROOT);
            C19981l.m26524f(upperCase, "toUpperCase(...)");
            Object[] objArrCopyOf = Arrays.copyOf(new Object[]{upperCase}, 1);
            return String.format(this.f79859e, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        }
        int i11 = c24785l.f84387a;
        C23535f c23535f = this.f79855a;
        if (!c23535f.m29857g(i11)) {
            Object[] objArrCopyOf2 = Arrays.copyOf(new Object[]{C23948M.m30295a(c23535f.f78732a, locale), C23948M.m30295a(c23535f.f78733b, locale)}, 2);
            return String.format(this.f79860f, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
        }
        InterfaceC24042Z3 interfaceC24042Z3 = this.f79856b;
        interfaceC24042Z3.getClass();
        long j10 = c24785l.f84390d;
        if (!interfaceC24042Z3.mo26323a(j10)) {
            Object[] objArrCopyOf3 = Arrays.copyOf(new Object[]{this.f79858d.mo30285b(Long.valueOf(j10), locale, false)}, 1);
            return String.format(this.f79861g, Arrays.copyOf(objArrCopyOf3, objArrCopyOf3.length));
        }
        if (i10 == 1) {
            Long l10 = this.f79864j;
            if (j10 <= (l10 != null ? l10.longValue() : Long.MAX_VALUE)) {
                if (i10 == 2) {
                    return "";
                }
                l = this.f79863i;
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = Long.MIN_VALUE;
                }
                if (j10 >= jLongValue) {
                    return "";
                }
            }
        } else {
            if (i10 == 2) {
                return "";
            }
            l = this.f79863i;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = Long.MIN_VALUE;
            }
            if (j10 >= jLongValue) {
                return "";
            }
        }
        return this.f79862h;
    }
}
