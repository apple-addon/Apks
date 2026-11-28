package p088dk;

import H.C1151a;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f56940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<? extends Annotation> f56941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f56942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f56943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f56944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f56945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f56946g;

    public a(String serialName) {
        l.g(serialName, "serialName");
        this.f56940a = serialName;
        this.f56941b = x.f36258a;
        this.f56942c = new ArrayList();
        this.f56943d = new HashSet();
        this.f56944e = new ArrayList();
        this.f56945f = new ArrayList();
        this.f56946g = new ArrayList();
    }

    public final void a(String elementName, e descriptor, boolean z10) {
        x xVar = x.f36258a;
        l.g(elementName, "elementName");
        l.g(descriptor, "descriptor");
        if (!this.f56943d.add(elementName)) {
            StringBuilder sbH = C1151a.h("Element with name '", elementName, "' is already registered in ");
            sbH.append(this.f56940a);
            throw new IllegalArgumentException(sbH.toString().toString());
        }
        this.f56942c.add(elementName);
        this.f56944e.add(descriptor);
        this.f56945f.add(xVar);
        this.f56946g.add(Boolean.valueOf(z10));
    }
}
