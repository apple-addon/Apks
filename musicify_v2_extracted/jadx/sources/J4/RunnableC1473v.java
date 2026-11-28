package J4;

import C3.InterfaceC0997o;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.google.firebase.messaging.FirebaseMessaging;
import p338q8.AbstractC6233zb;

/* JADX INFO: renamed from: J4.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC1473v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9062c;

    public /* synthetic */ RunnableC1473v(Object obj, int i10, Object obj2) {
        this.f9060a = i10;
        this.f9061b = obj;
        this.f9062c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9060a) {
            case 0:
                ((InterfaceC0997o) this.f9061b).accept((C1483x.a) this.f9062c);
                break;
            case 1:
                ((G2) this.f9061b).f8083g.P3((C1452q2.e) this.f9062c, Integer.MIN_VALUE, 1, i4.R3(new C1480w1()));
                break;
            case 2:
                AbstractC6233zb abstractC6233zb = (AbstractC6233zb) this.f9062c;
                Integer numValueOf = Integer.valueOf(abstractC6233zb.f74065g0.getLineCount());
                ListenNowEpoxyController.C3749y c3749y = (ListenNowEpoxyController.C3749y) this.f9061b;
                c3749y.f45056a = numValueOf;
                if (c3749y.f45057b != null) {
                    c3749y.a(abstractC6233zb);
                }
                break;
            default:
                ((FirebaseMessaging) this.f9061b).lambda$deleteToken$8((Ve.l) this.f9062c);
                break;
        }
    }
}
