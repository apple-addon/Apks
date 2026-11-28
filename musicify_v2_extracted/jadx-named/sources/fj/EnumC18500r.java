package fj;

import bi.C10075n;
import bi.C10083v;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Set;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 fj.r[], still in use, count: 1, list:
  (r0v3 fj.r[]) from 0x00a8: INVOKE (r0v3 fj.r[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:169)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: fj.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC18500r {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    public static final Set<EnumC18500r> ALL;
    public static final Set<EnumC18500r> ALL_EXCEPT_ANNOTATIONS;
    public static final a Companion = new a();
    private final boolean includeByDefault;

    /* JADX INFO: renamed from: fj.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
        $ENTRIES = C17167h0.m21477e(new EnumC18500r[]{r0, r1, r3, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13});
        EnumC18500r[] enumC18500rArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (EnumC18500r enumC18500r : enumC18500rArrValues) {
            if (enumC18500r.includeByDefault) {
                arrayList.add(enumC18500r);
            }
        }
        ALL_EXCEPT_ANNOTATIONS = C10083v.m14433R0(arrayList);
        ALL = C10075n.m14383q0(values());
    }

    public EnumC18500r(boolean z10) {
        super(str, i);
        this.includeByDefault = z10;
    }

    public static EnumC18500r valueOf(String str) {
        return (EnumC18500r) Enum.valueOf(EnumC18500r.class, str);
    }

    public static EnumC18500r[] values() {
        return (EnumC18500r[]) $VALUES.clone();
    }
}
