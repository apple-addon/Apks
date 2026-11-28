package p298O4;

import androidx.navigation.NavControllerViewModel;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask;
import com.apple.mediaservices.amskit.webcontainers.WebJSResponse;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1710a;
import p150H.C1763N0;
import p150H.C1767P0;
import p150H.C1791b0;
import p150H.C1793c;
import p150H.C1824p0;
import p150H.InterfaceC1825q;
import p170I.C2045C;
import p170I.C2047D;
import p170I.C2075R0;
import p170I.C2128m;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p803oi.InterfaceC21233l;
import p865s3.AbstractC23015a;

/* JADX INFO: renamed from: O4.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4391x implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14933a;

    public /* synthetic */ C4391x(int i10) {
        this.f14933a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f14933a) {
            case 0:
                AbstractC23015a initializer = (AbstractC23015a) obj;
                C19981l.m26525g(initializer, "$this$initializer");
                return new NavControllerViewModel();
            case 1:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$16(((Boolean) obj).booleanValue());
            case 2:
                return MediaHlsAssetCache.sortAndMergeByteRange$lambda$35((Pair) obj);
            case 3:
                ((Integer) obj).getClass();
                return null;
            case 4:
                InterfaceC1825q AnimatedContent = (InterfaceC1825q) obj;
                C19981l.m26525g(AnimatedContent, "$this$AnimatedContent");
                C2045C c2045c = C2047D.f6662d;
                C1763N0 c1763n0M2991b = C1824p0.m3042e(new C2075R0(640, C13449BR.hasVariation, c2045c), 2).m2991b(C1824p0.m3044g(C2128m.m3509f(640, C13449BR.hasVariation, null, 4), 0.9f));
                C1767P0 c1767p0M2993b = C1824p0.m3043f(new C2075R0(640, C13449BR.hasVariation, c2045c), 2).m2993b(C1824p0.m3045h(C2128m.m3509f(640, C13449BR.hasVariation, null, 4)));
                int i10 = C1793c.f5791b;
                return new C1791b0(c1763n0M2991b, c1767p0M2993b);
            case 5:
                int i11 = StoreBaseActivity.f41152n0;
                Objects.toString((SubscriptionStatus) obj);
                return Unit.f64582a;
            case 6:
                InterfaceC6952x item = (InterfaceC6952x) obj;
                int i12 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(item, "$this$item");
                return new C6929c(C1710a.m2888b(12));
            case 7:
                float fFloatValue = ((Float) obj).floatValue();
                return Float.valueOf(fFloatValue > 0.008856f ? (float) Math.pow(fFloatValue, 0.33333334f) : (fFloatValue * 7.787f) + 0.13793103f);
            case 8:
                return CampaignAttributionTask.Options.Companion.build$lambda$0((CampaignAttributionTask.OptionsBuilder) obj);
            default:
                return WebJSResponse.Companion.make_SxA4cEA$lambda$0((com.apple.mediaservices.amskit.bindings.WebJSResponse) obj);
        }
    }
}
