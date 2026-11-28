package p033b9;

import I.C1263s0;
import I.C1273x0;
import Nj.C1699g;
import Q9.d;
import Rb.C1876e;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.ui.modal.V;
import kotlin.Metadata;
import kotlin.Unit;
import p042bi.o;
import p308oi.a;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lb9/d0;", "Lb9/Z;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class d0 extends Z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f35500d = 0;

    public static void x1(final d0 d0Var, final String email, final boolean z10, final String str, C1263s0 c1263s0, final l lVar, C1273x0 c1273x0, int i10) {
        final a dVar = (i10 & 32) != 0 ? new d(3) : c1263s0;
        final a c1876e = (i10 & 128) != 0 ? new C1876e(2) : c1273x0;
        d0Var.getClass();
        kotlin.jvm.internal.l.g(email, "email");
        String string = d0Var.getString(R.string.family_invite_send_email_invite_dialog_title);
        String string2 = d0Var.getString(R.string.family_invite_send_email_invite_dialog_body, email);
        String string3 = d0Var.getString(R.string.cancel);
        kotlin.jvm.internal.l.f(string3, "getString(...)");
        V.b bVar = new V.b(string3, new a0(0, c1876e), 2);
        String string4 = d0Var.getString(R.string.family_invite_send_email_action_send);
        kotlin.jvm.internal.l.f(string4, "getString(...)");
        d0Var.showAlertDialog(new V(string, string2, o.t(bVar, new V.b(string4, new a() { // from class: b9.b0
            @Override // p308oi.a
            public final Object invoke() {
                int i11 = d0.f35500d;
                dVar.invoke();
                d0 d0Var2 = d0Var;
                C viewLifecycleOwner = d0Var2.getViewLifecycleOwner();
                kotlin.jvm.internal.l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C1699g.c(E.a.g(viewLifecycleOwner), null, null, new c0(d0Var2, email, z10, str, c1876e, lVar, null), 3);
                return Unit.f62964a;
            }
        }, 2)), null, 56));
    }
}
