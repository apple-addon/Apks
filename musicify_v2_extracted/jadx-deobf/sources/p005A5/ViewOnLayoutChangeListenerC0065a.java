package p005A5;

import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: A5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnLayoutChangeListenerC0065a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FrameLayout f262a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C0073i f263b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC0066b f264c;

    public ViewOnLayoutChangeListenerC0065a(AbstractC0066b abstractC0066b, FrameLayout frameLayout, C0073i c0073i) {
        this.f264c = abstractC0066b;
        this.f262a = frameLayout;
        this.f263b = c0073i;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        FrameLayout frameLayout = this.f262a;
        if (frameLayout.getParent() != null) {
            frameLayout.removeOnLayoutChangeListener(this);
            this.f264c.m190B(this.f263b);
        }
    }
}
