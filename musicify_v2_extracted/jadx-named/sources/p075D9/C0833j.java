package p075D9;

import android.os.RemoteException;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import com.apple.android.music.model.BaseContentItem;
import p083Dh.InterfaceC0873e;
import p196J4.C2694e1;
import p196J4.InterfaceC2770r;
import p259M6.C3651d;
import p987z3.C25715P;

/* JADX INFO: renamed from: D9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0833j implements InterfaceC0873e, C2694e1.c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f2815a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2816b;

    public /* synthetic */ C0833j(Object obj, Object obj2) {
        this.f2815a = obj;
        this.f2816b = obj2;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        C10530b c10530b = (C10530b) obj;
        RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = (RemoveOfflineAvailableMLAction) this.f2815a;
        removeOfflineAvailableMLAction.getClass();
        if (c10530b.m15175b() || c10530b.m15174a() == null || !((BaseContentItem) c10530b.m15174a()).isDownloaded()) {
            return;
        }
        removeOfflineAvailableMLAction.m16892p((C3651d) this.f2816b, true);
    }

    @Override // p196J4.C2694e1.c
    /* JADX INFO: renamed from: e */
    public void mo829e(InterfaceC2770r interfaceC2770r, int i10) throws RemoteException {
        interfaceC2770r.mo4439p0(((C2694e1) this.f2815a).f8594c, i10, ((C25715P) this.f2816b).mo8945c());
    }
}
