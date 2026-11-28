package p400T2;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import androidx.emoji2.text.C8975c;

/* JADX INFO: renamed from: T2.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6276h implements TransformationMethod {

    /* JADX INFO: renamed from: a */
    public final TransformationMethod f21075a;

    public C6276h(TransformationMethod transformationMethod) {
        this.f21075a = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f21075a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || C8975c.m12121a().m12124c() != 1) {
            return charSequence;
        }
        C8975c c8975cM12121a = C8975c.m12121a();
        c8975cM12121a.getClass();
        return c8975cM12121a.m12127g(0, charSequence.length(), 0, charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z10, int i10, Rect rect) {
        TransformationMethod transformationMethod = this.f21075a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z10, i10, rect);
        }
    }
}
