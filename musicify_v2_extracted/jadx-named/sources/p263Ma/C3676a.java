package p263Ma;

import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.commerce.subscription.CommerceSubscriptionsViewModel;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.commerce.subscription.Subscriptions3ViewModel;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p296O2.AbstractC4310e;
import p347Qb.C4777a;
import p712ja.C19418a1;
import p865s3.AbstractC23015a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: Ma.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3676a<T extends ManageSubscriptionsBaseVM> {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f12523a = 0;

    /* JADX INFO: renamed from: Ma.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static ManageSubscriptionsBaseVM m5702a(ActivityC9033t activityC9033t) {
            String str;
            AbstractC4310e abstractC4310e = (AbstractC4310e) C19418a1.f62235H.getValue();
            if (abstractC4310e == null || (str = (String) abstractC4310e.mo6534c(C19418a1.f62262z)) == null) {
                str = "";
            }
            if ("google-play".equals(str)) {
                C9167f0 viewModelStore = activityC9033t.getViewModelStore();
                C9165e0.c factory = activityC9033t.getDefaultViewModelProviderFactory();
                AbstractC23015a defaultCreationExtras = activityC9033t.getDefaultViewModelCreationExtras();
                C19981l.m26525g(factory, "factory");
                C19981l.m26525g(defaultCreationExtras, "defaultCreationExtras");
                C23411d c23411d = new C23411d(viewModelStore, factory, defaultCreationExtras);
                InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(CommerceSubscriptionsViewModel.class);
                String strMo26514h = interfaceC23815dM27454k.mo26514h();
                if (strMo26514h != null) {
                    return (ManageSubscriptionsBaseVM) c23411d.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            C4777a.f15977a.getClass();
            if (!C4777a.m7054h()) {
                return null;
            }
            if (str.length() == 0) {
                C9167f0 viewModelStore2 = activityC9033t.getViewModelStore();
                C9165e0.c factory2 = activityC9033t.getDefaultViewModelProviderFactory();
                AbstractC23015a defaultCreationExtras2 = activityC9033t.getDefaultViewModelCreationExtras();
                C19981l.m26525g(factory2, "factory");
                C19981l.m26525g(defaultCreationExtras2, "defaultCreationExtras");
                C23411d c23411d2 = new C23411d(viewModelStore2, factory2, defaultCreationExtras2);
                InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(Subscriptions3ViewModel.class);
                String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
                if (strMo26514h2 != null) {
                    return (Subscriptions3ViewModel) c23411d2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2);
                }
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            C9167f0 viewModelStore3 = activityC9033t.getViewModelStore();
            C9165e0.c factory3 = activityC9033t.getDefaultViewModelProviderFactory();
            AbstractC23015a defaultCreationExtras3 = activityC9033t.getDefaultViewModelCreationExtras();
            C19981l.m26525g(factory3, "factory");
            C19981l.m26525g(defaultCreationExtras3, "defaultCreationExtras");
            C23411d c23411d3 = new C23411d(viewModelStore3, factory3, defaultCreationExtras3);
            InterfaceC23815d interfaceC23815dM27454k3 = C20883a.m27454k(Subscriptions3ViewModel.class);
            String strMo26514h3 = interfaceC23815dM27454k3.mo26514h();
            if (strMo26514h3 != null) {
                return (Subscriptions3ViewModel) c23411d3.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h3), interfaceC23815dM27454k3);
            }
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
    }
}
