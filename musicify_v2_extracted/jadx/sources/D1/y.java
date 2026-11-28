package D1;

import com.apple.android.music.collection.mediaapi.fragment.ApproveCollabUpsellFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import p338q8.AbstractC5855d5;
import p338q8.I1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2536c;

    public /* synthetic */ y(Object obj, int i10, Object obj2) {
        this.f2534a = i10;
        this.f2535b = obj;
        this.f2536c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        SocialProfile socialProfile;
        SocialProfile socialProfile2;
        switch (this.f2534a) {
            case 0:
                z zVar = (z) this.f2535b;
                x xVar = (x) this.f2536c;
                A a10 = (A) obj;
                synchronized (zVar.f2537a) {
                    try {
                        if (a10.c()) {
                            zVar.f2538b.d(xVar, a10);
                        } else {
                            zVar.f2538b.e(xVar);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return Unit.f62964a;
            case 1:
                ApproveCollabUpsellFragment approveCollabUpsellFragment = (ApproveCollabUpsellFragment) this.f2535b;
                AbstractC5855d5 abstractC5855d5E1 = approveCollabUpsellFragment.e1();
                ApproveCollabUpsellViewModel approveCollabUpsellViewModel = approveCollabUpsellFragment.f38658h;
                String imageUrl = null;
                abstractC5855d5E1.r0(approveCollabUpsellViewModel != null ? approveCollabUpsellViewModel.getUpsellTitle(null) : null);
                F f10 = (F) this.f2536c;
                I1 i10 = (I1) f10.f62969a;
                if (i10 != null) {
                    ApproveCollabUpsellViewModel approveCollabUpsellViewModel2 = approveCollabUpsellFragment.f38658h;
                    i10.setTitle((approveCollabUpsellViewModel2 == null || (socialProfile2 = approveCollabUpsellViewModel2.getSocialProfile()) == null) ? null : socialProfile2.getTitle());
                }
                I1 i11 = (I1) f10.f62969a;
                if (i11 != null) {
                    ApproveCollabUpsellViewModel approveCollabUpsellViewModel3 = approveCollabUpsellFragment.f38658h;
                    if (approveCollabUpsellViewModel3 != null && (socialProfile = approveCollabUpsellViewModel3.getSocialProfile()) != null) {
                        imageUrl = socialProfile.getImageUrl();
                    }
                    i11.setImageUrl(imageUrl);
                }
                I1 i12 = (I1) f10.f62969a;
                if (i12 != null) {
                    i12.n();
                }
                approveCollabUpsellFragment.e1().n();
                return Unit.f62964a;
            default:
                return PageViewState._init_$lambda$3((p308oi.l) this.f2535b, (PageViewState) this.f2536c, (PageViewResult) obj);
        }
    }
}
