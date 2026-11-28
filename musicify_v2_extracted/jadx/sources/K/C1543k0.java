package K;

import I.C1263s0;
import I.C1265t0;
import I.C1273x0;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment;
import kotlin.Unit;
import p252m1.C5479x0;
import p291o1.C5567i;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: K.k0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1543k0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f9721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f9722c;

    public /* synthetic */ C1543k0(Object obj, int i10, Object obj2) {
        this.f9720a = i10;
        this.f9721b = obj;
        this.f9722c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [T, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() {
        int i10 = 3;
        Object obj = this.f9722c;
        Object obj2 = this.f9721b;
        switch (this.f9720a) {
            case 0:
                ((kotlin.jvm.internal.F) obj2).f62969a = C5567i.a((C1545l0) obj, C5479x0.f65013a);
                return Unit.f62964a;
            case 1:
                int i11 = IcloudMemberInviteOptionsFragment.f43438f;
                IcloudMemberInviteOptionsFragment.a aVar = (IcloudMemberInviteOptionsFragment.a) ((InterfaceC7000t0) obj).getValue();
                IcloudMemberInviteOptionsFragment icloudMemberInviteOptionsFragment = (IcloudMemberInviteOptionsFragment) obj2;
                icloudMemberInviteOptionsFragment.getClass();
                int i12 = IcloudMemberInviteOptionsFragment.d.f43443a[aVar.ordinal()];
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
                        p033b9.d0.x1(icloudMemberInviteOptionsFragment, string, z10, arguments3 != null ? arguments3.getString(com.apple.android.music.utils.G.f51106c) : null, new C1263s0(icloudMemberInviteOptionsFragment, i10), new C1265t0(icloudMemberInviteOptionsFragment, i10), new C1273x0(icloudMemberInviteOptionsFragment, 3), 12);
                    }
                } else {
                    if (i12 != 2) {
                        throw new p020ai.n();
                    }
                    M9.p.p(E1.M.g(icloudMemberInviteOptionsFragment), R.id.family_member_enter_password_fragment, icloudMemberInviteOptionsFragment.getArguments(), null, null, 12);
                }
                return Unit.f62964a;
            default:
                return Integer.valueOf(p347qi.a.b(com.apple.android.music.utils.f1.c(((TextView) obj2).getTextSize(), (Context) obj)));
        }
    }
}
