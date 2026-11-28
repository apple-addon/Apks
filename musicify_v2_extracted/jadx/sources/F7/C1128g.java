package F7;

import K.C1545l0;
import K2.InterfaceC1581i;
import androidx.fragment.app.ActivityC2871t;
import androidx.work.Worker;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.collection2.viewmodel.BaseCollectionViewModel;
import com.apple.android.music.commerce.subscription.ManageSubscriptionsBaseVM;
import com.apple.android.music.connect.fragments.ReportConcernFragment;
import com.apple.android.music.library2.LibraryRecyclerContentFragment;
import com.apple.android.music.search.fragments.viewpager.Search2LibraryFragment;
import com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragment;
import com.apple.android.music.social.fragments.SocialProfileFragment;
import com.apple.android.music.storeapi.stores.EncryptedKeyStore;
import kotlin.Unit;
import p202ja.C0;
import p202ja.E0;
import p233l0.b1;
import p251m0.L;
import p311p0.Y;
import p507z1.Q;
import p507z1.W;

/* JADX INFO: renamed from: F7.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1128g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3999b;

    public /* synthetic */ C1128g(Object obj, int i10) {
        this.f3998a = i10;
        this.f3999b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        p252m1.A aQ;
        U0.d dVar;
        Object obj = this.f3999b;
        switch (this.f3998a) {
            case 0:
                return ((BaseCollectionViewModel) obj).getTrackDisplayItems();
            case 1:
                return ((Worker) obj).getForegroundInfo();
            case 2:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                p445vi.l<Object>[] lVarArr = C0.f60403a;
                return new E0((InterfaceC1581i) C0.f60406d.a((AppleMusicApplication) obj, C0.f60403a[2]));
            case 3:
                int i10 = ReportConcernFragment.f42932c;
                ((ReportConcernFragment) obj).finish();
                return Unit.f62964a;
            case 4:
                int i11 = LibraryRecyclerContentFragment.f44101d0;
                ((LibraryRecyclerContentFragment) obj).B0();
                return Unit.f62964a;
            case 5:
                int i12 = Search2LibraryFragment.f48885o0;
                Search2LibraryFragment search2LibraryFragment = (Search2LibraryFragment) obj;
                ActivityC2871t activity = search2LibraryFragment.getActivity();
                search2LibraryFragment.getParentFragment();
                return new p184ic.a(activity);
            case 6:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj;
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f49280b;
                if (manageSubscriptionsBaseVM != null) {
                    ActivityC2871t activityC2871tRequireActivity = accountSettingsSubscriptionFragment.requireActivity();
                    kotlin.jvm.internal.l.f(activityC2871tRequireActivity, "requireActivity(...)");
                    manageSubscriptionsBaseVM.onCancelSubClicked(activityC2871tRequireActivity);
                }
                return Unit.f62964a;
            case 7:
                int i13 = SocialProfileFragment.f50066g;
                ((SocialProfileFragment) obj).f50069c.setValue(Boolean.FALSE);
                return Unit.f62964a;
            case 8:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 9:
                b1 b1Var = (b1) obj;
                if (!b1Var.w2()) {
                    C1545l0 c1545l0 = b1Var.f63163c0;
                    if (c1545l0.f14366H) {
                        c1545l0.f9735X.v(7);
                    }
                }
                b1Var.f63155U.w(L.Selection);
                return Boolean.TRUE;
            case 10:
                return (EncryptedKeyStore) ((p243lb.b) obj).f64301h.getValue();
            default:
                p251m0.q qVar = (p251m0.q) obj;
                boolean zD = W.d(qVar.f64740a.d().f61739d);
                p506z0.C0 c10 = qVar.f64758t;
                if (((zD && ((L) c10.getValue()) == L.Cursor) || (!zD && ((L) c10.getValue()) == L.Selection)) && qVar.l() == null && ((Boolean) qVar.l.getValue()).booleanValue() && (aQ = qVar.q()) != null) {
                    U0.d dVarB = Y.b(aQ);
                    U0.d dVarE = L0.a.e(aQ.I(dVarB.f()), dVarB.e());
                    p252m1.A aQ2 = qVar.q();
                    if (aQ2 == null) {
                        R.d.d("textLayoutCoordinates should not be null.");
                        throw new p020ai.h();
                    }
                    p213k0.b bVarD = qVar.f64740a.d();
                    if (W.d(bVarD.f61739d)) {
                        U0.d dVarK = qVar.k();
                        dVar = L0.a.e(aQ2.I(dVarK.f()), dVarK.e());
                    } else {
                        long jI = aQ2.I(qVar.o(true));
                        long jI2 = aQ2.I(qVar.o(false));
                        Q qC = qVar.f64741b.c();
                        if (qC == null) {
                            dVar = U0.d.f21744e;
                        } else {
                            long j10 = bVarD.f61739d;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (aQ2.I((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(qC.c((int) (j10 >> 32)).f21746b)) & 4294967295L)) & 4294967295L));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (aQ2.I((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(qC.c((int) (j10 & 4294967295L)).f21746b)) & 4294967295L)) & 4294967295L));
                            int i14 = (int) (jI >> 32);
                            int i15 = (int) (jI2 >> 32);
                            dVar = new U0.d(Math.min(Float.intBitsToFloat(i14), Float.intBitsToFloat(i15)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i14), Float.intBitsToFloat(i15)), Math.max(Float.intBitsToFloat((int) (jI & 4294967295L)), Float.intBitsToFloat((int) (jI2 & 4294967295L))));
                        }
                    }
                    if (dVar.i(dVarE)) {
                        return dVar.g(dVarE);
                    }
                }
                return null;
        }
    }
}
