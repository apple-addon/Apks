package Ck;

import U5.C2431e;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2356b;

    public /* synthetic */ i0(Object obj, int i10) {
        this.f2355a = i10;
        this.f2356b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        int i10 = 2;
        Object obj2 = this.f2356b;
        switch (this.f2355a) {
            case 0:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.F(Float.intBitsToFloat((int) (((r0) obj2).e() & 4294967295L)));
                return Unit.f62964a;
            case 1:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.h((String) obj2, semantics);
                return Unit.f62964a;
            case 2:
                p295o5.c it = (p295o5.c) obj;
                kotlin.jvm.internal.l.g(it, "it");
                androidx.room.B b10 = (androidx.room.B) obj2;
                b10.getClass();
                int i11 = b10.f33614g;
                if (1 <= i11) {
                    int i12 = 1;
                    while (true) {
                        int i13 = b10.f33613f[i12];
                        if (i13 == 1) {
                            it.B(i12);
                        } else if (i13 == 2) {
                            it.y(i12, b10.f33609b[i12]);
                        } else if (i13 == 3) {
                            it.f(i12, b10.f33610c[i12]);
                        } else if (i13 == 4) {
                            String str = b10.f33611d[i12];
                            if (str == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            it.J(i12, str);
                        } else if (i13 == 5) {
                            byte[] bArr = b10.f33612e[i12];
                            if (bArr == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            it.A(i12, bArr);
                        }
                        if (i12 != i11) {
                            i12++;
                        }
                    }
                }
                return Unit.f62964a;
            case 3:
                p089e.t addCallback = (p089e.t) obj;
                int i14 = ICloudMemberEnterPasswordFragment.f43428e;
                kotlin.jvm.internal.l.g(addCallback, "$this$addCallback");
                ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = (ICloudMemberEnterPasswordFragment) obj2;
                String string = iCloudMemberEnterPasswordFragment.getString(R.string.family_cancel_inline_add_dialog_body);
                String string2 = iCloudMemberEnterPasswordFragment.getString(R.string.sdcard_dialog_negative_btn);
                kotlin.jvm.internal.l.f(string2, "getString(...)");
                com.apple.android.music.ui.modal.V.b bVar = new com.apple.android.music.ui.modal.V.b(string2, (p308oi.a) null, 6);
                String string3 = iCloudMemberEnterPasswordFragment.getString(R.string.sdcard_dialog_positive_btn);
                kotlin.jvm.internal.l.f(string3, "getString(...)");
                iCloudMemberEnterPasswordFragment.showAlertDialog(new com.apple.android.music.ui.modal.V(null, string, p042bi.o.t(bVar, new com.apple.android.music.ui.modal.V.b(string3, new N5.P(iCloudMemberEnterPasswordFragment, i10), i10)), null, 57));
                return Unit.f62964a;
            case 4:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i15 = InternalDebugSettingsFragment.f49374l0;
                MediaPlaybackPreferences.FlavorSelection flavorSelection = zBooleanValue ? MediaPlaybackPreferences.FlavorSelection.LOWHIGH : MediaPlaybackPreferences.FlavorSelection.DISABLED;
                InternalDebugSettingsFragment.u1().settFlavorModeSelected(flavorSelection);
                ((InternalDebugSettingsFragment) obj2).f49388b.setValue(flavorSelection);
                return Unit.f62964a;
            default:
                U.E LazyColumnBottomSheet = (U.E) obj;
                kotlin.jvm.internal.l.g(LazyColumnBottomSheet, "$this$LazyColumnBottomSheet");
                List list = (List) obj2;
                if (!list.isEmpty()) {
                    U.E.d(LazyColumnBottomSheet, list.size(), new C2431e(list, 7), new H0.h(-1764177604, new com.apple.android.music.ui.modal.E(list), true), 4);
                }
                return Unit.f62964a;
        }
    }
}
