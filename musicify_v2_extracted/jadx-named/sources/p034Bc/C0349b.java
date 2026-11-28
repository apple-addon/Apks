package p034Bc;

import com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao_Impl;
import com.apple.android.music.mediaapi.models.internals.SubscriptionOffers;
import com.apple.android.music.playback.util.SerializationUtils;
import com.apple.android.music.settings.fragment.SettingsViewModel;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0760o;
import p438V0.InterfaceC6967M;
import p660gk.C18812g;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p822q0.C21751L;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: Bc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0349b implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1216a;

    public /* synthetic */ C0349b(int i10) {
        this.f1216a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f1216a) {
            case 0:
                return ((AMSAnyMapImpl) obj).wrap();
            case 1:
                return EmojiSubGroupDao_Impl.getAllSubGroups$lambda$4("SELECT * FROM emoji_sub_group", (InterfaceC21050a) obj);
            case 2:
                InterfaceC24253L clearAndSetSemantics = (InterfaceC24253L) obj;
                C19981l.m26525g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f64582a;
            case 3:
                return SerializationUtils.json$lambda$1((C18812g) obj);
            case 4:
                return SettingsViewModel.signIn$lambda$0((Throwable) obj);
            case 5:
                return AMSKit._get_itfeProvider_$lambda$19((Session) obj);
            case 6:
                return ((AMSAnyMapImpl) obj).wrap();
            case 7:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9350e(24);
                return Unit.f64582a;
            case 8:
                ((C18812g) obj).f60472c = true;
                return Unit.f64582a;
            case 9:
                float f10 = C21751L.f70673a;
                return Boolean.TRUE;
            case 10:
                return SubscriptionOffers.json$lambda$0((C18812g) obj);
            case 11:
                ((Float) obj).floatValue();
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C0760o(((Integer) obj).intValue());
        }
    }
}
