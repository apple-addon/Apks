package Sa;

import Nj.C1699g;
import android.os.Bundle;
import com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment;
import com.apple.android.music.settings2.model.SettingsViewModel;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19271c;

    public /* synthetic */ c0(Object obj, int i10, Object obj2) {
        this.f19269a = i10;
        this.f19270b = obj;
        this.f19271c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f19271c;
        Object obj2 = this.f19270b;
        switch (this.f19269a) {
            case 0:
                return SettingsViewModel.getAboutCategory$lambda$22((p308oi.l) obj2, (SettingsViewModel) obj);
            default:
                int i10 = ICloudMemberEnterPasswordFragment.f43428e;
                ICloudMemberEnterPasswordFragment iCloudMemberEnterPasswordFragment = (ICloudMemberEnterPasswordFragment) obj2;
                if (!iCloudMemberEnterPasswordFragment.y1()) {
                    iCloudMemberEnterPasswordFragment.A1((String) ((InterfaceC7000t0) obj).getValue());
                } else if (!((Boolean) iCloudMemberEnterPasswordFragment.f43429d.getValue()).booleanValue()) {
                    String strX1 = iCloudMemberEnterPasswordFragment.x1();
                    Bundle arguments = iCloudMemberEnterPasswordFragment.getArguments();
                    String string = arguments != null ? arguments.getString("key_intent_inline_contact_pwd") : null;
                    Bundle arguments2 = iCloudMemberEnterPasswordFragment.getArguments();
                    String string2 = arguments2 != null ? arguments2.getString(com.apple.android.music.utils.G.f51106c) : null;
                    if (strX1 != null && strX1.length() != 0 && string != null && string.length() != 0 && string2 != null && string2.length() != 0) {
                        Bundle arguments3 = iCloudMemberEnterPasswordFragment.getArguments();
                        boolean z10 = false;
                        boolean z11 = arguments3 != null && arguments3.containsKey("key_intent_has_asktobuy_enabled");
                        Bundle arguments4 = iCloudMemberEnterPasswordFragment.getArguments();
                        if (arguments4 != null && arguments4.getBoolean("key_intent_has_asktobuy_enabled")) {
                            z10 = true;
                        }
                        iCloudMemberEnterPasswordFragment.z1(true);
                        androidx.lifecycle.C viewLifecycleOwner = iCloudMemberEnterPasswordFragment.getViewLifecycleOwner();
                        kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        C1699g.c(E.a.g(viewLifecycleOwner), null, null, new p033b9.f0(iCloudMemberEnterPasswordFragment, strX1, string, string2, z10, z11, null), 3);
                    }
                }
                return Unit.f62964a;
        }
    }
}
