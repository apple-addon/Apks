package Nd;

import com.apple.android.music.common.r;
import com.apple.android.music.events.SnackBarEvent;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.SocialProfileStatus;
import p202ja.T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Pd.b.a, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13396c;

    public /* synthetic */ g(Object obj, int i10, Object obj2) {
        this.f13395b = obj;
        this.f13396c = obj2;
        this.f13394a = i10;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        SocialProfileStatus socialProfileStatus = (SocialProfileStatus) obj;
        r rVar = (r) this.f13395b;
        rVar.getClass();
        T0.n(true);
        SocialProfileStatus socialProfileStatus2 = SocialProfileStatus.PROFILE_NONE;
        CollectionItemView collectionItemView = (CollectionItemView) this.f13396c;
        if (socialProfileStatus != socialProfileStatus2) {
            collectionItemView.setSocialProfileFollowStatus(socialProfileStatus);
        }
        rVar.o(this.f13394a, collectionItemView);
        p248lh.b.b().f(new SnackBarEvent(W7.d.c.PROFILE_FOLLOW_REQUESTCANCEL));
    }

    @Override // Pd.b.a
    public Object d() {
        ((l) this.f13395b).f13411d.b((Hd.l) this.f13396c, this.f13394a + 1);
        return null;
    }
}
