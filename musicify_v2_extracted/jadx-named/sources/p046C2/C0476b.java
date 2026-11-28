package p046C2;

import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10411b0;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.C10568I;
import com.apple.android.music.C10577L;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController;
import com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.google.firebase.messaging.FirebaseMessaging;
import ke.C19921b;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p068D2.C0772a;
import p083Dh.InterfaceC0873e;
import p196J4.C2754o1;
import p278N4.C3842w;
import p278N4.ServiceConnectionC3841v;
import p413Tf.InterfaceC6463e;
import p434Uf.C6809l0;
import p452Ve.InterfaceC7196f;
import p452Ve.InterfaceC7197g;
import p877t4.C23269d;
import p877t4.C23277l;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: C2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0476b implements InterfaceC7196f, InterfaceC0873e, C0549w.a, InterfaceC10411b0, InterfaceC7197g, InterfaceC10423g0, InterfaceC6463e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1587a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1588b;

    public /* synthetic */ C0476b(C3842w c3842w, ServiceConnectionC3841v serviceConnectionC3841v) {
        this.f1587a = 4;
        this.f1588b = c3842w;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        switch (this.f1587a) {
            case 1:
                RemoveFromLibraryMLAction removeFromLibraryMLAction = (RemoveFromLibraryMLAction) this.f1588b;
                removeFromLibraryMLAction.getClass();
                ((Throwable) obj).getMessage();
                removeFromLibraryMLAction.mo1477a();
                break;
            default:
                ((LibraryCollectionPlaybackQueueItemProvider) this.f1588b).lambda$resolveCloudAlbumIds$0((AbstractC10525l) obj);
                break;
        }
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        C23277l c23277l = (C23277l) obj;
        ((C23269d) this.f1588b).getClass();
        return c23277l;
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        AlbumPageController.buildHeaderModelInternal$lambda$21$lambda$19((AlbumPageController) this.f1588b, (C10577L) abstractC10469w, (AbstractC10432l.a) obj);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        InterfaceC25705F.c cVar = (InterfaceC25705F.c) obj;
        switch (this.f1587a) {
            case 2:
                cVar.onCues((C6809l0) this.f1588b);
                break;
            default:
                cVar.onPlaybackStateChanged(((C2754o1.c) this.f1588b).f8969a.f8892A);
                break;
        }
    }

    @Override // p452Ve.InterfaceC7196f
    public void onFailure(Exception exc) {
        int i10 = HiddenActivity.f30998c;
        String str = ((exc instanceof C19921b) && C0772a.f2538a.contains(Integer.valueOf(((C19921b) exc).f64474a.f54261a))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
        HiddenActivity hiddenActivity = (HiddenActivity) this.f1588b;
        ResultReceiver resultReceiver = hiddenActivity.f30999a;
        C19981l.m26522d(resultReceiver);
        hiddenActivity.m11668a(resultReceiver, str, "During create public key credential, fido registration failure: " + exc.getMessage());
    }

    @Override // com.airbnb.epoxy.InterfaceC10411b0
    public void onModelBound(AbstractC10469w abstractC10469w, Object obj, int i10) {
        CollaboratorsEpoxyController.buildModels$lambda$10$lambda$9((CollaboratorsEpoxyController) this.f1588b, (C10568I) abstractC10469w, (AbstractC10432l.a) obj, i10);
    }

    @Override // p452Ve.InterfaceC7197g
    public void onSuccess(Object obj) {
        ((FirebaseMessaging) this.f1588b).lambda$setNotificationDelegationEnabled$6((Void) obj);
    }

    public /* synthetic */ C0476b(Object obj, int i10) {
        this.f1587a = i10;
        this.f1588b = obj;
    }
}
