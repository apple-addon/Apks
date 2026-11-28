package p561b3;

import p480X2.AbstractC7613p;
import p480X2.InterfaceC7616s;
import p651g3.C18641a;

/* JADX INFO: renamed from: b3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9759b extends AbstractC7613p {

    /* JADX INFO: renamed from: d */
    public InterfaceC7616s f35545d;

    /* JADX INFO: renamed from: e */
    public int f35546e;

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: a */
    public final InterfaceC7616s mo10106a() {
        return this.f35545d;
    }

    @Override // p480X2.InterfaceC7608k
    /* JADX INFO: renamed from: c */
    public final void mo10108c(InterfaceC7616s interfaceC7616s) {
        this.f35545d = interfaceC7616s;
    }

    public final String toString() {
        return "EmittableLazyList(modifier=" + this.f35545d + ", horizontalAlignment=" + ((Object) C18641a.a.m24778b(this.f35546e)) + ", activityOptions=null, children=[\n" + m10109d() + "\n])";
    }
}
