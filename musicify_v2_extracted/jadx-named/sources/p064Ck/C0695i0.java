package p064Ck;

import androidx.room.C9459B;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import com.apple.android.music.p586ui.modal.C15369E;
import com.apple.android.music.p586ui.modal.C15402V;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p279N5.C3861P;
import p418U.InterfaceC6502E;
import p424U5.C6644e;
import p438V0.InterfaceC6967M;
import p609e.AbstractC18209t;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: Ck.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0695i0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2354a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2355b;

    public /* synthetic */ C0695i0(Object obj, int i10) {
        this.f2354a = i10;
        this.f2355b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        int i10 = 2;
        Object obj2 = this.f2355b;
        switch (this.f2354a) {
            case 0:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9340F(Float.intBitsToFloat((int) (((C0713r0) obj2).m1257e() & 4294967295L)));
                return Unit.f64582a;
            case 1:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30468h((String) obj2, semantics);
                return Unit.f64582a;
            case 2:
                InterfaceC21052c it = (InterfaceC21052c) obj;
                C19981l.m26525g(it, "it");
                C9459B c9459b = (C9459B) obj2;
                c9459b.getClass();
                int i11 = c9459b.f34127g;
                if (1 <= i11) {
                    int i12 = 1;
                    while (true) {
                        int i13 = c9459b.f34126f[i12];
                        if (i13 == 1) {
                            it.mo13838B(i12);
                        } else if (i13 == 2) {
                            it.mo13848y(i12, c9459b.f34122b[i12]);
                        } else if (i13 == 3) {
                            it.mo13843f(i12, c9459b.f34123c[i12]);
                        } else if (i13 == 4) {
                            String str = c9459b.f34124d[i12];
                            if (str == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            it.mo13840J(i12, str);
                        } else if (i13 == 5) {
                            byte[] bArr = c9459b.f34125e[i12];
                            if (bArr == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            it.mo13837A(i12, bArr);
                        }
                        if (i12 != i11) {
                            i12++;
                        }
                    }
                }
                return Unit.f64582a;
            case 3:
                AbstractC18209t addCallback = (AbstractC18209t) obj;
                int i14 = ICloudMemberEnterPasswordFragment.f44646e;
                C19981l.m26525g(addCallback, "$this$addCallback");
                ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = (ICloudMemberEnterPasswordFragment) obj2;
                String string = iCloudMemberEnterPasswordFragment.getString(R.string.family_cancel_inline_add_dialog_body);
                String string2 = iCloudMemberEnterPasswordFragment.getString(R.string.sdcard_dialog_negative_btn);
                C19981l.m26524f(string2, "getString(...)");
                C15402V.b bVar = new C15402V.b(string2, (InterfaceC21222a) null, 6);
                String string3 = iCloudMemberEnterPasswordFragment.getString(R.string.sdcard_dialog_positive_btn);
                C19981l.m26524f(string3, "getString(...)");
                iCloudMemberEnterPasswordFragment.showAlertDialog(new C15402V(null, string, C10076o.m14390t(bVar, new C15402V.b(string3, new C3861P(iCloudMemberEnterPasswordFragment, i10), i10)), null, 57));
                return Unit.f64582a;
            case 4:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i15 = InternalDebugSettingsFragment.f50743l0;
                MediaPlaybackPreferences.FlavorSelection flavorSelection = zBooleanValue ? MediaPlaybackPreferences.FlavorSelection.LOWHIGH : MediaPlaybackPreferences.FlavorSelection.DISABLED;
                InternalDebugSettingsFragment.m18999u1().settFlavorModeSelected(flavorSelection);
                ((InternalDebugSettingsFragment) obj2).f50757b.setValue(flavorSelection);
                return Unit.f64582a;
            default:
                InterfaceC6502E LazyColumnBottomSheet = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumnBottomSheet, "$this$LazyColumnBottomSheet");
                List list = (List) obj2;
                if (!list.isEmpty()) {
                    InterfaceC6502E.m8743d(LazyColumnBottomSheet, list.size(), new C6644e(list, 7), new C1852h(-1764177604, new C15369E(list), true), 4);
                }
                return Unit.f64582a;
        }
    }
}
