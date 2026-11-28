package p855rf;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: renamed from: rf.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22976p implements TypeEvaluator<Rect> {

    /* JADX INFO: renamed from: a */
    public final Rect f76819a;

    public C22976p(Rect rect) {
        this.f76819a = rect;
    }

    @Override // android.animation.TypeEvaluator
    public final Rect evaluate(float f10, Rect rect, Rect rect2) {
        Rect rect3 = rect;
        Rect rect4 = rect2;
        int i10 = rect3.left;
        int i11 = i10 + ((int) ((rect4.left - i10) * f10));
        int i12 = rect3.top;
        int i13 = i12 + ((int) ((rect4.top - i12) * f10));
        int i14 = rect3.right;
        int i15 = i14 + ((int) ((rect4.right - i14) * f10));
        int i16 = rect3.bottom;
        int i17 = i16 + ((int) ((rect4.bottom - i16) * f10));
        Rect rect5 = this.f76819a;
        rect5.set(i11, i13, i15, i17);
        return rect5;
    }
}
