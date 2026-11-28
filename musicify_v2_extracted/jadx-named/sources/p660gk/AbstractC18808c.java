package p660gk;

import ai.C8537n;
import hk.C18971D;
import hk.C18974G;
import hk.C18975H;
import hk.C18976I;
import hk.C18978K;
import hk.C18987U;
import hk.C18990X;
import hk.C18992Z;
import hk.C19004j;
import hk.C19013s;
import hk.EnumC18994a0;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10090b;
import p569bk.InterfaceC10091c;
import p627ek.InterfaceC18340c;
import p700ik.C19249c;
import p700ik.C19252f;

/* JADX INFO: renamed from: gk.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18808c {

    /* JADX INFO: renamed from: d */
    public static final a f60459d = new a(new C18814i(false, false, false, false, true, "    ", false, "type", true, EnumC18806a.POLYMORPHIC), C19252f.f61501a);

    /* JADX INFO: renamed from: a */
    public final C18814i f60460a;

    /* JADX INFO: renamed from: b */
    public final C19249c f60461b;

    /* JADX INFO: renamed from: c */
    public final C19013s f60462c = new C19013s();

    /* JADX INFO: renamed from: gk.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC18808c {
    }

    public AbstractC18808c(C18814i c18814i, C19249c c19249c) {
        this.f60460a = c18814i;
        this.f60461b = c19249c;
    }

    /* JADX INFO: renamed from: a */
    public final <T> T m25050a(InterfaceC10090b<? extends T> deserializer, AbstractC18817l element) {
        InterfaceC18340c c18971d;
        C19981l.m26525g(deserializer, "deserializer");
        C19981l.m26525g(element, "element");
        String str = null;
        if (element instanceof C18830y) {
            c18971d = new C18976I(this, (C18830y) element, str, 12);
        } else if (element instanceof C18809d) {
            c18971d = new C18978K(this, (C18809d) element);
        } else {
            if (!(element instanceof C18825t) && !element.equals(C18828w.INSTANCE)) {
                throw new C8537n();
            }
            c18971d = new C18971D(this, (AbstractC18803B) element, null);
        }
        return (T) c18971d.mo24453a0(deserializer);
    }

    /* JADX INFO: renamed from: b */
    public final Object m25051b(InterfaceC10091c deserializer, String string) {
        C19981l.m26525g(deserializer, "deserializer");
        C19981l.m26525g(string, "string");
        C18990X c18990x = new C18990X(string);
        Object objMo24453a0 = new C18987U(this, EnumC18994a0.OBJ, c18990x, deserializer.getDescriptor(), null).mo24453a0(deserializer);
        c18990x.m25219p();
        return objMo24453a0;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC18817l m25052c(InterfaceC10091c serializer, Object obj) {
        C19981l.m26525g(serializer, "serializer");
        return C18992Z.m25204a(this, obj, serializer);
    }

    /* JADX INFO: renamed from: d */
    public final String m25053d(InterfaceC10091c serializer, Object obj) {
        C19981l.m26525g(serializer, "serializer");
        C18975H c18975h = new C18975H();
        c18975h.f60833a = C19004j.f60916c.m25232b(128);
        try {
            C18974G.m25175b(this, c18975h, serializer, obj);
            return c18975h.toString();
        } finally {
            C19004j c19004j = C19004j.f60916c;
            char[] array = c18975h.f60833a;
            c19004j.getClass();
            C19981l.m26525g(array, "array");
            c19004j.m25231a(array);
        }
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC18817l m25054e(String string) {
        C19981l.m26525g(string, "string");
        return (AbstractC18817l) m25051b(C18819n.f60492a, string);
    }
}
