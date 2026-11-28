package p067D1;

import com.apple.android.music.collection.mediaapi.fragment.ApproveCollabUpsellFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22007I1;
import p829q8.AbstractC22370d5;

/* JADX INFO: renamed from: D1.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0770y implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2533a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2534b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2535c;

    public /* synthetic */ C0770y(Object obj, int i10, Object obj2) {
        this.f2533a = i10;
        this.f2534b = obj;
        this.f2535c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        SocialProfile socialProfile;
        SocialProfile socialProfile2;
        switch (this.f2533a) {
            case 0:
                C0771z c0771z = (C0771z) this.f2534b;
                C0769x c0769x = (C0769x) this.f2535c;
                InterfaceC0745A interfaceC0745A = (InterfaceC0745A) obj;
                synchronized (c0771z.f2536a) {
                    try {
                        if (interfaceC0745A.mo1358c()) {
                            c0771z.f2537b.m2136d(c0769x, interfaceC0745A);
                        } else {
                            c0771z.f2537b.m2137e(c0769x);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return Unit.f64582a;
            case 1:
                ApproveCollabUpsellFragment approveCollabUpsellFragment = (ApproveCollabUpsellFragment) this.f2534b;
                AbstractC22370d5 abstractC22370d5M19159e1 = approveCollabUpsellFragment.m19159e1();
                ApproveCollabUpsellViewModel approveCollabUpsellViewModel = approveCollabUpsellFragment.f39829h;
                String imageUrl = null;
                abstractC22370d5M19159e1.mo28868r0(approveCollabUpsellViewModel != null ? approveCollabUpsellViewModel.getUpsellTitle(null) : null);
                C19964F c19964f = (C19964F) this.f2535c;
                AbstractC22007I1 abstractC22007I1 = (AbstractC22007I1) c19964f.f64587a;
                if (abstractC22007I1 != null) {
                    ApproveCollabUpsellViewModel approveCollabUpsellViewModel2 = approveCollabUpsellFragment.f39829h;
                    abstractC22007I1.setTitle((approveCollabUpsellViewModel2 == null || (socialProfile2 = approveCollabUpsellViewModel2.getSocialProfile()) == null) ? null : socialProfile2.getTitle());
                }
                AbstractC22007I1 abstractC22007I2 = (AbstractC22007I1) c19964f.f64587a;
                if (abstractC22007I2 != null) {
                    ApproveCollabUpsellViewModel approveCollabUpsellViewModel3 = approveCollabUpsellFragment.f39829h;
                    if (approveCollabUpsellViewModel3 != null && (socialProfile = approveCollabUpsellViewModel3.getSocialProfile()) != null) {
                        imageUrl = socialProfile.getImageUrl();
                    }
                    abstractC22007I2.setImageUrl(imageUrl);
                }
                AbstractC22007I1 abstractC22007I3 = (AbstractC22007I1) c19964f.f64587a;
                if (abstractC22007I3 != null) {
                    abstractC22007I3.m11694n();
                }
                approveCollabUpsellFragment.m19159e1().m11694n();
                return Unit.f64582a;
            default:
                return PageViewState._init_$lambda$3((InterfaceC21233l) this.f2534b, (PageViewState) this.f2535c, (PageViewResult) obj);
        }
    }
}
