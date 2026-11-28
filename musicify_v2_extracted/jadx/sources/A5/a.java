package A5;

import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f301c;

    public a(b bVar, FrameLayout frameLayout, i iVar) {
        this.f301c = bVar;
        this.f299a = frameLayout;
        this.f300b = iVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        FrameLayout frameLayout = this.f299a;
        if (frameLayout.getParent() != null) {
            frameLayout.removeOnLayoutChangeListener(this);
            this.f301c.B(this.f300b);
        }
    }
}
