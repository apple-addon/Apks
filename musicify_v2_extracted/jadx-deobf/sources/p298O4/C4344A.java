package p298O4;

import androidx.fragment.app.ActivityC9033t;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.views.MenuItemC12124b0;
import com.apple.android.music.concerts.ConcertHubFragment;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.cache.MediaApiCache_Impl;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.player.fragment.PlayerLyricsViewFragment;
import com.apple.android.music.settings2.fragment.SettingsFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import p089E1.C0953M;
import p118F9.C1369o;
import p170I.C2098c;
import p457W.C7349r0;
import p803oi.InterfaceC21222a;
import p815p9.C21541h;
import p887u0.C23394m;
import p985z1.C25689t;
import p985z1.C25691v;

/* JADX INFO: renamed from: O4.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4344A implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14779a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14780b;

    public /* synthetic */ C4344A(Object obj, int i10) {
        this.f14779a = i10;
        this.f14780b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    /* JADX WARN: Type inference failed for: r8v2, types: [ai.k, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        List list;
        Object obj = null;
        Object obj2 = this.f14780b;
        switch (this.f14779a) {
            case 0:
                Pair pair = (Pair) ((C4348E) obj2).f14802j.getValue();
                return (pair == null || (list = (List) pair.getFirst()) == null) ? new ArrayList() : list;
            case 1:
                return Float.valueOf(((Number) ((C2098c) obj2).m3481d()).floatValue());
            case 2:
                return Float.valueOf(((C7349r0) obj2).f24890M.mo8779f());
            case 3:
                int i10 = LibraryComposeContentFragment.f45610U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                if (C1369o.m2323t()) {
                    libraryComposeContentFragment.mo16542F();
                    libraryComposeContentFragment.invalidateOptionsMenu();
                } else {
                    libraryComposeContentFragment.m16570Z0();
                }
                libraryComposeContentFragment.m16593u();
                return Unit.f64582a;
            case 4:
                PlayerLyricsViewFragment playerLyricsViewFragment = (PlayerLyricsViewFragment) obj2;
                playerLyricsViewFragment.f47831f1 = null;
                if (playerLyricsViewFragment.isResumed() && !playerLyricsViewFragment.isHidden() && playerLyricsViewFragment.m17446h1(3)) {
                    BaseContentItem baseContentItem = playerLyricsViewFragment.f48090c;
                    if (baseContentItem != null && baseContentItem.getId() != null) {
                        playerLyricsViewFragment.m17375n2();
                        playerLyricsViewFragment.f47840m1.loadLyrics(playerLyricsViewFragment.f48090c);
                    }
                } else {
                    playerLyricsViewFragment.isResumed();
                    playerLyricsViewFragment.isHidden();
                    playerLyricsViewFragment.m17446h1(3);
                    playerLyricsViewFragment.f47834i1 = true;
                    playerLyricsViewFragment.m17376o2();
                }
                return Unit.f64582a;
            case 5:
                int i11 = SettingsFragment.f50859Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                C0953M.m1666g(settingsFragment).m6720e(R.id.action_pop_to_music_content, null, null, null);
                ActivityC9033t activity = settingsFragment.getActivity();
                MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
                if (mainActivity != null) {
                    mainActivity.m15804n1();
                }
                return Unit.f64582a;
            case 6:
                int i12 = ConcertHubFragment.f43952d;
                ((ConcertHubFragment) obj2).onOptionsItemSelected(new MenuItemC12124b0(R.id.share));
                return Unit.f64582a;
            case 7:
                return new C21541h((MediaApiCache_Impl) obj2);
            case 8:
                C23394m c23394m = (C23394m) obj2;
                return Float.valueOf(c23394m.m29688a() / c23394m.f78130g.mo31756a() < 1.0f ? 0.3f : 1.0f);
            default:
                ArrayList arrayList = ((C25689t) obj2).f88327e;
                if (!arrayList.isEmpty()) {
                    obj = arrayList.get(0);
                    float fM119c = ((C25691v) obj).f88335a.f6029i.m119c();
                    int iM14389s = C10076o.m14389s(arrayList);
                    if (1 <= iM14389s) {
                        int i13 = 1;
                        while (true) {
                            Object obj3 = arrayList.get(i13);
                            float fM119c2 = ((C25691v) obj3).f88335a.f6029i.m119c();
                            if (Float.compare(fM119c, fM119c2) < 0) {
                                obj = obj3;
                                fM119c = fM119c2;
                            }
                            if (i13 != iM14389s) {
                                i13++;
                            }
                        }
                    }
                }
                C25691v c25691v = (C25691v) obj;
                return Float.valueOf(c25691v != null ? c25691v.f88335a.f6029i.m119c() : 0.0f);
        }
    }
}
