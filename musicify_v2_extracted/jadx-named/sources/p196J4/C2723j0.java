package p196J4;

import android.os.RemoteException;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.music.common.ActivityViewModel;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import java.util.List;
import p083Dh.InterfaceC0873e;

/* JADX INFO: renamed from: J4.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2723j0 implements C2694e1.c, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f8740a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f8741b;

    public /* synthetic */ C2723j0(Object obj, int i10) {
        this.f8740a = i10;
        this.f8741b = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) throws Throwable {
        int i10 = this.f8740a;
        Object obj2 = this.f8741b;
        switch (i10) {
            case 1:
                ((ActivityViewModel) obj2).lambda$getEditSessionItemsProcessedConsumer$0((C10512f) obj);
                break;
            default:
                ((LibraryPrimaryViewModel) obj2).lambda$refreshHeaders$3((List) obj);
                break;
        }
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4432f1(((C2694e1) this.f8741b).f8594c, i10);
    }
}
