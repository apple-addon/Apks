package com.apple.android.music.common;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Iterator;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 com.apple.android.music.common.z[], still in use, count: 1, list:
  (r0v1 com.apple.android.music.common.z[]) from 0x006f: INVOKE (r0v1 com.apple.android.music.common.z[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:112)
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
/* JADX INFO: renamed from: com.apple.android.music.common.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3570z {
    LIBRARY(R.string.setting_library, R.id.top_level_library_page, "my_music", R.drawable.ic_uitabbar_library),
    NEW(R.string.new_tab_name, R.id.top_level_new_page, "browse", R.drawable.ic_uitabbar_browse),
    HOME(R.string.listen_now, R.id.top_level_home_page, "for_you", R.drawable.tabbar_home),
    RADIO(R.string.radio, R.id.top_level_radio_page, "radio", R.drawable.ic_uitabbar_radio),
    SEARCH(R.string.search, R.id.top_level_search_page, "search", R.drawable.ic_uitabbar_search);

    private static final /* synthetic */ p169hi.a $ENTRIES;
    public static final a Companion = new a();
    private final int icon;
    private final int navId;
    private final String serverId;
    private final int tabNameRes;

    /* JADX INFO: renamed from: com.apple.android.music.common.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static EnumC3570z a(Integer num) {
            EnumC3570z next;
            Iterator<EnumC3570z> it = EnumC3570z.a().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.n() == num.intValue()) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    static {
        $ENTRIES = C4609h0.e(new EnumC3570z[]{r0, r1, r2, r3, r4});
    }

    public EnumC3570z(int i10, int i11, String str, int i12) {
        super(str, i);
        this.serverId = str;
        this.tabNameRes = i10;
        this.navId = i11;
        this.icon = i12;
    }

    public static p169hi.a<EnumC3570z> a() {
        return $ENTRIES;
    }

    public static final String e(int i10) {
        String strName;
        a aVar = Companion;
        Integer numValueOf = Integer.valueOf(i10);
        aVar.getClass();
        EnumC3570z enumC3570zA = a.a(numValueOf);
        if (enumC3570zA != null && (strName = enumC3570zA.name()) != null) {
            return strName;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        throw new IllegalArgumentException(A.b.e("Fragment tag does not exist for id: ", AppleMusicApplication.a.a().getResources().getResourceName(i10)));
    }

    public static EnumC3570z valueOf(String str) {
        return (EnumC3570z) Enum.valueOf(EnumC3570z.class, str);
    }

    public static EnumC3570z[] values() {
        return (EnumC3570z[]) $VALUES.clone();
    }

    public final int g() {
        return this.icon;
    }

    public final int n() {
        return this.navId;
    }

    public final String o() {
        return this.serverId;
    }

    public final String p() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        String string = AppleMusicApplication.a.a().getString(this.tabNameRes);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }
}
