package p558b0;

import android.R;
import com.google.android.gms.internal.measurement.C17167h0;
import p610e0.C18220e;
import p679hi.InterfaceC18961a;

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
/* JADX INFO: renamed from: b0.j1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC9691j1 {
    Cut(C18220e.f58583a, R.string.cut, R.attr.actionModeCutDrawable),
    Copy(C18220e.f58584b, R.string.copy, R.attr.actionModeCopyDrawable),
    Paste(C18220e.f58585c, R.string.paste, R.attr.actionModePasteDrawable),
    SelectAll(C18220e.f58586d, R.string.selectAll, R.attr.actionModeSelectAllDrawable),
    Autofill(C18220e.f58587e, R.string.autofill, 0);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int drawableId;
    private final Object key;
    private final int stringId;

    static {
        $ENTRIES = C17167h0.m21477e(enumC9691j1Arr);
    }

    public EnumC9691j1(Object obj, int i10, int i11) {
        super(str, i);
        this.key = obj;
        this.stringId = i10;
        this.drawableId = i11;
    }

    public static EnumC9691j1 valueOf(String str) {
        return (EnumC9691j1) Enum.valueOf(EnumC9691j1.class, str);
    }

    public static EnumC9691j1[] values() {
        return (EnumC9691j1[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m14025a() {
        return this.drawableId;
    }

    /* JADX INFO: renamed from: e */
    public final Object m14026e() {
        return this.key;
    }

    /* JADX INFO: renamed from: g */
    public final int m14027g() {
        return this.stringId;
    }
}
