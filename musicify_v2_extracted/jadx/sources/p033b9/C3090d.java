package p033b9;

import E1.M;
import M9.p;
import Nj.C1699g;
import O4.C1812w;
import android.os.Bundle;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import com.apple.android.music.utils.G;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p090e0.d;
import p090e0.g;
import p242la.C5328d;
import p308oi.a;
import p352r2.c;
import p506z0.C0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: b9.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3090d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35499c;

    public /* synthetic */ C3090d(Object obj, int i10, Object obj2) {
        this.f35497a = i10;
        this.f35498b = obj;
        this.f35499c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        ChildAccount childAccountY1;
        Bundle arguments;
        String string;
        Object obj = this.f35498b;
        Object obj2 = this.f35499c;
        switch (this.f35497a) {
            case 0:
                int i10 = ChildAccountCreationAskToBuyFragment.f43313f;
                ChildAccountCreationAskToBuyFragment childAccountCreationAskToBuyFragment = (ChildAccountCreationAskToBuyFragment) obj;
                Bundle arguments2 = childAccountCreationAskToBuyFragment.getArguments();
                boolean z10 = false;
                if (arguments2 != null && arguments2.containsKey("intent_key_family_invitee_under18")) {
                    z10 = true;
                }
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj2;
                C0 c10 = childAccountCreationAskToBuyFragment.f43314e;
                if (z10) {
                    Boolean bool = (Boolean) interfaceC7000t0.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    if (!((Boolean) c10.getValue()).booleanValue() && (arguments = childAccountCreationAskToBuyFragment.getArguments()) != null && (string = arguments.getString("key_intent_invitee_emailid")) != null) {
                        ChildAccount childAccountY2 = childAccountCreationAskToBuyFragment.y1();
                        String str = childAccountY2 != null ? childAccountY2.securityToken : null;
                        String string2 = arguments.getString("intent_key_family_invitee_username");
                        if (arguments.getBoolean("intent_key_send_invitation_only")) {
                            childAccountCreationAskToBuyFragment.z1(true);
                            C viewLifecycleOwner = childAccountCreationAskToBuyFragment.getViewLifecycleOwner();
                            l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                            C1699g.c(E.a.g(viewLifecycleOwner), null, null, new C3091e(childAccountCreationAskToBuyFragment, string, zBooleanValue, str, null), 3);
                        } else {
                            C1812w c1812wG = M.g(childAccountCreationAskToBuyFragment);
                            Bundle bundleA = c.a(new Pair("key_intent_invitee_emailid", string), new Pair("key_intent_has_asktobuy_enabled", bool), new Pair(G.f51106c, str));
                            if (string2 != null) {
                                bundleA.putString("key_intent_contact_display_name", string2);
                            }
                            Unit unit = Unit.f62964a;
                            p.p(c1812wG, R.id.family_member_invite_options_fragment, bundleA, null, null, 12);
                        }
                    }
                } else {
                    boolean zBooleanValue2 = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
                    if (!((Boolean) c10.getValue()).booleanValue() && (childAccountY1 = childAccountCreationAskToBuyFragment.y1()) != null) {
                        childAccountY1.setAskToBuy(zBooleanValue2);
                        childAccountCreationAskToBuyFragment.z1(true);
                        C viewLifecycleOwner2 = childAccountCreationAskToBuyFragment.getViewLifecycleOwner();
                        l.f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
                        C1699g.c(E.a.g(viewLifecycleOwner2), null, null, new C3092f(childAccountCreationAskToBuyFragment, childAccountY1, null), 3);
                    }
                }
                return Unit.f62964a;
            case 1:
                return ListenNowEpoxyController.debouncedLookupInflectionPoints_delegate$lambda$0((C) obj, (ListenNowEpoxyController) obj2);
            case 2:
                ((d) obj).f57069d.invoke((g) obj2);
                return Unit.f62964a;
            default:
                ((InterfaceC7000t0) obj2).setValue(Boolean.TRUE);
                ((C5328d) obj).f63909s.invoke();
                return Unit.f62964a;
        }
    }
}
