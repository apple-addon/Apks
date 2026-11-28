package com.apple.android.music.library2;

import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10449r;
import com.apple.android.music.C13447p0;
import com.apple.android.music.C15655x0;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.EnumC15595x;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.InterfaceC15616c;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0002c;
import p000A.C0004e;
import p067D1.C0767v;
import p122Fd.C1415b;
import p296O2.AbstractC4310e;
import p347Qb.C4777a;
import p355Qj.C4901y0;
import p712ja.C19418a1;
import p803oi.InterfaceC21222a;
import p829q8.AbstractC22226V0;
import p829q8.AbstractC22481j8;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\b\u0004*\u0001\u0012\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;", "Lcom/airbnb/epoxy/r;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lkotlin/Function0;", "", "canLoadContent", "", "showNetworkErrorPage", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/viewmodel/c;Loi/a;Loi/a;)V", "buildModels", "()V", "Landroid/content/Context;", "Lcom/apple/android/music/viewmodel/c;", "Loi/a;", "com/apple/android/music/library2/LibraryUpsellEpoxyController$a", "upsellItem", "Lcom/apple/android/music/library2/LibraryUpsellEpoxyController$a;", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class LibraryUpsellEpoxyController extends AbstractC10449r {
    public static final int $stable = 8;
    private final InterfaceC21222a<Boolean> canLoadContent;
    private final Context context;
    private final InterfaceC15616c notifyActivityOfChanges;
    private final InterfaceC21222a<Unit> showNetworkErrorPage;
    private final C12821a upsellItem;

    /* JADX INFO: renamed from: com.apple.android.music.library2.LibraryUpsellEpoxyController$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12821a extends BaseCollectionItemView {
        public C12821a() {
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            String string = LibraryUpsellEpoxyController.this.context.getString(C19981l.m26521c(AccountStoreInterface.StoreFrontID.STOREFRONTID_US.getStoreFrontId(), C0767v.m1394e().m26799k()) ? R.string.library_upsell_body_us : R.string.library_upsell_body);
            C19981l.m26524f(string, "getString(...)");
            return string;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            String string;
            String str;
            C4901y0 c4901y0 = C19418a1.f62235H;
            AbstractC4310e abstractC4310e = (AbstractC4310e) c4901y0.getValue();
            String str2 = "";
            if (abstractC4310e == null || (string = (String) abstractC4310e.mo6534c(C19418a1.f62251o)) == null) {
                string = "";
            }
            int length = string.length();
            LibraryUpsellEpoxyController libraryUpsellEpoxyController = LibraryUpsellEpoxyController.this;
            if (length == 0) {
                string = libraryUpsellEpoxyController.context.getString(R.string.default_welcome_button_notrial);
            }
            if (C19418a1.m25763d()) {
                AbstractC4310e abstractC4310e2 = (AbstractC4310e) c4901y0.getValue();
                if (abstractC4310e2 != null && (str = (String) abstractC4310e2.mo6534c(C19418a1.f62252p)) != null) {
                    str2 = str;
                }
                string = str2.length() == 0 ? libraryUpsellEpoxyController.context.getString(R.string.default_welcome_button) : str2;
            }
            C4777a.f15977a.getClass();
            if (!C4777a.m7057k()) {
                return string;
            }
            String string2 = libraryUpsellEpoxyController.context.getString(R.string.sign_in);
            C19981l.m26522d(string2);
            return string2;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            String string = LibraryUpsellEpoxyController.this.context.getString(R.string.library_upsell_title);
            C19981l.m26524f(string, "getString(...)");
            return string;
        }
    }

    public LibraryUpsellEpoxyController(Context context, InterfaceC15616c notifyActivityOfChanges, InterfaceC21222a<Boolean> canLoadContent, InterfaceC21222a<Unit> interfaceC21222a) {
        C19981l.m26525g(context, "context");
        C19981l.m26525g(notifyActivityOfChanges, "notifyActivityOfChanges");
        C19981l.m26525g(canLoadContent, "canLoadContent");
        this.context = context;
        this.notifyActivityOfChanges = notifyActivityOfChanges;
        this.canLoadContent = canLoadContent;
        this.showNetworkErrorPage = interfaceC21222a;
        this.upsellItem = new C12821a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$6$lambda$5(final LibraryUpsellEpoxyController libraryUpsellEpoxyController, C13447p0 c13447p0, AbstractC10432l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f38088a;
        AbstractC22481j8 abstractC22481j8 = viewDataBinding instanceof AbstractC22481j8 ? (AbstractC22481j8) viewDataBinding : null;
        if (abstractC22481j8 != null) {
            AbstractC22226V0 abstractC22226V0 = abstractC22481j8.f74425X;
            abstractC22226V0.f73002X.setEnabled(C15564i.m19436s() == EnumC15595x.NOT_CIP_ELIGIBLE);
            abstractC22226V0.f73002X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.library2.T
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LibraryUpsellEpoxyController.buildModels$lambda$6$lambda$5$lambda$4$lambda$3(this.f45451a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$6$lambda$5$lambda$4$lambda$3(LibraryUpsellEpoxyController libraryUpsellEpoxyController, View view) {
        String strMo15980x0;
        C4777a.f15977a.getClass();
        if (C4777a.m7057k()) {
            StoreListener.m19379c(new StoreListener.C15523c(null));
            return;
        }
        if (!libraryUpsellEpoxyController.canLoadContent.invoke().booleanValue()) {
            InterfaceC21222a<Unit> interfaceC21222a = libraryUpsellEpoxyController.showNetworkErrorPage;
            if (interfaceC21222a != null) {
                interfaceC21222a.invoke();
                return;
            }
            return;
        }
        Context context = libraryUpsellEpoxyController.context;
        BaseActivity baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
        if (baseActivity == null || (strMo15980x0 = baseActivity.mo15980x0()) == null) {
            strMo15980x0 = "library";
        }
        libraryUpsellEpoxyController.notifyActivityOfChanges.notifyEvent(15, new CommerceUIPageEventPayload("subscriptionoffers", strMo15980x0, "LibraryCTA"));
    }

    @Override // com.airbnb.epoxy.AbstractC10449r
    public void buildModels() {
        if (!this.context.getResources().getBoolean(R.bool.is_tablet)) {
            C15655x0 c15655x0 = new C15655x0();
            c15655x0.m14988p("header");
            String string = this.context.getString(R.string.setting_library);
            c15655x0.m14991t();
            c15655x0.f53076y = string;
            c15655x0.f38188h = new C0002c();
            add(c15655x0);
        }
        C13447p0 c13447p0 = new C13447p0();
        c13447p0.m14988p("library_upsell");
        C12821a c12821a = this.upsellItem;
        c13447p0.m14991t();
        c13447p0.f46951l = c12821a;
        c13447p0.f38188h = new C0004e(6);
        C1415b c1415b = new C1415b(this, 6);
        c13447p0.m14991t();
        c13447p0.f46950k = c1415b;
        add(c13447p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildModels$lambda$1$lambda$0(int i10, int i11, int i12) {
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int buildModels$lambda$6$lambda$2(int i10, int i11, int i12) {
        return i10;
    }
}
