package com.apple.android.music.library2;

import Qj.y0;
import android.content.Context;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.airbnb.epoxy.AbstractC3235l;
import com.apple.android.music.C3844p0;
import com.apple.android.music.C4193x0;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.BaseCollectionItemView;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.EnumC4182x;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.payloads.CommerceUIPageEventPayload;
import kotlin.Metadata;
import kotlin.Unit;
import p202ja.a1;
import p338q8.AbstractC5959j8;
import p338q8.V0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000-\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\b\u0004*\u0001\u0012\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011R\u001c\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/library2/LibraryUpsellEpoxyController;", "Lcom/airbnb/epoxy/r;", "Landroid/content/Context;", "context", "Lcom/apple/android/music/viewmodel/c;", "notifyActivityOfChanges", "Lkotlin/Function0;", "", "canLoadContent", "", "showNetworkErrorPage", "<init>", "(Landroid/content/Context;Lcom/apple/android/music/viewmodel/c;Loi/a;Loi/a;)V", "buildModels", "()V", "Landroid/content/Context;", "Lcom/apple/android/music/viewmodel/c;", "Loi/a;", "com/apple/android/music/library2/LibraryUpsellEpoxyController$a", "upsellItem", "Lcom/apple/android/music/library2/LibraryUpsellEpoxyController$a;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LibraryUpsellEpoxyController extends com.airbnb.epoxy.r {
    public static final int $stable = 8;
    private final p308oi.a<Boolean> canLoadContent;
    private final Context context;
    private final com.apple.android.music.viewmodel.c notifyActivityOfChanges;
    private final p308oi.a<Unit> showNetworkErrorPage;
    private final a upsellItem;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends BaseCollectionItemView {
        public a() {
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getDescription() {
            String string = LibraryUpsellEpoxyController.this.context.getString(kotlin.jvm.internal.l.c(AccountStoreInterface.StoreFrontID.STOREFRONTID_US.getStoreFrontId(), D1.v.e().k()) ? R.string.library_upsell_body_us : R.string.library_upsell_body);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            return string;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            String string;
            String str;
            y0 y0Var = a1.f60657H;
            O2.e eVar = (O2.e) y0Var.getValue();
            String str2 = "";
            if (eVar == null || (string = (String) eVar.c(a1.f60672o)) == null) {
                string = "";
            }
            int length = string.length();
            LibraryUpsellEpoxyController libraryUpsellEpoxyController = LibraryUpsellEpoxyController.this;
            if (length == 0) {
                string = libraryUpsellEpoxyController.context.getString(R.string.default_welcome_button_notrial);
            }
            if (a1.d()) {
                O2.e eVar2 = (O2.e) y0Var.getValue();
                if (eVar2 != null && (str = (String) eVar2.c(a1.f60673p)) != null) {
                    str2 = str;
                }
                string = str2.length() == 0 ? libraryUpsellEpoxyController.context.getString(R.string.default_welcome_button) : str2;
            }
            Qb.a.f15781a.getClass();
            if (!Qb.a.k()) {
                return string;
            }
            String string2 = libraryUpsellEpoxyController.context.getString(R.string.sign_in);
            kotlin.jvm.internal.l.d(string2);
            return string2;
        }

        @Override // com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getTitle() {
            String string = LibraryUpsellEpoxyController.this.context.getString(R.string.library_upsell_title);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            return string;
        }
    }

    public LibraryUpsellEpoxyController(Context context, com.apple.android.music.viewmodel.c notifyActivityOfChanges, p308oi.a<Boolean> canLoadContent, p308oi.a<Unit> aVar) {
        kotlin.jvm.internal.l.g(context, "context");
        kotlin.jvm.internal.l.g(notifyActivityOfChanges, "notifyActivityOfChanges");
        kotlin.jvm.internal.l.g(canLoadContent, "canLoadContent");
        this.context = context;
        this.notifyActivityOfChanges = notifyActivityOfChanges;
        this.canLoadContent = canLoadContent;
        this.showNetworkErrorPage = aVar;
        this.upsellItem = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$6$lambda$5(final LibraryUpsellEpoxyController libraryUpsellEpoxyController, C3844p0 c3844p0, AbstractC3235l.a aVar, int i10) {
        ViewDataBinding viewDataBinding = aVar.f37500a;
        AbstractC5959j8 abstractC5959j8 = viewDataBinding instanceof AbstractC5959j8 ? (AbstractC5959j8) viewDataBinding : null;
        if (abstractC5959j8 != null) {
            V0 v9 = abstractC5959j8.f72717X;
            v9.f71294X.setEnabled(C4153i.s() == EnumC4182x.NOT_CIP_ELIGIBLE);
            v9.f71294X.setOnClickListener(new View.OnClickListener() { // from class: com.apple.android.music.library2.T
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LibraryUpsellEpoxyController.buildModels$lambda$6$lambda$5$lambda$4$lambda$3(this.f44222a, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildModels$lambda$6$lambda$5$lambda$4$lambda$3(LibraryUpsellEpoxyController libraryUpsellEpoxyController, View view) {
        String strX0;
        Qb.a.f15781a.getClass();
        if (Qb.a.k()) {
            StoreListener.c(new StoreListener.c(null));
            return;
        }
        if (!libraryUpsellEpoxyController.canLoadContent.invoke().booleanValue()) {
            p308oi.a<Unit> aVar = libraryUpsellEpoxyController.showNetworkErrorPage;
            if (aVar != null) {
                aVar.invoke();
                return;
            }
            return;
        }
        Context context = libraryUpsellEpoxyController.context;
        BaseActivity baseActivity = context instanceof BaseActivity ? (BaseActivity) context : null;
        if (baseActivity == null || (strX0 = baseActivity.x0()) == null) {
            strX0 = "library";
        }
        libraryUpsellEpoxyController.notifyActivityOfChanges.notifyEvent(15, new CommerceUIPageEventPayload("subscriptionoffers", strX0, "LibraryCTA"));
    }

    @Override // com.airbnb.epoxy.r
    public void buildModels() {
        if (!this.context.getResources().getBoolean(R.bool.is_tablet)) {
            C4193x0 c4193x0 = new C4193x0();
            c4193x0.p("header");
            String string = this.context.getString(R.string.setting_library);
            c4193x0.t();
            c4193x0.f51687y = string;
            c4193x0.f37599h = new A.c();
            add(c4193x0);
        }
        C3844p0 c3844p0 = new C3844p0();
        c3844p0.p("library_upsell");
        a aVar = this.upsellItem;
        c3844p0.t();
        c3844p0.l = aVar;
        c3844p0.f37599h = new A.e(6);
        Fd.b bVar = new Fd.b(this, 6);
        c3844p0.t();
        c3844p0.f45699k = bVar;
        add(c3844p0);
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
