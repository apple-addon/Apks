package p855rf;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: renamed from: rf.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"AppCompatCustomView"})
public class C22959C extends ImageButton {

    /* JADX INFO: renamed from: a */
    public int f76677a;

    public C22959C(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m29280b(int i10, boolean z10) {
        super.setVisibility(i10);
        if (z10) {
            this.f76677a = i10;
        }
    }

    public final int getUserSetVisibility() {
        return this.f76677a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        m29280b(i10, true);
    }

    public C22959C(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C22959C(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f76677a = getVisibility();
    }
}
