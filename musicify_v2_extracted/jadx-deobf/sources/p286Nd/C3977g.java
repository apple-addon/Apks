package p286Nd;

import com.apple.android.music.common.C11931r;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfileStatus;
import p083Dh.InterfaceC0873e;
import p163Hd.C1949l;
import p328Pd.InterfaceC4612b;
import p465W7.C7422d;
import p712ja.C19403T0;
import p753lh.C20390b;

/* JADX INFO: renamed from: Nd.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3977g implements InterfaceC4612b.a, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13564a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f13565b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f13566c;

    public /* synthetic */ C3977g(Object obj, int i10, Object obj2) {
        this.f13565b = obj;
        this.f13566c = obj2;
        this.f13564a = i10;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        SocialProfileStatus socialProfileStatus = (SocialProfileStatus) obj;
        C11931r c11931r = (C11931r) this.f13565b;
        c11931r.getClass();
        C19403T0.m25726n(true);
        SocialProfileStatus socialProfileStatus2 = SocialProfileStatus.PROFILE_NONE;
        CollectionItemView collectionItemView = (CollectionItemView) this.f13566c;
        if (socialProfileStatus != socialProfileStatus2) {
            collectionItemView.setSocialProfileFollowStatus(socialProfileStatus);
        }
        c11931r.mo15473o(this.f13564a, collectionItemView);
        C20390b.m26863b().m26867f(new SnackBarEvent(C7422d.c.PROFILE_FOLLOW_REQUESTCANCEL));
    }

    @Override // p328Pd.InterfaceC4612b.a
    /* JADX INFO: renamed from: d */
    public Object mo4207d() {
        ((C3982l) this.f13565b).f13581d.mo6066b((C1949l) this.f13566c, this.f13564a + 1);
        return null;
    }
}
