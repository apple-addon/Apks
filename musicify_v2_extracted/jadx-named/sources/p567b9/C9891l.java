package p567b9;

import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import kotlin.Unit;
import kotlin.jvm.internal.C19963E;
import p032Ba.C0324k0;
import p089E1.C0953M;
import p262M9.C3671p;
import p756m0.C20448q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9891l implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36086a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36087b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f36088c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f36089d;

    public /* synthetic */ C9891l(Object obj, Object obj2, Object obj3, int i10) {
        this.f36086a = i10;
        this.f36087b = obj;
        this.f36088c = obj2;
        this.f36089d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f36089d;
        Object obj2 = this.f36088c;
        Object obj3 = this.f36087b;
        switch (this.f36086a) {
            case 0:
                int i10 = ChildAccountCreationNameFragment.f44553e;
                String str = (String) ((InterfaceC25623t0) obj2).getValue();
                String str2 = (String) ((InterfaceC25623t0) obj).getValue();
                ChildAccountCreationNameFragment childAccountCreationNameFragment = (ChildAccountCreationNameFragment) obj3;
                childAccountCreationNameFragment.getClass();
                if (str.length() == 0) {
                    childAccountCreationNameFragment.m14178w1(childAccountCreationNameFragment.getString(R.string.error_firstname_required_title), childAccountCreationNameFragment.getString(R.string.error_firstname_required_body), new C0324k0(1));
                } else if (str2.length() == 0) {
                    childAccountCreationNameFragment.m14178w1(childAccountCreationNameFragment.getString(R.string.error_lastname_required_title), childAccountCreationNameFragment.getString(R.string.error_lastname_required_body), new C0324k0(1));
                } else {
                    ChildAccount childAccountM14181y1 = childAccountCreationNameFragment.m14181y1();
                    if (childAccountM14181y1 != null) {
                        childAccountM14181y1.firstName = str;
                        childAccountM14181y1.lastName = str2;
                    }
                    C3671p.m5699p(C0953M.m1666g(childAccountCreationNameFragment), R.id.family_child_account_email_fragment, null, null, null, 14);
                }
                break;
            case 1:
                ((InterfaceC21237p) obj3).invoke((String) obj2, (String) obj);
                break;
            default:
                C20448q.m26960g((C19963E) obj3, (C19963E) obj2, (C20448q) obj);
                break;
        }
        return Unit.f64582a;
    }
}
