package p445V7;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;

/* JADX INFO: renamed from: V7.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C7050c extends RecyclerView.AbstractC9412m {

    /* JADX INFO: renamed from: a */
    public final Paint f23819a;

    /* JADX INFO: renamed from: b */
    public float f23820b;

    /* JADX INFO: renamed from: c */
    public final float f23821c;

    /* JADX INFO: renamed from: d */
    public final Context f23822d;

    public C7050c(float f10, Context context) {
        Paint paint = new Paint();
        this.f23819a = paint;
        paint.setColor(-16777216);
        this.f23820b = TypedValue.applyDimension(1, 1.0f, context.getResources().getDisplayMetrics());
        this.f23821c = f10;
        this.f23822d = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9412m
    /* JADX INFO: renamed from: g */
    public final void mo9555g(Canvas canvas, RecyclerView recyclerView, RecyclerView.C9425z c9425z) {
        Canvas canvas2;
        float paddingStart = recyclerView.getPaddingStart() + this.f23821c;
        float width = (recyclerView.getWidth() - recyclerView.getPaddingEnd()) - 0.0f;
        int iM13638b = c9425z.m13638b();
        int i10 = 0;
        while (i10 < iM13638b) {
            View childAt = recyclerView.getChildAt(i10);
            if (childAt != null) {
                float bottom = childAt.getBottom() + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C9414o) childAt.getLayoutParams())).bottomMargin;
                float f10 = bottom + this.f23820b;
                boolean z10 = this.f23822d.getResources().getBoolean(R.bool.isrtl);
                Paint paint = this.f23819a;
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
