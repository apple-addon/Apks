package Aa;

import I.C1231c;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.EmojiSearchFragment;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.player2.FullScreenVideoActivity.a;
import com.apple.android.music.radio2.RadioViewModel;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileRoomFragment;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4165o;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Unit;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f386b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f385a = i10;
        this.f386b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        boolean z10 = false;
        switch (this.f385a) {
            case 0:
                return PathRoomFragment.viewModel_delegate$lambda$0((PathRoomFragment) this.f386b);
            case 1:
                G5.g gVar = (G5.g) this.f386b;
                Class<?> clsLoadClass = ((ClassLoader) gVar.f5037c.f3194a).loadClass("androidx.window.extensions.WindowExtensions");
                kotlin.jvm.internal.l.f(clsLoadClass, "loadClass(...)");
                Method method = clsLoadClass.getMethod("getWindowLayoutComponent", new Class[0]);
                Class<?> clsB = gVar.b();
                kotlin.jvm.internal.l.d(method);
                if (Modifier.isPublic(method.getModifiers()) && method.getReturnType().equals(clsB)) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 2:
                J1.d dVar = (J1.d) this.f386b;
                if (((U0.f) dVar.f7860c.getValue()).f21757a != 9205357640488583168L) {
                    C0 c10 = dVar.f7860c;
                    if (!U0.f.e(((U0.f) c10.getValue()).f21757a)) {
                        return dVar.f7858a.b(((U0.f) c10.getValue()).f21757a);
                    }
                }
                return null;
            case 3:
                return (O1.f) ((C1231c) this.f386b).d();
            case 4:
                int i10 = AlbumPageFragment.f39671k;
                B7.b bVar = (B7.b) ((B7.e) this.f386b).f942c.getValue();
                if (bVar != null && bVar.f926b) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 5:
                ComponentCallbacksC2867o componentCallbacksC2867oRequireParentFragment = ((EmojiSearchFragment) this.f386b).requireParentFragment().requireParentFragment();
                kotlin.jvm.internal.l.f(componentCallbacksC2867oRequireParentFragment, "requireParentFragment(...)");
                return componentCallbacksC2867oRequireParentFragment;
            case 6:
                int i11 = FullScreenVideoActivity.f47214n0;
                return ((FullScreenVideoActivity) this.f386b).new a();
            case 7:
                return RadioViewModel.refreshForBanner$lambda$30((RadioViewModel) this.f386b);
            case 8:
                SettingsFragment settingsFragment = (SettingsFragment) this.f386b;
                int i12 = SettingsFragment.f49489Y;
                if (settingsFragment.getActivity() instanceof BaseActivity) {
                    ActivityC2871t activityC2871tRequireActivity = settingsFragment.requireActivity();
                    kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                    C4153i c4153i = C4153i.f51285a;
                    if (activityC2871tRequireActivity instanceof BaseActivity) {
                        O7.g gVarC = O7.g.c();
                        C4165o c4165o = C4153i.f51287c;
                        if (c4165o != null) {
                            c4165o.dispose();
                        }
                        C4165o c4165o2 = new C4165o(activityC2871tRequireActivity, gVarC);
                        gVarC.f14795e.d(c4165o2);
                        C4153i.f51287c = c4165o2;
                        gVarC.e();
                    }
                }
                return Unit.f62964a;
            default:
                int i13 = SocialProfileRoomFragment.f50080c;
                return new p184ic.b(new PageRenderEvent((SocialProfileRoomFragment) this.f386b));
        }
    }
}
