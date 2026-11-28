package Ba;

import E1.C1057p;
import android.location.Location;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.apple.android.music.collection.mediaapi.fragment.C3284g1;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.concerts.ConcertHubViewModel;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import p024b0.U0;
import p338q8.AbstractC5995la;
import p506z0.D1;
import p506z0.InterfaceC6996r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1076b;

    public /* synthetic */ a0(Object obj, int i10) {
        this.f1075a = i10;
        this.f1076b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        RecyclerView.f adapter;
        Object obj2 = this.f1076b;
        switch (this.f1075a) {
            case 0:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.r(((Number) ((D1) obj2).getValue()).floatValue());
                return Unit.f62964a;
            case 1:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.n(semantics, 3);
                p447w1.H.p((String) obj2, semantics);
                return Unit.f62964a;
            case 2:
                ((U0) obj2).f34406r.b(((C1057p) obj).f3146a);
                return Unit.f62964a;
            case 3:
                return ManageCollabEpoxyController.buildModels$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29((CompoundButton) obj2, (Throwable) obj);
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                ((PlaylistEditCoverFragment) obj2).x1().setCoverSelected(iIntValue);
                return Unit.f62964a;
            case 5:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                return new C3284g1((InterfaceC6996r0) obj2);
            case 6:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 8 && (adapter = ((ViewPager2) obj2).getAdapter()) != null) {
                    adapter.g();
                }
                return Unit.f62964a;
            case 7:
                ((RecyclerView) obj2).S();
                return Unit.f62964a;
            case 8:
                List list = (List) obj;
                PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) obj2;
                AbstractC5995la abstractC5995la = playerSongViewFragment.f46690b0;
                if (abstractC5995la == null) {
                    kotlin.jvm.internal.l.m("songViewBinding");
                    throw null;
                }
                abstractC5995la.t0(list != null ? (String) p042bi.v.e0(0, list) : null);
                AbstractC5995la abstractC5995la2 = playerSongViewFragment.f46690b0;
                if (abstractC5995la2 != null) {
                    abstractC5995la2.u0(Math.min(list != null ? list.size() : 0, 3));
                    return Unit.f62964a;
                }
                kotlin.jvm.internal.l.m("songViewBinding");
                throw null;
            case 9:
                return ConcertHubViewModel.getCurrentLocation$lambda$4((ConcertHubViewModel) obj2, (Location) obj);
            default:
                X0.e record = (X0.e) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                p133g1.c.h((p291o1.H) obj2);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ a0(p291o1.H h3, Y0.e eVar) {
        this.f1075a = 10;
        this.f1076b = h3;
    }
}
