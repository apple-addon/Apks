package Sb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class J1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.List f19585b;

    public /* synthetic */ J1(java.util.List r1, int r2) {
            r0 = this;
            r0.f19584a = r2
            r0.f19585b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f19584a
            switch(r0) {
                case 0: goto Le;
                default: goto L5;
            }
        L5:
            java.util.List r4 = r4.f19585b
            com.apple.android.svgroupactivities.impl.webview.WebViewHolder$Listener r5 = (com.apple.android.svgroupactivities.impl.webview.WebViewHolder.Listener) r5
            kotlin.Unit r4 = com.apple.android.svgroupactivities.impl.webview.WebViewHolderImpl$createAndInitWebView$1$1.b(r4, r5)
            return r4
        Le:
            S0.f r5 = (S0.f) r5
            java.lang.String r0 = "$this$drawWithCache"
            kotlin.jvm.internal.l.g(r5, r0)
            java.util.List r4 = r4.f19585b
            r0 = 0
            r2 = 0
            r3 = 14
            V0.Z r4 = V0.AbstractC2555v.a.e(r2, r3, r0, r4)
            Sb.K1 r0 = new Sb.K1
            r1 = 0
            r0.<init>(r4, r1)
            lh.f r4 = r5.b(r0)
            return r4
    }
}
