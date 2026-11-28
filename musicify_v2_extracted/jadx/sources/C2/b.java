package C2;

import C3.C1004w;
import J4.C1441o1;
import N4.v;
import N4.w;
import Uf.l0;
import Ve.InterfaceC2603f;
import android.os.ResultReceiver;
import androidx.credentials.playservices.HiddenActivity;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.airbnb.epoxy.b0;
import com.airbnb.epoxy.g0;
import com.apple.android.music.I;
import com.apple.android.music.L;
import com.apple.android.music.collection.mediaapi.controller.AlbumPageController;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorsEpoxyController;
import com.apple.android.music.medialibrary.actions.RemoveFromLibraryMLAction;
import com.apple.android.music.playback.queue.LibraryCollectionPlaybackQueueItemProvider;
import com.google.firebase.messaging.FirebaseMessaging;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements InterfaceC2603f, Dh.e, C1004w.a, b0, Ve.g, g0, Tf.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1595b;

    public /* synthetic */ b(w wVar, v vVar) {
        this.f1594a = 4;
        this.f1595b = wVar;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        switch (this.f1594a) {
            case 1:
                RemoveFromLibraryMLAction removeFromLibraryMLAction = (RemoveFromLibraryMLAction) this.f1595b;
                removeFromLibraryMLAction.getClass();
                ((Throwable) obj).getMessage();
                removeFromLibraryMLAction.a();
                break;
            default:
                ((LibraryCollectionPlaybackQueueItemProvider) this.f1595b).lambda$resolveCloudAlbumIds$0((com.apple.android.medialibrary.results.l) obj);
                break;
        }
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        p394t4.l lVar = (p394t4.l) obj;
        ((p394t4.d) this.f1595b).getClass();
        return lVar;
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        AlbumPageController.buildHeaderModelInternal$lambda$21$lambda$19((AlbumPageController) this.f1595b, (L) abstractC3245w, (AbstractC3235l.a) obj);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        F.c cVar = (F.c) obj;
        switch (this.f1594a) {
            case 2:
                cVar.onCues((l0) this.f1595b);
                break;
            default:
                cVar.onPlaybackStateChanged(((C1441o1.c) this.f1595b).f8863a.f8790A);
                break;
        }
    }

    @Override // Ve.InterfaceC2603f
    public void onFailure(Exception exc) {
        int i10 = HiddenActivity.f30545c;
        String str = ((exc instanceof p227ke.b) && D2.a.f2539a.contains(Integer.valueOf(((p227ke.b) exc).f62858a.f52827a))) ? "CREATE_INTERRUPTED" : "CREATE_UNKNOWN";
        HiddenActivity hiddenActivity = (HiddenActivity) this.f1595b;
        ResultReceiver resultReceiver = hiddenActivity.f30546a;
        kotlin.jvm.internal.l.d(resultReceiver);
        hiddenActivity.a(resultReceiver, str, "During create public key credential, fido registration failure: " + exc.getMessage());
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(AbstractC3245w abstractC3245w, Object obj, int i10) {
        CollaboratorsEpoxyController.buildModels$lambda$10$lambda$9((CollaboratorsEpoxyController) this.f1595b, (I) abstractC3245w, (AbstractC3235l.a) obj, i10);
    }

    @Override // Ve.g
    public void onSuccess(Object obj) {
        ((FirebaseMessaging) this.f1595b).lambda$setNotificationDelegationEnabled$6((Void) obj);
    }

    public /* synthetic */ b(Object obj, int i10) {
        this.f1594a = i10;
        this.f1595b = obj;
    }
}
