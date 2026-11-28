package p279N5;

import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.room.viewmodel.PidRoomViewModel;
import com.apple.android.music.utils.C15566i1;
import java.util.ArrayList;
import java.util.NavigableMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1731v;
import p170I.C2124k1;
import p355Qj.InterfaceC4893u0;
import p424U5.C6651l;
import p558b0.C9643V;
import p712ja.C19367B;
import p712ja.C19388L0;
import p712ja.C19422c;
import p721jk.C19604y;
import p803oi.InterfaceC21222a;
import p984z0.C25519E1;

/* JADX INFO: renamed from: N5.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3865U implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13160a;

    public /* synthetic */ C3865U(int i10) {
        this.f13160a = i10;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f13160a) {
            case 0:
                return new C6651l();
            case 1:
                C25519E1 c25519e1 = C9643V.f34944a;
                return null;
            case 2:
                int i10 = AlbumFragment.f39787a0;
                return new ArrayList();
            case 3:
                C19604y.a aVar = new C19604y.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                aVar.m26067b(30L, timeUnit);
                aVar.m26066a(30L, timeUnit);
                aVar.m26068c(15L, timeUnit);
                C19422c c19422c = C19422c.f62311a;
                Integer numM2967q = C1731v.m2967q((String) C19367B.m25674b().m25679d(C19367B.f61960o, "5"));
                aVar.f63120b = new C2124k1(numM2967q != null ? numM2967q.intValue() : 5, TimeUnit.MINUTES);
                return new C19604y(aVar);
            case 4:
                return ReportConcernViewModel.mediaApi_delegate$lambda$0();
            case 5:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                int[] intArray = AppleMusicApplication.C10541a.m15193a().getResources().getIntArray(R.array.loose_sf_font_tracking_text_size);
                C19981l.m26524f(intArray, "getIntArray(...)");
                int[] intArray2 = AppleMusicApplication.C10541a.m15193a().getResources().getIntArray(R.array.loose_sf_font_tracking_font_units);
                C19981l.m26524f(intArray2, "getIntArray(...)");
                return (NavigableMap) C15566i1.f52685e.invoke(intArray, intArray2);
            case 6:
                C19388L0 c19388l0 = C19388L0.f62081a;
                return C12947Q0.m16667E(C19388L0.m25696a().m25678c(C19388L0.f62089i, Boolean.FALSE), C19388L0.f62082b, InterfaceC4893u0.a.f16418a, Boolean.valueOf(C19388L0.m25699f()));
            default:
                return PidRoomViewModel.mSeeAllResult_delegate$lambda$0();
        }
    }
}
