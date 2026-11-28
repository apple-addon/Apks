package p700ik;

import java.util.HashMap;
import kotlin.jvm.internal.C19981l;
import ni.C20883a;
import p569bk.InterfaceC10091c;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: ik.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19251e {

    /* JADX INFO: renamed from: a */
    public final HashMap f61495a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final HashMap f61496b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f61497c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashMap f61498d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final HashMap f61499e = new HashMap();

    /* JADX INFO: renamed from: f */
    public boolean f61500f;

    /* JADX INFO: renamed from: c */
    public static void m25607c(C19251e c19251e, InterfaceC23815d forClass, AbstractC19247a abstractC19247a) {
        c19251e.getClass();
        C19981l.m26525g(forClass, "forClass");
        HashMap map = c19251e.f61495a;
        AbstractC19247a abstractC19247a2 = (AbstractC19247a) map.get(forClass);
        if (abstractC19247a2 != null && !abstractC19247a2.equals(abstractC19247a)) {
            throw new C19250d("Contextual serializer or serializer provider for " + forClass + " already registered in this module");
        }
        map.put(forClass, abstractC19247a);
        C19981l.m26525g(forClass, "<this>");
        if (C20883a.m27451h(forClass).isInterface()) {
            c19251e.f61500f = true;
        }
    }

    /* JADX INFO: renamed from: a */
    public final C19249c m25608a() {
        return new C19249c(this.f61495a, this.f61496b, this.f61497c, this.f61498d, this.f61499e, this.f61500f);
    }

    /* JADX INFO: renamed from: b */
    public final <T> void m25609b(InterfaceC23815d<T> kClass, InterfaceC10091c<T> serializer) {
        C19981l.m26525g(kClass, "kClass");
        C19981l.m26525g(serializer, "serializer");
        m25607c(this, kClass, new AbstractC19247a.a(serializer));
    }
}
