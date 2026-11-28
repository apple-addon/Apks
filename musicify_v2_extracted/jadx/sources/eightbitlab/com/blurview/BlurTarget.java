package eightbitlab.com.blurview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class BlurTarget extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f57344b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RenderNode f57345a;

    static {
        f57344b = Build.VERSION.SDK_INT >= 31;
    }

    public BlurTarget(Context context) {
        super(context);
        if (f57344b) {
            this.f57345a = new RenderNode("BlurViewHost node");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!f57344b || !canvas.isHardwareAccelerated()) {
            super.dispatchDraw(canvas);
            return;
        }
        int width = getWidth();
        int height = getHeight();
        RenderNode renderNode = this.f57345a;
        renderNode.setPosition(0, 0, width, height);
        super.dispatchDraw(renderNode.beginRecording());
        renderNode.endRecording();
        canvas.drawRenderNode(renderNode);
    }

    public BlurTarget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (f57344b) {
            this.f57345a = new RenderNode("BlurViewHost node");
        }
    }

    public BlurTarget(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        if (f57344b) {
            this.f57345a = new RenderNode("BlurViewHost node");
        }
    }
}
