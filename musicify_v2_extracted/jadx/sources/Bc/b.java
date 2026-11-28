package Bc;

import D1.o;
import V0.M;
import com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl;
import com.apple.android.music.mediaapi.models.internals.SubscriptionOffers;
import com.apple.android.music.playback.util.SerializationUtils;
import com.apple.android.music.settings.fragment.SettingsViewModel;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import gk.g;
import kotlin.Unit;
import p308oi.l;
import p447w1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1234a;

    public /* synthetic */ b(int i10) {
        this.f1234a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f1234a) {
            case 0:
                return ((AMSAnyMapImpl) obj).wrap();
            case 1:
                return EmojiSubGroupDao_Impl.getAllSubGroups$lambda$4("SELECT * FROM emoji_sub_group", (p295o5.a) obj);
            case 2:
                L clearAndSetSemantics = (L) obj;
                kotlin.jvm.internal.l.g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f62964a;
            case 3:
                return SerializationUtils.json$lambda$1((g) obj);
            case 4:
                return SettingsViewModel.signIn$lambda$0((Throwable) obj);
            case 5:
                return AMSKit._get_itfeProvider_$lambda$19((Session) obj);
            case 6:
                return ((AMSAnyMapImpl) obj).wrap();
            case 7:
                M graphicsLayer = (M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.e(24);
                return Unit.f62964a;
            case 8:
                ((g) obj).f58912c = true;
                return Unit.f62964a;
            case 9:
                float f10 = p331q0.L.f68976a;
                return Boolean.TRUE;
            case 10:
                return SubscriptionOffers.json$lambda$0((g) obj);
            case 11:
                ((Float) obj).floatValue();
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new o(((Integer) obj).intValue());
        }
    }
}
