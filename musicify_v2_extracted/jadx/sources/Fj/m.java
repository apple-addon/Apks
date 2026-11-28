package Fj;

import E1.M;
import K.Z;
import Sa.H;
import U.L;
import U5.C2446u;
import android.content.Context;
import androidx.work.impl.WorkDatabase_Impl;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import com.apple.android.music.songcredits2.SongCreditsFragment;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import java.io.File;
import kotlin.Unit;
import p506z0.U0;
import p507z1.C7015c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4497b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f4496a = i10;
        this.f4497b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        Object objA;
        q5.e.b bVar;
        Object obj = this.f4497b;
        switch (this.f4496a) {
            case 0:
                return obj;
            case 1:
                p308oi.a<Unit> aVar = ((Z) obj).f9566o0;
                if (aVar != null) {
                    aVar.invoke();
                }
                return Boolean.TRUE;
            case 2:
                return new C2446u((WorkDatabase_Impl) obj);
            case 3:
                return Integer.valueOf(((L) obj).j().k());
            case 4:
                ((Yb.f) obj).dismissAlertDialog();
                return Unit.f62964a;
            case 5:
                return (C7015c) obj;
            case 6:
                return ((Iterable) obj).iterator();
            case 7:
                return NewPlaylistViewModel.result_delegate$lambda$1((NewPlaylistViewModel) obj);
            case 8:
                int i10 = AccountSettingsFragment.f49250U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                M9.p.p(M.g(accountSettingsFragment), R.id.settings_notifications, null, accountSettingsFragment.f49257b, null, 10);
                return Unit.f62964a;
            case 9:
                int i11 = InternalDebugSettingsFragment.f49374l0;
                try {
                    objA = D1.v.e().e().getCookieForUser("itfe", -1L);
                    break;
                } catch (Throwable th2) {
                    objA = p020ai.r.a(th2);
                }
                String str = (String) (objA instanceof ai.q.a ? null : objA);
                if (str == null) {
                    str = "";
                }
                ((InternalDebugSettingsFragment) obj).v1().showTextInputDialog(H.INTERNAL_FEATURES, str);
                return Unit.f62964a;
            case 10:
                ((ProfileSetupStepFragment) obj).dismiss();
                return Unit.f62964a;
            case 11:
                p308oi.a<Unit> aVar2 = ((com.apple.android.music.ui.modal.Z) obj).f50834d;
                if (aVar2 != null) {
                    aVar2.invoke();
                }
                return Unit.f62964a;
            case 12:
                int i12 = SongCreditsFragment.f50525d;
                SongCreditsFragment songCreditsFragment = (SongCreditsFragment) obj;
                FloatingElementsViewModel floatingElementsViewModel = songCreditsFragment.getFloatingElementsViewModel();
                int i13 = p258m7.f.f65148k;
                int color = songCreditsFragment.requireContext().getColor(R.color.credits_page_background_color);
                p258m7.c.f65114g.getClass();
                floatingElementsViewModel.propagate(new p258m7.f(m7.c.a.b(color, null), color, color, color, 0));
                return Unit.f62964a;
            case 13:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 14:
                p335q5.e eVar = (p335q5.e) obj;
                if (eVar.f69377b == null || !eVar.f69379d) {
                    bVar = new q5.e.b(eVar.f69376a, eVar.f69377b, new q5.e.a(), eVar.f69378c, eVar.f69380e);
                } else {
                    Context context = eVar.f69376a;
                    kotlin.jvm.internal.l.g(context, "context");
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    kotlin.jvm.internal.l.f(noBackupFilesDir, "getNoBackupFilesDir(...)");
                    bVar = new q5.e.b(eVar.f69376a, new File(noBackupFilesDir, eVar.f69377b).getAbsolutePath(), new q5.e.a(), eVar.f69378c, eVar.f69380e);
                }
                bVar.setWriteAheadLoggingEnabled(eVar.f69382g);
                return bVar;
            case 15:
                int i14 = ReplayInAppFragment.f48404e;
                ((ReplayInAppFragment) obj).dismissAlertDialog();
                return Unit.f62964a;
            case 16:
                ((U0) obj).H();
                return Unit.f62964a;
            default:
                return PaginatedPathRoomViewModel.mPageConfig_delegate$lambda$0((PaginatedPathRoomViewModel) obj);
        }
    }
}
