package com.apple.android.music.common;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p679hi.InterfaceC18961a;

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
/* JADX INFO: renamed from: com.apple.android.music.common.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC12179z {
    LIBRARY(R.string.setting_library, R.id.top_level_library_page, "my_music", R.drawable.ic_uitabbar_library),
    NEW(R.string.new_tab_name, R.id.top_level_new_page, "browse", R.drawable.ic_uitabbar_browse),
    HOME(R.string.listen_now, R.id.top_level_home_page, "for_you", R.drawable.tabbar_home),
    RADIO(R.string.radio, R.id.top_level_radio_page, "radio", R.drawable.ic_uitabbar_radio),
    SEARCH(R.string.search, R.id.top_level_search_page, "search", R.drawable.ic_uitabbar_search);

    private static final /* synthetic */ InterfaceC18961a $ENTRIES;
    public static final a Companion = new a();
    private final int icon;
    private final int navId;
    private final String serverId;
    private final int tabNameRes;

    /* JADX INFO: renamed from: com.apple.android.music.common.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static EnumC12179z m16210a(Integer num) {
            EnumC12179z next;
            Iterator<EnumC12179z> it = EnumC12179z.m16204a().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (next.m16207n() == num.intValue()) {
                    return next;
                }
            }
            next = null;
            return next;
        }
    }

    static {
        $ENTRIES = C17167h0.m21477e(new EnumC12179z[]{r0, r1, r2, r3, r4});
    }

    public EnumC12179z(int i10, int i11, String str, int i12) {
        super(str, i);
        this.serverId = str;
        this.tabNameRes = i10;
        this.navId = i11;
        this.icon = i12;
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC18961a<EnumC12179z> m16204a() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: e */
    public static final String m16205e(int i10) {
        String strName;
        a aVar = Companion;
        Integer numValueOf = Integer.valueOf(i10);
        aVar.getClass();
        EnumC12179z enumC12179zM16210a = a.m16210a(numValueOf);
        if (enumC12179zM16210a != null && (strName = enumC12179zM16210a.name()) != null) {
            return strName;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        throw new IllegalArgumentException(C0001b.m5e("Fragment tag does not exist for id: ", AppleMusicApplication.C10541a.m15193a().getResources().getResourceName(i10)));
    }

    public static EnumC12179z valueOf(String str) {
        return (EnumC12179z) Enum.valueOf(EnumC12179z.class, str);
    }

    public static EnumC12179z[] values() {
        return (EnumC12179z[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: g */
    public final int m16206g() {
        return this.icon;
    }

    /* JADX INFO: renamed from: n */
    public final int m16207n() {
        return this.navId;
    }

    /* JADX INFO: renamed from: o */
    public final String m16208o() {
        return this.serverId;
    }

    /* JADX INFO: renamed from: p */
    public final String m16209p() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        String string = AppleMusicApplication.C10541a.m15193a().getString(this.tabNameRes);
        C19981l.m26524f(string, "getString(...)");
        return string;
    }
}
