package p365rf;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageButton;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"AppCompatCustomView"})
public class C extends ImageButton {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74955a;

    public C(Context context) {
        this(context, null);
    }

    public final void b(int i10, boolean z10) {
        super.setVisibility(i10);
        if (z10) {
            this.f74955a = i10;
        }
    }

    public final int getUserSetVisibility() {
        return this.f74955a;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        b(i10, true);
    }

    public C(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f74955a = getVisibility();
    }
}
