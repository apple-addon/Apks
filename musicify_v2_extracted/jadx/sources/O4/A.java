package O4;

import I.C1231c;
import W.r0;
import androidx.fragment.app.ActivityC2871t;
import com.apple.android.music.R;
import com.apple.android.music.common.MainActivity;
import com.apple.android.music.common.views.MenuItemC3531b0;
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
import p507z1.C7031t;
import p507z1.C7033v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class A implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14593a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14594b;

    public /* synthetic */ A(Object obj, int i10) {
        this.f14593a = i10;
        this.f14594b = obj;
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
    @Override // p308oi.a
    public final Object invoke() {
        List list;
        Object obj = null;
        Object obj2 = this.f14594b;
        switch (this.f14593a) {
            case 0:
                Pair pair = (Pair) ((E) obj2).f14616j.getValue();
                return (pair == null || (list = (List) pair.getFirst()) == null) ? new ArrayList() : list;
            case 1:
                return Float.valueOf(((Number) ((C1231c) obj2).d()).floatValue());
            case 2:
                return Float.valueOf(((r0) obj2).f24569M.f());
            case 3:
                int i10 = LibraryComposeContentFragment.f44381U;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                if (F9.o.t()) {
                    libraryComposeContentFragment.F();
                    libraryComposeContentFragment.invalidateOptionsMenu();
                } else {
                    libraryComposeContentFragment.Z0();
                }
                libraryComposeContentFragment.u();
                return Unit.f62964a;
            case 4:
                PlayerLyricsViewFragment playerLyricsViewFragment = (PlayerLyricsViewFragment) obj2;
                playerLyricsViewFragment.f46560f1 = null;
                if (playerLyricsViewFragment.isResumed() && !playerLyricsViewFragment.isHidden() && playerLyricsViewFragment.h1(3)) {
                    BaseContentItem baseContentItem = playerLyricsViewFragment.f46818c;
                    if (baseContentItem != null && baseContentItem.getId() != null) {
                        playerLyricsViewFragment.n2();
                        playerLyricsViewFragment.f46569m1.loadLyrics(playerLyricsViewFragment.f46818c);
                    }
                } else {
                    playerLyricsViewFragment.isResumed();
                    playerLyricsViewFragment.isHidden();
                    playerLyricsViewFragment.h1(3);
                    playerLyricsViewFragment.f46563i1 = true;
                    playerLyricsViewFragment.o2();
                }
                return Unit.f62964a;
            case 5:
                int i11 = SettingsFragment.f49489Y;
                SettingsFragment settingsFragment = (SettingsFragment) obj2;
                E1.M.g(settingsFragment).e(R.id.action_pop_to_music_content, null, null, null);
                ActivityC2871t activity = settingsFragment.getActivity();
                MainActivity mainActivity = activity instanceof MainActivity ? (MainActivity) activity : null;
                if (mainActivity != null) {
                    mainActivity.n1();
                }
                return Unit.f62964a;
            case 6:
                int i12 = ConcertHubFragment.f42745d;
                ((ConcertHubFragment) obj2).onOptionsItemSelected(new MenuItemC3531b0(R.id.share));
                return Unit.f62964a;
            case 7:
                return new p319p9.h((MediaApiCache_Impl) obj2);
            case 8:
                p410u0.m mVar = (p410u0.m) obj2;
                return Float.valueOf(mVar.a() / mVar.f76384g.a() < 1.0f ? 0.3f : 1.0f);
            default:
                ArrayList arrayList = ((C7031t) obj2).f86409e;
                if (!arrayList.isEmpty()) {
                    obj = arrayList.get(0);
                    float fC = ((C7033v) obj).f86417a.f5983i.c();
                    int iS = p042bi.o.s(arrayList);
                    if (1 <= iS) {
                        int i13 = 1;
                        while (true) {
                            Object obj3 = arrayList.get(i13);
                            float fC2 = ((C7033v) obj3).f86417a.f5983i.c();
                            if (Float.compare(fC, fC2) < 0) {
                                obj = obj3;
                                fC = fC2;
                            }
                            if (i13 != iS) {
                                i13++;
                            }
                        }
                    }
                }
                C7033v c7033v = (C7033v) obj;
                return Float.valueOf(c7033v != null ? c7033v.f86417a.f5983i.c() : 0.0f);
        }
    }
}
