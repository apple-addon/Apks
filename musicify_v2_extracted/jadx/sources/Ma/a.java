package Ma;

import O2.e;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.commerce.subscription.Subscriptions3ViewModel;
import kotlin.jvm.internal.l;
import p202ja.a1;
import p413u3.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a<T extends ManageSubscriptionsBaseVM> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f12371a = 0;

    /* JADX INFO: renamed from: Ma.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0116a {
        public static ManageSubscriptionsBaseVM a(ActivityC2871t activityC2871t) {
            String str;
            e eVar = (e) a1.f60657H.getValue();
            if (eVar == null || (str = (String) eVar.c(a1.f60682z)) == null) {
                str = "";
            }
            if ("google-play".equals(str)) {
                f0 viewModelStore = activityC2871t.getViewModelStore();
                e0.c factory = activityC2871t.getDefaultViewModelProviderFactory();
                p374s3.a defaultCreationExtras = activityC2871t.getDefaultViewModelCreationExtras();
                l.g(factory, "factory");
                l.g(defaultCreationExtras, "defaultCreationExtras");
                d dVar = new d(viewModelStore, factory, defaultCreationExtras);
                p445vi.d dVarK = p287ni.a.k(CommerceSubscriptionsViewModel.class);
                String strH = dVarK.h();
                if (strH != null) {
                    return (ManageSubscriptionsBaseVM) dVar.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            Qb.a.f15781a.getClass();
            if (!Qb.a.h()) {
                return null;
            }
            if (str.length() == 0) {
                f0 viewModelStore2 = activityC2871t.getViewModelStore();
                e0.c factory2 = activityC2871t.getDefaultViewModelProviderFactory();
                p374s3.a defaultCreationExtras2 = activityC2871t.getDefaultViewModelCreationExtras();
                l.g(factory2, "factory");
                l.g(defaultCreationExtras2, "defaultCreationExtras");
                d dVar2 = new d(viewModelStore2, factory2, defaultCreationExtras2);
                p445vi.d dVarK2 = p287ni.a.k(Subscriptions3ViewModel.class);
                String strH2 = dVarK2.h();
                if (strH2 != null) {
                    return (Subscriptions3ViewModel) dVar2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2);
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            f0 viewModelStore3 = activityC2871t.getViewModelStore();
            e0.c factory3 = activityC2871t.getDefaultViewModelProviderFactory();
            p374s3.a defaultCreationExtras3 = activityC2871t.getDefaultViewModelCreationExtras();
            l.g(factory3, "factory");
            l.g(defaultCreationExtras3, "defaultCreationExtras");
            d dVar3 = new d(viewModelStore3, factory3, defaultCreationExtras3);
            p445vi.d dVarK3 = p287ni.a.k(Subscriptions3ViewModel.class);
            String strH3 = dVarK3.h();
            if (strH3 != null) {
                return (Subscriptions3ViewModel) dVar3.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH3), dVarK3);
            }
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
    }
}
