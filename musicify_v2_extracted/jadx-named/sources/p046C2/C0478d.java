package p046C2;

import android.os.Build;
import android.os.ResultReceiver;
import android.view.View;
import androidx.credentials.playservices.HiddenActivity;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10419e0;
import com.apple.android.music.C12564k0;
import com.apple.android.music.C13439o1;
import com.apple.android.music.browse.TopChartViewModel;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.library2.LibraryEditEpoxyController;
import com.google.firebase.messaging.FirebaseMessaging;
import ie.C19146a;
import ke.C19921b;
import kotlin.jvm.internal.C19981l;
import p068D2.C0772a;
import p083Dh.InterfaceC0873e;
import p145Gf.RunnableC1672A;
import p196J4.AbstractServiceC2732k3;
import p196J4.C2720i3;
import p413Tf.InterfaceC6463e;
import p452Ve.InterfaceC7196f;
import p452Ve.InterfaceC7197g;

/* JADX INFO: renamed from: C2.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0478d implements InterfaceC7196f, InterfaceC6463e, InterfaceC0873e, InterfaceC10419e0, InterfaceC7197g, InterfaceC10411b0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f1591a;

    public /* synthetic */ C0478d(Object obj) {
        this.f1591a = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        ((TopChartViewModel) this.f1591a).lambda$prepareStoreData$0((Throwable) obj);
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        Throwable th2 = (Throwable) obj;
        int i10 = AbstractServiceC2732k3.f8772k;
        AbstractServiceC2732k3 abstractServiceC2732k3 = (AbstractServiceC2732k3) this.f1591a;
        abstractServiceC2732k3.getClass();
        if (Build.VERSION.SDK_INT >= 31 && C2720i3.m4383d(th2)) {
            abstractServiceC2732k3.f8774c.post(new RunnableC1672A(abstractServiceC2732k3, 2));
        }
        return Boolean.FALSE;
    }

    @Override // com.airbnb.epoxy.InterfaceC10419e0
    /* JADX INFO: renamed from: i */
    public void mo222i(AbstractC10469w abstractC10469w, Object obj, View view, int i10) {
        LibraryEditEpoxyController.buildModels$lambda$7$lambda$6$lambda$1((LibraryEditEpoxyController) this.f1591a, (C12564k0) abstractC10469w, (AbstractC10432l.a) obj, view, i10);
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        int i10 = HiddenActivity.f30998c;
        String str = ((exc instanceof C19921b) && C0772a.f2538a.contains(Integer.valueOf(((C19921b) exc).f64474a.f54261a))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
        HiddenActivity hiddenActivity = (HiddenActivity) this.f1591a;
        ResultReceiver resultReceiver = hiddenActivity.f30999a;
        C19981l.m26522d(resultReceiver);
        hiddenActivity.m11668a(resultReceiver, str, "During save password, found password failure response from one tap " + exc.getMessage());
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        AlbumPageController.buildHeaderModelInternal$lambda$33$lambda$32$lambda$31((AlbumPageController) this.f1591a, (C13439o1) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        ((FirebaseMessaging) this.f1591a).lambda$handleProxiedNotificationData$5((C19146a) obj);
    }
}
