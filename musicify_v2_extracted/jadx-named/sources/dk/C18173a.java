package dk;

import bi.C10085x;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: renamed from: dk.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18173a {

    /* JADX INFO: renamed from: a */
    public final String f58451a;

    /* JADX INFO: renamed from: b */
    public List<? extends Annotation> f58452b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f58453c;

    /* JADX INFO: renamed from: d */
    public final HashSet f58454d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f58455e;

    /* JADX INFO: renamed from: f */
    public final ArrayList f58456f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f58457g;

    public C18173a(String serialName) {
        C19981l.m26525g(serialName, "serialName");
        this.f58451a = serialName;
        this.f58452b = C10085x.f36819a;
        this.f58453c = new ArrayList();
        this.f58454d = new HashSet();
        this.f58455e = new ArrayList();
        this.f58456f = new ArrayList();
        this.f58457g = new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public final void m24194a(String elementName, InterfaceC18177e descriptor, boolean z10) {
        C10085x c10085x = C10085x.f36819a;
        C19981l.m26525g(elementName, "elementName");
        C19981l.m26525g(descriptor, "descriptor");
        if (!this.f58454d.add(elementName)) {
            StringBuilder sbM3022h = C1787a.m3022h("Element with name '", elementName, "' is already registered in ");
            sbM3022h.append(this.f58451a);
            throw new IllegalArgumentException(sbM3022h.toString().toString());
        }
        this.f58453c.add(elementName);
        this.f58455e.add(descriptor);
        this.f58456f.add(c10085x);
        this.f58457g.add(Boolean.valueOf(z10));
    }
}
