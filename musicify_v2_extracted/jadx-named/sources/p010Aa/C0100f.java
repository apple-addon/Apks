package p010Aa;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10751A0;
import com.apple.android.music.collection.mediaapi.fragment.C10786B0;
import com.apple.android.music.collection.mediaapi.fragment.C10789C0;
import com.apple.android.music.collection.mediaapi.fragment.C10809D0;
import com.apple.android.music.collection.mediaapi.fragment.C10812E0;
import com.apple.android.music.collection.mediaapi.fragment.C10815F0;
import com.apple.android.music.collection.mediaapi.fragment.C10818G0;
import com.apple.android.music.collection.mediaapi.fragment.C10821H0;
import com.apple.android.music.collection.mediaapi.fragment.C11042z0;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationStartFragment;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.player2.FullScreenVideoActivity;
import com.apple.android.music.player2.FullScreenVideoActivity.C13922f;
import com.apple.android.music.room2.PathRoomFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import com.apple.android.music.social.fragments.SocialProfileRoomFragment;
import com.apple.android.music.songcredits.SongCreditsEpoxyController;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p089E1.C0953M;
import p135G5.C1548d;
import p135G5.C1551g;
import p212K.C3039p1;
import p262M9.C3671p;
import p609e.C18214y;
import p756m0.C20448q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p822q0.InterfaceC21738E0;
import p920w0.C23953M4;

/* JADX INFO: renamed from: Aa.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0100f implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f351a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f352b;

    public /* synthetic */ C0100f(Object obj, int i10) {
        this.f351a = i10;
        this.f352b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:76:0x01f6  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
        C18214y c18214yMo12349m0;
        InterfaceC21222a<Unit> interfaceC21222a;
        boolean z10 = true;
        int i10 = 0;
        Object obj = this.f352b;
        switch (this.f351a) {
            case 0:
                return PathRoomFragment.lockupFactory_delegate$lambda$1((PathRoomFragment) obj);
            case 1:
                Class<?> clsLoadClass = ((C1551g) obj).f5073a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                C19981l.m26524f(clsLoadClass, "loadClass(...)");
                Method method = clsLoadClass.getMethod("getBounds", new Class[0]);
                Method method2 = clsLoadClass.getMethod("getType", new Class[0]);
                Method method3 = clsLoadClass.getMethod("getState", new Class[0]);
                C19981l.m26522d(method);
                C19966H c19966h = C19965G.f64588a;
                if (C0748c.m1370k(method, c19966h.mo26494b(Rect.class)) && Modifier.isPublic(method.getModifiers())) {
                    C19981l.m26522d(method2);
                    Class cls = Integer.TYPE;
                    if (C0748c.m1370k(method2, c19966h.mo26494b(cls)) && Modifier.isPublic(method2.getModifiers())) {
                        C19981l.m26522d(method3);
                        z10 = C0748c.m1370k(method3, c19966h.mo26494b(cls)) && Modifier.isPublic(method3.getModifiers());
                    }
                }
                return Boolean.valueOf(z10);
            case 2:
                C3039p1 c3039p1 = (C3039p1) obj;
                return Boolean.valueOf(c3039p1.f9871a.mo31950p() < c3039p1.f9875e.mo31950p());
            case 3:
                int i11 = ChildAccountCreationStartFragment.f44577e;
                C3671p.m5699p(C0953M.m1666g((ChildAccountCreationStartFragment) obj), R.id.family_child_account_birthday_fragment, null, null, null, 14);
                return Unit.f64582a;
            case 4:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                PlaylistEditCoverFragment playlistEditCoverFragment = (PlaylistEditCoverFragment) obj;
                try {
                    C0953M.m1666g(playlistEditCoverFragment).f14923b.m7306e(R.id.action_new_playlist);
                    break;
                } catch (IllegalArgumentException unused) {
                    z10 = false;
                }
                if (z10) {
                    InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C11042z0(new C1548d(C0953M.m1666g(playlistEditCoverFragment).f14923b.m7306e(R.id.action_new_playlist), 2)));
                    return (PlaylistEditViewModel) C9009a0.m12306a(playlistEditCoverFragment, C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), new C10751A0(interfaceC8534kM11030a, 0), new C10786B0(interfaceC8534kM11030a), new C10789C0(playlistEditCoverFragment, interfaceC8534kM11030a)).getValue();
                }
                InterfaceC8534k interfaceC8534kM11030a2 = C8535l.m11030a(EnumC8536m.NONE, new C10812E0(new C10809D0(playlistEditCoverFragment, i10), 0));
                return (PlaylistEditViewModel) C9009a0.m12306a(playlistEditCoverFragment, C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), new C10815F0(interfaceC8534kM11030a2), new C10818G0(interfaceC8534kM11030a2), new C10821H0(playlistEditCoverFragment, interfaceC8534kM11030a2)).getValue();
            case 5:
                int i12 = AlbumPageFragment.f40849k;
                AlbumPageFragment albumPageFragment = (AlbumPageFragment) obj;
                View view = albumPageFragment.getView();
                if (view == null) {
                    return Unit.f64582a;
                }
                Album currentAlbum = albumPageFragment.m15607y1().getCurrentAlbum();
                if (currentAlbum == null) {
                    return Unit.f64582a;
                }
                albumPageFragment.getViewController().mo2716A(currentAlbum, view);
                return Unit.f64582a;
            case 6:
                ((MusicContentFragment) obj).m16026n1();
                return Unit.f64582a;
            case 7:
                int i13 = FullScreenVideoActivity.f48494n0;
                return ((FullScreenVideoActivity) obj).new C13922f();
            case 8:
                int i14 = SettingsFragment.f50859Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj;
                C3671p.m5699p(C0953M.m1666g(settingsFragment), R.id.settings_cellular_data, null, settingsFragment.f50872d, null, 10);
                return Unit.f64582a;
            case 9:
                ActivityC9033t activity = ((SocialProfileRoomFragment) obj).getActivity();
                if (activity != null && (c18214yMo12349m0 = activity.mo12349m0()) != null) {
                    c18214yMo12349m0.m24234d();
                }
                return Unit.f64582a;
            case 10:
                ((InterfaceC21233l) obj).invoke(Boolean.TRUE);
                return Unit.f64582a;
            case 11:
                return "toggleFollow failed for profileId=" + ((String) obj);
            case 12:
                return SongCreditsEpoxyController.mediaEntityController_delegate$lambda$0((SongCreditsEpoxyController) obj);
            case 13:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 14:
                return Boolean.valueOf(!((Boolean) ((C20448q) obj).f66408u.getValue()).booleanValue());
            case 15:
                ((InterfaceC21738E0) obj).dismiss();
                return Boolean.TRUE;
            case 16:
                C23953M4 c23953m4 = (C23953M4) obj;
                if (!((Boolean) c23953m4.f80174n.getValue()).booleanValue() && (interfaceC21222a = c23953m4.f80162b) != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
            default:
                return Integer.valueOf(((List) obj).size());
        }
    }
}
