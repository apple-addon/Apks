package p359R2;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;
import p907v2.C23636b;

/* JADX INFO: renamed from: R2.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4956p implements Spannable {

    /* JADX INFO: renamed from: a */
    public boolean f16679a = false;

    /* JADX INFO: renamed from: b */
    public Spannable f16680b;

    public C4956p(Spannable spannable) {
        this.f16680b = spannable;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f16680b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f16680b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f16680b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f16680b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f16680b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f16680b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f16680b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f16680b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f16680b.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        Spannable spannable = this.f16680b;
        if (!this.f16679a && ((spannable instanceof PrecomputedText) || (spannable instanceof C23636b))) {
            this.f16680b = new SpannableString(spannable);
        }
        this.f16679a = true;
        this.f16680b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i10, int i11, int i12) {
        Spannable spannable = this.f16680b;
        if (!this.f16679a && ((spannable instanceof PrecomputedText) || (spannable instanceof C23636b))) {
            this.f16680b = new SpannableString(spannable);
        }
        this.f16679a = true;
        this.f16680b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return this.f16680b.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f16680b.toString();
    }
}
