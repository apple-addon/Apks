package Dc;

import G5.p;
import I.C1255o;
import V0.C2558y;
import X0.e;
import com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.mediaapi.repository.MediaLibraryFacadeHolder;
import com.apple.android.music.settings2.model.SettingsViewModel;
import com.apple.mediaservices.amskit.bindings.StringVector;
import com.apple.mediaservices.amskit.itfe.ITFEProvider;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import kotlin.Unit;
import p308oi.l;
import p447w1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2850a;

    public /* synthetic */ a(int i10) {
        this.f2850a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f2850a) {
            case 0:
                return ITFEProvider.getITFEs$lambda$0((StringVector) obj);
            case 1:
                p it = (p) obj;
                kotlin.jvm.internal.l.g(it, "it");
                return it;
            case 2:
                return Float.valueOf(((C1255o) obj).f6810a);
            case 3:
                return SettingsViewModel.getPreferenceItems$lambda$11(((Integer) obj).intValue());
            case 4:
                e onDrawBehind = (e) obj;
                kotlin.jvm.internal.l.g(onDrawBehind, "$this$onDrawBehind");
                e.u1(onDrawBehind, C2558y.f23304b, 0L, 0L, 0.0f, 0, 126);
                return Unit.f62964a;
            case 5:
                return EmojiGroupDao_Impl.getAllGroups$lambda$4("SELECT * FROM emoji_group ORDER BY id ASC", (p295o5.a) obj);
            case 6:
                return MediaLibraryFacadeHolder.queryArtworkForItems$lambda$1((Throwable) obj);
            case 7:
                return Unit.f62964a;
            case 8:
                return ExecuteHTTPRequestTask.perform$lambda$0((ExecuteHTTPRequestTask.Result) obj);
            case 9:
                return Unit.f62964a;
            default:
                L semantics = (L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                return Unit.f62964a;
        }
    }
}
