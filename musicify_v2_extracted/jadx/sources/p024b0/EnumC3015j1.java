package p024b0;

import android.R;
import com.google.android.gms.internal.measurement.C4609h0;
import p090e0.e;
import p169hi.a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 b0.j1[], still in use, count: 1, list:
  (r0v1 b0.j1[]) from 0x005e: INVOKE (r0v1 b0.j1[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:95)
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
/* JADX INFO: renamed from: b0.j1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC3015j1 {
    Cut(e.f57070a, R.string.cut, R.attr.actionModeCutDrawable),
    Copy(e.f57071b, R.string.copy, R.attr.actionModeCopyDrawable),
    Paste(e.f57072c, R.string.paste, R.attr.actionModePasteDrawable),
    SelectAll(e.f57073d, R.string.selectAll, R.attr.actionModeSelectAllDrawable),
    Autofill(e.f57074e, R.string.autofill, 0);

    private static final /* synthetic */ a $ENTRIES;
    private final int drawableId;
    private final Object key;
    private final int stringId;

    static {
        $ENTRIES = C4609h0.e(enumC3015j1Arr);
    }

    public EnumC3015j1(Object obj, int i10, int i11) {
        super(str, i);
        this.key = obj;
        this.stringId = i10;
        this.drawableId = i11;
    }

    public static EnumC3015j1 valueOf(String str) {
        return (EnumC3015j1) Enum.valueOf(EnumC3015j1.class, str);
    }

    public static EnumC3015j1[] values() {
        return (EnumC3015j1[]) $VALUES.clone();
    }

    public final int a() {
        return this.drawableId;
    }

    public final Object e() {
        return this.key;
    }

    public final int g() {
        return this.stringId;
    }
}
