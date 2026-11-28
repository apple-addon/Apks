package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class e extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f30432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30433c;

    public e(Context context) {
        super(context);
        this.f30431a = -1;
        this.f30432b = null;
        this.f30433c = 4;
        a(null);
    }

    public final void a(AttributeSet attributeSet) {
        super.setVisibility(this.f30433c);
        this.f30431a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, p134g2.d.f58508c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f30431a = typedArrayObtainStyledAttributes.getResourceId(index, this.f30431a);
                } else if (index == 1) {
                    this.f30433c = typedArrayObtainStyledAttributes.getInt(index, this.f30433c);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public View getContent() {
        return this.f30432b;
    }

    public int getEmptyVisibility() {
        return this.f30433c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(BR.isExplicit, BR.isExplicit, BR.isExplicit);
            Paint paint = new Paint();
            paint.setARGB(255, BR.isCollaborative, BR.isCollaborative, BR.isCollaborative);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i10) {
        View viewFindViewById;
        if (this.f30431a == i10) {
            return;
        }
        View view = this.f30432b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.b) this.f30432b.getLayoutParams()).f30233f0 = false;
            this.f30432b = null;
        }
        this.f30431a = i10;
        if (i10 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i10) {
        this.f30433c = i10;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30431a = -1;
        this.f30432b = null;
        this.f30433c = 4;
        a(attributeSet);
    }

    public e(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30431a = -1;
        this.f30432b = null;
        this.f30433c = 4;
        a(attributeSet);
    }
}
