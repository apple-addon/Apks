package p388Sa;

import android.os.Bundle;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.android.music.utils.C15495G;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p292Nj.C4101g;
import p567b9.C9885f0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sa.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5794c0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19516a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19517b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f19518c;

    public /* synthetic */ C5794c0(Object obj, int i10, Object obj2) {
        this.f19516a = i10;
        this.f19517b = obj;
        this.f19518c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f19518c;
        Object obj2 = this.f19517b;
        switch (this.f19516a) {
            case 0:
                return SettingsViewModel.getAboutCategory$lambda$22((InterfaceC21233l) obj2, (SettingsViewModel) obj);
            default:
                int i10 = ICloudMemberEnterPasswordFragment.f44646e;
                ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = (ICloudMemberEnterPasswordFragment) obj2;
                if (!iCloudMemberEnterPasswordFragment.m16388y1()) {
                    iCloudMemberEnterPasswordFragment.m16386A1((String) ((InterfaceC25623t0) obj).getValue());
                } else if (!((Boolean) iCloudMemberEnterPasswordFragment.f44647d.getValue()).booleanValue()) {
                    String strM16387x1 = iCloudMemberEnterPasswordFragment.m16387x1();
                    Bundle arguments = iCloudMemberEnterPasswordFragment.getArguments();
                    String string = arguments != null ? arguments.getString("key_intent_inline_contact_pwd") : null;
                    Bundle arguments2 = iCloudMemberEnterPasswordFragment.getArguments();
                    String string2 = arguments2 != null ? arguments2.getString(C15495G.f52484c) : null;
                    if (strM16387x1 != null && strM16387x1.length() != 0 && string != null && string.length() != 0 && string2 != null && string2.length() != 0) {
                        Bundle arguments3 = iCloudMemberEnterPasswordFragment.getArguments();
                        boolean z10 = false;
                        boolean z11 = arguments3 != null && arguments3.containsKey("key_intent_has_asktobuy_enabled");
                        Bundle arguments4 = iCloudMemberEnterPasswordFragment.getArguments();
                        if (arguments4 != null && arguments4.getBoolean("key_intent_has_asktobuy_enabled")) {
                            z10 = true;
                        }
                        iCloudMemberEnterPasswordFragment.m16389z1(true);
                        InterfaceC9131C viewLifecycleOwner = iCloudMemberEnterPasswordFragment.getViewLifecycleOwner();
                        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C9885f0(iCloudMemberEnterPasswordFragment, strM16387x1, string, string2, z10, z11, null), 3);
                    }
                }
                return Unit.f64582a;
        }
    }
}
