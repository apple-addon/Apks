package p027b3;

import X2.p;
import X2.s;
import p135g3.C4987a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f35001d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35002e;

    @Override // X2.k
    public final s a() {
        return this.f35001d;
    }

    @Override // X2.k
    public final void c(s sVar) {
        this.f35001d = sVar;
    }

    public final String toString() {
        return "EmittableLazyList(modifier=" + this.f35001d + ", horizontalAlignment=" + ((Object) C4987a.C0691a.b(this.f35002e)) + ", activityOptions=null, children=[\n" + d() + "\n])";
    }
}
