package p821q;

import android.R;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.widget.AbsSeekBar;
import p787o2.InterfaceC21042c;

/* JADX INFO: renamed from: q.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C21720r {

    /* JADX INFO: renamed from: c */
    public static final int[] f70563c = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: a */
    public final AbsSeekBar f70564a;

    /* JADX INFO: renamed from: b */
    public Bitmap f70565b;

    public C21720r(AbsSeekBar absSeekBar) {
        this.f70564a = absSeekBar;
    }

    /* JADX INFO: renamed from: a */
    public void mo28424a(AttributeSet attributeSet, int i10) {
        AbsSeekBar absSeekBar = this.f70564a;
        C21695X c21695xM28380f = C21695X.m28380f(absSeekBar.getContext(), attributeSet, f70563c, i10);
        Drawable drawableM28383c = c21695xM28380f.m28383c(0);
        if (drawableM28383c != null) {
            if (drawableM28383c instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) drawableM28383c;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i11 = 0; i11 < numberOfFrames; i11++) {
                    Drawable drawableM28425b = m28425b(animationDrawable.getFrame(i11), true);
                    drawableM28425b.setLevel(10000);
                    animationDrawable2.addFrame(drawableM28425b, animationDrawable.getDuration(i11));
                }
                animationDrawable2.setLevel(10000);
                drawableM28383c = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(drawableM28383c);
        }
        Drawable drawableM28383c2 = c21695xM28380f.m28383c(1);
        if (drawableM28383c2 != null) {
            absSeekBar.setProgressDrawable(m28425b(drawableM28383c2, false));
        }
        c21695xM28380f.m28385g();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final Drawable m28425b(Drawable drawable, boolean z10) {
        if (drawable instanceof InterfaceC21042c) {
            InterfaceC21042c interfaceC21042c = (InterfaceC21042c) drawable;
            Drawable drawableM27807a = interfaceC21042c.m27807a();
            if (drawableM27807a != null) {
                interfaceC21042c.m27808b(m28425b(drawableM27807a, z10));
                return drawable;
            }
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i10 = 0; i10 < numberOfLayers; i10++) {
                    int id2 = layerDrawable.getId(i10);
                    drawableArr[i10] = m28425b(layerDrawable.getDrawable(i10), id2 == 16908301 || id2 == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i11 = 0; i11 < numberOfLayers; i11++) {
                    layerDrawable2.setId(i11, layerDrawable.getId(i11));
                    layerDrawable2.setLayerGravity(i11, layerDrawable.getLayerGravity(i11));
                    layerDrawable2.setLayerWidth(i11, layerDrawable.getLayerWidth(i11));
                    layerDrawable2.setLayerHeight(i11, layerDrawable.getLayerHeight(i11));
                    layerDrawable2.setLayerInsetLeft(i11, layerDrawable.getLayerInsetLeft(i11));
                    layerDrawable2.setLayerInsetRight(i11, layerDrawable.getLayerInsetRight(i11));
                    layerDrawable2.setLayerInsetTop(i11, layerDrawable.getLayerInsetTop(i11));
                    layerDrawable2.setLayerInsetBottom(i11, layerDrawable.getLayerInsetBottom(i11));
                    layerDrawable2.setLayerInsetStart(i11, layerDrawable.getLayerInsetStart(i11));
                    layerDrawable2.setLayerInsetEnd(i11, layerDrawable.getLayerInsetEnd(i11));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (this.f70565b == null) {
                    this.f70565b = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z10 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }
}
