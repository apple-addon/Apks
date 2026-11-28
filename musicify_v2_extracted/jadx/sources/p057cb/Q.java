package p057cb;

import L0.w;
import M0.q;
import M0.r;
import kotlin.jvm.internal.l;
import p020ai.n;
import p042bi.o;
import p308oi.p;
import p507z1.AbstractC7027o;
import p507z1.C7015c;
import p507z1.C7036y;
import p507z1.EnumC7020h;
import p507z1.H;
import p507z1.L;
import p507z1.N;
import p507z1.a0;
import p507z1.b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36782a;

    public /* synthetic */ Q(int i10) {
        this.f36782a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        EnumC7020h enumC7020h;
        Object objA;
        w listSaver = (w) obj;
        switch (this.f36782a) {
            case 0:
                q it = (q) obj2;
                l.g(listSaver, "$this$listSaver");
                l.g(it, "it");
                return r.c(it).f11951c;
            default:
                C7015c.d dVar = (C7015c.d) obj2;
                T t9 = dVar.f86357a;
                if (t9 instanceof C7036y) {
                    enumC7020h = EnumC7020h.Paragraph;
                } else if (t9 instanceof L) {
                    enumC7020h = EnumC7020h.Span;
                } else if (t9 instanceof b0) {
                    enumC7020h = EnumC7020h.VerbatimTts;
                } else if (t9 instanceof a0) {
                    enumC7020h = EnumC7020h.Url;
                } else if (t9 instanceof AbstractC7027o.b) {
                    enumC7020h = EnumC7020h.Link;
                } else if (t9 instanceof AbstractC7027o.a) {
                    enumC7020h = EnumC7020h.Clickable;
                } else {
                    if (!(t9 instanceof N)) {
                        throw new UnsupportedOperationException();
                    }
                    enumC7020h = EnumC7020h.String;
                }
                int i10 = H.c.f86273a[enumC7020h.ordinal()];
                T t10 = dVar.f86357a;
                switch (i10) {
                    case 1:
                        l.e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        objA = H.a((C7036y) t10, H.f86254h, listSaver);
                        break;
                    case 2:
                        l.e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        objA = H.a((L) t10, H.f86255i, listSaver);
                        break;
                    case 3:
                        l.e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        objA = H.a((b0) t10, H.f86250d, listSaver);
                        break;
                    case 4:
                        l.e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        objA = H.a((a0) t10, H.f86251e, listSaver);
                        break;
                    case 5:
                        l.e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        objA = H.a((AbstractC7027o.b) t10, H.f86252f, listSaver);
                        break;
                    case 6:
                        l.e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        objA = H.a((AbstractC7027o.a) t10, H.f86253g, listSaver);
                        break;
                    case 7:
                        l.e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                        objA = ((N) t10).f86300a;
                        break;
                    default:
                        throw new n();
                }
                return o.p(enumC7020h, objA, Integer.valueOf(dVar.f86358b), Integer.valueOf(dVar.f86359c), dVar.f86360d);
        }
    }
}
