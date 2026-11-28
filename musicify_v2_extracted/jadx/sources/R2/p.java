package R2;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16478a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Spannable f16479b;

    public p(Spannable spannable) {
        this.f16479b = spannable;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f16479b.charAt(i10);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f16479b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f16479b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f16479b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f16479b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f16479b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f16479b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f16479b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f16479b.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        Spannable spannable = this.f16479b;
        if (!this.f16478a && ((spannable instanceof PrecomputedText) || (spannable instanceof p430v2.b))) {
            this.f16479b = new SpannableString(spannable);
        }
        this.f16478a = true;
        this.f16479b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i10, int i11, int i12) {
        Spannable spannable = this.f16479b;
        if (!this.f16478a && ((spannable instanceof PrecomputedText) || (spannable instanceof p430v2.b))) {
            this.f16479b = new SpannableString(spannable);
        }
        this.f16478a = true;
        this.f16479b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return this.f16479b.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f16479b.toString();
    }
}
