package p821q;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import p400T2.C6274f;
import p701j.C19253a;

/* JADX INFO: renamed from: q.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21714l {

    /* JADX INFO: renamed from: a */
    public final TextView f70548a;

    /* JADX INFO: renamed from: b */
    public final C6274f f70549b;

    public C21714l(TextView textView) {
        this.f70548a = textView;
        this.f70549b = new C6274f(textView);
    }

    /* JADX INFO: renamed from: a */
    public final InputFilter[] m28417a(InputFilter[] inputFilterArr) {
        return this.f70549b.f21066a.mo8609a(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public final void m28418b(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f70548a.getContext().obtainStyledAttributes(attributeSet, C19253a.f61520i, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            m28420d(z10);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m28419c(boolean z10) {
        this.f70549b.f21066a.mo8611c(z10);
    }

    /* JADX INFO: renamed from: d */
    public final void m28420d(boolean z10) {
        this.f70549b.f21066a.mo8612d(z10);
    }
}
