package p193J1;

import ai.C8537n;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import kotlin.jvm.internal.C19981l;
import p478X0.AbstractC7569f;
import p478X0.C7572i;
import p478X0.C7573j;

/* JADX INFO: renamed from: J1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2441c extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a */
    public final AbstractC7569f f7946a;

    public C2441c(AbstractC7569f abstractC7569f) {
        this.f7946a = abstractC7569f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            C7572i c7572i = C7572i.f25725a;
            AbstractC7569f abstractC7569f = this.f7946a;
            if (C19981l.m26521c(abstractC7569f, c7572i)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(abstractC7569f instanceof C7573j)) {
                throw new C8537n();
            }
            textPaint.setStyle(Paint.Style.STROKE);
            C7573j c7573j = (C7573j) abstractC7569f;
            textPaint.setStrokeWidth(c7573j.f25726a);
            textPaint.setStrokeMiter(c7573j.f25727b);
            int i10 = c7573j.f25729d;
            if (i10 == 0) {
                join = Paint.Join.MITER;
            } else if (i10 == 1) {
                join = Paint.Join.ROUND;
            } else {
                join = i10 == 2 ? Paint.Join.BEVEL : Paint.Join.MITER;
            }
            textPaint.setStrokeJoin(join);
            int i11 = c7573j.f25728c;
            if (i11 == 0) {
                cap = Paint.Cap.BUTT;
            } else if (i11 == 1) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = i11 == 2 ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
            }
            textPaint.setStrokeCap(cap);
            c7573j.getClass();
            textPaint.setPathEffect(null);
        }
    }
}
