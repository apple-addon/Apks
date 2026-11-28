package D9;

import J4.C1391e1;
import J4.r;
import android.os.RemoteException;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.model.BaseContentItem;
import p509z3.P;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j implements Dh.e, C1391e1.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f2813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2814b;

    public /* synthetic */ j(Object obj, Object obj2) {
        this.f2813a = obj;
        this.f2814b = obj2;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        com.apple.android.mediaservices.utils.b bVar = (com.apple.android.mediaservices.utils.b) obj;
        RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = (RemoveOfflineAvailableMLAction) this.f2813a;
        removeOfflineAvailableMLAction.getClass();
        if (bVar.b() || bVar.a() == null || !((BaseContentItem) bVar.a()).isDownloaded()) {
            return;
        }
        removeOfflineAvailableMLAction.p((M6.d) this.f2814b, true);
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        rVar.p0(((C1391e1) this.f2813a).f8499c, i10, ((P) this.f2814b).c());
    }
}
