package Ck;

import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.CollaboratorDetailsFragment;
import com.apple.android.music.collection.mediaapi.fragment.ManageCollaboratorsFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import com.apple.mediaservices.amsuikit.pageview.webcontainer.webview.UIKitAndroidWebViewKt;
import kotlin.Unit;
import p024b0.C2991b1;
import p024b0.InterfaceC3024m1;
import p233l0.b1;
import p233l0.m1;
import p291o1.C5574l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2363b;

    public /* synthetic */ j0(Object obj, int i10) {
        this.f2362a = i10;
        this.f2363b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f2362a) {
            case 0:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.L1(Float.intBitsToFloat((int) (((r0) this.f2363b).e() >> 32)));
                return Unit.f62964a;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putInt("intent_destination_id", R.id.collab_list);
                bundle.putSerializable("mediaentity_item_collaborator", (MediaEntity) obj);
                ManageCollaboratorsFragment manageCollaboratorsFragment = (ManageCollaboratorsFragment) this.f2363b;
                bundle.putSerializable("collection_item_view", manageCollaboratorsFragment.d1().getPlaylistCollectionItemView());
                CollaboratorDetailsFragment collaboratorDetailsFragment = new CollaboratorDetailsFragment();
                collaboratorDetailsFragment.setArguments(bundle);
                collaboratorDetailsFragment.show(manageCollaboratorsFragment.getChildFragmentManager(), "collaboratorDetail");
                return Unit.f62964a;
            case 2:
                return UIKitAndroidWebViewKt.toWebResourceResponse$lambda$1((HTTPResponse) this.f2363b, (String) obj);
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                b1 b1Var = (b1) this.f2363b;
                boolean z10 = b1Var.f63157W;
                if (!zBooleanValue) {
                    b1Var.u2();
                    m1 m1Var = b1Var.f63153Q;
                    p213k0.e eVar = m1Var.f63325a;
                    C2991b1 c2991b1 = m1Var.f63326b;
                    p270n0.c cVar = p270n0.c.MergeIfPossible;
                    eVar.f61749b.a().b();
                    p213k0.a aVar = eVar.f61749b;
                    aVar.e(null);
                    m1Var.l(aVar);
                    p213k0.e.a(eVar, c2991b1, true, cVar);
                    b1Var.f63153Q.a();
                } else if (z10) {
                    b1Var.y2(false);
                }
                C5574l0.a(b1Var, new I.Q(b1Var, 11));
                return Unit.f62964a;
            case 4:
                p173i1.x xVar = (p173i1.x) obj;
                ((InterfaceC3024m1) this.f2363b).e(Oc.c.m(xVar, false));
                xVar.a();
                return Unit.f62964a;
            default:
                return new p331q0.M((p331q0.N) obj, (p308oi.l) this.f2363b);
        }
    }
}
