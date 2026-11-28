package p195J3;

import com.airbnb.epoxy.AbstractC10432l;
import com.airbnb.epoxy.AbstractC10469w;
import com.airbnb.epoxy.InterfaceC10423g0;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.C10588Q;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.google.android.exoplayer2.drm.DefaultDrmSessionEventListener;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.CacheKeyFactory;
import com.google.android.exoplayer2.upstream.cache.CacheUtil;
import com.google.android.exoplayer2.util.EventDispatcher;
import java.util.HashMap;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;

/* JADX INFO: renamed from: J3.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2446B implements C0549w.a, InterfaceC0873e, EventDispatcher.Event, CacheKeyFactory, InterfaceC10423g0 {
    /* JADX INFO: renamed from: a */
    public static String m3847a(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: b */
    public static HashMap m3848b(String str, String str2) {
        HashMap map = new HashMap();
        map.put(str, str2);
        return map;
    }

    /* JADX INFO: renamed from: c */
    public static void m3849c(StringBuilder sb2, String str, long j10, String str2) {
        sb2.append(str);
        sb2.append(j10);
        sb2.append(str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m3850e(StringBuilder sb2, String str, String str2, int i10, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(i10);
        sb2.append(str3);
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        ((C10503a) C10503a.m15114d0()).f38366b.mo15198a((AbstractC10525l) obj);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheKeyFactory
    public String buildCacheKey(DataSpec dataSpec) {
        return CacheUtil.lambda$static$0(dataSpec);
    }

    @Override // com.airbnb.epoxy.InterfaceC10423g0
    /* JADX INFO: renamed from: d */
    public void mo220d(AbstractC10469w abstractC10469w, Object obj) {
        PlaylistPageController.addNoSearchResultsModel$lambda$102$lambda$101((C10588Q) abstractC10469w, (AbstractC10432l.a) obj);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }

    @Override // com.google.android.exoplayer2.util.EventDispatcher.Event
    public void sendTo(Object obj) {
        ((DefaultDrmSessionEventListener) obj).onDrmKeysRestored();
    }
}
