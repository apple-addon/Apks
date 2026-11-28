package p476Wi;

import dj.C18163b;
import dj.C18167f;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p018Ai.C0141b;
import p106Ei.InterfaceC1133b0;
import p106Ei.InterfaceC1138e;
import p127Fi.C1437c;
import p127Fi.InterfaceC1436b;
import p699ij.AbstractC19227g;
import p699ij.C19240t;

/* JADX INFO: renamed from: Wi.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C7497k extends C7496j.a {

    /* JADX INFO: renamed from: b */
    public final HashMap<C18167f, AbstractC19227g<?>> f25455b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C7496j f25456c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC1138e f25457d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18163b f25458e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ List<InterfaceC1436b> f25459f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC1133b0 f25460g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7497k(C7496j c7496j, InterfaceC1138e interfaceC1138e, C18163b c18163b, List<InterfaceC1436b> list, InterfaceC1133b0 interfaceC1133b0) {
        super();
        this.f25456c = c7496j;
        this.f25457d = interfaceC1138e;
        this.f25458e = c18163b;
        this.f25459f = list;
        this.f25460g = interfaceC1133b0;
        this.f25455b = new HashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p476Wi.InterfaceC7507u.a
    /* JADX INFO: renamed from: a */
    public final void mo9940a() {
        HashMap<C18167f, AbstractC19227g<?>> arguments = this.f25455b;
        C7496j c7496j = this.f25456c;
        c7496j.getClass();
        C18163b c18163b = this.f25458e;
        C19981l.m26525g(arguments, "arguments");
        boolean zM9927o = false;
        if (c18163b.equals(C0141b.f467b)) {
            AbstractC19227g<?> abstractC19227g = arguments.get(C18167f.m24182o("value"));
            C19240t c19240t = abstractC19227g instanceof C19240t ? (C19240t) abstractC19227g : null;
            if (c19240t != null) {
                T t9 = c19240t.f61473a;
                C19240t.a.b bVar = t9 instanceof C19240t.a.b ? (C19240t.a.b) t9 : null;
                if (bVar != null) {
                    zM9927o = c7496j.m9927o(bVar.f61483a.f61471a);
                }
            }
        }
        if (zM9927o || c7496j.m9927o(c18163b)) {
            return;
        }
        this.f25459f.add(new C1437c(this.f25457d.mo1865m(), arguments, this.f25460g));
    }
}
