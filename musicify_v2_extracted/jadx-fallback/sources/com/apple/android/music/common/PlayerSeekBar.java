package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerSeekBar extends p330q.C5741u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40614c;

    public PlayerSeekBar(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public PlayerSeekBar(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public PlayerSeekBar(android.content.Context r6, android.util.AttributeSet r7, int r8) {
            r5 = this;
            r5.<init>(r6, r7, r8)
            android.content.res.Resources r8 = r5.getResources()
            r0 = 1
            r5.setFocusable(r0)
            r1 = 2131100620(0x7f0603cc, float:1.7813627E38)
            int r2 = r8.getColor(r1)
            r5.f40614c = r2
            r3 = 0
            r4 = 2131232775(0x7f080807, float:1.8081669E38)
            if (r7 == 0) goto L2e
            int[] r2 = com.apple.android.music.P0.f38149n
            android.content.res.TypedArray r7 = r6.obtainStyledAttributes(r7, r2)
            int r2 = r8.getColor(r1)
            int r2 = r7.getColor(r0, r2)
            r5.f40613b = r2
            int r4 = r7.getResourceId(r3, r4)
        L2e:
            L8.b r7 = new L8.b
            r7.<init>(r8, r2)
            r5.setThumb(r7)
            android.graphics.drawable.Drawable r7 = r6.getDrawable(r4)
            r5.setProgressDrawable(r7)
            android.graphics.drawable.Drawable r7 = r5.getIndeterminateDrawable()
            if (r7 == 0) goto L50
            android.graphics.drawable.Drawable r7 = r5.getIndeterminateDrawable()
            int r6 = r6.getColor(r1)
            android.graphics.PorterDuff$Mode r8 = android.graphics.PorterDuff.Mode.SRC_IN
            r7.setColorFilter(r6, r8)
        L50:
            boolean r6 = r5.isIndeterminate()
            if (r6 == 0) goto L5d
            android.graphics.drawable.Drawable r5 = r5.getThumb()
            r5.setVisible(r3, r3)
        L5d:
            return
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(android.view.accessibility.AccessibilityEvent r2) {
            r1 = this;
            super.onInitializeAccessibilityEvent(r2)
            int r1 = r2.getEventType()
            r0 = 4
            if (r1 == r0) goto L14
            int r1 = r2.getEventType()
            r0 = 2048(0x800, float:2.87E-42)
            if (r1 != r0) goto L13
            goto L14
        L13:
            return
        L14:
            r1 = 0
            r2.setSource(r1)
            r2.setPackageName(r1)
            r0 = 0
            r2.setEnabled(r0)
            r2.setClassName(r1)
            r2.setContentDescription(r1)
            return
    }

    @Override // android.view.View
    public void setEnabled(boolean r5) {
            r4 = this;
            boolean r0 = r4.isEnabled()
            if (r0 == r5) goto L32
            super.setEnabled(r5)
            android.graphics.drawable.Drawable r0 = r4.getThumb()
            boolean r1 = r0 instanceof L8.b
            int r2 = r4.f40614c
            int r3 = r4.f40613b
            if (r1 == 0) goto L23
            L8.b r0 = (L8.b) r0
            if (r5 == 0) goto L1a
            r2 = r3
        L1a:
            android.graphics.Paint r4 = r0.f11642a
            r4.setColor(r2)
            r0.invalidateSelf()
            return
        L23:
            L8.b r0 = new L8.b
            android.content.res.Resources r1 = r4.getResources()
            if (r5 == 0) goto L2c
            r2 = r3
        L2c:
            r0.<init>(r1, r2)
            r4.setThumb(r0)
        L32:
            return
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean r3) {
            r2 = this;
            monitor-enter(r2)
            super.setIndeterminate(r3)     // Catch: java.lang.Throwable -> L15
            android.graphics.drawable.Drawable r0 = r2.getThumb()     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L17
            android.graphics.drawable.Drawable r0 = r2.getThumb()     // Catch: java.lang.Throwable -> L15
            r1 = 0
            r3 = r3 ^ 1
            r0.setVisible(r3, r1)     // Catch: java.lang.Throwable -> L15
            goto L17
        L15:
            r3 = move-exception
            goto L19
        L17:
            monitor-exit(r2)
            return
        L19:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L15
            throw r3
    }
}
