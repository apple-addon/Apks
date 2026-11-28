package p127Fi;

import ai.C8547x;
import ai.C8549z;
import android.text.Spanned;
import android.text.TextPaint;
import androidx.emoji2.text.C8975c;
import com.google.android.exoplayer2.util.Log;
import com.google.android.gms.internal.measurement.C16991I4;
import com.google.android.gms.internal.measurement.InterfaceC17012L4;
import java.text.BreakIterator;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p133G3.C1491f;
import p149Gj.C1710a;
import p359R2.AbstractC4949i;
import p359R2.C4948h;
import p371Re.InterfaceC5193Q;
import p457W.C7326g;
import p649g1.C18623c;

/* JADX INFO: renamed from: Fi.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1443i implements InterfaceC5193Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4470a;

    public /* synthetic */ C1443i(int i10) {
        this.f4470a = i10;
    }

    /* JADX INFO: renamed from: b */
    public static final int m2482b(int i10, C0212c c0212c) {
        int i11 = c0212c.f734c - 1;
        int i12 = 0;
        while (i12 < i11) {
            int iM2560a = C1491f.m2560a(i11, i12, 2, i12);
            Object[] objArr = c0212c.f732a;
            int i13 = ((C7326g) objArr[iM2560a]).f24823a;
            if (i13 != i10) {
                if (i13 < i10) {
                    i12 = iM2560a + 1;
                    if (i10 < ((C7326g) objArr[i12]).f24823a) {
                    }
                } else {
                    i11 = iM2560a - 1;
                }
            }
            return iM2560a;
        }
        return i12;
    }

    /* JADX INFO: renamed from: c */
    public static void m2483c(Object obj, Object obj2) {
        if (obj == null) {
            String strValueOf = String.valueOf(obj2);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 24);
            sb2.append("null key in entry: null=");
            sb2.append(strValueOf);
            throw new NullPointerException(sb2.toString());
        }
        if (obj2 != null) {
            return;
        }
        String strValueOf2 = String.valueOf(obj);
        StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 26);
        sb3.append("null value in entry: ");
        sb3.append(strValueOf2);
        sb3.append("=null");
        throw new NullPointerException(sb3.toString());
    }

    /* JADX INFO: renamed from: d */
    public static void m2484d(int i10, String str) {
        if (i10 >= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(str.length() + 40);
        sb2.append(str);
        sb2.append(" cannot be negative but was: ");
        sb2.append(i10);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC1441g m2485e(InterfaceC1441g first, InterfaceC1441g second) {
        C19981l.m26525g(first, "first");
        C19981l.m26525g(second, "second");
        if (first.isEmpty()) {
            return second;
        }
        return second.isEmpty() ? first : new C1448n(first, second);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m2486f(String str, String str2) {
        char c10;
        int length = str.length();
        if (str == str2) {
            return true;
        }
        if (length == str2.length()) {
            for (int i10 = 0; i10 < length; i10++) {
                char cCharAt = str.charAt(i10);
                char cCharAt2 = str2.charAt(i10);
                if (cCharAt == cCharAt2 || ((c10 = (char) ((cCharAt | ' ') - 97)) < 26 && c10 == ((char) ((cCharAt2 | ' ') - 97)))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.text.BreakIterator] */
    /* JADX WARN: Type inference failed for: r4v2, types: [R2.h, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: g */
    public static final int m2487g(int i10, String str) {
        ?? r10;
        ?? r11;
        int spanEnd;
        C8975c c8975cM2489i = m2489i();
        Integer num = null;
        if (c8975cM2489i != null) {
            C18623c.m24752g("Not initialized yet", c8975cM2489i.m12124c() == 1);
            C18623c.m24751f(str, "charSequence cannot be null");
            ?? r12 = c8975cM2489i.f31281e.f31286b;
            r12.getClass();
            if (i10 < 0 || i10 >= str.length()) {
                r11 = str;
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                AbstractC4949i[] abstractC4949iArr = (AbstractC4949i[]) spanned.getSpans(i10, i10 + 1, AbstractC4949i.class);
                if (abstractC4949iArr.length > 0) {
                    spanEnd = spanned.getSpanEnd(abstractC4949iArr[0]);
                    r11 = str;
                } else {
                    ?? r13 = str;
                    spanEnd = ((C4948h.c) r12.m7184c(r13, Math.max(0, i10 - 16), Math.min(str.length(), i10 + 16), Log.LOG_LEVEL_OFF, true, new C4948h.c(i10))).f16650c;
                    r11 = r13;
                }
            } else {
                ?? r14 = str;
                spanEnd = ((C4948h.c) r12.m7184c(r14, Math.max(0, i10 - 16), Math.min(str.length(), i10 + 16), Log.LOG_LEVEL_OFF, true, new C4948h.c(i10))).f16650c;
                r11 = r14;
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            r10 = r11;
            if (spanEnd != -1) {
                num = numValueOf;
                r10 = r11;
            }
        } else {
            r10 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        ?? characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(r10);
        return characterInstance.following(i10);
    }

    /* JADX INFO: renamed from: h */
    public static final int m2488h(int i10, String str) {
        C8975c c8975cM2489i = m2489i();
        Integer num = null;
        if (c8975cM2489i != null) {
            Integer numValueOf = Integer.valueOf(c8975cM2489i.m12123b(Math.max(0, i10 - 1), str));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i10);
    }

    /* JADX INFO: renamed from: i */
    public static final C8975c m2489i() {
        if (!C8975c.m12122d()) {
            return null;
        }
        C8975c c8975cM12121a = C8975c.m12121a();
        if (c8975cM12121a.m12124c() == 1) {
            return c8975cM12121a;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m2490j(char c10) {
        return c10 >= 'A' && c10 <= 'Z';
    }

    /* JADX INFO: renamed from: k */
    public static final void m2491k(TextPaint textPaint, float f10) {
        if (Float.isNaN(f10)) {
            return;
        }
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f10 * 255));
    }

    /* JADX INFO: renamed from: l */
    public static String m2492l(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (m2490j(str.charAt(i10))) {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c10 = charArray[i10];
                    if (m2490j(c10)) {
                        charArray[i10] = (char) (c10 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    /* JADX INFO: renamed from: m */
    public static final C8547x m2493m(String str) {
        int i10;
        C1710a.m2894h(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        if (C19981l.m26526h(cCharAt, 48) < 0) {
            i10 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i10 = 0;
        }
        int iDivideUnsigned = 119304647;
        while (i10 < length) {
            int iDigit = Character.digit((int) str.charAt(i10), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Integer.compareUnsigned(i11, iDivideUnsigned) > 0) {
                if (iDivideUnsigned != 119304647) {
                    return null;
                }
                iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                if (Integer.compareUnsigned(i11, iDivideUnsigned) > 0) {
                    return null;
                }
            }
            int i12 = i11 * 10;
            int i13 = iDigit + i12;
            if (Integer.compareUnsigned(i13, i12) < 0) {
                return null;
            }
            i10++;
            i11 = i13;
        }
        return new C8547x(i11);
    }

    /* JADX INFO: renamed from: n */
    public static final C8549z m2494n(String str) {
        C19981l.m26525g(str, "<this>");
        C1710a.m2894h(10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i10 = 0;
        char cCharAt = str.charAt(0);
        if (C19981l.m26526h(cCharAt, 48) < 0) {
            i10 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long j10 = 10;
        long j11 = 0;
        long jDivideUnsigned = 512409557603043100L;
        while (i10 < length) {
            int iDigit = Character.digit((int) str.charAt(i10), 10);
            if (iDigit < 0) {
                return null;
            }
            if (Long.compareUnsigned(j11, jDivideUnsigned) > 0) {
                if (jDivideUnsigned != 512409557603043100L) {
                    return null;
                }
                jDivideUnsigned = Long.divideUnsigned(-1L, j10);
                if (Long.compareUnsigned(j11, jDivideUnsigned) > 0) {
                    return null;
                }
            }
            long j12 = j11 * j10;
            long j13 = (((long) iDigit) & 4294967295L) + j12;
            if (Long.compareUnsigned(j13, j12) < 0) {
                return null;
            }
            i10++;
            j11 = j13;
        }
        return new C8549z(j11);
    }

    /* JADX INFO: renamed from: o */
    public static String m2495o(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c10 = charArray[i10];
                    if (c10 >= 'a' && c10 <= 'z') {
                        charArray[i10] = (char) (c10 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f4470a) {
            case 3:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20894H());
            default:
                return Integer.valueOf((int) ((InterfaceC17012L4) C16991I4.f54898b.get()).mo20933k());
        }
    }
}
