package Ba;

import E1.InterfaceC1051j;
import V0.C2558y;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.common.ReactionsFragment;
import com.apple.android.music.common.views.MaskingView;
import com.apple.android.music.common.views.VocalAttenuationControl;
import com.apple.android.music.playback.model.PlayerMediaItem;
import com.apple.android.music.playback.model.PlayerQueueItem;
import com.apple.android.music.viewmodel.FloatingElementsViewModel;
import java.util.HashMap;
import kotlin.Unit;
import p233l0.F0;
import p242la.C5335f0;
import p338q8.AbstractC5940i5;
import p338q8.AbstractC6074q4;
import p338q8.eg;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1089b;

    public /* synthetic */ c0(Object obj, int i10) {
        this.f1088a = i10;
        this.f1089b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String subscriptionStoreId;
        Object obj2 = this.f1089b;
        switch (this.f1088a) {
            case 0:
                X0.e drawBehind = (X0.e) obj;
                kotlin.jvm.internal.l.g(drawBehind, "$this$drawBehind");
                l0 l0Var = (l0) obj2;
                long jB = C2558y.b(F3.m.c(l0Var.f1162b.invoke().intValue()), l0Var.f1161a ? j0.f1145c : j0.f1144b);
                float[] fArrA = V0.A.a();
                V0.A.b(2.2f, fArrA);
                Unit unit = Unit.f62964a;
                X0.e.k1(drawBehind, jB, 0.0f, 0L, null, new V0.B(fArrA), 0, 94);
                return Unit.f62964a;
            case 1:
                String it = (String) obj;
                kotlin.jvm.internal.l.g(it, "it");
                String str = (String) obj2;
                if (Gj.A.Q(it)) {
                    return it.length() < str.length() ? str : it;
                }
                return A.c.d(str, it);
            case 2:
                PlayerQueueItem item = (PlayerQueueItem) obj;
                kotlin.jvm.internal.l.g(item, "item");
                PlayerMediaItem item2 = item.getItem();
                kotlin.jvm.internal.l.f(item2, "getItem(...)");
                ((Y9.f) obj2).getClass();
                boolean z10 = item2.getPlaybackEndpointType() == 2 && ((subscriptionStoreId = item2.getSubscriptionStoreId()) == null || subscriptionStoreId.length() == 0);
                boolean z11 = true ^ z10;
                if (z10) {
                    item.getItem().getType();
                    item.getItem().getPlaybackEndpointType();
                    item.getItem().getSubscriptionStoreId();
                }
                return Boolean.valueOf(z11);
            case 3:
                String str2 = DialogHostFragment.f38410d;
                ((AbstractC6074q4) obj2).s0((Drawable) obj);
                return Unit.f62964a;
            case 4:
                String it2 = (String) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                ((InterfaceC7000t0) obj2).setValue(it2);
                return Unit.f62964a;
            case 5:
                View it3 = (View) obj;
                kotlin.jvm.internal.l.g(it3, "it");
                AbstractC5940i5 abstractC5940i5 = ((ReactionsFragment) obj2).f40628a;
                if (abstractC5940i5 != null) {
                    abstractC5940i5.f72585Y.removeView(it3);
                    return Unit.f62964a;
                }
                kotlin.jvm.internal.l.m("binding");
                throw null;
            case 6:
                ((RecyclerView) obj2).S();
                return Unit.f62964a;
            case 7:
                float fFloatValue = ((Float) obj).floatValue();
                VocalAttenuationControl vocalAttenuationControl = (VocalAttenuationControl) obj2;
                float fD = C5335f0.D(1.0f, vocalAttenuationControl.f42511k, fFloatValue);
                float fD2 = C5335f0.D(1.0f, vocalAttenuationControl.f42510j, fFloatValue);
                float f10 = VocalAttenuationControl.f42489c0;
                float fD3 = C5335f0.D(f10, VocalAttenuationControl.f42490d0 + f10, fFloatValue);
                vocalAttenuationControl.setScaleX(fD);
                vocalAttenuationControl.setScaleY(fD2);
                eg egVar = vocalAttenuationControl.f42506e;
                egVar.f72270X.setRadius(fD3);
                float f11 = VocalAttenuationControl.f42491e0;
                Integer numValueOf = Integer.valueOf(p347qi.a.b(f11 / fD));
                MaskingView maskingView = egVar.f72273a0;
                maskingView.setMaskWidth(numValueOf);
                maskingView.setMaskHeight(Integer.valueOf(p347qi.a.b(f11 / fD2)));
                return Unit.f62964a;
            case 8:
                X0.e Canvas = (X0.e) obj;
                kotlin.jvm.internal.l.g(Canvas, "$this$Canvas");
                InterfaceC6995q0 interfaceC6995q0 = (InterfaceC6995q0) obj2;
                float f12 = 2;
                X0.e.k1(Canvas, C2558y.f23307e, (interfaceC6995q0.a() - 50.0f) / f12, (((long) Float.floatToRawIntBits(interfaceC6995q0.a() / f12)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(interfaceC6995q0.a() / f12))), new X0.j(0, 0, 50.0f, 0.0f, 30), null, 15, 40);
                return Unit.f62964a;
            case 9:
                ((F0) obj2).b((InterfaceC1051j) obj);
                return Unit.f62964a;
            case 10:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                return new la.I.c((FloatingElementsViewModel) obj2);
            default:
                String query = (String) obj;
                kotlin.jvm.internal.l.g(query, "query");
                PlaylistEditViewModel.doAnthemQuery$default((PlaylistEditViewModel) obj2, query, query, K9.a.QUERY, null, null, 16, null);
                return Unit.f62964a;
        }
    }
}
