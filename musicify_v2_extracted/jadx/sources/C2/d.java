package C2;

import Gf.A;
import J4.AbstractServiceC1423k3;
import J4.C1413i3;
import Ve.InterfaceC2603f;
import android.os.Build;
import android.os.ResultReceiver;
import android.view.View;
import androidx.credentials.playservices.HiddenActivity;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.e0;
import com.apple.android.music.C3613k0;
import com.apple.android.music.browse.TopChartViewModel;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.library2.LibraryEditEpoxyController;
import com.apple.android.music.o1;
import com.google.firebase.messaging.FirebaseMessaging;
import p186ie.C5063a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements InterfaceC2603f, Tf.e, Dh.e, e0, Ve.g, b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f1598a;

    public /* synthetic */ d(Object obj) {
        this.f1598a = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        ((TopChartViewModel) this.f1598a).lambda$prepareStoreData$0((Throwable) obj);
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        Throwable th2 = (Throwable) obj;
        int i10 = AbstractServiceC1423k3.f8673k;
        AbstractServiceC1423k3 abstractServiceC1423k3 = (AbstractServiceC1423k3) this.f1598a;
        abstractServiceC1423k3.getClass();
        if (Build.VERSION.SDK_INT >= 31 && C1413i3.d(th2)) {
            abstractServiceC1423k3.f8675c.post(new A(abstractServiceC1423k3, 2));
        }
        return Boolean.FALSE;
    }

    @Override // com.airbnb.epoxy.e0
    public void i(AbstractC3245w abstractC3245w, Object obj, View view, int i10) {
        LibraryEditEpoxyController.buildModels$lambda$7$lambda$6$lambda$1((LibraryEditEpoxyController) this.f1598a, (C3613k0) abstractC3245w, (AbstractC3235l.a) obj, view, i10);
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        int i10 = HiddenActivity.f30545c;
        String str = ((exc instanceof p227ke.b) && D2.a.f2539a.contains(Integer.valueOf(((p227ke.b) exc).f62858a.f52827a))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
        HiddenActivity hiddenActivity = (HiddenActivity) this.f1598a;
        ResultReceiver resultReceiver = hiddenActivity.f30546a;
        kotlin.jvm.internal.l.d(resultReceiver);
        hiddenActivity.a(resultReceiver, str, "During save password, found password failure response from one tap " + exc.getMessage());
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        AlbumPageController.buildHeaderModelInternal$lambda$33$lambda$32$lambda$31((AlbumPageController) this.f1598a, (o1) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        ((FirebaseMessaging) this.f1598a).lambda$handleProxiedNotificationData$5((C5063a) obj);
    }
}
