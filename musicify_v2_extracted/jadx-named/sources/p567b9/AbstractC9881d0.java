package p567b9;

import androidx.lifecycle.InterfaceC9131C;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.p586ui.modal.C15402V;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p170I.C2147s0;
import p170I.C2162x0;
import p292Nj.C4101g;
import p345Q9.C4760d;
import p368Rb.C5059e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: b9.d0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lb9/d0;", "Lb9/Z;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class AbstractC9881d0 extends AbstractC9873Z {

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f36047d = 0;

    /* JADX INFO: renamed from: x1 */
    public static void m14182x1(final AbstractC9881d0 abstractC9881d0, final String email, final boolean z10, final String str, C2147s0 c2147s0, final InterfaceC21233l interfaceC21233l, C2162x0 c2162x0, int i10) {
        final InterfaceC21222a c4760d = (i10 & 32) != 0 ? new C4760d(3) : c2147s0;
        final InterfaceC21222a c5059e = (i10 & 128) != 0 ? new C5059e(2) : c2162x0;
        abstractC9881d0.getClass();
        C19981l.m26525g(email, "email");
        String string = abstractC9881d0.getString(R.string.family_invite_send_email_invite_dialog_title);
        String string2 = abstractC9881d0.getString(R.string.family_invite_send_email_invite_dialog_body, email);
        String string3 = abstractC9881d0.getString(R.string.cancel);
        C19981l.m26524f(string3, "getString(...)");
        C15402V.b bVar = new C15402V.b(string3, new C9875a0(0, c5059e), 2);
        String string4 = abstractC9881d0.getString(R.string.family_invite_send_email_action_send);
        C19981l.m26524f(string4, "getString(...)");
        abstractC9881d0.showAlertDialog(new C15402V(string, string2, C10076o.m14390t(bVar, new C15402V.b(string4, new InterfaceC21222a() { // from class: b9.b0
            @Override // p803oi.InterfaceC21222a
            public final Object invoke() {
                int i11 = AbstractC9881d0.f36047d;
                c4760d.invoke();
                AbstractC9881d0 abstractC9881d1 = abstractC9881d0;
                InterfaceC9131C viewLifecycleOwner = abstractC9881d1.getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C9879c0(abstractC9881d1, email, z10, str, c5059e, interfaceC21233l, null), 3);
                return Unit.f64582a;
            }
        }, 2)), null, 56));
    }
}
