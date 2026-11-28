package Sb;

import V0.AbstractC2555v;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolder;
import com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class J1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f19585b;

    public /* synthetic */ J1(List list, int i10) {
        this.f19584a = i10;
        this.f19585b = list;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f19584a) {
            case 0:
                S0.f drawWithCache = (S0.f) obj;
                kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                return drawWithCache.b(new K1(AbstractC2555v.a.e(0.0f, 14, 0L, this.f19585b), 0));
            default:
                return WebViewHolderImpl$createAndInitWebView$1$1.onParticipantsRemoved$lambda$4(this.f19585b, (WebViewHolder.Listener) obj);
        }
    }
}
