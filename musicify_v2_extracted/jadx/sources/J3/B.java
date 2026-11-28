package J3;

import C3.C1004w;
import com.airbnb.epoxy.AbstractC3235l;
import com.airbnb.epoxy.AbstractC3245w;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.CacheKeyFactory;
import com.google.android.exoplayer2.upstream.cache.CacheUtil;
import com.google.android.exoplayer2.util.EventDispatcher;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class B implements C1004w.a, Dh.e, EventDispatcher.Event, CacheKeyFactory, com.airbnb.epoxy.g0 {
    public static String a(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static HashMap b(String str, String str2) {
        HashMap map = new HashMap();
        map.put(str, str2);
        return map;
    }

    public static void c(StringBuilder sb2, String str, long j10, String str2) {
        sb2.append(str);
        sb2.append(j10);
        sb2.append(str2);
    }

    public static void e(StringBuilder sb2, String str, String str2, int i10, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(i10);
        sb2.append(str3);
    }

    @Override // Dh.e
    public void accept(Object obj) {
        ((com.apple.android.medialibrary.library.a) com.apple.android.medialibrary.library.a.d0()).f37773b.a((com.apple.android.medialibrary.results.l) obj);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheKeyFactory
    public String buildCacheKey(DataSpec dataSpec) {
        return CacheUtil.lambda$static$0(dataSpec);
    }

    @Override // com.airbnb.epoxy.g0
    public void d(AbstractC3245w abstractC3245w, Object obj) {
        PlaylistPageController.addNoSearchResultsModel$lambda$102$lambda$101((com.apple.android.music.Q) abstractC3245w, (AbstractC3235l.a) obj);
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        ((InterfaceC1328b) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmKeysRestored();
    }
}
