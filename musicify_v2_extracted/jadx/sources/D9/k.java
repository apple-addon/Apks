package D9;

import C3.C1004w;
import J4.C1441o1;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.library2.J;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.google.firebase.messaging.FirebaseMessagingRegistrar;
import p326pg.u;
import p326pg.v;
import p509z3.F;
import p509z3.P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements Dh.e, C1004w.a, p326pg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2816b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f2815a = i10;
        this.f2816b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        Object obj2 = this.f2816b;
        switch (this.f2815a) {
            case 0:
                RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = (RemoveOfflineAvailableMLAction) obj2;
                removeOfflineAvailableMLAction.q(removeOfflineAvailableMLAction.f45406g, "RemoveOfflineAvailableMLAction555 ERROR there was an exception while trying to get the contentItem from an entity, most likely this has not been clear the downloaded flag ");
                break;
            case 3:
                SVMediaError updateLibraryResult = (SVMediaError) obj;
                J.a aVar = J.f44065t;
                kotlin.jvm.internal.l.g(updateLibraryResult, "updateLibraryResult");
                p080dc.c.d("BaseVM", "updateLibrary: " + updateLibraryResult.code().name(), true);
                J j10 = (J) obj2;
                j10.showLoader(false);
                j10.getLibraryViewModel().updatePullToRefreshState(false);
                if (j10.getViewLifecycleOwnerLiveData().getValue() != null) {
                    if (updateLibraryResult.code() != SVMediaError.a.NoError) {
                        updateLibraryResult.code().name();
                        SVMediaError.a aVarCode = updateLibraryResult.code();
                        kotlin.jvm.internal.l.f(aVarCode, "code(...)");
                        j10.a1(aVarCode);
                    } else {
                        j10.F();
                    }
                }
                break;
            default:
                ((Dh.e) obj2).accept((com.apple.android.medialibrary.results.l) obj);
                break;
        }
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        return FirebaseMessagingRegistrar.lambda$getComponents$0((u) this.f2816b, vVar);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        F.c cVar = (F.c) obj;
        switch (this.f2815a) {
            case 1:
                cVar.onTrackSelectionParametersChanged((P) this.f2816b);
                break;
            default:
                cVar.onPlaybackParametersChanged(((C1441o1.c) this.f2816b).f8863a.f8803g);
                break;
        }
    }
}
