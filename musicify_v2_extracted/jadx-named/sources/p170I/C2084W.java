package p170I;

import com.airbnb.epoxy.AbstractC10469w;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.social.activities.SocialWebActivity;
import p006A6.C0087m;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p195J3.InterfaceC2489b;
import p196J4.C2751n4;
import p237L3.C3454m;
import p295O1.C4303q;
import p297O3.InterfaceC4339v;
import p413Tf.InterfaceC6463e;
import p434Uf.AbstractC6765E;
import p434Uf.C6778S;
import p984z0.C25613q;

/* JADX INFO: renamed from: I.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2084W implements C0549w.a, InterfaceC0540o, InterfaceC6463e, InterfaceC4339v, InterfaceC0873e, AbstractC10469w.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6750a;

    public /* synthetic */ C2084W(int i10) {
        this.f6750a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static int m3470a(int i10, int i11, int i12) {
        return (Integer.hashCode(i10) + i11) * i12;
    }

    /* JADX INFO: renamed from: c */
    public static String m3471c(C25613q c25613q, int i10, int i11, C25613q c25613q2, boolean z10) {
        c25613q.mo31810P(i10);
        String strM6520s = C4303q.m6520s(c25613q2, i11);
        c25613q.m31917Y(z10);
        return strM6520s;
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) {
        switch (this.f6750a) {
            case 2:
                ((C2751n4) obj).mo4076G();
                break;
            case 5:
                int i10 = SocialWebActivity.f51395X0;
                ((Throwable) obj).getMessage();
                break;
            default:
                PlayerActivity.EnumC11784m enumC11784m = PlayerActivity.f42427p1;
                break;
        }
    }

    @Override // p413Tf.InterfaceC6463e
    public Object apply(Object obj) {
        C3454m c3454m = (C3454m) obj;
        c3454m.m5371l();
        return AbstractC6765E.m9125y(C6778S.m9160a(new C0087m(), c3454m.f11649l0.f16907b));
    }

    @Override // com.airbnb.epoxy.AbstractC10469w.b
    /* JADX INFO: renamed from: b */
    public int mo13b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildModels$lambda$16$lambda$15(i10, i11, i12);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    public /* synthetic */ C2084W(InterfaceC2489b.a aVar, String str, long j10, long j11) {
        this.f6750a = 1;
    }
}
