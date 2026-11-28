package p520Z2;

import android.widget.RemoteViews;
import bi.C10077p;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p480X2.AbstractC7613p;
import p480X2.InterfaceC7608k;
import p480X2.InterfaceC7616s;

/* JADX INFO: renamed from: Z2.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8071L extends AbstractC7613p {

    /* JADX INFO: renamed from: d */
    public InterfaceC7616s f28050d;

    /* JADX INFO: renamed from: e */
    public int f28051e;

    /* JADX INFO: renamed from: f */
    public RemoteViews f28052f;

    public C8071L() {
        super(0, 3);
        this.f28050d = InterfaceC7616s.a.f25880a;
        this.f28051e = -1;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f28050d;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: b */
    public final InterfaceC7608k mo10107b() {
        C8071L c8071l = new C8071L();
        c8071l.f28050d = this.f28050d;
        RemoteViews remoteViews = this.f28052f;
        if (remoteViews != null) {
            if (remoteViews == null) {
                C19981l.m26531m("remoteViews");
                throw null;
            }
            c8071l.f28052f = remoteViews;
        }
        c8071l.f28051e = this.f28051e;
        ArrayList arrayList = c8071l.f25876c;
        ArrayList arrayList2 = this.f25876c;
        ArrayList arrayList3 = new ArrayList(C10077p.m14397A(arrayList2, 10));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList3.add(((InterfaceC7608k) it.next()).mo10107b());
        }
        arrayList.addAll(arrayList3);
        return c8071l;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f28050d = interfaceC7616s;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidRemoteViews(modifier=");
        sb2.append(this.f28050d);
        sb2.append(", containerViewId=");
        sb2.append(this.f28051e);
        sb2.append(", remoteViews=");
        RemoteViews remoteViews = this.f28052f;
        if (remoteViews == null) {
            remoteViews = null;
        } else if (remoteViews == null) {
            C19981l.m26531m("remoteViews");
            throw null;
        }
        sb2.append(remoteViews);
        sb2.append(", children=[\n");
        sb2.append(m10109d());
        sb2.append("\n])");
        return sb2.toString();
    }
}
