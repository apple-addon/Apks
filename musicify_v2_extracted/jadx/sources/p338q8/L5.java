package p338q8;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L5 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f70420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f70421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f70422c;

    public L5(View view, View view2, Integer num) {
        this.f70420a = view;
        this.f70421b = view2;
        this.f70422c = num;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        View view2 = this.f70420a;
        float width = view2.getWidth() / 2.0f;
        float width2 = view2.getWidth() / 2.0f;
        float height = view2.getHeight() / 2.0f;
        view2.setTranslationY((-(view2.getWidth() - this.f70421b.getHeight())) / 2.0f);
        view2.setScaleX(2.0f);
        view2.setScaleY(2.0f);
        view2.setBackground(new K5(new RadialGradient(width2, height, width, new int[]{this.f70422c.intValue(), 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP)));
    }
}
