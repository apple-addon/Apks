package p053C9;

import com.apple.android.music.playback.player.mediasource.AccountlessPlaybackRequest;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl;
import com.apple.mediaservices.amskit.bindings.IHTTPHeaderMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p763m7.C20585d;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: C9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0588d implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1989a;

    public /* synthetic */ C0588d(int i10) {
        this.f1989a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f1989a) {
            case 0:
                Throwable it = (Throwable) obj;
                C19981l.m26525g(it, "it");
                it.printStackTrace();
                return null;
            case 1:
                return Boolean.valueOf(AccountlessPlaybackRequest.createRequestBody$lambda$1((Map.Entry) obj));
            case 2:
                return WebViewHolderImpl.evaluateJavaScript$lambda$2((String) obj);
            case 3:
                return IHTTPHeaderMap.asSequence$lambda$1$lambda$0((Pair) obj);
            default:
                C20585d it2 = (C20585d) obj;
                C19981l.m26525g(it2, "it");
                return Integer.valueOf(it2.f66786k);
        }
    }
}
