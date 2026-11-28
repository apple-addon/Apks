package eightbitlab.com.blurview;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BlurTarget extends android.widget.FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f57344b = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.graphics.RenderNode f57345a;

    static {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            eightbitlab.com.blurview.BlurTarget.f57344b = r0
            return
    }

    public BlurTarget(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            boolean r2 = eightbitlab.com.blurview.BlurTarget.f57344b
            if (r2 == 0) goto L10
            android.graphics.RenderNode r2 = new android.graphics.RenderNode
            java.lang.String r0 = "BlurViewHost node"
            r2.<init>(r0)
            r1.f57345a = r2
        L10:
            return
    }

    public BlurTarget(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            boolean r1 = eightbitlab.com.blurview.BlurTarget.f57344b
            if (r1 == 0) goto L10
            android.graphics.RenderNode r1 = new android.graphics.RenderNode
            java.lang.String r2 = "BlurViewHost node"
            r1.<init>(r2)
            r0.f57345a = r1
        L10:
            return
    }

    public BlurTarget(android.content.Context r1, android.util.AttributeSet r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            boolean r1 = eightbitlab.com.blurview.BlurTarget.f57344b
            if (r1 == 0) goto L10
            android.graphics.RenderNode r1 = new android.graphics.RenderNode
            java.lang.String r2 = "BlurViewHost node"
            r1.<init>(r2)
            r0.f57345a = r1
        L10:
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(android.graphics.Canvas r5) {
            r4 = this;
            boolean r0 = eightbitlab.com.blurview.BlurTarget.f57344b
            if (r0 == 0) goto L26
            boolean r0 = r5.isHardwareAccelerated()
            if (r0 == 0) goto L26
            int r0 = r4.getWidth()
            int r1 = r4.getHeight()
            android.graphics.RenderNode r2 = r4.f57345a
            r3 = 0
            r2.setPosition(r3, r3, r0, r1)
            android.graphics.RecordingCanvas r0 = r2.beginRecording()
            super.dispatchDraw(r0)
            r2.endRecording()
            r5.drawRenderNode(r2)
            return
        L26:
            super.dispatchDraw(r5)
            return
    }
}
