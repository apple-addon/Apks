package p027b3;

import X2.p;
import X2.s;
import p135g3.C4987a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends p {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s f35005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public g.b f35006e;

    @Override // X2.k
    public final s a() {
        return this.f35005d;
    }

    @Override // X2.k
    public final void c(s sVar) {
        this.f35005d = sVar;
    }

    public final String toString() {
        return "EmittableLazyVerticalGridList(modifier=" + this.f35005d + ", horizontalAlignment=" + ((Object) C4987a.C0691a.b(0)) + ", numColumn=" + this.f35006e + ", activityOptions=null, children=[\n" + d() + "\n])";
    }
}
