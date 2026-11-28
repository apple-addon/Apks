package C3;

import J4.C1452q2;
import J4.G2;
import J4.i4;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.storeapi.model.Account;
import com.apple.mediaservices.amskit.accounts.AccountChangedMetadata;
import com.apple.mediaservices.amskit.accounts.AccountChangedSubject;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.google.firebase.messaging.ImageDownload;
import p338q8.Bb;

/* JADX INFO: renamed from: C3.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0986d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1719c;

    public /* synthetic */ RunnableC0986d(Object obj, int i10, Object obj2) {
        this.f1717a = i10;
        this.f1718b = obj;
        this.f1719c = obj2;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        String guid;
        switch (this.f1717a) {
            case 0:
                C0988f c0988f = (C0988f) this.f1718b;
                ?? Apply = ((I3.N) this.f1719c).apply(c0988f.f1745e);
                c0988f.f1745e = Apply;
                RunnableC0987e runnableC0987e = new RunnableC0987e(c0988f, 0, Apply);
                InterfaceC1001t interfaceC1001t = c0988f.f1742b;
                if (interfaceC1001t.getLooper().getThread().isAlive()) {
                    interfaceC1001t.post(runnableC0987e);
                    break;
                }
                break;
            case 1:
                ((G2) this.f1718b).f8083g.P3((C1452q2.e) this.f1719c, Integer.MIN_VALUE, 11, i4.R3(new H4.a()));
                break;
            case 2:
                Bb bb2 = (Bb) this.f1719c;
                Integer numValueOf = Integer.valueOf(bb2.f69641j0.getLineCount());
                ListenNowEpoxyController.C c10 = (ListenNowEpoxyController.C) this.f1718b;
                c10.f44876a = numValueOf;
                if (c10.f44877b != null) {
                    c10.a(bb2);
                }
                break;
            case 3:
                ((ImageDownload) this.f1718b).lambda$start$0((Ve.l) this.f1719c);
                break;
            default:
                String str = ((p097e7.a) this.f1718b).f57124a;
                Account accountActiveAccount = D1.v.e().a().activeAccount();
                if (accountActiveAccount == null || (guid = accountActiveAccount.getGuid()) == null) {
                    guid = "";
                }
                ((AccountChangedSubject) this.f1719c).notify(new AccountChangedSubject.AccountChangedEvent(guid, new AccountChangedMetadata(AccountChangedMetadata.Type.Removed, new AccountIdentity(guid))));
                break;
        }
    }
}
