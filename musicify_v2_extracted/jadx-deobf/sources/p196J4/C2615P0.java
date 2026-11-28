package p196J4;

import android.os.Bundle;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.android.billingclient.api.C10476d;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.connect.activity.ConnectPostDetailPageActivity;
import com.apple.android.music.library.LibraryBaseViewModel;
import com.apple.android.music.library.fragments.LibraryDetailsPageFragment;
import com.apple.mediaservices.amskit.purchase.google.GooglePurchaseTask;
import java.util.List;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p856rg.C22987a;
import p868s6.InterfaceC23070n;
import p987z3.C25703D;
import p987z3.InterfaceC25705F;
import tg.InterfaceC23339a;

/* JADX INFO: renamed from: J4.P0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2615P0 implements C0549w.a, InterfaceC0873e, InterfaceC23070n, InterfaceC23339a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8313a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8314b;

    public /* synthetic */ C2615P0(Object obj, int i10) {
        this.f8313a = i10;
        this.f8314b = obj;
    }

    @Override // tg.InterfaceC23339a
    /* JADX INFO: renamed from: a */
    public void mo505a(Bundle bundle) {
        ((C22987a) this.f8314b).f76861a.mo505a(bundle);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f8313a) {
            case 1:
                ConnectPostDetailPageActivity connectPostDetailPageActivity = (ConnectPostDetailPageActivity) this.f8314b;
                connectPostDetailPageActivity.f44115U0.m16160b();
                new Throwable("empty response").printStackTrace();
                connectPostDetailPageActivity.m15972R0(true);
                break;
            case 2:
                ((LibraryBaseViewModel) this.f8314b).lambda$updateLibrary$9((SVMediaError) obj);
                break;
            default:
                SwipeRefreshLayout swipeRefreshLayout = LibraryDetailsPageFragment.this.f45029X;
                if (swipeRefreshLayout != null) {
                    swipeRefreshLayout.setRefreshing(false);
                }
                break;
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC25705F.c) obj).onPlayerError((C25703D) this.f8314b);
    }

    @Override // p868s6.InterfaceC23070n
    public void onPurchasesUpdated(C10476d c10476d, List list) {
        GooglePurchaseTask.billingClient$lambda$0((GooglePurchaseTask) this.f8314b, c10476d, list);
    }
}
