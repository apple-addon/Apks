package p168Hi;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p738kj.C19955d;
import p903uj.AbstractC23607z;
import p903uj.InterfaceC23563Y;
import sj.C23232w;

/* JADX INFO: renamed from: Hi.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2017i implements InterfaceC23563Y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2018j f6566a;

    public C2017i(AbstractC2018j abstractC2018j) {
        this.f6566a = abstractC2018j;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: b */
    public final Collection<AbstractC23607z> mo3337b() {
        Collection<AbstractC23607z> collectionMo3337b = ((C23232w) this.f6566a).mo1876s0().mo25157n0().mo3337b();
        C19981l.m26524f(collectionMo3337b, "getSupertypes(...)");
        return collectionMo3337b;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: d */
    public final InterfaceC1144h mo1235d() {
        return this.f6566a;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: e */
    public final boolean mo1236e() {
        return true;
    }

    @Override // p903uj.InterfaceC23563Y
    public final List<InterfaceC1143g0> getParameters() {
        return this.f6566a.mo3339M0();
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: j */
    public final AbstractC0422m mo3338j() {
        return C19955d.m26451e(this.f6566a);
    }

    public final String toString() {
        return "[typealias " + this.f6566a.getName().m24185e() + ']';
    }
}
