package p212K;

import ai.C8537n;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import com.apple.android.music.utils.C15495G;
import com.apple.android.music.utils.C15557f1;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import p089E1.C0953M;
import p170I.C2147s0;
import p170I.C2150t0;
import p170I.C2162x0;
import p262M9.C3671p;
import p567b9.AbstractC9881d0;
import p757m1.C20554x0;
import p786o1.C21004i;
import p803oi.InterfaceC21222a;
import p837qi.C22829a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: K.k0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3023k0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9832a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f9833b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f9834c;

    public /* synthetic */ C3023k0(Object obj, int i10, Object obj2) {
        this.f9832a = i10;
        this.f9833b = obj;
        this.f9834c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, java.lang.Object] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        int i10 = 3;
        Object obj = this.f9834c;
        Object obj2 = this.f9833b;
        switch (this.f9832a) {
            case 0:
                ((C19964F) obj2).f64587a = C21004i.m27763a((C3026l0) obj, C20554x0.f66664a);
                return Unit.f64582a;
            case 1:
                int i11 = IcloudMemberInviteOptionsFragment.f44656f;
                IcloudMemberInviteOptionsFragment.EnumC12513a enumC12513a = (IcloudMemberInviteOptionsFragment.EnumC12513a) ((InterfaceC25623t0) obj).getValue();
                IcloudMemberInviteOptionsFragment icloudMemberInviteOptionsFragment = (IcloudMemberInviteOptionsFragment) obj2;
                icloudMemberInviteOptionsFragment.getClass();
                int i12 = IcloudMemberInviteOptionsFragment.C12516d.f44661a[enumC12513a.ordinal()];
                if (i12 == 1) {
                    Bundle arguments = icloudMemberInviteOptionsFragment.getArguments();
                    String string = arguments != null ? arguments.getString("key_intent_invitee_emailid") : null;
                    if (string != null) {
                        Bundle arguments2 = icloudMemberInviteOptionsFragment.getArguments();
                        boolean z10 = false;
                        if (arguments2 != null && arguments2.getBoolean("key_intent_has_asktobuy_enabled")) {
                            z10 = true;
                        }
                        Bundle arguments3 = icloudMemberInviteOptionsFragment.getArguments();
                        AbstractC9881d0.m14182x1(icloudMemberInviteOptionsFragment, string, z10, arguments3 != null ? arguments3.getString(C15495G.f52484c) : null, new C2147s0(icloudMemberInviteOptionsFragment, i10), new C2150t0(icloudMemberInviteOptionsFragment, i10), new C2162x0(icloudMemberInviteOptionsFragment, 3), 12);
                    }
                } else {
                    if (i12 != 2) {
                        throw new C8537n();
                    }
                    C3671p.m5699p(C0953M.m1666g(icloudMemberInviteOptionsFragment), R.id.family_member_enter_password_fragment, icloudMemberInviteOptionsFragment.getArguments(), null, null, 12);
                }
                return Unit.f64582a;
            default:
                return Integer.valueOf(C22829a.m29134b(C15557f1.m19399c(((TextView) obj2).getTextSize(), (Context) obj)));
        }
    }
}
