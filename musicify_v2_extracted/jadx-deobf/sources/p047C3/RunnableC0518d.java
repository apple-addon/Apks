package p047C3;

import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.storeapi.model.Account;
import com.apple.mediaservices.amskit.accounts.AccountChangedMetadata;
import com.apple.mediaservices.amskit.accounts.AccountChangedSubject;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.google.firebase.messaging.ImageDownload;
import p067D1.C0767v;
import p155H4.C1893a;
import p174I3.C2194N;
import p196J4.BinderC2721i4;
import p196J4.C2572G2;
import p196J4.C2767q2;
import p452Ve.C7202l;
import p617e7.C18245a;
import p829q8.AbstractC21898Bb;

/* JADX INFO: renamed from: C3.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0518d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1710a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1711b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1712c;

    public /* synthetic */ RunnableC0518d(Object obj, int i10, Object obj2) {
        this.f1710a = i10;
        this.f1711b = obj;
        this.f1712c = obj2;
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        String guid;
        switch (this.f1710a) {
            case 0:
                C0522f c0522f = (C0522f) this.f1711b;
                ?? Apply = ((C2194N) this.f1712c).apply(c0522f.f1739e);
                c0522f.f1739e = Apply;
                RunnableC0520e runnableC0520e = new RunnableC0520e(c0522f, 0, Apply);
                InterfaceC0546t interfaceC0546t = c0522f.f1736b;
                if (interfaceC0546t.getLooper().getThread().isAlive()) {
                    interfaceC0546t.post(runnableC0520e);
                    break;
                }
                break;
            case 1:
                ((C2572G2) this.f1711b).f8174g.m4412P3((C2767q2.e) this.f1712c, Integer.MIN_VALUE, 11, BinderC2721i4.m4385R3(new C1893a()));
                break;
            case 2:
                AbstractC21898Bb abstractC21898Bb = (AbstractC21898Bb) this.f1712c;
                Integer numValueOf = Integer.valueOf(abstractC21898Bb.f71349j0.getLineCount());
                ListenNowEpoxyController.C13062C c13062c = (ListenNowEpoxyController.C13062C) this.f1711b;
                c13062c.f46107a = numValueOf;
                if (c13062c.f46108b != null) {
                    c13062c.m16814a(abstractC21898Bb);
                }
                break;
            case 3:
                ((ImageDownload) this.f1711b).lambda$start$0((C7202l) this.f1712c);
                break;
            default:
                String str = ((C18245a) this.f1711b).f58639a;
                Account accountActiveAccount = C0767v.m1394e().m26791a().activeAccount();
                if (accountActiveAccount == null || (guid = accountActiveAccount.getGuid()) == null) {
                    guid = "";
                }
                ((AccountChangedSubject) this.f1712c).notify(new AccountChangedSubject.AccountChangedEvent(guid, new AccountChangedMetadata(AccountChangedMetadata.Type.Removed, new AccountIdentity(guid))));
                break;
        }
    }
}
