package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/apple/android/music/common/views/MaxFontScaleLinearLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MaxFontScaleLinearLayout extends android.widget.LinearLayout {
    public MaxFontScaleLinearLayout(android.content.Context r4) {
            r3 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r1 = 0
            r2 = 6
            r3.<init>(r4, r0, r2, r1)
            return
    }

    public MaxFontScaleLinearLayout(android.content.Context r3, android.util.AttributeSet r4) {
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r3, r0)
            r0 = 4
            r1 = 0
            r2.<init>(r3, r4, r0, r1)
            return
    }

    public MaxFontScaleLinearLayout(android.content.Context r5, android.util.AttributeSet r6, int r7) {
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r5, r0)
            r0 = 1069547520(0x3fc00000, float:1.5)
            if (r6 == 0) goto L22
            int[] r1 = com.apple.android.music.P0.f38147k
            r2 = 0
            android.content.res.TypedArray r1 = r5.obtainStyledAttributes(r6, r1, r7, r2)
            java.lang.String r3 = "obtainStyledAttributes(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            float r0 = r1.getFloat(r2, r0)     // Catch: java.lang.Throwable -> L1d
            r1.recycle()
            goto L22
        L1d:
            r4 = move-exception
            r1.recycle()
            throw r4
        L22:
            android.content.res.Configuration r1 = new android.content.res.Configuration
            android.content.res.Resources r2 = r5.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            r1.<init>(r2)
            float r2 = r1.fontScale
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 <= 0) goto L37
            r1.fontScale = r0
        L37:
            android.content.Context r5 = r5.createConfigurationContext(r1)
            java.lang.String r0 = "createConfigurationContext(...)"
            kotlin.jvm.internal.l.f(r5, r0)
            r4.<init>(r5, r6, r7)
            return
    }

    public /* synthetic */ MaxFontScaleLinearLayout(android.content.Context r1, android.util.AttributeSet r2, int r3, int r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L5
            r2 = 0
        L5:
            r3 = 0
            r0.<init>(r1, r2, r3)
            return
    }
}
