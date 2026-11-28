package p010Aa;

import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.common.views.EmojiSearchFragment;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.player2.FullScreenVideoActivity.C13917a;
import com.apple.android.music.radio2.RadioViewModel;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileRoomFragment;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15577o;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p029B7.C0257b;
import p029B7.C0260e;
import p135G5.C1551g;
import p170I.C2098c;
import p193J1.C2442d;
import p295O1.C4292f;
import p301O7.C4406g;
import p419U0.C6546f;
import p694ic.C19138b;
import p803oi.InterfaceC21222a;
import p984z0.C25512C0;

/* JADX INFO: renamed from: Aa.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0099e implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f349a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f350b;

    public /* synthetic */ C0099e(Object obj, int i10) {
        this.f349a = i10;
        this.f350b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        boolean z10 = false;
        switch (this.f349a) {
            case 0:
                return PathRoomFragment.viewModel_delegate$lambda$0((PathRoomFragment) this.f350b);
            case 1:
                C1551g c1551g = (C1551g) this.f350b;
                Class<?> clsLoadClass = ((ClassLoader) c1551g.f5075c.f3199a).loadClass("androidx.window.extensions.WindowExtensions");
                C19981l.m26524f(clsLoadClass, "loadClass(...)");
                Method method = clsLoadClass.getMethod("getWindowLayoutComponent", new Class[0]);
                Class<?> clsM2661b = c1551g.m2661b();
                C19981l.m26522d(method);
                if (Modifier.isPublic(method.getModifiers()) && method.getReturnType().equals(clsM2661b)) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 2:
                C2442d c2442d = (C2442d) this.f350b;
                if (((C6546f) c2442d.f7949c.getValue()).f22033a != 9205357640488583168L) {
                    C25512C0 c25512c0 = c2442d.f7949c;
                    if (!C6546f.m8836e(((C6546f) c25512c0.getValue()).f22033a)) {
                        return c2442d.f7947a.mo8653b(((C6546f) c25512c0.getValue()).f22033a);
                    }
                }
                return null;
            case 3:
                return (C4292f) ((C2098c) this.f350b).m3481d();
            case 4:
                int i10 = AlbumPageFragment.f40849k;
                C0257b c0257b = (C0257b) ((C0260e) this.f350b).f924c.getValue();
                if (c0257b != null && c0257b.f908b) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 5:
                ComponentCallbacksC9028o componentCallbacksC9028oRequireParentFragment = ((EmojiSearchFragment) this.f350b).requireParentFragment().requireParentFragment();
                C19981l.m26524f(componentCallbacksC9028oRequireParentFragment, "requireParentFragment(...)");
                return componentCallbacksC9028oRequireParentFragment;
            case 6:
                int i11 = FullScreenVideoActivity.f48494n0;
                return ((FullScreenVideoActivity) this.f350b).new C13917a();
            case 7:
                return RadioViewModel.refreshForBanner$lambda$30((RadioViewModel) this.f350b);
            case 8:
                SettingsFragment settingsFragment = (SettingsFragment) this.f350b;
                int i12 = SettingsFragment.f50859Y;
                if (settingsFragment.getActivity() instanceof BaseActivity) {
                    ActivityC9033t activityC9033tRequireActivity = settingsFragment.requireActivity();
                    C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                    C15564i c15564i = C15564i.f52666a;
                    if (activityC9033tRequireActivity instanceof BaseActivity) {
                        C4406g c4406gM6733c = C4406g.m6733c();
                        C15577o c15577o = C15564i.f52668c;
                        if (c15577o != null) {
                            c15577o.dispose();
                        }
                        C15577o c15577o2 = new C15577o(activityC9033tRequireActivity, c4406gM6733c);
                        c4406gM6733c.f14984e.mo32274d(c15577o2);
                        C15564i.f52668c = c15577o2;
                        c4406gM6733c.m6735e();
                    }
                }
                return Unit.f64582a;
            default:
                int i13 = SocialProfileRoomFragment.f51451c;
                return new C19138b(new PageRenderEvent((SocialProfileRoomFragment) this.f350b));
        }
    }
}
