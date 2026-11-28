package p114F5;

import android.content.Context;
import androidx.work.impl.WorkDatabase_Impl;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.p586ui.modal.C15410Z;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.mediaservices.amsuikit.pageview.PageViewKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import java.math.BigInteger;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p116F7.C1320c;
import p170I.C2131n;
import p419U0.C6543c;
import p424U5.C6649j;
import p803oi.InterfaceC21222a;
import p930wa.C24562E0;
import p930wa.C24575L;

/* JADX INFO: renamed from: F5.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1288j implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3913a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f3914b;

    public /* synthetic */ C1288j(Object obj, int i10) {
        this.f3913a = i10;
        this.f3914b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f3914b;
        switch (this.f3913a) {
            case 0:
                C1289k c1289k = (C1289k) obj;
                return BigInteger.valueOf(c1289k.f3916a).shiftLeft(32).or(BigInteger.valueOf(c1289k.f3917b)).shiftLeft(32).or(BigInteger.valueOf(c1289k.f3918c));
            case 1:
                return new C6649j((WorkDatabase_Impl) obj);
            case 2:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 3:
                return Boolean.valueOf(PlaylistEditViewModel.hidePublicSwitch_delegate$lambda$13((PlaylistEditViewModel) obj));
            case 4:
                ((C1320c) obj).invoke();
                return Unit.f64582a;
            case 5:
                return SearchLandingFragment.m18875r1((SearchLandingFragment) obj);
            case 6:
                InterfaceC21222a<Unit> interfaceC21222a = ((C15410Z) obj).f52210d;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            case 7:
                return PageViewKt.PageView$lambda$13$lambda$12$lambda$11((PageViewState) obj);
            case 8:
                return C0001b.m5e("loadUserProfileWithHandleSuggestion() failed: ", ((IllegalStateException) obj).getMessage());
            case 9:
                return C0001b.m5e("header title=", ((MediaEntity) obj).getTitle());
            case 10:
                return new C6543c(((C6543c) ((C2131n) obj).f6868b.getValue()).f22019a);
            default:
                int i10 = ReplayInAppFragment.f49762e;
                Context contextRequireContext = ((ReplayInAppFragment) obj).requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                return new C24562E0(C10076o.m14390t(C24575L.m30660b(contextRequireContext, R.drawable.top_genre_shade1), C24575L.m30660b(contextRequireContext, R.drawable.top_genre_shade2), C24575L.m30660b(contextRequireContext, R.drawable.top_genre_shade3), C24575L.m30660b(contextRequireContext, R.drawable.top_genre_shade4), C24575L.m30660b(contextRequireContext, R.drawable.top_genre_shade5), C24575L.m30660b(contextRequireContext, R.drawable.top_genre_shade6), C24575L.m30660b(contextRequireContext, R.drawable.top_genre_shade7), C24575L.m30660b(contextRequireContext, R.drawable.top_genre_shade8)), C10076o.m14390t(C24575L.m30660b(contextRequireContext, R.drawable.remember_last_year_bottom_shade1), C24575L.m30660b(contextRequireContext, R.drawable.remember_last_year_bottom_shade2), C24575L.m30660b(contextRequireContext, R.drawable.remember_last_year_bottom_shade3)));
        }
    }
}
