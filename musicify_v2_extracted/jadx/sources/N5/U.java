package N5;

import I.k1;
import Qj.u0;
import U5.C2438l;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.AlbumFragment;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.room.viewmodel.PidRoomViewModel;
import com.apple.android.music.utils.i1;
import java.util.ArrayList;
import java.util.NavigableMap;
import java.util.concurrent.TimeUnit;
import p202ja.C5107c;
import p202ja.L0;
import p506z0.E1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12997a;

    public /* synthetic */ U(int i10) {
        this.f12997a = i10;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f12997a) {
            case 0:
                return new C2438l();
            case 1:
                E1 e10 = p024b0.V.f34415a;
                return null;
            case 2:
                int i10 = AlbumFragment.f38618a0;
                return new ArrayList();
            case 3:
                jk.y.a aVar = new jk.y.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                aVar.b(30L, timeUnit);
                aVar.a(30L, timeUnit);
                aVar.c(15L, timeUnit);
                C5107c c5107c = C5107c.f60731a;
                Integer numQ = Gj.v.q((String) p202ja.B.b().d(p202ja.B.f60388o, "5"));
                aVar.f61524b = new k1(numQ != null ? numQ.intValue() : 5, TimeUnit.MINUTES);
                return new jk.y(aVar);
            case 4:
                return ReportConcernViewModel.mediaApi_delegate$lambda$0();
            case 5:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                int[] intArray = AppleMusicApplication.a.a().getResources().getIntArray(R.array.loose_sf_font_tracking_text_size);
                kotlin.jvm.internal.l.f(intArray, "getIntArray(...)");
                int[] intArray2 = AppleMusicApplication.a.a().getResources().getIntArray(R.array.loose_sf_font_tracking_font_units);
                kotlin.jvm.internal.l.f(intArray2, "getIntArray(...)");
                return (NavigableMap) i1.f51304e.invoke(intArray, intArray2);
            case 6:
                L0 l10 = L0.f60507a;
                return Q0.E(L0.a().c(L0.f60515i, Boolean.FALSE), L0.f60508b, u0.a.f16218a, Boolean.valueOf(L0.f()));
            default:
                return PidRoomViewModel.mSeeAllResult_delegate$lambda$0();
        }
    }
}
