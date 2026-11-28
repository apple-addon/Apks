package Aa;

import E1.M;
import K.p1;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.a0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.A0;
import com.apple.android.music.collection.mediaapi.fragment.B0;
import com.apple.android.music.collection.mediaapi.fragment.C0;
import com.apple.android.music.collection.mediaapi.fragment.C3339z0;
import com.apple.android.music.collection.mediaapi.fragment.D0;
import com.apple.android.music.collection.mediaapi.fragment.E0;
import com.apple.android.music.collection.mediaapi.fragment.F0;
import com.apple.android.music.collection.mediaapi.fragment.G0;
import com.apple.android.music.collection.mediaapi.fragment.H0;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationStartFragment;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.player2.FullScreenVideoActivity.f;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileRoomFragment;
import com.apple.android.music.songcredits.SongCreditsEpoxyController;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p089e.y;
import p446w0.M4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f388b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f387a = i10;
        this.f388b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01f6  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        y yVarM0;
        p308oi.a<Unit> aVar;
        boolean z10 = true;
        int i10 = 0;
        Object obj = this.f388b;
        switch (this.f387a) {
            case 0:
                return PathRoomFragment.lockupFactory_delegate$lambda$1((PathRoomFragment) obj);
            case 1:
                Class<?> clsLoadClass = ((G5.g) obj).f5035a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                kotlin.jvm.internal.l.f(clsLoadClass, "loadClass(...)");
                Method method = clsLoadClass.getMethod("getBounds", new Class[0]);
                Method method2 = clsLoadClass.getMethod("getType", new Class[0]);
                Method method3 = clsLoadClass.getMethod("getState", new Class[0]);
                kotlin.jvm.internal.l.d(method);
                H h3 = G.f62970a;
                if (D1.c.k(method, h3.b(Rect.class)) && Modifier.isPublic(method.getModifiers())) {
                    kotlin.jvm.internal.l.d(method2);
                    Class cls = Integer.TYPE;
                    if (D1.c.k(method2, h3.b(cls)) && Modifier.isPublic(method2.getModifiers())) {
                        kotlin.jvm.internal.l.d(method3);
                        z10 = D1.c.k(method3, h3.b(cls)) && Modifier.isPublic(method3.getModifiers());
                    }
                }
                return Boolean.valueOf(z10);
            case 2:
                p1 p1Var = (p1) obj;
                return Boolean.valueOf(p1Var.f9759a.p() < p1Var.f9763e.p());
            case 3:
                int i11 = ChildAccountCreationStartFragment.f43359e;
                M9.p.p(M.g((ChildAccountCreationStartFragment) obj), R.id.family_child_account_birthday_fragment, null, null, null, 14);
                return Unit.f62964a;
            case 4:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                PlaylistEditCoverFragment playlistEditCoverFragment = (PlaylistEditCoverFragment) obj;
                try {
                    M.g(playlistEditCoverFragment).f14735b.e(R.id.action_new_playlist);
                    break;
                } catch (IllegalArgumentException unused) {
                    z10 = false;
                }
                if (z10) {
                    p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new C3339z0(new G5.d(M.g(playlistEditCoverFragment).f14735b.e(R.id.action_new_playlist), 2)));
                    return (PlaylistEditViewModel) a0.a(playlistEditCoverFragment, G.f62970a.b(PlaylistEditViewModel.class), new A0(kVarA, 0), new B0(kVarA), new C0(playlistEditCoverFragment, kVarA)).getValue();
                }
                p020ai.k kVarA2 = p020ai.l.a(p020ai.m.NONE, new E0(new D0(playlistEditCoverFragment, i10), 0));
                return (PlaylistEditViewModel) a0.a(playlistEditCoverFragment, G.f62970a.b(PlaylistEditViewModel.class), new F0(kVarA2), new G0(kVarA2), new H0(playlistEditCoverFragment, kVarA2)).getValue();
            case 5:
                int i12 = AlbumPageFragment.f39671k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                View view = albumPageFragment.getView();
                if (view == null) {
                    return Unit.f62964a;
                }
                Album currentAlbum = albumPageFragment.y1().getCurrentAlbum();
                if (currentAlbum == null) {
                    return Unit.f62964a;
                }
                albumPageFragment.getViewController().A(currentAlbum, view);
                return Unit.f62964a;
            case 6:
                ((MusicContentFragment) obj).n1();
                return Unit.f62964a;
            case 7:
                int i13 = FullScreenVideoActivity.f47214n0;
                return ((FullScreenVideoActivity) obj).new f();
            case 8:
                int i14 = SettingsFragment.f49489Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                M9.p.p(M.g(settingsFragment), R.id.settings_cellular_data, null, settingsFragment.f49502d, null, 10);
                return Unit.f62964a;
            case 9:
                ActivityC2871t activity = ((SocialProfileRoomFragment) obj).getActivity();
                if (activity != null && (yVarM0 = activity.m0()) != null) {
                    yVarM0.d();
                }
                return Unit.f62964a;
            case 10:
                ((p308oi.l) obj).invoke(Boolean.TRUE);
                return Unit.f62964a;
            case 11:
                return "toggleFollow failed for profileId=" + ((String) obj);
            case 12:
                return SongCreditsEpoxyController.mediaEntityController_delegate$lambda$0((SongCreditsEpoxyController) obj);
            case 13:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
            case 14:
                return Boolean.valueOf(!((Boolean) ((p251m0.q) obj).f64759u.getValue()).booleanValue());
            case 15:
                ((p331q0.E0) obj).dismiss();
                return Boolean.TRUE;
            case 16:
                M4 m10 = (M4) obj;
                if (!((Boolean) m10.f78396n.getValue()).booleanValue() && (aVar = m10.f78385b) != null) {
                    aVar.invoke();
                }
                return Unit.f62964a;
            default:
                return Integer.valueOf(((List) obj).size());
        }
    }
}
