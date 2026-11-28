package p430v2;

import android.os.Trace;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Spannable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f77195c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ExecutorService f77196d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spannable f77197a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PrecomputedText f77198b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextPaint f77199a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final TextDirectionHeuristic f77200b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f77201c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f77202d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final PrecomputedText.Params f77203e;

        public a(PrecomputedText.Params params) {
            this.f77199a = params.getTextPaint();
            this.f77200b = params.getTextDirection();
            this.f77201c = params.getBreakStrategy();
            this.f77202d = params.getHyphenationFrequency();
            this.f77203e = params;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f77201c != aVar.f77201c || this.f77202d != aVar.f77202d) {
                return false;
            }
            TextPaint textPaint = this.f77199a;
            float textSize = textPaint.getTextSize();
            TextPaint textPaint2 = aVar.f77199a;
            if (textSize != textPaint2.getTextSize() || textPaint.getTextScaleX() != textPaint2.getTextScaleX() || textPaint.getTextSkewX() != textPaint2.getTextSkewX() || textPaint.getLetterSpacing() != textPaint2.getLetterSpacing() || !TextUtils.equals(textPaint.getFontFeatureSettings(), textPaint2.getFontFeatureSettings()) || textPaint.getFlags() != textPaint2.getFlags() || !textPaint.getTextLocales().equals(textPaint2.getTextLocales())) {
                return false;
            }
            if (textPaint.getTypeface() == null) {
                if (textPaint2.getTypeface() != null) {
                    return false;
                }
            } else if (!textPaint.getTypeface().equals(textPaint2.getTypeface())) {
                return false;
            }
            return this.f77200b == aVar.f77200b;
        }

        public final int hashCode() {
            TextPaint textPaint = this.f77199a;
            return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f77200b, Integer.valueOf(this.f77201c), Integer.valueOf(this.f77202d));
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            StringBuilder sb3 = new StringBuilder("textSize=");
            TextPaint textPaint = this.f77199a;
            sb3.append(textPaint.getTextSize());
            sb2.append(sb3.toString());
            sb2.append(", textScaleX=" + textPaint.getTextScaleX());
            sb2.append(", textSkewX=" + textPaint.getTextSkewX());
            sb2.append(", letterSpacing=" + textPaint.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
            sb2.append(", textLocale=" + textPaint.getTextLocales());
            sb2.append(", typeface=" + textPaint.getTypeface());
            sb2.append(", variationSettings=" + textPaint.getFontVariationSettings());
            sb2.append(", textDir=" + this.f77200b);
            sb2.append(", breakStrategy=" + this.f77201c);
            sb2.append(", hyphenationFrequency=" + this.f77202d);
            sb2.append("}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: v2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0846b extends FutureTask<b> {

        /* JADX INFO: renamed from: v2.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a implements Callable<b> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public a f77204a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public CharSequence f77205b;

            @Override // java.util.concurrent.Callable
            public final b call() throws Exception {
                CharSequence charSequence = this.f77205b;
                charSequence.getClass();
                a aVar = this.f77204a;
                try {
                    Trace.beginSection("PrecomputedText");
                    PrecomputedText.Params params = aVar.f77203e;
                    if (params != null) {
                        return new b(PrecomputedText.create(charSequence, params), aVar);
                    }
                    ArrayList arrayList = new ArrayList();
                    int length = charSequence.length();
                    int i10 = 0;
                    while (i10 < length) {
                        int iIndexOf = TextUtils.indexOf(charSequence, '\n', i10, length);
                        i10 = iIndexOf < 0 ? length : iIndexOf + 1;
                        arrayList.add(Integer.valueOf(i10));
                    }
                    int[] iArr = new int[arrayList.size()];
                    for (int i11 = 0; i11 < arrayList.size(); i11++) {
                        iArr[i11] = ((Integer) arrayList.get(i11)).intValue();
                    }
                    StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), aVar.f77199a, Log.LOG_LEVEL_OFF).setBreakStrategy(aVar.f77201c).setHyphenationFrequency(aVar.f77202d).setTextDirection(aVar.f77200b).build();
                    return new b(charSequence, aVar);
                } finally {
                    Trace.endSection();
                }
            }
        }
    }

    public b(CharSequence charSequence, a aVar) {
        this.f77197a = new SpannableString(charSequence);
        this.f77198b = null;
    }

    public static C0846b a(CharSequence charSequence, a aVar) {
        ExecutorService executorService;
        C0846b.a aVar2 = new C0846b.a();
        aVar2.f77204a = aVar;
        aVar2.f77205b = charSequence;
        C0846b c0846b = new C0846b(aVar2);
        synchronized (f77195c) {
            try {
                if (f77196d == null) {
                    f77196d = Executors.newFixedThreadPool(1);
                }
                executorService = f77196d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        executorService.execute(c0846b);
        return c0846b;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f77197a.charAt(i10);
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f77197a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f77197a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f77197a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f77198b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f77197a.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f77197a.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        this.f77198b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        this.f77198b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return this.f77197a.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f77197a.toString();
    }

    public b(PrecomputedText precomputedText, a aVar) {
        this.f77197a = precomputedText;
        this.f77198b = precomputedText;
    }
}
