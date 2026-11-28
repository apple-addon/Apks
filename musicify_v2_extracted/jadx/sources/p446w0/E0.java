package p446w0;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.l;
import p425ui.f;
import p466x0.L;
import p466x0.T;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f78086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z3 f78087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f78088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H0 f78089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f78091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f78092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f78093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Long f78094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Long f78095j;

    public E0(f fVar, Z3 z10, T t9, H0 h3, String str, String str2, String str3, String str4) {
        this.f78086a = fVar;
        this.f78087b = z10;
        this.f78088c = t9;
        this.f78089d = h3;
        this.f78090e = str;
        this.f78091f = str2;
        this.f78092g = str3;
        this.f78093h = str4;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0093  */
    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
    /* JADX WARN: Code duplicated, block: B:25:0x009c  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    public final String a(L l, int i10, Locale locale) {
        Long l10;
        long jLongValue;
        if (l == null) {
            String upperCase = this.f78088c.f82560a.toUpperCase(Locale.ROOT);
            l.f(upperCase, "toUpperCase(...)");
            Object[] objArrCopyOf = Arrays.copyOf(new Object[]{upperCase}, 1);
            return String.format(this.f78090e, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        }
        int i11 = l.f82542a;
        f fVar = this.f78086a;
        if (!fVar.g(i11)) {
            Object[] objArrCopyOf2 = Arrays.copyOf(new Object[]{M.a(fVar.f76976a, locale), M.a(fVar.f76977b, locale)}, 2);
            return String.format(this.f78091f, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
        }
        Z3 z10 = this.f78087b;
        z10.getClass();
        long j10 = l.f82545d;
        if (!z10.a(j10)) {
            Object[] objArrCopyOf3 = Arrays.copyOf(new Object[]{this.f78089d.b(Long.valueOf(j10), locale, false)}, 1);
            return String.format(this.f78092g, Arrays.copyOf(objArrCopyOf3, objArrCopyOf3.length));
        }
        if (i10 == 1) {
            Long l11 = this.f78095j;
            if (j10 <= (l11 != null ? l11.longValue() : Long.MAX_VALUE)) {
                if (i10 == 2) {
                    return "";
                }
                l10 = this.f78094i;
                if (l10 != null) {
                    jLongValue = l10.longValue();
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
            l10 = this.f78094i;
            if (l10 != null) {
                jLongValue = l10.longValue();
            } else {
                jLongValue = Long.MIN_VALUE;
            }
            if (j10 >= jLongValue) {
                return "";
            }
        }
        return this.f78093h;
    }
}
