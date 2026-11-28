package p330q;

import T2.f;
import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;
import p191j.a;

/* JADX INFO: renamed from: q.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5733l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f68853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f68854b;

    public C5733l(TextView textView) {
        this.f68853a = textView;
        this.f68854b = new f(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f68854b.f20803a.a(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f68853a.getContext().obtainStyledAttributes(attributeSet, a.f59952i, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z10);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public final void c(boolean z10) {
        this.f68854b.f20803a.c(z10);
    }

    public final void d(boolean z10) {
        this.f68854b.f20803a.d(z10);
    }
}
