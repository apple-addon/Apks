package p298O4;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.fragment.app.ActivityC9033t;
import androidx.lifecycle.InterfaceC9131C;
import androidx.recyclerview.widget.RecyclerView;
import bi.C10083v;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.common.BaseActivityFragment;
import com.apple.android.music.common.views.C12118X;
import com.apple.android.music.common.views.EmojiSearchFragment;
import com.apple.android.music.data.emoji.p584db.entities.Emoji;
import com.apple.android.music.library2.LibraryTabbedContentFragment;
import com.apple.android.music.player.fragment.C13758S;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.settings2.model.NotificationsSettingsViewModel;
import com.apple.android.music.utils.C15574m0;
import com.apple.android.music.utils.C15580p0;
import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimatedPageContentKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0326l0;
import p047C3.C0532k;
import p078Dc.C0844a;
import p087E.C0911a;
import p150H.InterfaceC1825q;
import p170I.C2115h1;
import p196J4.C2806x;
import p201J9.InterfaceC2854a;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p295O1.C4296j;
import p356R.C4907d;
import p438V0.C6984c;
import p438V0.InterfaceC7016x;
import p477X.C7549l;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p757m1.AbstractC20556y0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p829q8.AbstractC22699w3;

/* JADX INFO: renamed from: O4.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4347D implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14785a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14786b;

    public /* synthetic */ C4347D(Object obj, int i10) {
        this.f14785a = i10;
        this.f14786b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        RecyclerView recyclerView;
        long j10 = 4294967295L;
        Object obj2 = this.f14786b;
        switch (this.f14785a) {
            case 0:
                String argName = (String) obj;
                C19981l.m26525g(argName, "argName");
                Bundle source = (Bundle) obj2;
                C19981l.m26525g(source, "source");
                return Boolean.valueOf(!source.containsKey(argName));
            case 1:
                return NotificationsSettingsViewModel.getPreferenceItems$lambda$5$lambda$4((NotificationsSettingsViewModel) obj2, ((Boolean) obj).booleanValue());
            case 2:
                AbstractC20556y0.a aVar = (AbstractC20556y0.a) obj;
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    C7549l c7549l = (C7549l) arrayList.get(i10);
                    if (c7549l.f25667l == Integer.MIN_VALUE) {
                        C4907d.m7139a("position() should be called first");
                    }
                    List<AbstractC20556y0> list = c7549l.f25657b;
                    int size2 = list.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        AbstractC20556y0 abstractC20556y0 = list.get(i11);
                        int i12 = i11 * 2;
                        int[] iArr = c7549l.f25665j;
                        long j11 = j10;
                        long jM6484d = C4296j.m6484d((((long) iArr[i12 + 1]) & j11) | (((long) iArr[i12]) << 32), c7549l.f25658c);
                        if (c7549l.f25663h) {
                            AbstractC20556y0.a.m27093q(aVar, abstractC20556y0, jM6484d);
                        } else {
                            AbstractC20556y0.a.m27090m(aVar, abstractC20556y0, jM6484d);
                        }
                        i11++;
                        j10 = j11;
                    }
                }
                return Unit.f64582a;
            case 3:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                ((PlaylistEditCoverFragment) obj2).notifyActivityOfEvent(56, (InterfaceC2854a) obj);
                return Unit.f64582a;
            case 4:
                return BaseActivityFragment.onViewCreated$lambda$6((BaseActivityFragment) obj2, (C0326l0) obj);
            case 5:
                List<Emoji> list2 = (List) obj;
                EmojiSearchFragment emojiSearchFragment = (EmojiSearchFragment) obj2;
                list2.size();
                Emoji emoji = (Emoji) C10083v.m14449e0(0, list2);
                if (emoji != null) {
                    emoji.getName();
                }
                C12118X c12118x = emojiSearchFragment.f43497b;
                if (c12118x == null) {
                    C19981l.m26531m("adapter");
                    throw null;
                }
                c12118x.f43745e = list2;
                c12118x.m13533g();
                AbstractC22699w3 abstractC22699w3 = emojiSearchFragment.f43496a;
                if (abstractC22699w3 != null && (recyclerView = abstractC22699w3.f75444X) != null) {
                    recyclerView.m13491q0(0);
                }
                return Unit.f64582a;
            case 6:
                return Boolean.valueOf(LibraryTabbedContentFragment.m16632r1((LibraryTabbedContentFragment) obj2, (MenuItem) obj));
            case 7:
                PlayerLyricsViewModel.C13894c c13894c = (PlayerLyricsViewModel.C13894c) obj;
                String str = PlayerLyricsViewFragment.f47798o1;
                PlayerLyricsViewFragment playerLyricsViewFragment = (PlayerLyricsViewFragment) obj2;
                String str2 = c13894c.f48398a;
                boolean z10 = c13894c.f48400c;
                int i13 = c13894c.f48399b;
                if (z10) {
                    C2806x mediaBrowser = playerLyricsViewFragment.getMediaBrowser();
                    if (mediaBrowser != null) {
                        InterfaceC9131C viewLifecycleOwner = playerLyricsViewFragment.getParentFragment().getViewLifecycleOwner();
                        C4059J0 c4059j0M6221c = viewLifecycleOwner != null ? C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C15574m0(mediaBrowser, str2, i13, null), 3) : null;
                        if (c4059j0M6221c != null) {
                            c4059j0M6221c.mo6129G(new C0844a(7));
                        }
                    } else {
                        C0532k.m1028e();
                    }
                } else {
                    C13758S c13758s = new C13758S(playerLyricsViewFragment);
                    RecyclerView recycler = playerLyricsViewFragment.f47837l0.f73212d0;
                    ActivityC9033t activity = playerLyricsViewFragment.getActivity();
                    InterfaceC9131C owner = playerLyricsViewFragment.getViewLifecycleOwner();
                    C19981l.m26525g(recycler, "recycler");
                    C19981l.m26525g(owner, "owner");
                    if (activity != null) {
                        C4101g.m6221c(C0911a.m1575g(owner), null, null, new C15580p0(activity, owner, str2, i13, recycler, c13758s, null), 3).mo6129G(new C2115h1(3));
                    }
                }
                return Unit.f64582a;
            case 8:
                return AnimatedPageContentKt.AnimatedPageContent$lambda$4$lambda$3((InterfaceC21237p) obj2, (InterfaceC1825q) obj);
            case 9:
                InterfaceC7568e interfaceC7568e = (InterfaceC7568e) obj;
                InterfaceC7016x interfaceC7016xM10019a = interfaceC7568e.mo10004E1().m10019a();
                Drawable drawable = (Drawable) obj2;
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (interfaceC7568e.mo10050c() >> 32)), (int) Float.intBitsToFloat((int) (4294967295L & interfaceC7568e.mo10050c())));
                drawable.draw(C6984c.m9427b(interfaceC7016xM10019a));
                return Unit.f64582a;
            default:
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                ((InterfaceC7566c) obj2).mo10035Z1();
                return Unit.f64582a;
        }
    }
}
