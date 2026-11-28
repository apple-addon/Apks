package F7;

import Nj.M0;
import android.net.Uri;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.navigation.deeplink.C3835d;
import kotlin.Pair;
import kotlin.Unit;
import p507z1.C7036y;

/* JADX INFO: renamed from: F7.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1129h implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4000a;

    public /* synthetic */ C1129h(int i10) {
        this.f4000a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f4000a) {
            case 0:
                return Boolean.valueOf(BaseCollectionViewModel.trackDisplayItems_delegate$lambda$14$lambda$11((Pair) obj, (Pair) obj2));
            case 1:
                M0 m10 = (M0) obj;
                ei.e.a aVar = (ei.e.a) obj2;
                if (m10 != null) {
                    return m10;
                }
                if (aVar instanceof M0) {
                    return (M0) aVar;
                }
                return null;
            case 2:
                ActivityC2871t activity = (ActivityC2871t) obj2;
                kotlin.jvm.internal.l.g((Uri) obj, "<unused var>");
                kotlin.jvm.internal.l.g(activity, "activity");
                if (activity.M().Q()) {
                    int i10 = C3835d.f45606a;
                } else {
                    ComponentCallbacksC2867o componentCallbacksC2867oE = activity.M().E("b");
                    C3368b c3368b = componentCallbacksC2867oE instanceof C3368b ? (C3368b) componentCallbacksC2867oE : null;
                    if (c3368b != null) {
                        c3368b.dismissAllowingStateLoss();
                    }
                    C3368b.c cVar = new C3368b.c();
                    cVar.f40223a = activity.getString(R.string.personal_mix_error_dialog_title);
                    cVar.f40224b = activity.getString(R.string.not_subscribed_personal_mix_dialog_message);
                    cVar.f40225c = p042bi.o.p(new C3368b.d(activity.getString(R.string.ok), null));
                    C3368b.e1(cVar).show(activity.M(), "b");
                }
                return Unit.f62964a;
            default:
                L0.w wVar = (L0.w) obj;
                C7036y c7036y = (C7036y) obj2;
                Object objA = p507z1.H.a(new K1.h(c7036y.f86420a), p507z1.H.f86264s, wVar);
                Object objA2 = p507z1.H.a(new K1.j(c7036y.f86421b), p507z1.H.f86265t, wVar);
                Object objA3 = p507z1.H.a(new O1.p(c7036y.f86422c), p507z1.H.f86268x, wVar);
                K1.m mVar = K1.m.f9884c;
                Object objA4 = p507z1.H.a(c7036y.f86423d, p507z1.H.f86258m, wVar);
                p507z1.B b10 = p507z1.B.f86235c;
                Object objA5 = p507z1.H.a(c7036y.f86424e, p507z1.K.f86276a, wVar);
                K1.f fVar = K1.f.f9864d;
                return p042bi.o.p(objA, objA2, objA3, objA4, objA5, p507z1.H.a(c7036y.f86425f, p507z1.H.f86243C, wVar), p507z1.H.a(new K1.e(c7036y.f86426g), p507z1.K.f86278c, wVar), p507z1.H.a(new K1.d(c7036y.f86427h), p507z1.H.f86266u, wVar), p507z1.H.a(c7036y.f86428i, p507z1.K.f86279d, wVar));
        }
    }
}
