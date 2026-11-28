package p064Ck;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import java.util.HashMap;
import java.util.Set;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p073D7.C0808n;
import p073D7.C0812r;
import p216K3.RunnableC3189n;
import p279N5.C3870Z;
import p279N5.C3907u;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p418U.C6509L;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p920w0.C24159o1;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0729z0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2454a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2455b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2456c;

    public /* synthetic */ C0729z0(Object obj, int i10, Object obj2) {
        this.f2454a = i10;
        this.f2455b = obj;
        this.f2456c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        boolean z10 = true;
        char c10 = 1;
        Object obj = this.f2456c;
        Object obj2 = this.f2455b;
        switch (this.f2454a) {
            case 0:
                return Float.valueOf(((Number) ((InterfaceC21222a) ((InterfaceC25623t0) obj2).getValue()).invoke()).floatValue() / (((Number) ((InterfaceC25623t0) obj).getValue()).floatValue() / 1000.0f));
            case 1:
                C3870Z c3870z = (C3870Z) obj2;
                WorkDatabase workDatabase = c3870z.f13175c;
                C19981l.m26524f(workDatabase, "getWorkDatabase(...)");
                workDatabase.runInTransaction(new RunnableC3189n(c3870z, c10 == true ? 1 : 0, (UUID) obj));
                C3907u.m5984b(c3870z.f13174b, c3870z.f13175c, c3870z.f13177e);
                return Unit.f64582a;
            case 2:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                ((PlaylistEditFragment) obj2).m15517A1().clearSelectedIdsForDeletion();
                ((InterfaceC21233l) obj).invoke(Boolean.FALSE);
                return Unit.f64582a;
            case 3:
                int i10 = LibraryComposeContentFragment.f45610U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                libraryComposeContentFragment.getLibraryViewModel().updatePinItemNewPositions();
                libraryComposeContentFragment.m16577f();
                EnumC13331b.m16922u((Context) obj, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DISMISS, "Done", null, null, null, null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                return Unit.f64582a;
            case 4:
                return ProfileEditViewModel.postError$lambda$26((String) obj2, (Exception) obj);
            case 5:
                C6509L c6509l = (C6509L) obj2;
                if (c6509l.mo4865c()) {
                    C4101g.m6221c((InterfaceC4052G) obj, null, null, new C24159o1(c6509l, null), 3);
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                return Boolean.valueOf(((Set) ((C0812r) obj2).f2743b.getValue()).contains(((C0808n) obj).f2713a));
        }
    }
}
