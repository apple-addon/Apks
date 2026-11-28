package J4;

import C3.C1004w;
import android.os.Bundle;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.connect.activity.ConnectPostDetailPageActivity;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask;
import java.util.List;
import p377s6.InterfaceC6270n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P0 implements C1004w.a, Dh.e, InterfaceC6270n, p405tg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8221b;

    public /* synthetic */ P0(Object obj, int i10) {
        this.f8220a = i10;
        this.f8221b = obj;
    }

    @Override // p405tg.a
    public void a(Bundle bundle) {
        ((p366rg.a) this.f8221b).f75135a.a(bundle);
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f8220a) {
            case 1:
                ConnectPostDetailPageActivity connectPostDetailPageActivity = (ConnectPostDetailPageActivity) this.f8221b;
                connectPostDetailPageActivity.f42907U0.b();
                new Throwable("empty response").printStackTrace();
                connectPostDetailPageActivity.R0(true);
                break;
            case 2:
                ((LibraryBaseViewModel) this.f8221b).lambda$updateLibrary$9((SVMediaError) obj);
                break;
            default:
                SwipeRefreshLayout swipeRefreshLayout = LibraryDetailsPageFragment.this.f43803X;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                break;
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((z3.F.c) obj).onPlayerError((p509z3.D) this.f8221b);
    }

    @Override // p377s6.InterfaceC6270n
    public void onPurchasesUpdated(com.android.billingclient.api.d dVar, List list) {
        GooglePurchaseTask.billingClient$lambda$0((GooglePurchaseTask) this.f8221b, dVar, list);
    }
}
