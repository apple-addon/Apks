package p581cb;

import ai.C8537n;
import bi.C10076o;
import kotlin.jvm.internal.C19981l;
import p234L0.InterfaceC3430w;
import p253M0.C3584q;
import p253M0.C3585r;
import p803oi.InterfaceC21237p;
import p985z1.AbstractC25684o;
import p985z1.C25650H;
import p985z1.C25654L;
import p985z1.C25656N;
import p985z1.C25669a0;
import p985z1.C25671b0;
import p985z1.C25672c;
import p985z1.C25694y;
import p985z1.EnumC25677h;

/* JADX INFO: renamed from: cb.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10199Q implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37357a;

    public /* synthetic */ C10199Q(int i10) {
        this.f37357a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        EnumC25677h enumC25677h;
        Object objM31963a;
        InterfaceC3430w listSaver = (InterfaceC3430w) obj;
        switch (this.f37357a) {
            case 0:
                C3584q it = (C3584q) obj2;
                C19981l.m26525g(listSaver, "$this$listSaver");
                C19981l.m26525g(it, "it");
                return C3585r.m5558c(it).f12092c;
            default:
                C25672c.d dVar = (C25672c.d) obj2;
                T t9 = dVar.f88275a;
                if (t9 instanceof C25694y) {
                    enumC25677h = EnumC25677h.Paragraph;
                } else if (t9 instanceof C25654L) {
                    enumC25677h = EnumC25677h.Span;
                } else if (t9 instanceof C25671b0) {
                    enumC25677h = EnumC25677h.VerbatimTts;
                } else if (t9 instanceof C25669a0) {
                    enumC25677h = EnumC25677h.Url;
                } else if (t9 instanceof AbstractC25684o.b) {
                    enumC25677h = EnumC25677h.Link;
                } else if (t9 instanceof AbstractC25684o.a) {
                    enumC25677h = EnumC25677h.Clickable;
                } else {
                    if (!(t9 instanceof C25656N)) {
                        throw new UnsupportedOperationException();
                    }
                    enumC25677h = EnumC25677h.String;
                }
                int i10 = C25650H.c.f88190a[enumC25677h.ordinal()];
                T t10 = dVar.f88275a;
                switch (i10) {
                    case 1:
                        C19981l.m26523e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        objM31963a = C25650H.m31963a((C25694y) t10, C25650H.f88169h, listSaver);
                        break;
                    case 2:
                        C19981l.m26523e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        objM31963a = C25650H.m31963a((C25654L) t10, C25650H.f88170i, listSaver);
                        break;
                    case 3:
                        C19981l.m26523e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        objM31963a = C25650H.m31963a((C25671b0) t10, C25650H.f88165d, listSaver);
                        break;
                    case 4:
                        C19981l.m26523e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        objM31963a = C25650H.m31963a((C25669a0) t10, C25650H.f88166e, listSaver);
                        break;
                    case 5:
                        C19981l.m26523e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        objM31963a = C25650H.m31963a((AbstractC25684o.b) t10, C25650H.f88167f, listSaver);
                        break;
                    case 6:
                        C19981l.m26523e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        objM31963a = C25650H.m31963a((AbstractC25684o.a) t10, C25650H.f88168g, listSaver);
                        break;
                    case 7:
                        C19981l.m26523e(t10, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                        objM31963a = ((C25656N) t10).f88218a;
                        break;
                    default:
                        throw new C8537n();
                }
                return C10076o.m14386p(enumC25677h, objM31963a, Integer.valueOf(dVar.f88276b), Integer.valueOf(dVar.f88277c), dVar.f88278d);
        }
    }
}
