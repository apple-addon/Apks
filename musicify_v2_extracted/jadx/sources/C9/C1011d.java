package C9;

import com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl;
import com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: renamed from: C9.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1011d implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1992a;

    public /* synthetic */ C1011d(int i10) {
        this.f1992a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f1992a) {
            case 0:
                Throwable it = (Throwable) obj;
                kotlin.jvm.internal.l.g(it, "it");
                it.printStackTrace();
                return null;
            case 1:
                return Boolean.valueOf(AccountlessPlaybackRequest.createRequestBody$lambda$1((Map.Entry) obj));
            case 2:
                return WebViewHolderImpl.evaluateJavaScript$lambda$2((String) obj);
            case 3:
                return IHTTPHeaderMap.asSequence$lambda$1$lambda$0((Pair) obj);
            default:
                p258m7.d it2 = (p258m7.d) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                return Integer.valueOf(it2.f65134k);
        }
    }
}
