package p907v2;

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

/* JADX INFO: renamed from: v2.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23636b implements Spannable {

    /* JADX INFO: renamed from: c */
    public static final Object f78951c = new Object();

    /* JADX INFO: renamed from: d */
    public static ExecutorService f78952d;

    /* JADX INFO: renamed from: a */
    public final Spannable f78953a;

    /* JADX INFO: renamed from: b */
    public final PrecomputedText f78954b;

    /* JADX INFO: renamed from: v2.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final TextPaint f78955a;

        /* JADX INFO: renamed from: b */
        public final TextDirectionHeuristic f78956b;

        /* JADX INFO: renamed from: c */
        public final int f78957c;

        /* JADX INFO: renamed from: d */
        public final int f78958d;

        /* JADX INFO: renamed from: e */
        public final PrecomputedText.Params f78959e;

        public a(PrecomputedText.Params params) {
            this.f78955a = params.getTextPaint();
            this.f78956b = params.getTextDirection();
            this.f78957c = params.getBreakStrategy();
            this.f78958d = params.getHyphenationFrequency();
            this.f78959e = params;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f78957c != aVar.f78957c || this.f78958d != aVar.f78958d) {
                return false;
            }
            TextPaint textPaint = this.f78955a;
            float textSize = textPaint.getTextSize();
            TextPaint textPaint2 = aVar.f78955a;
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
            return this.f78956b == aVar.f78956b;
        }

        public final int hashCode() {
            TextPaint textPaint = this.f78955a;
            return Objects.hash(Float.valueOf(textPaint.getTextSize()), Float.valueOf(textPaint.getTextScaleX()), Float.valueOf(textPaint.getTextSkewX()), Float.valueOf(textPaint.getLetterSpacing()), Integer.valueOf(textPaint.getFlags()), textPaint.getTextLocales(), textPaint.getTypeface(), Boolean.valueOf(textPaint.isElegantTextHeight()), this.f78956b, Integer.valueOf(this.f78957c), Integer.valueOf(this.f78958d));
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("{");
            StringBuilder sb3 = new StringBuilder("textSize=");
            TextPaint textPaint = this.f78955a;
            sb3.append(textPaint.getTextSize());
            sb2.append(sb3.toString());
            sb2.append(", textScaleX=" + textPaint.getTextScaleX());
            sb2.append(", textSkewX=" + textPaint.getTextSkewX());
            sb2.append(", letterSpacing=" + textPaint.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + textPaint.isElegantTextHeight());
            sb2.append(", textLocale=" + textPaint.getTextLocales());
            sb2.append(", typeface=" + textPaint.getTypeface());
            sb2.append(", variationSettings=" + textPaint.getFontVariationSettings());
            sb2.append(", textDir=" + this.f78956b);
            sb2.append(", breakStrategy=" + this.f78957c);
            sb2.append(", hyphenationFrequency=" + this.f78958d);
            sb2.append("}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: v2.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends FutureTask<C23636b> {

        /* JADX INFO: renamed from: v2.b$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a implements Callable<C23636b> {

            /* JADX INFO: renamed from: a */
            public a f78960a;

            /* JADX INFO: renamed from: b */
            public CharSequence f78961b;

            @Override // java.util.concurrent.Callable
            public final C23636b call() throws Exception {
                CharSequence charSequence = this.f78961b;
                charSequence.getClass();
                a aVar = this.f78960a;
                try {
                    Trace.beginSection("PrecomputedText");
                    PrecomputedText.Params params = aVar.f78959e;
                    if (params != null) {
                        return new C23636b(PrecomputedText.create(charSequence, params), aVar);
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
                    StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), aVar.f78955a, Log.LOG_LEVEL_OFF).setBreakStrategy(aVar.f78957c).setHyphenationFrequency(aVar.f78958d).setTextDirection(aVar.f78956b).build();
                    return new C23636b(charSequence, aVar);
                } finally {
                    Trace.endSection();
                }
            }
        }
    }

    public C23636b(CharSequence charSequence, a aVar) {
        this.f78953a = new SpannableString(charSequence);
        this.f78954b = null;
    }

    /* JADX INFO: renamed from: a */
    public static b m29979a(CharSequence charSequence, a aVar) {
        ExecutorService executorService;
        b.a aVar2 = new b.a();
        aVar2.f78960a = aVar;
        aVar2.f78961b = charSequence;
        b bVar = new b(aVar2);
        synchronized (f78951c) {
            try {
                if (f78952d == null) {
                    f78952d = Executors.newFixedThreadPool(1);
                }
                executorService = f78952d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        executorService.execute(bVar);
        return bVar;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i10) {
        return this.f78953a.charAt(i10);
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f78953a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f78953a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f78953a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        return (T[]) this.f78954b.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f78953a.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f78953a.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        this.f78954b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i10, int i11, int i12) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        this.f78954b.setSpan(obj, i10, i11, i12);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i10, int i11) {
        return this.f78953a.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f78953a.toString();
    }

    public C23636b(PrecomputedText precomputedText, a aVar) {
        this.f78953a = precomputedText;
        this.f78954b = precomputedText;
    }
}
