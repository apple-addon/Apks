package p032Ba;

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
import kotlin.jvm.internal.C19981l;
import la.C20162I;
import la.C20236f0;
import p000A.C0002c;
import p089E1.InterfaceC0975j;
import p112F3.C1255m;
import p149Gj.C1708A;
import p222K9.EnumC3244a;
import p438V0.C6955A;
import p438V0.C6956B;
import p438V0.C7017y;
import p478X0.C7573j;
import p478X0.InterfaceC7568e;
import p507Y9.C7955f;
import p740l0.InputConnectionC20007F0;
import p803oi.InterfaceC21233l;
import p829q8.AbstractC22399eg;
import p829q8.AbstractC22460i5;
import p829q8.AbstractC22598q4;
import p837qi.C22829a;
import p984z0.C25549S;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0308c0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1070a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1071b;

    public /* synthetic */ C0308c0(Object obj, int i10) {
        this.f1070a = i10;
        this.f1071b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        String subscriptionStoreId;
        Object obj2 = this.f1071b;
        switch (this.f1070a) {
            case 0:
                InterfaceC7568e drawBehind = (InterfaceC7568e) obj;
                C19981l.m26525g(drawBehind, "$this$drawBehind");
                C0326l0 c0326l0 = (C0326l0) obj2;
                long jM9469b = C7017y.m9469b(C1255m.m2189c(c0326l0.f1144b.invoke().intValue()), c0326l0.f1143a ? C0322j0.f1127c : C0322j0.f1126b);
                float[] fArrM9329a = C6955A.m9329a();
                C6955A.m9330b(2.2f, fArrM9329a);
                Unit unit = Unit.f64582a;
                InterfaceC7568e.m10045k1(drawBehind, jM9469b, 0.0f, 0L, null, new C6956B(fArrM9329a), 0, 94);
                return Unit.f64582a;
            case 1:
                String it = (String) obj;
                C19981l.m26525g(it, "it");
                String str = (String) obj2;
                if (C1708A.m2860Q(it)) {
                    return it.length() < str.length() ? str : it;
                }
                return C0002c.m10d(str, it);
            case 2:
                PlayerQueueItem item = (PlayerQueueItem) obj;
                C19981l.m26525g(item, "item");
                PlayerMediaItem item2 = item.getItem();
                C19981l.m26524f(item2, "getItem(...)");
                ((C7955f) obj2).getClass();
                boolean z10 = item2.getPlaybackEndpointType() == 2 && ((subscriptionStoreId = item2.getSubscriptionStoreId()) == null || subscriptionStoreId.length() == 0);
                boolean z11 = true ^ z10;
                if (z10) {
                    item.getItem().getType();
                    item.getItem().getPlaybackEndpointType();
                    item.getItem().getSubscriptionStoreId();
                }
                return Boolean.valueOf(z11);
            case 3:
                String str2 = DialogHostFragment.f39579d;
                ((AbstractC22598q4) obj2).mo29026s0((Drawable) obj);
                return Unit.f64582a;
            case 4:
                String it2 = (String) obj;
                C19981l.m26525g(it2, "it");
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                ((InterfaceC25623t0) obj2).setValue(it2);
                return Unit.f64582a;
            case 5:
                View it3 = (View) obj;
                C19981l.m26525g(it3, "it");
                AbstractC22460i5 abstractC22460i5 = ((ReactionsFragment) obj2).f41815a;
                if (abstractC22460i5 != null) {
                    abstractC22460i5.f74293Y.removeView(it3);
                    return Unit.f64582a;
                }
                C19981l.m26531m("binding");
                throw null;
            case 6:
                ((RecyclerView) obj2).m13457S();
                return Unit.f64582a;
            case 7:
                float fFloatValue = ((Float) obj).floatValue();
                VocalAttenuationControl vocalAttenuationControl = (VocalAttenuationControl) obj2;
                float fM26713D = C20236f0.m26713D(1.0f, vocalAttenuationControl.f43713k, fFloatValue);
                float fM26713D2 = C20236f0.m26713D(1.0f, vocalAttenuationControl.f43712j, fFloatValue);
                float f10 = VocalAttenuationControl.f43691c0;
                float fM26713D3 = C20236f0.m26713D(f10, VocalAttenuationControl.f43692d0 + f10, fFloatValue);
                vocalAttenuationControl.setScaleX(fM26713D);
                vocalAttenuationControl.setScaleY(fM26713D2);
                AbstractC22399eg abstractC22399eg = vocalAttenuationControl.f43708e;
                abstractC22399eg.f73978X.setRadius(fM26713D3);
                float f11 = VocalAttenuationControl.f43693e0;
                Integer numValueOf = Integer.valueOf(C22829a.m29134b(f11 / fM26713D));
                MaskingView maskingView = abstractC22399eg.f73981a0;
                maskingView.setMaskWidth(numValueOf);
                maskingView.setMaskHeight(Integer.valueOf(C22829a.m29134b(f11 / fM26713D2)));
                return Unit.f64582a;
            case 8:
                InterfaceC7568e Canvas = (InterfaceC7568e) obj;
                C19981l.m26525g(Canvas, "$this$Canvas");
                InterfaceC25614q0 interfaceC25614q0 = (InterfaceC25614q0) obj2;
                float f12 = 2;
                InterfaceC7568e.m10045k1(Canvas, C7017y.f23608e, (interfaceC25614q0.mo31756a() - 50.0f) / f12, (((long) Float.floatToRawIntBits(interfaceC25614q0.mo31756a() / f12)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(interfaceC25614q0.mo31756a() / f12))), new C7573j(0, 0, 50.0f, 0.0f, 30), null, 15, 40);
                return Unit.f64582a;
            case 9:
                ((InputConnectionC20007F0) obj2).m26546b((InterfaceC0975j) obj);
                return Unit.f64582a;
            case 10:
                C25549S DisposableEffect = (C25549S) obj;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                return new C20162I.c((FloatingElementsViewModel) obj2);
            default:
                String query = (String) obj;
                C19981l.m26525g(query, "query");
                PlaylistEditViewModel.doAnthemQuery$default((PlaylistEditViewModel) obj2, query, query, EnumC3244a.QUERY, null, null, 16, null);
                return Unit.f64582a;
        }
    }
}
