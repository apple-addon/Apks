package p970y7;

import com.google.android.gms.internal.measurement.C17167h0;
import p679hi.InterfaceC18961a;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 y7.a[], still in use, count: 1, list:
  (r0v1 y7.a[]) from 0x0036: INVOKE (r0v1 y7.a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:55)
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
/* JADX INFO: renamed from: y7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC25307a {
    AlbumOneArtist(C25308b.c.f86834a),
    AlbumMultiArtist(C25308b.b.f86833a),
    Playlist(C25308b.d.f86835a),
    MixedPlaylist(C25308b.a.f86832a);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    private final float minHeight;

    static {
        $ENTRIES = C17167h0.m21477e(enumC25307aArr);
    }

    public EnumC25307a(float f10) {
        super(str, i);
        this.minHeight = f10;
    }

    public static EnumC25307a valueOf(String str) {
        return (EnumC25307a) Enum.valueOf(EnumC25307a.class, str);
    }

    public static EnumC25307a[] values() {
        return (EnumC25307a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: a */
    public final float m31372a() {
        return this.minHeight;
    }
}
