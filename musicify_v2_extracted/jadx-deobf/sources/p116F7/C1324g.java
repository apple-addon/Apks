package p116F7;

import ai.C8531h;
import androidx.fragment.app.ActivityC9033t;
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
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p212K.C3026l0;
import p215K2.InterfaceC3125i;
import p234L0.C3408a;
import p356R.C4907d;
import p419U0.C6544d;
import p694ic.C19137a;
import p712ja.C19370C0;
import p712ja.C19374E0;
import p723k0.C19632b;
import p740l0.C20052b1;
import p756m0.C20448q;
import p756m0.EnumC20431L;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;
import p807p0.C21320Y;
import p984z0.C25512C0;
import p985z1.C25659Q;
import p985z1.C25664W;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: F7.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1324g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4011a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4012b;

    public /* synthetic */ C1324g(Object obj, int i10) {
        this.f4011a = i10;
        this.f4012b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC20458A interfaceC20458AM26975q;
        C6544d c6544d;
        Object obj = this.f4012b;
        switch (this.f4011a) {
            case 0:
                return ((BaseCollectionViewModel) obj).getTrackDisplayItems();
            case 1:
                return ((Worker) obj).getForegroundInfo();
            case 2:
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                InterfaceC23823l<Object>[] interfaceC23823lArr = C19370C0.f61976a;
                return new C19374E0((InterfaceC3125i) C19370C0.f61979d.m5777a((AppleMusicApplication) obj, C19370C0.f61976a[2]));
            case 3:
                int i10 = ReportConcernFragment.f44140c;
                ((ReportConcernFragment) obj).finish();
                return Unit.f64582a;
            case 4:
                int i11 = LibraryRecyclerContentFragment.f45328d0;
                ((LibraryRecyclerContentFragment) obj).m16540B0();
                return Unit.f64582a;
            case 5:
                int i12 = Search2LibraryFragment.f50250o0;
                Search2LibraryFragment search2LibraryFragment = (Search2LibraryFragment) obj;
                ActivityC9033t activity = search2LibraryFragment.getActivity();
                search2LibraryFragment.getParentFragment();
                return new C19137a(activity);
            case 6:
                AccountSettingsSubscriptionFragment accountSettingsSubscriptionFragment = (AccountSettingsSubscriptionFragment) obj;
                ManageSubscriptionsBaseVM manageSubscriptionsBaseVM = accountSettingsSubscriptionFragment.f50649b;
                if (manageSubscriptionsBaseVM != null) {
                    ActivityC9033t activityC9033tRequireActivity = accountSettingsSubscriptionFragment.requireActivity();
                    C19981l.m26524f(activityC9033tRequireActivity, "requireActivity(...)");
                    manageSubscriptionsBaseVM.onCancelSubClicked(activityC9033tRequireActivity);
                }
                return Unit.f64582a;
            case 7:
                int i13 = SocialProfileFragment.f51437g;
                ((SocialProfileFragment) obj).f51440c.setValue(Boolean.FALSE);
                return Unit.f64582a;
            case 8:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 9:
                C20052b1 c20052b1 = (C20052b1) obj;
                if (!c20052b1.m26578w2()) {
                    C3026l0 c3026l0 = c20052b1.f64784c0;
                    if (c3026l0.f14548H) {
                        c3026l0.f9847X.mo8508v(7);
                    }
                }
                c20052b1.f64776U.m26981w(EnumC20431L.Selection);
                return Boolean.TRUE;
            case 10:
                return (EncryptedKeyStore) ((C20307b) obj).f65942h.getValue();
            default:
                C20448q c20448q = (C20448q) obj;
                boolean zM31988d = C25664W.m31988d(c20448q.f66388a.m26627d().f63341d);
                C25512C0 c25512c0 = c20448q.f66407t;
                if (((zM31988d && ((EnumC20431L) c25512c0.getValue()) == EnumC20431L.Cursor) || (!zM31988d && ((EnumC20431L) c25512c0.getValue()) == EnumC20431L.Selection)) && c20448q.m26970l() == null && ((Boolean) c20448q.f66399l.getValue()).booleanValue() && (interfaceC20458AM26975q = c20448q.m26975q()) != null) {
                    C6544d c6544dM28072b = C21320Y.m28072b(interfaceC20458AM26975q);
                    C6544d c6544dM5300e = C3408a.m5300e(interfaceC20458AM26975q.mo26995I(c6544dM28072b.m8824f()), c6544dM28072b.m8823e());
                    InterfaceC20458A interfaceC20458AM26975q2 = c20448q.m26975q();
                    if (interfaceC20458AM26975q2 == null) {
                        C4907d.m7142d("textLayoutCoordinates should not be null.");
                        throw new C8531h();
                    }
                    C19632b c19632bM26627d = c20448q.f66388a.m26627d();
                    if (C25664W.m31988d(c19632bM26627d.f63341d)) {
                        C6544d c6544dM26969k = c20448q.m26969k();
                        c6544d = C3408a.m5300e(interfaceC20458AM26975q2.mo26995I(c6544dM26969k.m8824f()), c6544dM26969k.m8823e());
                    } else {
                        long jMo26995I = interfaceC20458AM26975q2.mo26995I(c20448q.m26973o(true));
                        long jMo26995I2 = interfaceC20458AM26975q2.mo26995I(c20448q.m26973o(false));
                        C25659Q c25659qM26617c = c20448q.f66389b.m26617c();
                        if (c25659qM26617c == null) {
                            c6544d = C6544d.f22020e;
                        } else {
                            long j10 = c19632bM26627d.f63341d;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (interfaceC20458AM26975q2.mo26995I((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(c25659qM26617c.m31972c((int) (j10 >> 32)).f22022b)) & 4294967295L)) & 4294967295L));
                            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (interfaceC20458AM26975q2.mo26995I((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(c25659qM26617c.m31972c((int) (j10 & 4294967295L)).f22022b)) & 4294967295L)) & 4294967295L));
                            int i14 = (int) (jMo26995I >> 32);
                            int i15 = (int) (jMo26995I2 >> 32);
                            c6544d = new C6544d(Math.min(Float.intBitsToFloat(i14), Float.intBitsToFloat(i15)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i14), Float.intBitsToFloat(i15)), Math.max(Float.intBitsToFloat((int) (jMo26995I & 4294967295L)), Float.intBitsToFloat((int) (jMo26995I2 & 4294967295L))));
                        }
                    }
                    if (c6544d.m8827i(c6544dM5300e)) {
                        return c6544d.m8825g(c6544dM5300e);
                    }
                }
                return null;
        }
    }
}
