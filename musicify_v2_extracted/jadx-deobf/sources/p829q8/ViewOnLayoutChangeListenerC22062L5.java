package p829q8;

import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.view.View;

/* JADX INFO: renamed from: q8.L5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnLayoutChangeListenerC22062L5 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f72128a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ View f72129b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Integer f72130c;

    public ViewOnLayoutChangeListenerC22062L5(View view, View view2, Integer num) {
        this.f72128a = view;
        this.f72129b = view2;
        this.f72130c = num;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        view.removeOnLayoutChangeListener(this);
        View view2 = this.f72128a;
        float width = view2.getWidth() / 2.0f;
        float width2 = view2.getWidth() / 2.0f;
        float height = view2.getHeight() / 2.0f;
        view2.setTranslationY((-(view2.getWidth() - this.f72129b.getHeight())) / 2.0f);
        view2.setScaleX(2.0f);
        view2.setScaleY(2.0f);
        view2.setBackground(new C22045K5(new RadialGradient(width2, height, width, new int[]{this.f72130c.intValue(), 0}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP)));
    }
}
