package p032Ba;

import android.location.Location;
import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import bi.C10083v;
import com.apple.android.music.collection.mediaapi.fragment.C10981g1;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollabEpoxyController;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.concerts.ConcertHubViewModel;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0981p;
import p438V0.InterfaceC6967M;
import p478X0.InterfaceC7568e;
import p498Y0.C7880e;
import p558b0.C9641U0;
import p649g1.C18623c;
import p786o1.C20962H;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22519la;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p984z0.C25549S;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25617r0;

/* JADX INFO: renamed from: Ba.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0304a0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1057a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1058b;

    public /* synthetic */ C0304a0(Object obj, int i10) {
        this.f1057a = i10;
        this.f1058b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        RecyclerView.AbstractC9405f adapter;
        Object obj2 = this.f1058b;
        switch (this.f1057a) {
            case 0:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9354r(((Number) ((InterfaceC25516D1) obj2).getValue()).floatValue());
                return Unit.f64582a;
            case 1:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30474n(semantics, 3);
                C24249H.m30476p((String) obj2, semantics);
                return Unit.f64582a;
            case 2:
                ((C9641U0) obj2).f34934r.m13989b(((C0981p) obj).f3151a);
                return Unit.f64582a;
            case 3:
                return ManageCollabEpoxyController.buildModels$lambda$35$lambda$32$lambda$31$lambda$30$lambda$29((CompoundButton) obj2, (Throwable) obj);
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                ((PlaylistEditCoverFragment) obj2).m15511x1().setCoverSelected(iIntValue);
                return Unit.f64582a;
            case 5:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                return new C10981g1((InterfaceC25617r0) obj2);
            case 6:
                Integer num = (Integer) obj;
                if (num != null && num.intValue() == 8 && (adapter = ((ViewPager2) obj2).getAdapter()) != null) {
                    adapter.m13533g();
                }
                return Unit.f64582a;
            case 7:
                ((RecyclerView) obj2).m13457S();
                return Unit.f64582a;
            case 8:
                List list = (List) obj;
                PlayerSongViewFragment playerSongViewFragment = (PlayerSongViewFragment) obj2;
                AbstractC22519la abstractC22519la = playerSongViewFragment.f47962b0;
                if (abstractC22519la == null) {
                    C19981l.m26531m("songViewBinding");
                    throw null;
                }
                abstractC22519la.mo28977t0(list != null ? (String) C10083v.m14449e0(0, list) : null);
                AbstractC22519la abstractC22519la2 = playerSongViewFragment.f47962b0;
                if (abstractC22519la2 != null) {
                    abstractC22519la2.mo28978u0(Math.min(list != null ? list.size() : 0, 3));
                    return Unit.f64582a;
                }
                C19981l.m26531m("songViewBinding");
                throw null;
            case 9:
                return ConcertHubViewModel.getCurrentLocation$lambda$4((ConcertHubViewModel) obj2, (Location) obj);
            default:
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                C18623c.m24753h((C20962H) obj2);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C0304a0(C20962H c20962h, C7880e c7880e) {
        this.f1057a = 10;
        this.f1058b = c20962h;
    }
}
