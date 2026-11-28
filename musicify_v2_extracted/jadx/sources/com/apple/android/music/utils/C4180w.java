package com.apple.android.music.utils;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.SingleLineTransformationMethod;
import android.text.method.TransformationMethod;
import android.widget.TextView;

/* JADX INFO: renamed from: com.apple.android.music.utils.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4180w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f51458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f51459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextPaint f51460c = new TextPaint();

    /* JADX INFO: renamed from: com.apple.android.music.utils.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ TextView f51461a;

        public a(TextView textView) {
            this.f51461a = textView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f51461a.requestLayout();
        }
    }

    public C4180w(float f10, float f11) {
        this.f51459b = f10;
        this.f51458a = f11;
    }

    public static float a(CharSequence charSequence, TextPaint textPaint, int i10, int i11, float f10, float f11) {
        float fMeasureText;
        if (f11 - f10 < 2.0f) {
            return f10;
        }
        float f12 = (f10 + f11) / 2.0f;
        textPaint.setTextSize(f12);
        StaticLayout staticLayout = i11 > 1 ? new StaticLayout(charSequence, textPaint, i10, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true) : null;
        int lineCount = staticLayout != null ? staticLayout.getLineCount() : 1;
        if (lineCount > i11) {
            return a(charSequence, textPaint, i10, i11, f10, f12);
        }
        if (lineCount < i11) {
            return a(charSequence, textPaint, i10, i11, f12, f11);
        }
        if (staticLayout == null) {
            fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
        } else {
            int lineCount2 = staticLayout.getLineCount();
            float f13 = 0.0f;
            for (int i12 = 0; i12 < lineCount2; i12++) {
                float lineWidth = staticLayout.getLineWidth(i12);
                if (lineWidth > f13) {
                    f13 = lineWidth;
                }
            }
            fMeasureText = f13;
        }
        float f14 = i10;
        if (fMeasureText > f14) {
            return a(charSequence, textPaint, i10, i11, f10, f12);
        }
        return fMeasureText < f14 ? a(charSequence, textPaint, i10, i11, f12, f11) : f12;
    }

    public final boolean b(TextView textView) {
        int width;
        int maxLines = textView.getTransformationMethod() instanceof SingleLineTransformationMethod ? 1 : textView.getMaxLines();
        if (maxLines > 0 && (width = (textView.getWidth() - textView.getCompoundPaddingLeft()) - textView.getCompoundPaddingRight()) > 0) {
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            if (transformationMethod != null) {
                text = transformationMethod.getTransformation(text, textView);
            }
            CharSequence charSequence = text;
            TextPaint textPaint = this.f51460c;
            textPaint.set(textView.getPaint());
            if (maxLines != 1 ? new StaticLayout(charSequence, textPaint, width, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() > maxLines : textPaint.measureText(charSequence, 0, charSequence.length()) > width) {
                return true;
            }
        }
        return false;
    }

    public final void c(TextView textView) {
        int maxLines = textView.getTransformationMethod() instanceof SingleLineTransformationMethod ? 1 : textView.getMaxLines();
        int width = (textView.getWidth() - textView.getCompoundPaddingLeft()) - textView.getCompoundPaddingRight();
        CharSequence text = textView.getText();
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (transformationMethod != null) {
            text = transformationMethod.getTransformation(text, textView);
        }
        CharSequence charSequence = text;
        if (b(textView)) {
            float fA = a(charSequence, this.f51460c, width, maxLines, this.f51459b, this.f51458a);
            if (fA != textView.getTextSize()) {
                textView.setTextSize(0, fA);
                textView.post(new a(textView));
            }
        }
    }
}
