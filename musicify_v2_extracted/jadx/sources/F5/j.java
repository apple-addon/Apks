package F5;

import F7.C1124c;
import I.C1253n;
import U5.C2436j;
import android.content.Context;
import androidx.work.impl.WorkDatabase_Impl;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import com.apple.android.music.ui.modal.Z;
import com.apple.mediaservices.amsuikit.pageview.PageViewKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import java.math.BigInteger;
import kotlin.Unit;
import p042bi.o;
import p456wa.E0;
import p456wa.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3901b;

    public /* synthetic */ j(Object obj, int i10) {
        this.f3900a = i10;
        this.f3901b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f3901b;
        switch (this.f3900a) {
            case 0:
                k kVar = (k) obj;
                return BigInteger.valueOf(kVar.f3903a).shiftLeft(32).or(BigInteger.valueOf(kVar.f3904b)).shiftLeft(32).or(BigInteger.valueOf(kVar.f3905c));
            case 1:
                return new C2436j((WorkDatabase_Impl) obj);
            case 2:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 3:
                return Boolean.valueOf(PlaylistEditViewModel.hidePublicSwitch_delegate$lambda$13((PlaylistEditViewModel) obj));
            case 4:
                ((C1124c) obj).invoke();
                return Unit.f62964a;
            case 5:
                return SearchLandingFragment.r1((SearchLandingFragment) obj);
            case 6:
                p308oi.a<Unit> aVar = ((Z) obj).f50834d;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
            case 7:
                return PageViewKt.PageView$lambda$13$lambda$12$lambda$11((PageViewState) obj);
            case 8:
                return A.b.e("loadUserProfileWithHandleSuggestion() failed: ", ((IllegalStateException) obj).getMessage());
            case 9:
                return A.b.e("header title=", ((MediaEntity) obj).getTitle());
            case 10:
                return new U0.c(((U0.c) ((C1253n) obj).f6803b.getValue()).f21743a);
            default:
                int i10 = ReplayInAppFragment.f48404e;
                Context contextRequireContext = ((ReplayInAppFragment) obj).requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                return new E0(o.t(L.b(contextRequireContext, R.drawable.top_genre_shade1), L.b(contextRequireContext, R.drawable.top_genre_shade2), L.b(contextRequireContext, R.drawable.top_genre_shade3), L.b(contextRequireContext, R.drawable.top_genre_shade4), L.b(contextRequireContext, R.drawable.top_genre_shade5), L.b(contextRequireContext, R.drawable.top_genre_shade6), L.b(contextRequireContext, R.drawable.top_genre_shade7), L.b(contextRequireContext, R.drawable.top_genre_shade8)), o.t(L.b(contextRequireContext, R.drawable.remember_last_year_bottom_shade1), L.b(contextRequireContext, R.drawable.remember_last_year_bottom_shade2), L.b(contextRequireContext, R.drawable.remember_last_year_bottom_shade3)));
        }
    }
}
