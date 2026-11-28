package Ck;

import K3.RunnableC1611n;
import N5.C1669u;
import Nj.C1699g;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.social.viewmodel.ProfileEditViewModel;
import java.util.HashMap;
import java.util.Set;
import java.util.UUID;
import kotlin.Unit;
import p446w0.C6465o1;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2457c;

    public /* synthetic */ z0(Object obj, int i10, Object obj2) {
        this.f2455a = i10;
        this.f2456b = obj;
        this.f2457c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        boolean z10 = true;
        char c10 = 1;
        Object obj = this.f2457c;
        Object obj2 = this.f2456b;
        switch (this.f2455a) {
            case 0:
                return Float.valueOf(((Number) ((p308oi.a) ((InterfaceC7000t0) obj2).getValue()).invoke()).floatValue() / (((Number) ((InterfaceC7000t0) obj).getValue()).floatValue() / 1000.0f));
            case 1:
                N5.Z z11 = (N5.Z) obj2;
                WorkDatabase workDatabase = z11.f13011c;
                kotlin.jvm.internal.l.f(workDatabase, "getWorkDatabase(...)");
                workDatabase.runInTransaction(new RunnableC1611n(z11, c10 == true ? 1 : 0, (UUID) obj));
                C1669u.b(z11.f13010b, z11.f13011c, z11.f13013e);
                return Unit.f62964a;
            case 2:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                ((PlaylistEditFragment) obj2).A1().clearSelectedIdsForDeletion();
                ((p308oi.l) obj).invoke(Boolean.FALSE);
                return Unit.f62964a;
            case 3:
                int i10 = LibraryComposeContentFragment.f44381U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                libraryComposeContentFragment.getLibraryViewModel().updatePinItemNewPositions();
                libraryComposeContentFragment.f();
                com.apple.android.music.metrics.b.u((Context) obj, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.DISMISS, "Done", null, null, null, null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION);
                return Unit.f62964a;
            case 4:
                return ProfileEditViewModel.postError$lambda$26((String) obj2, (Exception) obj);
            case 5:
                U.L l = (U.L) obj2;
                if (l.c()) {
                    C1699g.c((Nj.G) obj, null, null, new C6465o1(l, null), 3);
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
            default:
                return Boolean.valueOf(((Set) ((D7.r) obj2).f2741b.getValue()).contains(((D7.n) obj).f2711a));
        }
    }
}
