package p128Fj;

import ai.C8540q;
import ai.C8541r;
import android.content.Context;
import androidx.work.impl.WorkDatabase_Impl;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.NewPlaylistViewModel;
import com.apple.android.music.p586ui.modal.C15410Z;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import com.apple.android.music.room.viewmodel.PaginatedPathRoomViewModel;
import com.apple.android.music.settings2.fragment.AccountSettingsFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.social.fragments.onboarding.ProfileSetupStepFragment;
import com.apple.android.music.songcredits2.SongCreditsFragment;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p089E1.C0953M;
import p212K.C2990Z;
import p262M9.C3671p;
import p388Sa.EnumC5771H;
import p418U.C6509L;
import p424U5.C6660u;
import p508Yb.AbstractC7972f;
import p763m7.C20584c;
import p763m7.C20587f;
import p803oi.InterfaceC21222a;
import p826q5.C21851e;
import p984z0.C25554U0;
import p985z1.C25672c;

/* JADX INFO: renamed from: Fj.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1464m implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4516a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f4517b;

    public /* synthetic */ C1464m(Object obj, int i10) {
        this.f4516a = i10;
        this.f4517b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object objM11033a;
        C21851e.b bVar;
        Object obj = this.f4517b;
        switch (this.f4516a) {
            case 0:
                return obj;
            case 1:
                InterfaceC21222a<Unit> interfaceC21222a = ((C2990Z) obj).f9678o0;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Boolean.TRUE;
            case 2:
                return new C6660u((WorkDatabase_Impl) obj);
            case 3:
                return Integer.valueOf(((C6509L) obj).m8759j().mo8801k());
            case 4:
                ((AbstractC7972f) obj).dismissAlertDialog();
                return Unit.f64582a;
            case 5:
                return (C25672c) obj;
            case 6:
                return ((Iterable) obj).iterator();
            case 7:
                return NewPlaylistViewModel.result_delegate$lambda$1((NewPlaylistViewModel) obj);
            case 8:
                int i10 = AccountSettingsFragment.f50618U;
                AccountSettingsFragment accountSettingsFragment = (AccountSettingsFragment) obj;
                C3671p.m5699p(C0953M.m1666g(accountSettingsFragment), R.id.settings_notifications, null, accountSettingsFragment.f50625b, null, 10);
                return Unit.f64582a;
            case 9:
                int i11 = InternalDebugSettingsFragment.f50743l0;
                try {
                    objM11033a = C0767v.m1394e().m26793e().getCookieForUser("itfe", -1L);
                    break;
                } catch (Throwable th2) {
                    objM11033a = C8541r.m11033a(th2);
                }
                String str = (String) (objM11033a instanceof C8540q.a ? null : objM11033a);
                if (str == null) {
                    str = "";
                }
                ((InternalDebugSettingsFragment) obj).m19002v1().showTextInputDialog(EnumC5771H.INTERNAL_FEATURES, str);
                return Unit.f64582a;
            case 10:
                ((ProfileSetupStepFragment) obj).dismiss();
                return Unit.f64582a;
            case 11:
                InterfaceC21222a<Unit> interfaceC21222a2 = ((C15410Z) obj).f52210d;
                if (interfaceC21222a2 != null) {
                    interfaceC21222a2.invoke();
                }
                return Unit.f64582a;
            case 12:
                int i12 = SongCreditsFragment.f51896d;
                SongCreditsFragment songCreditsFragment = (SongCreditsFragment) obj;
                FloatingElementsViewModel floatingElementsViewModel = songCreditsFragment.getFloatingElementsViewModel();
                int i13 = C20587f.f66800k;
                int color = songCreditsFragment.requireContext().getColor(R.color.credits_page_background_color);
                C20584c.f66765g.getClass();
                floatingElementsViewModel.propagate(new C20587f(C20584c.a.m27130b(color, null), color, color, color, 0));
                return Unit.f64582a;
            case 13:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 14:
                C21851e c21851e = (C21851e) obj;
                if (c21851e.f71082b == null || !c21851e.f71084d) {
                    bVar = new C21851e.b(c21851e.f71081a, c21851e.f71082b, new C21851e.a(), c21851e.f71083c, c21851e.f71085e);
                } else {
                    Context context = c21851e.f71081a;
                    C19981l.m26525g(context, "context");
                    File noBackupFilesDir = context.getNoBackupFilesDir();
                    C19981l.m26524f(noBackupFilesDir, "getNoBackupFilesDir(...)");
                    bVar = new C21851e.b(c21851e.f71081a, new File(noBackupFilesDir, c21851e.f71082b).getAbsolutePath(), new C21851e.a(), c21851e.f71083c, c21851e.f71085e);
                }
                bVar.setWriteAheadLoggingEnabled(c21851e.f71087g);
                return bVar;
            case 15:
                int i14 = ReplayInAppFragment.f49762e;
                ((ReplayInAppFragment) obj).dismissAlertDialog();
                return Unit.f64582a;
            case 16:
                ((C25554U0) obj).m31720H();
                return Unit.f64582a;
            default:
                return PaginatedPathRoomViewModel.mPageConfig_delegate$lambda$0((PaginatedPathRoomViewModel) obj);
        }
    }
}
