package F7;

import E1.M;
import U.L;
import androidx.room.AbstractC2967a;
import com.apple.android.music.R;
import com.apple.android.music.account.DialogConnectorViewModel;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.utils.O;
import com.apple.android.music.utils.W;
import kotlin.Unit;
import p242la.C5382v0;
import p453w7.i0;
import p506z0.InterfaceC6995q0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4012b;

    public /* synthetic */ o(Object obj, int i10) {
        this.f4011a = i10;
        this.f4012b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f4012b;
        switch (this.f4011a) {
            case 0:
                return BaseCollectionViewModel.trackDisplayItems_delegate$lambda$14((BaseCollectionViewModel) obj);
            case 1:
                String str = ((O4.E) obj).f14607a;
                return Boolean.valueOf(str != null && O4.E.f14606v.e(str));
            case 2:
                DialogConnectorViewModel dialogConnectorViewModel = (DialogConnectorViewModel) obj;
                dialogConnectorViewModel.hideAMSAuthWithType();
                Pj.c cVar = W.f51194a;
                W.a(O.f51156a);
                dialogConnectorViewModel.cancelAction();
                return Unit.f62964a;
            case 3:
                int i10 = SocialProfileFragment.f50066g;
                M9.p.p(M.g((SocialProfileFragment) obj), R.id.social_profile_follow_fragment, null, null, null, 14);
                return Unit.f62964a;
            case 4:
                return ((AbstractC2967a.C0400a) obj).a(":memory:");
            case 5:
                p308oi.a<Unit> aVar = ((C5382v0) obj).f64200i;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
            case 6:
                L l = (L) obj;
                return Float.valueOf(l.h() == 0 ? l.i() : Float.MAX_VALUE);
            case 7:
                int i11 = i0.f80492a;
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            default:
                return Float.valueOf(((InterfaceC6995q0) obj).a());
        }
    }
}
