package p638f9;

import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import p067D1.C0767v;
import p296O2.AbstractC4310e;
import p355Qj.C4901y0;
import p712ja.C19418a1;

/* JADX INFO: renamed from: f9.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18429h extends BaseCollectionItemView {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18428g f59605a;

    public C18429h(C18428g c18428g) {
        this.f59605a = c18428g;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getDescription() {
        boolean zEquals = AccountStoreInterface.StoreFrontID.STOREFRONTID_US.getStoreFrontId().equals(C0767v.m1394e().m26799k());
        C18428g c18428g = this.f59605a;
        return zEquals ? c18428g.f59594d.getString(R.string.library_upsell_body_us) : c18428g.f59594d.getString(R.string.library_upsell_body);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getLabel() {
        String string;
        String str;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
        C4901y0 c4901y0 = C19418a1.f62235H;
        AbstractC4310e abstractC4310e = (AbstractC4310e) c4901y0.getValue();
        String str2 = "";
        if (abstractC4310e == null || (string = (String) abstractC4310e.mo6534c(C19418a1.f62251o)) == null) {
            string = "";
        }
        if (string.isEmpty()) {
            string = contextM15193a.getString(R.string.default_welcome_button_notrial);
        }
        if (C19418a1.m25763d()) {
            AbstractC4310e abstractC4310e2 = (AbstractC4310e) c4901y0.getValue();
            if (abstractC4310e2 != null && (str = (String) abstractC4310e2.mo6534c(C19418a1.f62252p)) != null) {
                str2 = str;
            }
            string = str2.isEmpty() ? contextM15193a.getString(R.string.default_welcome_button) : str2;
        }
        return this.f59605a.f59601l ? contextM15193a.getString(R.string.sign_in) : string;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        return this.f59605a.f59594d.getString(R.string.library_upsell_title);
    }
}
