package p388sj;

import D1.v;
import Fi.b;
import Fi.g;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.x;
import p408tj.c;
import p408tj.i;
import p445vi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ l<Object>[] f75705b = {G.f62970a.g(new x(a.class, "annotations", "getAnnotations()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f75706a;

    public a(c storageManager, p308oi.a aVar) {
        kotlin.jvm.internal.l.g(storageManager, "storageManager");
        this.f75706a = new c.h(storageManager, aVar);
    }

    @Override // Fi.g
    public final boolean c0(p087dj.c cVar) {
        return g.b.b(this, cVar);
    }

    @Override // Fi.g
    public boolean isEmpty() {
        return ((List) v.f(this.f75706a, f75705b[0])).isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator<b> iterator() {
        return ((List) v.f(this.f75706a, f75705b[0])).iterator();
    }

    @Override // Fi.g
    public final b x(p087dj.c cVar) {
        return g.b.a(this, cVar);
    }
}
