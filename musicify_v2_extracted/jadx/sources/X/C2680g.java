package X;

import Nj.C1699g;
import Ta.C2393s;
import W.z0;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import java.util.HashMap;
import kotlin.Unit;
import p446w0.C6461n4;
import p446w0.EnumC6468o4;
import p446w0.K2;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: X.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2680g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f25302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25303c;

    public /* synthetic */ C2680g(Object obj, int i10, Object obj2) {
        this.f25301a = i10;
        this.f25302b = obj;
        this.f25303c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        p308oi.a<Unit> aVar;
        Object obj = this.f25303c;
        Object obj2 = this.f25302b;
        switch (this.f25301a) {
            case 0:
                C c10 = (C) ((p506z0.M) obj2).getValue();
                C2677d c2677d = (C2677d) obj;
                return new F(c2677d, c10, new z0((p425ui.f) c2677d.f25235d.f25205f.getValue(), c10));
            case 1:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj2;
                int integer = playlistEditFragment.getResources().getInteger(R.integer.slide_animation_duration);
                C2393s.f21386a.getClass();
                C2393s.g((Nj.G) obj, integer);
                PlaylistEditViewModel playlistEditViewModelA1 = playlistEditFragment.A1();
                Context contextRequireContext = playlistEditFragment.requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                playlistEditViewModelA1.goToEditCoverFragment(contextRequireContext);
                playlistEditFragment.D1();
                return Unit.f62964a;
            case 2:
                int i10 = LibraryComposeContentFragment.f44381U;
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj;
                Q7.e eVar = (Q7.e) interfaceC7000t0.getValue();
                if (eVar != null && (aVar = eVar.f15704g) != null) {
                    aVar.invoke();
                }
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.banner;
                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DISMISS;
                Q7.e eVar2 = (Q7.e) interfaceC7000t0.getValue();
                String str = eVar2 != null ? eVar2.f15706i : null;
                Q7.e eVar3 = (Q7.e) interfaceC7000t0.getValue();
                String str2 = eVar3 != null ? eVar3.f15708k : null;
                LibraryComposeContentFragment libraryComposeContentFragment = (LibraryComposeContentFragment) obj2;
                libraryComposeContentFragment.getClass();
                com.apple.android.music.metrics.c.h(libraryComposeContentFragment, clickTargetType, clickActionType, str, null, null, null, null, str2, null, 512);
                return Unit.f62964a;
            case 3:
                return new O1.j(E1.M.s(((p172i0.h) obj2).N((p252m1.A) ((p308oi.a) obj).invoke())));
            default:
                C6461n4 c6461n4 = (C6461n4) obj2;
                if (c6461n4.f79432d.f82712d.invoke(EnumC6468o4.PartiallyExpanded).booleanValue()) {
                    C1699g.c((Nj.G) obj, null, null, new K2(c6461n4, null), 3);
                }
                return Boolean.TRUE;
        }
    }
}
