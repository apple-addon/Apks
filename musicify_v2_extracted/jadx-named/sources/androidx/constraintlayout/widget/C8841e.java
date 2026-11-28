package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.apple.android.music.playback.C13449BR;
import p650g2.C18632d;

/* JADX INFO: renamed from: androidx.constraintlayout.widget.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C8841e extends View {

    /* JADX INFO: renamed from: a */
    public int f30881a;

    /* JADX INFO: renamed from: b */
    public View f30882b;

    /* JADX INFO: renamed from: c */
    public int f30883c;

    public C8841e(Context context) {
        super(context);
        this.f30881a = -1;
        this.f30882b = null;
        this.f30883c = 4;
        m11592a(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m11592a(AttributeSet attributeSet) {
        super.setVisibility(this.f30883c);
        this.f30881a = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C18632d.f60061c);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == 0) {
                    this.f30881a = typedArrayObtainStyledAttributes.getResourceId(index, this.f30881a);
                } else if (index == 1) {
                    this.f30883c = typedArrayObtainStyledAttributes.getInt(index, this.f30883c);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public View getContent() {
        return this.f30882b;
    }

    public int getEmptyVisibility() {
        return this.f30883c;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(C13449BR.isExplicit, C13449BR.isExplicit, C13449BR.isExplicit);
            Paint paint = new Paint();
            paint.setARGB(255, C13449BR.isCollaborative, C13449BR.isCollaborative, C13449BR.isCollaborative);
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
        if (this.f30881a == i10) {
            return;
        }
        View view = this.f30882b;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.C8835b) this.f30882b.getLayoutParams()).f30676f0 = false;
            this.f30882b = null;
        }
        this.f30881a = i10;
        if (i10 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i10)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i10) {
        this.f30883c = i10;
    }

    public C8841e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f30881a = -1;
        this.f30882b = null;
        this.f30883c = 4;
        m11592a(attributeSet);
    }

    public C8841e(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f30881a = -1;
        this.f30882b = null;
        this.f30883c = 4;
        m11592a(attributeSet);
    }
}
