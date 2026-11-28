package p033b9;

import Ba.k0;
import E1.M;
import M9.p;
import com.apple.android.music.R;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationNameFragment;
import com.apple.android.music.storeapi.model.responses.icloud.ChildAccount;
import kotlin.Unit;
import kotlin.jvm.internal.E;
import p251m0.q;
import p308oi.a;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: b9.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3098l implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f35542d;

    public /* synthetic */ C3098l(Object obj, Object obj2, Object obj3, int i10) {
        this.f35539a = i10;
        this.f35540b = obj;
        this.f35541c = obj2;
        this.f35542d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f35542d;
        Object obj2 = this.f35541c;
        Object obj3 = this.f35540b;
        switch (this.f35539a) {
            case 0:
                int i10 = ChildAccountCreationNameFragment.f43335e;
                String str = (String) ((InterfaceC7000t0) obj2).getValue();
                String str2 = (String) ((InterfaceC7000t0) obj).getValue();
                ChildAccountCreationNameFragment childAccountCreationNameFragment = (ChildAccountCreationNameFragment) obj3;
                childAccountCreationNameFragment.getClass();
                if (str.length() == 0) {
                    childAccountCreationNameFragment.w1(childAccountCreationNameFragment.getString(R.string.error_firstname_required_title), childAccountCreationNameFragment.getString(R.string.error_firstname_required_body), new k0(1));
                } else if (str2.length() == 0) {
                    childAccountCreationNameFragment.w1(childAccountCreationNameFragment.getString(R.string.error_lastname_required_title), childAccountCreationNameFragment.getString(R.string.error_lastname_required_body), new k0(1));
                } else {
                    ChildAccount childAccountY1 = childAccountCreationNameFragment.y1();
                    if (childAccountY1 != null) {
                        childAccountY1.firstName = str;
                        childAccountY1.lastName = str2;
                    }
                    p.p(M.g(childAccountCreationNameFragment), R.id.family_child_account_email_fragment, null, null, null, 14);
                }
                break;
            case 1:
                ((p308oi.p) obj3).invoke((String) obj2, (String) obj);
                break;
            default:
                q.g((E) obj3, (E) obj2, (q) obj);
                break;
        }
        return Unit.f62964a;
    }
}
