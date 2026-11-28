package p953xc;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 xc.a[], still in use, count: 1, list:
  (r0v1 xc.a[]) from 0x0052: INVOKE (r0v1 xc.a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:83)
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
/* JADX INFO: renamed from: xc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC25090a {
    GroupSessionRouteTypeUnknown(0),
    GroupSessionRouteTypeCarKit(1),
    GroupSessionRouteTypeCarPlay(2),
    GroupSessionRouteTypeSpeaker(5),
    GroupSessionRouteTypeHomePod(8),
    GroupSessionRouteTypeHomePodMini(9),
    GroupSessionRouteTypeAppleTV(11);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final int type;

    static {
        $ENTRIES = C17167h0.m21477e(enumC25090aArr);
    }

    public EnumC25090a(int i10) {
        super(str, i);
        this.type = i10;
    }

    public static EnumC25090a valueOf(String str) {
        return (EnumC25090a) Enum.valueOf(EnumC25090a.class, str);
    }

    public static EnumC25090a[] values() {
        return (EnumC25090a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final int m31184a() {
        return this.type;
    }
}
