package p312Oi;

import bi.C10056H;
import dj.C18163b;
import dj.C18164c;
import dj.C18167f;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0428s;
import p291Ni.C4003B;
import p333Pi.InterfaceC4674g;
import p354Qi.C4819i;
import p375Ri.C5466i;
import p435Ui.InterfaceC6840a;
import p435Ui.InterfaceC6843d;

/* JADX INFO: renamed from: Oi.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4523d {

    /* JADX INFO: renamed from: a */
    public static final C18167f f15359a = C18167f.m24182o("message");

    /* JADX INFO: renamed from: b */
    public static final C18167f f15360b = C18167f.m24182o("allowedTargets");

    /* JADX INFO: renamed from: c */
    public static final C18167f f15361c = C18167f.m24182o("value");

    /* JADX INFO: renamed from: d */
    public static final Object f15362d = C10056H.m14324s(new Pair(C0428s.a.f1531t, C4003B.f13625c), new Pair(C0428s.a.f1534w, C4003B.f13626d), new Pair(C0428s.a.f1535x, C4003B.f13628f));

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, java.util.Map] */
    /* JADX INFO: renamed from: a */
    public static InterfaceC4674g m6847a(C18164c kotlinName, InterfaceC6843d annotationOwner, C4819i c10) {
        InterfaceC6840a interfaceC6840aMo5224x;
        C19981l.m26525g(kotlinName, "kotlinName");
        C19981l.m26525g(annotationOwner, "annotationOwner");
        C19981l.m26525g(c10, "c");
        if (kotlinName.equals(C0428s.a.f1524m)) {
            C18164c DEPRECATED_ANNOTATION = C4003B.f13627e;
            C19981l.m26524f(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
            InterfaceC6840a interfaceC6840aMo5224x2 = annotationOwner.mo5224x(DEPRECATED_ANNOTATION);
            if (interfaceC6840aMo5224x2 != null) {
                return new C4527h(interfaceC6840aMo5224x2, c10);
            }
        }
        C18164c c18164c = (C18164c) f15362d.get(kotlinName);
        if (c18164c == null || (interfaceC6840aMo5224x = annotationOwner.mo5224x(c18164c)) == null) {
            return null;
        }
        return m6848b(c10, interfaceC6840aMo5224x, false);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC4674g m6848b(C4819i c10, InterfaceC6840a annotation, boolean z10) {
        C19981l.m26525g(annotation, "annotation");
        C19981l.m26525g(c10, "c");
        C18163b c18163bMo5239e = annotation.mo5239e();
        C18164c TARGET_ANNOTATION = C4003B.f13625c;
        C19981l.m26524f(TARGET_ANNOTATION, "TARGET_ANNOTATION");
        if (c18163bMo5239e.equals(C18163b.a.m24167b(TARGET_ANNOTATION))) {
            return new C4532m(annotation, c10);
        }
        C18164c RETENTION_ANNOTATION = C4003B.f13626d;
        C19981l.m26524f(RETENTION_ANNOTATION, "RETENTION_ANNOTATION");
        if (c18163bMo5239e.equals(C18163b.a.m24167b(RETENTION_ANNOTATION))) {
            return new C4530k(annotation, c10);
        }
        C18164c DOCUMENTED_ANNOTATION = C4003B.f13628f;
        C19981l.m26524f(DOCUMENTED_ANNOTATION, "DOCUMENTED_ANNOTATION");
        if (c18163bMo5239e.equals(C18163b.a.m24167b(DOCUMENTED_ANNOTATION))) {
            return new C4522c(c10, annotation, C0428s.a.f1535x);
        }
        C18164c DEPRECATED_ANNOTATION = C4003B.f13627e;
        C19981l.m26524f(DEPRECATED_ANNOTATION, "DEPRECATED_ANNOTATION");
        if (c18163bMo5239e.equals(C18163b.a.m24167b(DEPRECATED_ANNOTATION))) {
            return null;
        }
        return new C5466i(c10, annotation, z10);
    }
}
