package J4;

import android.os.RemoteException;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import java.util.List;

/* JADX INFO: renamed from: J4.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1415j0 implements C1391e1.c, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8642b;

    public /* synthetic */ C1415j0(Object obj, int i10) {
        this.f8641a = i10;
        this.f8642b = obj;
    }

    @Override // Dh.e
    public void accept(Object obj) throws Throwable {
        int i10 = this.f8641a;
        Object obj2 = this.f8642b;
        switch (i10) {
            case 1:
                ((ActivityViewModel) obj2).lambda$getEditSessionItemsProcessedConsumer$0((com.apple.android.medialibrary.playlist.events.f) obj);
                break;
            default:
                ((LibraryPrimaryViewModel) obj2).lambda$refreshHeaders$3((List) obj);
                break;
        }
    }

    @Override // J4.C1391e1.c
    public void e(r rVar, int i10) throws RemoteException {
        rVar.f1(((C1391e1) this.f8642b).f8499c, i10);
    }
}
