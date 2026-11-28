package p567b9;

import android.os.Bundle;
import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.utils.C15495G;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import p087E.C0911a;
import p089E1.C0953M;
import p262M9.C3671p;
import p292Nj.C4101g;
import p298O4.C4390w;
import p610e0.C18219d;
import p610e0.InterfaceC18222g;
import p803oi.InterfaceC21222a;
import p843r2.C22902c;
import p984z0.C25512C0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9880d implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36044a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36045b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f36046c;

    public /* synthetic */ C9880d(Object obj, int i10, Object obj2) {
        this.f36044a = i10;
        this.f36045b = obj;
        this.f36046c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        ChildAccount childAccountM14181y1;
        Bundle arguments;
        String string;
        Object obj = this.f36045b;
        Object obj2 = this.f36046c;
        switch (this.f36044a) {
            case 0:
                int i10 = ChildAccountCreationAskToBuyFragment.f44531f;
                ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment = (ChildAccountCreationAskToBuyFragment) obj;
                Bundle arguments2 = childAccountCreationAskToBuyFragment.getArguments();
                boolean z10 = false;
                if (arguments2 != null && arguments2.containsKey("intent_key_family_invitee_under18")) {
                    z10 = true;
                }
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj2;
                C25512C0 c25512c0 = childAccountCreationAskToBuyFragment.f44532e;
                if (z10) {
                    Boolean bool = (Boolean) interfaceC25623t0.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    if (!((Boolean) c25512c0.getValue()).booleanValue() && (arguments = childAccountCreationAskToBuyFragment.getArguments()) != null && (string = arguments.getString("key_intent_invitee_emailid")) != null) {
                        ChildAccount childAccountM14181y2 = childAccountCreationAskToBuyFragment.m14181y1();
                        String str = childAccountM14181y2 != null ? childAccountM14181y2.securityToken : null;
                        String string2 = arguments.getString("intent_key_family_invitee_username");
                        if (arguments.getBoolean("intent_key_send_invitation_only")) {
                            childAccountCreationAskToBuyFragment.m16372z1(true);
                            InterfaceC9131C viewLifecycleOwner = childAccountCreationAskToBuyFragment.getViewLifecycleOwner();
                            C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                            C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C9882e(childAccountCreationAskToBuyFragment, string, zBooleanValue, str, null), 3);
                        } else {
                            C4390w c4390wM1666g = C0953M.m1666g(childAccountCreationAskToBuyFragment);
                            Bundle bundleM29230a = C22902c.m29230a(new Pair("key_intent_invitee_emailid", string), new Pair("key_intent_has_asktobuy_enabled", bool), new Pair(C15495G.f52484c, str));
                            if (string2 != null) {
                                bundleM29230a.putString("key_intent_contact_display_name", string2);
                            }
                            Unit unit = Unit.f64582a;
                            C3671p.m5699p(c4390wM1666g, R.id.family_member_invite_options_fragment, bundleM29230a, null, null, 12);
                        }
                    }
                } else {
                    boolean zBooleanValue2 = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
                    if (!((Boolean) c25512c0.getValue()).booleanValue() && (childAccountM14181y1 = childAccountCreationAskToBuyFragment.m14181y1()) != null) {
                        childAccountM14181y1.setAskToBuy(zBooleanValue2);
                        childAccountCreationAskToBuyFragment.m16372z1(true);
                        InterfaceC9131C viewLifecycleOwner2 = childAccountCreationAskToBuyFragment.getViewLifecycleOwner();
                        C19981l.m26524f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                        C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner2), null, null, new C9884f(childAccountCreationAskToBuyFragment, childAccountM14181y1, null), 3);
                    }
                }
                return Unit.f64582a;
            case 1:
                return ListenNowEpoxyController.debouncedLookupInflectionPoints_delegate$lambda$0((InterfaceC9131C) obj, (ListenNowEpoxyController) obj2);
            case 2:
                ((C18219d) obj).f58582d.invoke((InterfaceC18222g) obj2);
                return Unit.f64582a;
            default:
                ((InterfaceC25623t0) obj2).setValue(Boolean.TRUE);
                ((C20227d) obj).f65544s.invoke();
                return Unit.f64582a;
        }
    }
}
