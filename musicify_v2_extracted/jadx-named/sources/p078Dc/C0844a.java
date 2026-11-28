package p078Dc;

import com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.mediaservices.amskit.bindings.StringVector;
import com.apple.mediaservices.amskit.itfe.ITFEProvider;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p135G5.InterfaceC1560p;
import p170I.C2134o;
import p438V0.C7017y;
import p478X0.InterfaceC7568e;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: Dc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0844a implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2852a;

    public /* synthetic */ C0844a(int i10) {
        this.f2852a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f2852a) {
            case 0:
                return ITFEProvider.getITFEs$lambda$0((StringVector) obj);
            case 1:
                InterfaceC1560p it = (InterfaceC1560p) obj;
                C19981l.m26525g(it, "it");
                return it;
            case 2:
                return Float.valueOf(((C2134o) obj).f6875a);
            case 3:
                return SettingsViewModel.getPreferenceItems$lambda$11(((Integer) obj).intValue());
            case 4:
                InterfaceC7568e onDrawBehind = (InterfaceC7568e) obj;
                C19981l.m26525g(onDrawBehind, "$this$onDrawBehind");
                InterfaceC7568e.m10047u1(onDrawBehind, C7017y.f23605b, 0L, 0L, 0.0f, 0, 126);
                return Unit.f64582a;
            case 5:
                return EmojiGroupDao_Impl.getAllGroups$lambda$4("SELECT * FROM emoji_group ORDER BY id ASC", (InterfaceC21050a) obj);
            case 6:
                return MediaLibraryFacadeHolder.queryArtworkForItems$lambda$1((Throwable) obj);
            case 7:
                return Unit.f64582a;
            case 8:
                return ExecuteHTTPRequestTask.perform$lambda$0((ExecuteHTTPRequestTask.Result) obj);
            case 9:
                return Unit.f64582a;
            default:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                return Unit.f64582a;
        }
    }
}
