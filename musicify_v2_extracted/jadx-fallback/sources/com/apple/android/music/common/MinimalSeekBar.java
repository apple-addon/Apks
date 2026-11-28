package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/common/MinimalSeekBar;", "Lq/u;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MinimalSeekBar extends p330q.C5741u {
    public MinimalSeekBar(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.<init>(r2, r0)
            return
    }

    public MinimalSeekBar(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public MinimalSeekBar(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>(r2, r3, r4)
            r3 = 1
            r1.setFocusable(r3)
            r3 = 2131232773(0x7f080805, float:1.8081665E38)
            android.graphics.drawable.Drawable r3 = r2.getDrawable(r3)
            r1.setThumb(r3)
            r3 = 2131232516(0x7f080704, float:1.8081143E38)
            android.graphics.drawable.Drawable r3 = r2.getDrawable(r3)
            r1.setProgressDrawable(r3)
            r3 = 2131232515(0x7f080703, float:1.8081141E38)
            android.graphics.drawable.Drawable r3 = r2.getDrawable(r3)
            r1.setIndeterminateDrawable(r3)
            r3 = 2131100620(0x7f0603cc, float:1.7813627E38)
            int r2 = r2.getColor(r3)
            android.content.res.ColorStateList r2 = android.content.res.ColorStateList.valueOf(r2)
            r1.setIndeterminateTintList(r2)
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.SRC_IN
            r1.setIndeterminateTintMode(r2)
            android.graphics.drawable.Drawable r1 = r1.getThumb()
            r2 = 0
            r1.setVisible(r2, r2)
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent r2) {
            r1 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.g(r2, r0)
            super.onInitializeAccessibilityEvent(r2)
            int r1 = r2.getEventType()
            r0 = 4
            if (r1 == r0) goto L19
            int r1 = r2.getEventType()
            r0 = 2048(0x800, float:2.87E-42)
            if (r1 != r0) goto L18
            goto L19
        L18:
            return
        L19:
            r1 = 0
            r2.setSource(r1)
            r2.setPackageName(r1)
            r0 = 0
            r2.setEnabled(r0)
            r2.setClassName(r1)
            r2.setContentDescription(r1)
            return
    }
}
