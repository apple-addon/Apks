package I;

import C3.C1004w;
import C3.InterfaceC0997o;
import J3.InterfaceC1328b;
import J4.n4;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.common.activity.PlayerActivity;
import com.apple.android.music.library2.LibraryMainContentEpoxyController;
import com.apple.android.music.social.activities.SocialWebActivity;
import p506z0.C6994q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class W implements C1004w.a, InterfaceC0997o, Tf.e, O3.v, Dh.e, AbstractC3245w.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6685a;

    public /* synthetic */ W(int i10) {
        this.f6685a = i10;
    }

    public static int a(int i10, int i11, int i12) {
        return (Integer.hashCode(i10) + i11) * i12;
    }

    public static String c(C6994q c6994q, int i10, int i11, C6994q c6994q2, boolean z10) {
        c6994q.P(i10);
        String strS = O1.q.s(c6994q2, i11);
        c6994q.Y(z10);
        return strS;
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) {
        switch (this.f6685a) {
            case 2:
                ((n4) obj).G();
                break;
            case 5:
                int i10 = SocialWebActivity.f50024X0;
                ((Throwable) obj).getMessage();
                break;
            default:
                PlayerActivity.m mVar = PlayerActivity.f41235p1;
                break;
        }
    }

    @Override // Tf.e
    public Object apply(Object obj) {
        L3.m mVar = (L3.m) obj;
        mVar.l();
        return Uf.E.y(Uf.S.a(new A6.m(), mVar.f11517l0.f16697b));
    }

    @Override // com.airbnb.epoxy.AbstractC3245w.b
    public int b(int i10, int i11, int i12) {
        return LibraryMainContentEpoxyController.buildModels$lambda$16$lambda$15(i10, i11, i12);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    public /* synthetic */ W(InterfaceC1328b.a aVar, String str, long j10, long j11) {
        this.f6685a = 1;
    }
}
