package p567b9;

import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.C12177y;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p073D7.InterfaceC0810p;
import p212K.C3026l0;
import p295O1.C4292f;
import p295O1.InterfaceC4289c;
import p730k7.C19689g;
import p740l0.C20052b1;
import p756m0.C20448q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22159R1;
import p970y7.InterfaceC25297H;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b9.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9888i implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36075a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36076b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f36077c;

    public /* synthetic */ C9888i(Object obj, int i10, Object obj2) {
        this.f36075a = i10;
        this.f36076b = obj;
        this.f36077c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        CustomSearchView customSearchView;
        CustomTextView customTextView;
        Object obj = this.f36076b;
        Object obj2 = this.f36077c;
        switch (this.f36075a) {
            case 0:
                int i10 = ChildAccountCreationEmailFragment.f44539f;
                ((ChildAccountCreationEmailFragment) obj).m16373z1((String) ((InterfaceC25623t0) obj2).getValue());
                return Unit.f64582a;
            case 1:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                C19964F c19964f = (C19964F) obj;
                AbstractC22159R1 abstractC22159R1 = (AbstractC22159R1) c19964f.f64587a;
                if (abstractC22159R1 != null && (customTextView = abstractC22159R1.f72686Y) != null) {
                    customTextView.setVisibility(0);
                }
                AbstractC22159R1 abstractC22159R2 = (AbstractC22159R1) c19964f.f64587a;
                if (abstractC22159R2 != null && (customSearchView = abstractC22159R2.f72689b0) != null) {
                    customSearchView.setVisibility(8);
                }
                if (c19964f.f64587a != 0) {
                    PlaylistFragment playlistFragment = (PlaylistFragment) obj2;
                    PlaylistPageController playlistPageController = playlistFragment.f40112g;
                    if (playlistPageController == null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    playlistPageController.setInSearchMode(false);
                    playlistFragment.m15546w1(playlistFragment.m15549z1());
                    PlaylistPageController playlistPageController2 = playlistFragment.f40112g;
                    if (playlistPageController2 == null) {
                        C19981l.m26531m("playlistPageController");
                        throw null;
                    }
                    playlistPageController2.requestModelBuild();
                }
                return Unit.f64582a;
            case 2:
                ((InterfaceC21233l) obj).invoke((C12177y) obj2);
                return Unit.f64582a;
            case 3:
                return new C4292f(((InterfaceC4289c) obj).mo6322q1(((InterfaceC25617r0) obj2).getValue().intValue()));
            case 4:
                C19689g c19689g = (C19689g) obj;
                c19689g.f63493c = true;
                c19689g.f63492b.setValue(null);
                ((InterfaceC21222a) obj2).invoke();
                return Unit.f64582a;
            case 5:
                if (!((C20448q) obj).f66391d) {
                    C3026l0 c3026l0 = ((C20052b1) obj2).f64784c0;
                    if (c3026l0.f14548H) {
                        c3026l0.f9847X.mo8508v(7);
                    }
                }
                return Unit.f64582a;
            default:
                ((InterfaceC21233l) obj).invoke(new InterfaceC25297H.b(((InterfaceC0810p.c) obj2).f2738b));
                return Unit.f64582a;
        }
    }
}
