package p120f9;

import D1.v;
import O2.e;
import Qj.y0;
import android.content.Context;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import p202ja.a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends BaseCollectionItemView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f58060a;

    public h(g gVar) {
        this.f58060a = gVar;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getDescription() {
        boolean zEquals = AccountStoreInterface.StoreFrontID.STOREFRONTID_US.getStoreFrontId().equals(v.e().k());
        g gVar = this.f58060a;
        return zEquals ? gVar.f58050d.getString(R.string.library_upsell_body_us) : gVar.f58050d.getString(R.string.library_upsell_body);
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getLabel() {
        String string;
        String str;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        y0 y0Var = a1.f60657H;
        e eVar = (e) y0Var.getValue();
        String str2 = "";
        if (eVar == null || (string = (String) eVar.c(a1.f60672o)) == null) {
            string = "";
        }
        if (string.isEmpty()) {
            string = contextA.getString(R.string.default_welcome_button_notrial);
        }
        if (a1.d()) {
            e eVar2 = (e) y0Var.getValue();
            if (eVar2 != null && (str = (String) eVar2.c(a1.f60673p)) != null) {
                str2 = str;
            }
            string = str2.isEmpty() ? contextA.getString(R.string.default_welcome_button) : str2;
        }
        return this.f58060a.l ? contextA.getString(R.string.sign_in) : string;
    }

    @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
    public final String getTitle() {
        return this.f58060a.f58050d.getString(R.string.library_upsell_title);
    }
}
