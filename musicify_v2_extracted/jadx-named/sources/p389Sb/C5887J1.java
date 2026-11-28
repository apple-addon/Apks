package p389Sb;

import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p378S0.C5656f;
import p438V0.AbstractC7014v;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sb.J1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5887J1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19838a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f19839b;

    public /* synthetic */ C5887J1(List list, int i10) {
        this.f19838a = i10;
        this.f19839b = list;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19838a) {
            case 0:
                C5656f drawWithCache = (C5656f) obj;
                C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                return drawWithCache.m8253b(new C5894K1(AbstractC7014v.a.m9462e(0.0f, 14, 0L, this.f19839b), 0));
            default:
                return WebViewHolderImpl$createAndInitWebView$1$1.onParticipantsRemoved$lambda$4(this.f19839b, (WebViewHolder.Listener) obj);
        }
    }
}
