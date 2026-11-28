package p507z1;

import D1.f;
import D1.n;
import D1.o;
import D1.p;
import D1.r;
import D1.s;
import G1.c;
import K1.i;
import K1.m;
import Nj.C1727u0;
import O1.q;
import V0.e0;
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
import kotlin.jvm.internal.l;
import org.xml.sax.XMLReader;

/* JADX INFO: renamed from: z1.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7026n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f86382a = new a();

    /* JADX INFO: renamed from: z1.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Html.TagHandler {
        @Override // android.text.Html.TagHandler
        public final void handleTag(boolean z10, String str, Editable editable, XMLReader xMLReader) {
            if (xMLReader == null || editable == null || !z10 || !l.c(str, "ContentHandlerReplacementTag")) {
                return;
            }
            xMLReader.setContentHandler(new C7018f(xMLReader.getContentHandler(), editable));
        }
    }

    /* JADX INFO: renamed from: z1.n$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86383a;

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
            f86383a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x02db A[PHI: r4
      0x02db: PHI (r4v18 D1.r) = (r4v8 D1.r), (r4v9 D1.r), (r4v10 D1.r), (r4v11 D1.r) binds: [B:65:0x02d9, B:68:0x02e7, B:71:0x02f2, B:74:0x02fd] A[DONT_GENERATE, DONT_INLINE]] */
    public static C7015c a(String str, S s10, int i10) {
        m mVar;
        Spanned spanned;
        boolean z10;
        String url;
        f fVar;
        L l;
        m mVar2 = null;
        S s11 = (i10 & 2) != 0 ? null : s10;
        Spanned spannedFromHtml = Html.fromHtml(A.b.e("<ContentHandlerReplacementTag />", str), 63, null, f86382a);
        C7015c.b bVar = new C7015c.b(spannedFromHtml.length());
        bVar.b(spannedFromHtml);
        boolean z11 = false;
        Object[] spans = spannedFromHtml.getSpans(0, bVar.f86350a.length(), Object.class);
        int length = spans.length;
        int i11 = 0;
        while (i11 < length) {
            Object obj = spans[i11];
            long jD = C1727u0.d(spannedFromHtml.getSpanStart(obj), spannedFromHtml.getSpanEnd(obj));
            int i12 = W.f86328c;
            int i13 = (int) (jD >> 32);
            int i14 = (int) (jD & 4294967295L);
            if (obj instanceof AbsoluteSizeSpan) {
                mVar = mVar2;
                spanned = spannedFromHtml;
                z10 = z11;
            } else {
                boolean z12 = obj instanceof AlignmentSpan;
                ArrayList arrayList = bVar.f86352c;
                int i15 = 3;
                if (z12) {
                    Layout.Alignment alignment = ((AlignmentSpan) obj).getAlignment();
                    int i16 = alignment == null ? -1 : b.f86383a[alignment.ordinal()];
                    if (i16 == 1) {
                        i15 = 5;
                    } else if (i16 != 2) {
                        i15 = i16 != 3 ? 0 : 6;
                    }
                    arrayList.add(new C7015c.b.a(new C7036y(i15, mVar2, 510), i13, i14, 8));
                } else if (obj instanceof C7019g) {
                    C7019g c7019g = (C7019g) obj;
                    arrayList.add(new C7015c.b.a(new N(c7019g.f86367b), i13, i14, c7019g.f86366a));
                } else if (obj instanceof BackgroundColorSpan) {
                    bVar.a(new L(0L, 0L, (p) null, (n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (c) null, F3.m.c(((BackgroundColorSpan) obj).getBackgroundColor()), (i) null, (e0) null, 63487), i13, i14);
                } else {
                    if (obj instanceof C7022j) {
                        long j10 = C7021i.f86368g;
                        C7022j c7022j = (C7022j) obj;
                        int i17 = c7022j.f86377b;
                        q.g(j10);
                        spanned = spannedFromHtml;
                        long jP = q.p(j10 & 1095216660480L, O1.p.c(j10) * i17);
                        arrayList.add(new C7015c.b.a(new C7036y(0, new m(jP, jP), 503), i13, i14, 8));
                        arrayList.add(new C7015c.b.a(c7022j.f86376a, i13, i14, 8));
                    } else {
                        spanned = spannedFromHtml;
                        if (obj instanceof ForegroundColorSpan) {
                            bVar.a(new L(F3.m.c(((ForegroundColorSpan) obj).getForegroundColor()), 0L, (p) null, (n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (c) null, 0L, (i) null, (e0) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE), i13, i14);
                        } else if (obj instanceof RelativeSizeSpan) {
                            bVar.a(new L(0L, q.p(8589934592L, ((RelativeSizeSpan) obj).getSizeChange()), (p) null, (n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (c) null, 0L, (i) null, (e0) null, 65533), i13, i14);
                        } else if (obj instanceof StrikethroughSpan) {
                            bVar.a(new L(0L, 0L, (p) null, (n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (c) null, 0L, i.f9877d, (e0) null, 61439), i13, i14);
                        } else if (obj instanceof StyleSpan) {
                            int style = ((StyleSpan) obj).getStyle();
                            if (style == 1) {
                                l = new L(0L, 0L, p.f2519f, (n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (c) null, 0L, (i) null, (e0) null, 65531);
                            } else if (style != 2) {
                                l = style != 3 ? null : new L(0L, 0L, p.f2519f, new n(1), (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (c) null, 0L, (i) null, (e0) null, 65523);
                            } else {
                                l = new L(0L, 0L, (p) null, new n(1), (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (c) null, 0L, (i) null, (e0) null, 65527);
                            }
                            if (l != null) {
                                bVar.a(l, i13, i14);
                            }
                        } else if (obj instanceof SubscriptSpan) {
                            bVar.a(new L(0L, 0L, (p) null, (n) null, (o) null, (f) null, (String) null, 0L, new K1.a(-0.5f), (K1.l) null, (c) null, 0L, (i) null, (e0) null, 65279), i13, i14);
                        } else if (obj instanceof SuperscriptSpan) {
                            bVar.a(new L(0L, 0L, (p) null, (n) null, (o) null, (f) null, (String) null, 0L, new K1.a(0.5f), (K1.l) null, (c) null, 0L, (i) null, (e0) null, 65279), i13, i14);
                        } else {
                            if (obj instanceof TypefaceSpan) {
                                TypefaceSpan typefaceSpan = (TypefaceSpan) obj;
                                String family = typefaceSpan.getFamily();
                                r rVar = f.f2500e;
                                if (l.c(family, rVar.f2523f)) {
                                    fVar = rVar;
                                    z10 = false;
                                } else {
                                    rVar = f.f2499d;
                                    if (l.c(family, rVar.f2523f)) {
                                        fVar = rVar;
                                        z10 = false;
                                    } else {
                                        rVar = f.f2497b;
                                        if (l.c(family, rVar.f2523f)) {
                                            fVar = rVar;
                                            z10 = false;
                                        } else {
                                            rVar = f.f2498c;
                                            if (l.c(family, rVar.f2523f)) {
                                                fVar = rVar;
                                                z10 = false;
                                            } else {
                                                String family2 = typefaceSpan.getFamily();
                                                if (family2 == null || family2.length() == 0) {
                                                    z10 = false;
                                                } else {
                                                    z10 = false;
                                                    Typeface typefaceCreate = Typeface.create(family2, 0);
                                                    Typeface typeface = Typeface.DEFAULT;
                                                    if (l.c(typefaceCreate, typeface) || l.c(typefaceCreate, Typeface.create(typeface, 0))) {
                                                        typefaceCreate = null;
                                                    }
                                                    s sVarB = typefaceCreate != null ? D1.b.b(typefaceCreate) : null;
                                                    fVar = sVarB;
                                                }
                                                fVar = sVarB;
                                            }
                                        }
                                    }
                                }
                                bVar.a(new L(0L, 0L, (p) null, (n) null, (o) null, fVar, (String) null, 0L, (K1.a) null, (K1.l) null, (c) null, 0L, (i) null, (e0) null, 65503), i13, i14);
                            } else {
                                z10 = false;
                                if (obj instanceof UnderlineSpan) {
                                    bVar.a(new L(0L, 0L, (p) null, (n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (c) null, 0L, i.f9876c, (e0) null, 61439), i13, i14);
                                } else if ((obj instanceof URLSpan) && (url = ((URLSpan) obj).getURL()) != null) {
                                    mVar = null;
                                    arrayList.add(new C7015c.b.a(new AbstractC7027o.b(url, s11, (InterfaceC7028p) null), i13, i14, 8));
                                }
                            }
                            mVar = null;
                        }
                    }
                    z10 = false;
                    mVar = null;
                }
                mVar = mVar2;
                spanned = spannedFromHtml;
                z10 = false;
            }
            i11++;
            z11 = z10;
            mVar2 = mVar;
            spannedFromHtml = spanned;
        }
        return bVar.i();
    }
}
