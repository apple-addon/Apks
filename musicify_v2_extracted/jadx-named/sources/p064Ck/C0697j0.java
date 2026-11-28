package p064Ck;

import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2073Q;
import p306Oc.C4446c;
import p438V0.InterfaceC6967M;
import p558b0.C9664b1;
import p558b0.InterfaceC9700m1;
import p683i1.C19081x;
import p723k0.C19631a;
import p723k0.C19635e;
import p740l0.C20052b1;
import p740l0.C20085m1;
import p769n0.EnumC20716c;
import p786o1.C21011l0;
import p803oi.InterfaceC21233l;
import p822q0.C21753M;
import p822q0.EnumC21755N;

/* JADX INFO: renamed from: Ck.j0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0697j0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2361a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2362b;

    public /* synthetic */ C0697j0(Object obj, int i10) {
        this.f2361a = i10;
        this.f2362b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f2361a) {
            case 0:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9344L1(Float.intBitsToFloat((int) (((C0713r0) this.f2362b).m1257e() >> 32)));
                return Unit.f64582a;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putInt("intent_destination_id", R.id.collab_list);
                bundle.putSerializable("mediaentity_item_collaborator", (MediaEntity) obj);
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) this.f2362b;
                bundle.putSerializable("collection_item_view", manageCollaboratorsFragment.m15497d1().getPlaylistCollectionItemView());
                CollaboratorDetailsFragment collaboratorDetailsFragment = new CollaboratorDetailsFragment();
                collaboratorDetailsFragment.setArguments(bundle);
                collaboratorDetailsFragment.show(manageCollaboratorsFragment.getChildFragmentManager(), "collaboratorDetail");
                return Unit.f64582a;
            case 2:
                return UIKitAndroidWebViewKt.toWebResourceResponse$lambda$1((HTTPResponse) this.f2362b, (String) obj);
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C20052b1 c20052b1 = (C20052b1) this.f2362b;
                boolean z10 = c20052b1.f64778W;
                if (!zBooleanValue) {
                    c20052b1.m26576u2();
                    C20085m1 c20085m1 = c20052b1.f64774Q;
                    C19635e c19635e = c20085m1.f64948a;
                    C9664b1 c9664b1 = c20085m1.f64949b;
                    EnumC20716c enumC20716c = EnumC20716c.MergeIfPossible;
                    c19635e.f63351b.m26195a().m26636b();
                    C19631a c19631a = c19635e.f63351b;
                    c19631a.m26199e(null);
                    c20085m1.m26633l(c19631a);
                    C19635e.m26201a(c19635e, c9664b1, true, enumC20716c);
                    c20052b1.f64774Q.m26624a();
                } else if (z10) {
                    c20052b1.m26580y2(false);
                }
                C21011l0.m27773a(c20052b1, new C2073Q(c20052b1, 11));
                return Unit.f64582a;
            case 4:
                C19081x c19081x = (C19081x) obj;
                ((InterfaceC9700m1) this.f2362b).mo14034e(C4446c.m6775m(c19081x, false));
                c19081x.m25297a();
                return Unit.f64582a;
            default:
                return new C21753M((EnumC21755N) obj, (InterfaceC21233l) this.f2362b);
        }
    }
}
