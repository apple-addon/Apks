package p184ic;

import C3.C0993k;
import androidx.fragment.app.ActivityC2871t;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.common.BaseViewModel;
import com.apple.android.music.figarometrics.events.PageRenderEvent;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.viewmodel.PlayerActivityViewModel;
import com.apple.android.music.viewmodel.c;
import kotlin.jvm.internal.l;
import p413u3.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class a<T extends BaseViewModel> implements e0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ActivityViewModel f59770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PlayerActivityViewModel f59771b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ActivityViewModel f59772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LibraryViewModel f59773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PageRenderEvent f59774e;

    public a(ActivityC2871t owner) {
        l.g(owner, "owner");
        f0 viewModelStore = owner.getViewModelStore();
        e0.c defaultViewModelProviderFactory = owner.getDefaultViewModelProviderFactory();
        d dVarC = C0993k.c(defaultViewModelProviderFactory, "factory", viewModelStore, defaultViewModelProviderFactory, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK = p287ni.a.k(ActivityViewModel.class);
        String strH = dVarK.h();
        if (strH == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        ActivityViewModel activityViewModel = (ActivityViewModel) dVarC.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH), dVarK);
        this.f59772c = activityViewModel;
        this.f59770a = activityViewModel;
        f0 viewModelStore2 = owner.getViewModelStore();
        e0.c defaultViewModelProviderFactory2 = owner.getDefaultViewModelProviderFactory();
        d dVarC2 = C0993k.c(defaultViewModelProviderFactory2, "factory", viewModelStore2, defaultViewModelProviderFactory2, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK2 = p287ni.a.k(PlayerActivityViewModel.class);
        String strH2 = dVarK2.h();
        if (strH2 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f59771b = (PlayerActivityViewModel) dVarC2.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH2), dVarK2);
        f0 viewModelStore3 = owner.getViewModelStore();
        e0.c defaultViewModelProviderFactory3 = owner.getDefaultViewModelProviderFactory();
        d dVarC3 = C0993k.c(defaultViewModelProviderFactory3, "factory", viewModelStore3, defaultViewModelProviderFactory3, owner.getDefaultViewModelCreationExtras());
        p445vi.d dVarK3 = p287ni.a.k(LibraryViewModel.class);
        String strH3 = dVarK3.h();
        if (strH3 == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        this.f59773d = (LibraryViewModel) dVarC3.a("androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strH3), dVarK3);
    }

    @Override // androidx.lifecycle.e0.c
    public <T extends b0> T a(Class<T> cls) {
        ActivityViewModel activityViewModel = this.f59772c;
        LibraryViewModel libraryViewModel = this.f59773d;
        PlayerActivityViewModel playerActivityViewModel = this.f59771b;
        ActivityViewModel activityViewModel2 = this.f59770a;
        PageRenderEvent pageRenderEvent = this.f59774e;
        if (pageRenderEvent != null) {
            try {
                try {
                    return cls.getConstructor(com.apple.android.music.viewmodel.a.class, com.apple.android.music.viewmodel.a.class, LibraryViewModel.class, c.class, PageRenderEvent.class).newInstance(activityViewModel2, playerActivityViewModel, libraryViewModel, activityViewModel, pageRenderEvent);
                } catch (NoSuchMethodException unused) {
                    return cls.getConstructor(com.apple.android.music.viewmodel.a.class, com.apple.android.music.viewmodel.a.class, LibraryViewModel.class, c.class).newInstance(activityViewModel2, playerActivityViewModel, libraryViewModel, activityViewModel);
                }
            } catch (Exception e10) {
                throw new RuntimeException(Hd.a.c(cls, "Cannot create an instance of "), e10);
            }
        }
        return cls.getConstructor(com.apple.android.music.viewmodel.a.class, com.apple.android.music.viewmodel.a.class, LibraryViewModel.class, c.class).newInstance(activityViewModel2, playerActivityViewModel, libraryViewModel, activityViewModel);
    }

    public a(ActivityC2871t activityC2871t, PageRenderEvent pageRenderEvent) {
        this(activityC2871t);
        this.f59774e = pageRenderEvent;
    }
}
