package Z2;

import android.widget.RemoteViews;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class L extends X2.p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public X2.s f27658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RemoteViews f27660f;

    public L() {
        super(0, 3);
        this.f27658d = X2.s.a.f25535a;
        this.f27659e = -1;
    }

    @Override // X2.k
    public final X2.s a() {
        return this.f27658d;
    }

    @Override // X2.k
    public final X2.k b() {
        L l = new L();
        l.f27658d = this.f27658d;
        RemoteViews remoteViews = this.f27660f;
        if (remoteViews != null) {
            if (remoteViews == null) {
                kotlin.jvm.internal.l.m("remoteViews");
                throw null;
            }
            l.f27660f = remoteViews;
        }
        l.f27659e = this.f27659e;
        ArrayList arrayList = l.f25531c;
        ArrayList arrayList2 = this.f25531c;
        ArrayList arrayList3 = new ArrayList(p042bi.p.A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((X2.k) it.next()).b());
        }
        arrayList.addAll(arrayList3);
        return l;
    }

    @Override // X2.k
    public final void c(X2.s sVar) {
        this.f27658d = sVar;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidRemoteViews(modifier=");
        sb2.append(this.f27658d);
        sb2.append(", containerViewId=");
        sb2.append(this.f27659e);
        sb2.append(", remoteViews=");
        RemoteViews remoteViews = this.f27660f;
        if (remoteViews == null) {
            remoteViews = null;
        } else if (remoteViews == null) {
            kotlin.jvm.internal.l.m("remoteViews");
            throw null;
        }
        sb2.append(remoteViews);
        sb2.append(", children=[\n");
        sb2.append(d());
        sb2.append("\n])");
        return sb2.toString();
    }
}
