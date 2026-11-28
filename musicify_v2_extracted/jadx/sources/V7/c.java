package V7;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class c extends RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f23515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f23516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f23517c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f23518d;

    public c(float f10, Context context) {
        Paint paint = new Paint();
        this.f23515a = paint;
        paint.setColor(-16777216);
        this.f23516b = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.f23517c = f10;
        this.f23518d = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.z zVar) {
        Canvas canvas2;
        float paddingStart = recyclerView.getPaddingStart() + this.f23517c;
        float width = (recyclerView.getWidth() - recyclerView.getPaddingEnd()) - 0.0f;
        int iB = zVar.b();
        int i10 = 0;
        while (i10 < iB) {
            View childAt = recyclerView.getChildAt(i10);
            if (childAt != null) {
                float bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.o) childAt.getLayoutParams())).bottomMargin;
                float f10 = bottom + this.f23516b;
                boolean z10 = this.f23518d.getResources().getBoolean(R.bool.isrtl);
                Paint paint = this.f23515a;
                if (z10) {
                    float f11 = width;
                    float f12 = paddingStart;
                    canvas2 = canvas;
                    canvas2.drawRect(f11, bottom, f12, f10, paint);
                    width = f11;
                    paddingStart = f12;
                } else {
                    canvas2 = canvas;
                    canvas2.drawRect(paddingStart, bottom, width, f10, paint);
                }
                canvas2.drawRect(paddingStart, bottom, width, f10, paint);
            } else {
                canvas2 = canvas;
            }
            i10++;
            canvas = canvas2;
        }
    }
}
