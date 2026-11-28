package p033b9;

import D7.p;
import K.C1545l0;
import O1.c;
import O1.f;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.C3569y;
import com.apple.android.music.common.views.CustomSearchView;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.icloud2.fragment.ChildAccountCreationEmailFragment;
import kotlin.Unit;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p220k7.g;
import p233l0.b1;
import p251m0.q;
import p308oi.a;
import p338q8.R1;
import p493y7.H;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: b9.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3095i implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35530c;

    public /* synthetic */ C3095i(Object obj, int i10, Object obj2) {
        this.f35528a = i10;
        this.f35529b = obj;
        this.f35530c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        CustomSearchView customSearchView;
        CustomTextView customTextView;
        Object obj = this.f35529b;
        Object obj2 = this.f35530c;
        switch (this.f35528a) {
            case 0:
                int i10 = ChildAccountCreationEmailFragment.f43321f;
                ((ChildAccountCreationEmailFragment) obj).z1((String) ((InterfaceC7000t0) obj2).getValue());
                return Unit.f62964a;
            case 1:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                F f10 = (F) obj;
                R1 r10 = (R1) f10.f62969a;
                if (r10 != null && (customTextView = r10.f70978Y) != null) {
                    customTextView.setVisibility(0);
                }
                R1 r11 = (R1) f10.f62969a;
                if (r11 != null && (customSearchView = r11.f70981b0) != null) {
                    customSearchView.setVisibility(8);
                }
                if (f10.f62969a != 0) {
                    PlaylistFragment playlistFragment = (PlaylistFragment) obj2;
                    PlaylistPageController playlistPageController = playlistFragment.f38940g;
                    if (playlistPageController == null) {
                        l.m("playlistPageController");
                        throw null;
                    }
                    playlistPageController.setInSearchMode(false);
                    playlistFragment.w1(playlistFragment.z1());
                    PlaylistPageController playlistPageController2 = playlistFragment.f38940g;
                    if (playlistPageController2 == null) {
                        l.m("playlistPageController");
                        throw null;
                    }
                    playlistPageController2.requestModelBuild();
                }
                return Unit.f62964a;
            case 2:
                ((p308oi.l) obj).invoke((C3569y) obj2);
                return Unit.f62964a;
            case 3:
                return new f(((c) obj).q1(((InterfaceC6996r0) obj2).getValue().intValue()));
            case 4:
                g gVar = (g) obj;
                gVar.f61889c = true;
                gVar.f61888b.setValue(null);
                ((a) obj2).invoke();
                return Unit.f62964a;
            case 5:
                if (!((q) obj).f64743d) {
                    C1545l0 c1545l0 = ((b1) obj2).f63163c0;
                    if (c1545l0.f14366H) {
                        c1545l0.f9735X.v(7);
                    }
                }
                return Unit.f62964a;
            default:
                ((p308oi.l) obj).invoke(new H.b(((p.c) obj2).f2736b));
                return Unit.f62964a;
        }
    }
}
