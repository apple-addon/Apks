package O4;

import Gj.C1149a;
import H.C1154b0;
import H.C1155c;
import H.C1182p0;
import H.InterfaceC1183q;
import H.N0;
import H.P0;
import I.C1251m;
import I.R0;
import V.C2512c;
import V.InterfaceC2532x;
import androidx.navigation.NavControllerViewModel;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.mediaservices.amskit.campaignattribution.CampaignAttributionTask;
import com.apple.mediaservices.amskit.webcontainers.WebJSResponse;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: renamed from: O4.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1813x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14745a;

    public /* synthetic */ C1813x(int i10) {
        this.f14745a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f14745a) {
            case 0:
                p374s3.a initializer = (p374s3.a) obj;
                kotlin.jvm.internal.l.g(initializer, "$this$initializer");
                return new NavControllerViewModel();
            case 1:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$16(((Boolean) obj).booleanValue());
            case 2:
                return MediaHlsAssetCache.sortAndMergeByteRange$lambda$35((Pair) obj);
            case 3:
                ((Integer) obj).getClass();
                return null;
            case 4:
                InterfaceC1183q AnimatedContent = (InterfaceC1183q) obj;
                kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
                I.C c10 = I.D.f6597d;
                N0 n0B = C1182p0.e(new R0(640, BR.hasVariation, c10), 2).b(C1182p0.g(C1251m.f(640, BR.hasVariation, null, 4), 0.9f));
                P0 p0B = C1182p0.f(new R0(640, BR.hasVariation, c10), 2).b(C1182p0.h(C1251m.f(640, BR.hasVariation, null, 4)));
                int i10 = C1155c.f5745b;
                return new C1154b0(n0B, p0B);
            case 5:
                int i11 = StoreBaseActivity.f39972n0;
                Objects.toString((SubscriptionStatus) obj);
                return Unit.f62964a;
            case 6:
                InterfaceC2532x item = (InterfaceC2532x) obj;
                int i12 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(item, "$this$item");
                return new C2512c(C1149a.b(12));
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
