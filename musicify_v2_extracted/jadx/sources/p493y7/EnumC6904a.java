package p493y7;

import com.google.android.gms.internal.measurement.C4609h0;
import p169hi.a;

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
/* JADX INFO: renamed from: y7.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC6904a {
    AlbumOneArtist(C6905b.c.f84947a),
    AlbumMultiArtist(C6905b.C0892b.f84946a),
    Playlist(C6905b.d.f84948a),
    MixedPlaylist(C6905b.a.f84945a);

    private static final /* synthetic */ a $ENTRIES;
    private final float minHeight;

    static {
        $ENTRIES = C4609h0.e(enumC6904aArr);
    }

    public EnumC6904a(float f10) {
        super(str, i);
        this.minHeight = f10;
    }

    public static EnumC6904a valueOf(String str) {
        return (EnumC6904a) Enum.valueOf(EnumC6904a.class, str);
    }

    public static EnumC6904a[] values() {
        return (EnumC6904a[]) $VALUES.clone();
    }

    public final float a() {
        return this.minHeight;
    }
}
