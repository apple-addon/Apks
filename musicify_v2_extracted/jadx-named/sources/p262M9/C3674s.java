package p262M9;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.navigation.fragment.C9270b;
import androidx.navigation.fragment.FragmentNavigator;
import androidx.navigation.fragment.NavHostFragment;
import com.apple.android.music.R;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.MainContentActivity;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.library.model.LibraryStateInterpretor;
import java.util.Objects;
import p000A.C0001b;
import p067D1.C0767v;
import p298O4.C4350G;
import p298O4.C4355L;
import p298O4.C4369b;

/* JADX INFO: renamed from: M9.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class C3674s {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f12518a = 0;

    /* JADX INFO: renamed from: M9.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public Bundle f12519a;

        /* JADX INFO: renamed from: b */
        public Intent f12520b;

        public a(Bundle bundle) {
            this.f12519a = bundle;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002c  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0087, code lost:
    
        if (com.apple.android.music.room.BaseRoomViewModel.canLaunchFragment(r15) == false) goto L39;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m5701a(Context context, a aVar) {
        boolean z10;
        if (context == null || aVar == null) {
            return false;
        }
        Bundle bundle = aVar.f12519a;
        int i10 = R.id.destination_none;
        if (bundle != null) {
            BaseActivity baseActivityM1398j = C0767v.m1398j(context);
            if ((baseActivityM1398j instanceof MainContentActivity) && !bundle.getBoolean("intent_key_ignore_downloadd_mode", false)) {
                int i11 = bundle.getInt("intent_destination_id", R.id.destination_none);
                MainContentActivity mainContentActivity = (MainContentActivity) baseActivityM1398j;
                if (i11 != R.id.action_library_download) {
                    boolean zIsDownloadMode = LibraryStateInterpretor.generateState(mainContentActivity.f42355o0.getCurrentLibraryState()).isDownloadMode();
                    if (i11 != R.id.library_details_fragment || !zIsDownloadMode) {
                        if (i11 == R.id.action_album_legacy || i11 == R.id.action_playlist) {
                            try {
                                int i12 = mainContentActivity.mo5700b().m13112d1().f14923b.m7307f().f14820b.f17135e;
                                z10 = i12 == R.id.action_library_download || (i12 == R.id.library_details_fragment && zIsDownloadMode);
                            } catch (NullPointerException unused) {
                            }
                        }
                    }
                }
                bundle.putBoolean("intent_key_show_offline_banner", z10);
            }
        }
        C3670o.m5680b().getClass();
        Bundle bundle2 = aVar.f12519a;
        if (bundle2 != null) {
            i10 = bundle2.getInt("intent_destination_id", R.id.destination_none);
        }
        int i13 = i10;
        switch (i13) {
            case R.id.action_multi_room /* 2131361918 */:
            case R.id.action_room /* 2131361929 */:
            case R.id.action_social_profile_room /* 2131361943 */:
            case R.id.action_top_chart_room /* 2131361948 */:
                break;
            case R.id.destination_none /* 2131362547 */:
                return false;
            default:
                BaseActivity baseActivityM1398j2 = C0767v.m1398j(context);
                if (baseActivityM1398j2 != null && baseActivityM1398j2.m12337M().m12166Q()) {
                    context.getResources().getResourceName(i13);
                    return true;
                }
                NavHostFragment navHostFragmentM5690g = C3671p.m5690g(context);
                if (navHostFragmentM5690g == null) {
                    return true;
                }
                if (navHostFragmentM5690g.getChildFragmentManager().m12166Q()) {
                    context.getResources().getResourceName(i13);
                    return true;
                }
                C4355L c4355l = null;
                C4369b.b bVar = bundle2.containsKey("intentFlag") ? new C4369b.b(bundle2.getInt("intentFlag")) : null;
                if (navHostFragmentM5690g.m13112d1().f14923b.m7307f() != null) {
                    c4355l = new C4355L(false, false, navHostFragmentM5690g.m13112d1().f14923b.m7307f().f14820b.f17135e, false, false, bundle2.getInt("key_enter_anim") != 0 ? bundle2.getInt("key_enter_anim") : -1, bundle2.getInt("key_exit_anim") != 0 ? bundle2.getInt("key_exit_anim") : -1, bundle2.getInt("key_pop_enter_anim") != 0 ? bundle2.getInt("key_pop_enter_anim") : -1, bundle2.getInt("key_pop_exit_anim") != 0 ? bundle2.getInt("key_pop_exit_anim") : -1);
                } else {
                    navHostFragmentM5690g.toString();
                }
                if (DialogHostFragmentKt.m15260c(bundle2)) {
                    bundle2.getString("playActivityFeatureName");
                    C4350G c4350gM6673y = navHostFragmentM5690g.m13112d1().f14923b.m7308g().m6673y(i13);
                    Objects.requireNonNull(c4350gM6673y, "Unable to find navigation node for nav id: " + context.getResources().getResourceName(i13));
                    if (!(c4350gM6673y instanceof FragmentNavigator.C9267a)) {
                        if (c4350gM6673y instanceof C9270b.a) {
                            C9270b.a aVar2 = (C9270b.a) c4350gM6673y;
                            if (DialogHostFragment.class.getName().equals(aVar2.m13115u())) {
                                CharSequence charSequence = c4350gM6673y.f14822d;
                                Objects.requireNonNull(charSequence, "Unable to find class name label for nav id: " + context.getResources().getResourceName(i13));
                                String string = charSequence.toString();
                                try {
                                    DialogHostFragmentKt.m15258a(bundle2, Class.forName(string));
                                } catch (ClassNotFoundException unused2) {
                                    throw new IllegalArgumentException(C0001b.m5e("No concrete class found: ", string));
                                }
                            } else {
                                aVar2.m13115u();
                                new Throwable().fillInStackTrace();
                            }
                        }
                        break;
                    } else {
                        String strM13111u = ((FragmentNavigator.C9267a) c4350gM6673y).m13111u();
                        try {
                            DialogHostFragmentKt.m15258a(bundle2, Class.forName(strM13111u));
                            i13 = R.id.action_dialog_flow;
                        } catch (ClassNotFoundException unused3) {
                            throw new IllegalArgumentException("No concrete class found: ".concat(strM13111u));
                        }
                    }
                }
                navHostFragmentM5690g.m13112d1().m6720e(i13, bundle2, c4355l, bVar);
                return true;
        }
    }
}
