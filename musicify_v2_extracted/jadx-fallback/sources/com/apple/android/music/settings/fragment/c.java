package com.apple.android.music.settings.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/settings/fragment/c;", "Lcom/apple/android/music/common/fragment/a;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c extends com.apple.android.music.common.fragment.C3464a {
    public c() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r2, android.view.ViewGroup r3, android.os.Bundle r4) {
            r1 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onCreateView(r2, r3, r4)
            r4 = 2131559402(0x7f0d03ea, float:1.8744147E38)
            r0 = 0
            android.view.View r2 = r2.inflate(r4, r3, r0)
            kotlin.jvm.internal.l.d(r2)
            r3 = 2131362552(0x7f0a02f8, float:1.8344888E38)
            android.view.View r3 = r2.findViewById(r3)
            com.apple.android.music.common.views.CustomTextView r3 = (com.apple.android.music.common.views.CustomTextView) r3
            android.text.method.ScrollingMovementMethod r4 = new android.text.method.ScrollingMovementMethod
            r4.<init>()
            r3.setMovementMethod(r4)
            r4 = 2132018245(0x7f140445, float:1.9674791E38)
            java.lang.String r1 = r1.getString(r4)
            android.text.Spanned r1 = android.text.Html.fromHtml(r1, r0)
            r3.setText(r1)
            android.text.method.MovementMethod r1 = android.text.method.LinkMovementMethod.getInstance()
            r3.setMovementMethod(r1)
            return r2
    }
}
