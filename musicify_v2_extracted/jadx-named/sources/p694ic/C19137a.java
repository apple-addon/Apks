package p694ic;

import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.viewmodel.InterfaceC15614a;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p047C3.C0532k;
import p163Hd.C1938a;
import p890u3.C23411d;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: ic.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C19137a<T extends BaseViewModel> implements C9165e0.c {

    /* JADX INFO: renamed from: a */
    public final ActivityViewModel f61338a;

    /* JADX INFO: renamed from: b */
    public final PlayerActivityViewModel f61339b;

    /* JADX INFO: renamed from: c */
    public final ActivityViewModel f61340c;

    /* JADX INFO: renamed from: d */
    public final LibraryViewModel f61341d;

    /* JADX INFO: renamed from: e */
    public final PageRenderEvent f61342e;

    public C19137a(ActivityC9033t owner) {
        C19981l.m26525g(owner, "owner");
        C9167f0 viewModelStore = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c = C0532k.m1027c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k = C20883a.m27454k(ActivityViewModel.class);
        String strMo26514h = interfaceC23815dM27454k.mo26514h();
        if (strMo26514h == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ActivityViewModel activityViewModel = (ActivityViewModel) c23411dM1027c.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h), interfaceC23815dM27454k);
        this.f61340c = activityViewModel;
        this.f61338a = activityViewModel;
        C9167f0 viewModelStore2 = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory2 = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c2 = C0532k.m1027c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k2 = C20883a.m27454k(PlayerActivityViewModel.class);
        String strMo26514h2 = interfaceC23815dM27454k2.mo26514h();
        if (strMo26514h2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f61339b = (PlayerActivityViewModel) c23411dM1027c2.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h2), interfaceC23815dM27454k2);
        C9167f0 viewModelStore3 = owner.getViewModelStore();
        C9165e0.c defaultViewModelProviderFactory3 = owner.getDefaultViewModelProviderFactory();
        C23411d c23411dM1027c3 = C0532k.m1027c(defaultViewModelProviderFactory3, "factory", viewModelStore3, defaultViewModelProviderFactory3, owner.getDefaultViewModelCreationExtras());
        InterfaceC23815d interfaceC23815dM27454k3 = C20883a.m27454k(LibraryViewModel.class);
        String strMo26514h3 = interfaceC23815dM27454k3.mo26514h();
        if (strMo26514h3 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f61341d = (LibraryViewModel) c23411dM1027c3.m29701a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strMo26514h3), interfaceC23815dM27454k3);
    }

    @Override // androidx.lifecycle.C9165e0.c
    /* JADX INFO: renamed from: a */
    public <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
        ActivityViewModel activityViewModel = this.f61340c;
        LibraryViewModel libraryViewModel = this.f61341d;
        PlayerActivityViewModel playerActivityViewModel = this.f61339b;
        ActivityViewModel activityViewModel2 = this.f61338a;
        PageRenderEvent pageRenderEvent = this.f61342e;
        if (pageRenderEvent != null) {
            try {
                try {
                    return cls.getConstructor(InterfaceC15614a.class, InterfaceC15614a.class, LibraryViewModel.class, InterfaceC15616c.class, PageRenderEvent.class).newInstance(activityViewModel2, playerActivityViewModel, libraryViewModel, activityViewModel, pageRenderEvent);
                } catch (NoSuchMethodException unused) {
                    return cls.getConstructor(InterfaceC15614a.class, InterfaceC15614a.class, LibraryViewModel.class, InterfaceC15616c.class).newInstance(activityViewModel2, playerActivityViewModel, libraryViewModel, activityViewModel);
                }
            } catch (Exception e10) {
                throw new RuntimeException(C1938a.m3233c(cls, "Cannot create an instance of "), e10);
            }
        }
        return cls.getConstructor(InterfaceC15614a.class, InterfaceC15614a.class, LibraryViewModel.class, InterfaceC15616c.class).newInstance(activityViewModel2, playerActivityViewModel, libraryViewModel, activityViewModel);
    }

    public C19137a(ActivityC9033t activityC9033t, PageRenderEvent pageRenderEvent) {
        this(activityC9033t);
        this.f61342e = pageRenderEvent;
    }
}
