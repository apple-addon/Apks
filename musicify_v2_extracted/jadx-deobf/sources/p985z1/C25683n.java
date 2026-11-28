package p985z1;

import android.graphics.Typeface;
import android.text.Editable;
import android.text.Html;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.audio.WavUtil;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import org.xml.sax.XMLReader;
import p000A.C0001b;
import p067D1.AbstractC0751f;
import p067D1.C0747b;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p067D1.C0763r;
import p067D1.C0764s;
import p112F3.C1255m;
import p131G1.C1483c;
import p214K1.C3069a;
import p214K1.C3077i;
import p214K1.C3080l;
import p214K1.C3081m;
import p292Nj.C4130u0;
import p295O1.C4302p;
import p295O1.C4303q;
import p438V0.C6989e0;

/* JADX INFO: renamed from: z1.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25683n {

    /* JADX INFO: renamed from: a */
    public static final a f88300a = new a();

    /* JADX INFO: renamed from: z1.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Html.TagHandler {
        @Override // android.text.Html.TagHandler
        public final void handleTag(boolean z10, String str, Editable editable, XMLReader xMLReader) {
            if (xMLReader == null || editable == null || !z10 || !C19981l.m26521c(str, "ContentHandlerReplacementTag")) {
                return;
            }
            xMLReader.setContentHandler(new C25675f(xMLReader.getContentHandler(), editable));
        }
    }

    /* JADX INFO: renamed from: z1.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f88301a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f88301a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x02db A[PHI: r4
      0x02db: PHI (r4v18 D1.r) = (r4v8 D1.r), (r4v9 D1.r), (r4v10 D1.r), (r4v11 D1.r) binds: [B:65:0x02d9, B:68:0x02e7, B:71:0x02f2, B:74:0x02fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public static C25672c m32031a(String str, C25660S c25660s, int i10) {
        C3081m c3081m;
        Spanned spanned;
        boolean z10;
        String url;
        AbstractC0751f abstractC0751f;
        C25654L c25654l;
        C3081m c3081m2 = null;
        C25660S c25660s2 = (i10 & 2) != 0 ? null : c25660s;
        Spanned spannedFromHtml = Html.fromHtml(C0001b.m5e("<ContentHandlerReplacementTag />", str), 63, null, f88300a);
        C25672c.b bVar = new C25672c.b(spannedFromHtml.length());
        bVar.m32017b(spannedFromHtml);
        boolean z11 = false;
        Object[] spans = spannedFromHtml.getSpans(0, bVar.f88268a.length(), Object.class);
        int length = spans.length;
        int i11 = 0;
        while (i11 < length) {
            Object obj = spans[i11];
            long jM6260d = C4130u0.m6260d(spannedFromHtml.getSpanStart(obj), spannedFromHtml.getSpanEnd(obj));
            int i12 = C25664W.f88246c;
            int i13 = (int) (jM6260d >> 32);
            int i14 = (int) (jM6260d & 4294967295L);
            if (obj instanceof AbsoluteSizeSpan) {
                c3081m = c3081m2;
                spanned = spannedFromHtml;
                z10 = z11;
            } else {
                boolean z12 = obj instanceof AlignmentSpan;
                ArrayList arrayList = bVar.f88270c;
                int i15 = 3;
                if (z12) {
                    Layout.Alignment alignment = ((AlignmentSpan) obj).getAlignment();
                    int i16 = alignment == null ? -1 : b.f88301a[alignment.ordinal()];
                    if (i16 == 1) {
                        i15 = 5;
                    } else if (i16 != 2) {
                        i15 = i16 != 3 ? 0 : 6;
                    }
                    arrayList.add(new C25672c.b.a(new C25694y(i15, c3081m2, 510), i13, i14, 8));
                } else if (obj instanceof C25676g) {
                    C25676g c25676g = (C25676g) obj;
                    arrayList.add(new C25672c.b.a(new C25656N(c25676g.f88285b), i13, i14, c25676g.f88284a));
                } else if (obj instanceof BackgroundColorSpan) {
                    bVar.m32016a(new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, C1255m.m2189c(((BackgroundColorSpan) obj).getBackgroundColor()), (C3077i) null, (C6989e0) null, 63487), i13, i14);
                } else {
                    if (obj instanceof C25679j) {
                        long j10 = C25678i.f88286g;
                        C25679j c25679j = (C25679j) obj;
                        int i17 = c25679j.f88295b;
                        C4303q.m6508g(j10);
                        spanned = spannedFromHtml;
                        long jM6517p = C4303q.m6517p(j10 & 1095216660480L, C4302p.m6500c(j10) * i17);
                        arrayList.add(new C25672c.b.a(new C25694y(0, new C3081m(jM6517p, jM6517p), 503), i13, i14, 8));
                        arrayList.add(new C25672c.b.a(c25679j.f88294a, i13, i14, 8));
                    } else {
                        spanned = spannedFromHtml;
                        if (obj instanceof ForegroundColorSpan) {
                            bVar.m32016a(new C25654L(C1255m.m2189c(((ForegroundColorSpan) obj).getForegroundColor()), 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE), i13, i14);
                        } else if (obj instanceof RelativeSizeSpan) {
                            bVar.m32016a(new C25654L(0L, C4303q.m6517p(8589934592L, ((RelativeSizeSpan) obj).getSizeChange()), (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65533), i13, i14);
                        } else if (obj instanceof StrikethroughSpan) {
                            bVar.m32016a(new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, C3077i.f9989d, (C6989e0) null, 61439), i13, i14);
                        } else if (obj instanceof StyleSpan) {
                            int style = ((StyleSpan) obj).getStyle();
                            if (style == 1) {
                                c25654l = new C25654L(0L, 0L, C0761p.f2518f, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65531);
                            } else if (style != 2) {
                                c25654l = style != 3 ? null : new C25654L(0L, 0L, C0761p.f2518f, new C0759n(1), (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65523);
                            } else {
                                c25654l = new C25654L(0L, 0L, (C0761p) null, new C0759n(1), (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65527);
                            }
                            if (c25654l != null) {
                                bVar.m32016a(c25654l, i13, i14);
                            }
                        } else if (obj instanceof SubscriptSpan) {
                            bVar.m32016a(new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, new C3069a(-0.5f), (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65279), i13, i14);
                        } else if (obj instanceof SuperscriptSpan) {
                            bVar.m32016a(new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, new C3069a(0.5f), (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65279), i13, i14);
                        } else {
                            if (obj instanceof TypefaceSpan) {
                                TypefaceSpan typefaceSpan = (TypefaceSpan) obj;
                                String family = typefaceSpan.getFamily();
                                C0763r c0763r = AbstractC0751f.f2499e;
                                if (C19981l.m26521c(family, c0763r.f2522f)) {
                                    abstractC0751f = c0763r;
                                    z10 = false;
                                } else {
                                    c0763r = AbstractC0751f.f2498d;
                                    if (C19981l.m26521c(family, c0763r.f2522f)) {
                                        abstractC0751f = c0763r;
                                        z10 = false;
                                    } else {
                                        c0763r = AbstractC0751f.f2496b;
                                        if (C19981l.m26521c(family, c0763r.f2522f)) {
                                            abstractC0751f = c0763r;
                                            z10 = false;
                                        } else {
                                            c0763r = AbstractC0751f.f2497c;
                                            if (C19981l.m26521c(family, c0763r.f2522f)) {
                                                abstractC0751f = c0763r;
                                                z10 = false;
                                            } else {
                                                String family2 = typefaceSpan.getFamily();
                                                if (family2 == null || family2.length() == 0) {
                                                    z10 = false;
                                                } else {
                                                    z10 = false;
                                                    Typeface typefaceCreate = Typeface.create(family2, 0);
                                                    Typeface typeface = Typeface.DEFAULT;
                                                    if (C19981l.m26521c(typefaceCreate, typeface) || C19981l.m26521c(typefaceCreate, Typeface.create(typeface, 0))) {
                                                        typefaceCreate = null;
                                                    }
                                                    C0764s c0764sM1359b = typefaceCreate != null ? C0747b.m1359b(typefaceCreate) : null;
                                                    abstractC0751f = c0764sM1359b;
                                                }
                                                abstractC0751f = c0764sM1359b;
                                            }
                                        }
                                    }
                                }
                                bVar.m32016a(new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, abstractC0751f, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65503), i13, i14);
                            } else {
                                z10 = false;
                                if (obj instanceof UnderlineSpan) {
                                    bVar.m32016a(new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, C3077i.f9988c, (C6989e0) null, 61439), i13, i14);
                                } else if ((obj instanceof URLSpan) && (url = ((URLSpan) obj).getURL()) != null) {
                                    c3081m = null;
                                    arrayList.add(new C25672c.b.a(new AbstractC25684o.b(url, c25660s2, (InterfaceC25685p) null), i13, i14, 8));
                                }
                            }
                            c3081m = null;
                        }
                    }
                    z10 = false;
                    c3081m = null;
                }
                c3081m = c3081m2;
                spanned = spannedFromHtml;
                z10 = false;
            }
            i11++;
            z11 = z10;
            c3081m2 = c3081m;
            spannedFromHtml = spanned;
        }
        return bVar.m32024i();
    }
}
