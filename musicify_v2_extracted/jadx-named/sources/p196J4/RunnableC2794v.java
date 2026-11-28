package p196J4;

import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.google.firebase.messaging.FirebaseMessaging;
import p047C3.InterfaceC0540o;
import p452Ve.C7202l;
import p829q8.AbstractC22758zb;

/* JADX INFO: renamed from: J4.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC2794v implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9170a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9171b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9172c;

    public /* synthetic */ RunnableC2794v(Object obj, int i10, Object obj2) {
        this.f9170a = i10;
        this.f9171b = obj;
        this.f9172c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f9170a) {
            case 0:
                ((InterfaceC0540o) this.f9171b).accept((C2806x.a) this.f9172c);
                break;
            case 1:
                ((C2572G2) this.f9171b).f8174g.m4412P3((C2767q2.e) this.f9172c, Integer.MIN_VALUE, 1, BinderC2721i4.m4385R3(new C2802w1()));
                break;
            case 2:
                AbstractC22758zb abstractC22758zb = (AbstractC22758zb) this.f9172c;
                Integer numValueOf = Integer.valueOf(abstractC22758zb.f75773g0.getLineCount());
                ListenNowEpoxyController.C13120y c13120y = (ListenNowEpoxyController.C13120y) this.f9171b;
                c13120y.f46288a = numValueOf;
                if (c13120y.f46289b != null) {
                    c13120y.m16821a(abstractC22758zb);
                }
                break;
            default:
                ((FirebaseMessaging) this.f9171b).lambda$deleteToken$8((C7202l) this.f9172c);
                break;
        }
    }
}
