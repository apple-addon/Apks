package O4;

import Ba.l0;
import C3.C0993k;
import H.InterfaceC1183q;
import I.h1;
import J4.C1483x;
import Nj.C1699g;
import Nj.J0;
import V0.C2537c;
import V0.InterfaceC2557x;
import X.C2685l;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.fragment.app.ActivityC2871t;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.views.EmojiSearchFragment;
import com.apple.android.music.data.emoji.db.entities.Emoji;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.settings2.model.NotificationsSettingsViewModel;
import com.apple.android.music.utils.C4162m0;
import com.apple.android.music.utils.C4168p0;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p252m1.y0;
import p338q8.AbstractC6174w3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class D implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14600b;

    public /* synthetic */ D(Object obj, int i10) {
        this.f14599a = i10;
        this.f14600b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        RecyclerView recyclerView;
        long j10 = 4294967295L;
        Object obj2 = this.f14600b;
        switch (this.f14599a) {
            case 0:
                String argName = (String) obj;
                kotlin.jvm.internal.l.g(argName, "argName");
                Bundle source = (Bundle) obj2;
                kotlin.jvm.internal.l.g(source, "source");
                return Boolean.valueOf(!source.containsKey(argName));
            case 1:
                return NotificationsSettingsViewModel.getPreferenceItems$lambda$5$lambda$4((NotificationsSettingsViewModel) obj2, ((Boolean) obj).booleanValue());
            case 2:
                y0.a aVar = (y0.a) obj;
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C2685l c2685l = (C2685l) arrayList.get(i10);
                    if (c2685l.l == Integer.MIN_VALUE) {
                        R.d.a("position() should be called first");
                    }
                    List<y0> list = c2685l.f25316b;
                    int size2 = list.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        y0 y0Var = list.get(i11);
                        int i12 = i11 * 2;
                        int[] iArr = c2685l.f25324j;
                        long j11 = j10;
                        long jD = O1.j.d((((long) iArr[i12 + 1]) & j11) | (((long) iArr[i12]) << 32), c2685l.f25317c);
                        if (c2685l.f25322h) {
                            y0.a.q(aVar, y0Var, jD);
                        } else {
                            y0.a.m(aVar, y0Var, jD);
                        }
                        i11++;
                        j10 = j11;
                    }
                }
                return Unit.f62964a;
            case 3:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                ((PlaylistEditCoverFragment) obj2).notifyActivityOfEvent(56, (J9.a) obj);
                return Unit.f62964a;
            case 4:
                return BaseActivityFragment.onViewCreated$lambda$6((BaseActivityFragment) obj2, (l0) obj);
            case 5:
                List<Emoji> list2 = (List) obj;
                EmojiSearchFragment emojiSearchFragment = (EmojiSearchFragment) obj2;
                list2.size();
                Emoji emoji = (Emoji) p042bi.v.e0(0, list2);
                if (emoji != null) {
                    emoji.getName();
                }
                com.apple.android.music.common.views.X x10 = emojiSearchFragment.f42299b;
                if (x10 == null) {
                    kotlin.jvm.internal.l.m("adapter");
                    throw null;
                }
                x10.f42541e = list2;
                x10.g();
                AbstractC6174w3 abstractC6174w3 = emojiSearchFragment.f42298a;
                if (abstractC6174w3 != null && (recyclerView = abstractC6174w3.f73736X) != null) {
                    recyclerView.q0(0);
                }
                return Unit.f62964a;
            case 6:
                return Boolean.valueOf(LibraryTabbedContentFragment.r1((LibraryTabbedContentFragment) obj2, (MenuItem) obj));
            case 7:
                PlayerLyricsViewModel.c cVar = (PlayerLyricsViewModel.c) obj;
                String str = PlayerLyricsViewFragment.f46527o1;
                PlayerLyricsViewFragment playerLyricsViewFragment = (PlayerLyricsViewFragment) obj2;
                String str2 = cVar.f47120a;
                boolean z10 = cVar.f47122c;
                int i13 = cVar.f47121b;
                if (z10) {
                    C1483x mediaBrowser = playerLyricsViewFragment.getMediaBrowser();
                    if (mediaBrowser != null) {
                        androidx.lifecycle.C viewLifecycleOwner = playerLyricsViewFragment.getParentFragment().getViewLifecycleOwner();
                        J0 j0C = viewLifecycleOwner != null ? C1699g.c(E.a.g(viewLifecycleOwner), null, null, new C4162m0(mediaBrowser, str2, i13, null), 3) : null;
                        if (j0C != null) {
                            j0C.G(new Dc.a(7));
                        }
                    } else {
                        C0993k.e();
                    }
                } else {
                    com.apple.android.music.player.fragment.S s10 = new com.apple.android.music.player.fragment.S(playerLyricsViewFragment);
                    RecyclerView recycler = playerLyricsViewFragment.f46566l0.f71504d0;
                    ActivityC2871t activity = playerLyricsViewFragment.getActivity();
                    androidx.lifecycle.C owner = playerLyricsViewFragment.getViewLifecycleOwner();
                    kotlin.jvm.internal.l.g(recycler, "recycler");
                    kotlin.jvm.internal.l.g(owner, "owner");
                    if (activity != null) {
                        C1699g.c(E.a.g(owner), null, null, new C4168p0(activity, owner, str2, i13, recycler, s10, null), 3).G(new h1(3));
                    }
                }
                return Unit.f62964a;
            case 8:
                return AnimatedPageContentKt.AnimatedPageContent$lambda$4$lambda$3((p308oi.p) obj2, (InterfaceC1183q) obj);
            case 9:
                X0.e eVar = (X0.e) obj;
                InterfaceC2557x interfaceC2557xA = eVar.E1().a();
                Drawable drawable = (Drawable) obj2;
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (eVar.c() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & eVar.c())));
                drawable.draw(C2537c.b(interfaceC2557xA));
                return Unit.f62964a;
            default:
                X0.e record = (X0.e) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                ((X0.c) obj2).Z1();
                return Unit.f62964a;
        }
    }
}
