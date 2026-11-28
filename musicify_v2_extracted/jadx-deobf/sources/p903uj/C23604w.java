package p903uj;

import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;

/* JADX INFO: renamed from: uj.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23604w extends AbstractC23578g0 {

    /* JADX INFO: renamed from: b */
    public final InterfaceC1143g0[] f78837b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC23572d0[] f78838c;

    /* JADX INFO: renamed from: d */
    public final boolean f78839d;

    public C23604w() {
        throw null;
    }

    public C23604w(InterfaceC1143g0[] parameters, InterfaceC23572d0[] arguments, boolean z10) {
        C19981l.m26525g(parameters, "parameters");
        C19981l.m26525g(arguments, "arguments");
        this.f78837b = parameters;
        this.f78838c = arguments;
        this.f78839d = z10;
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: b */
    public final boolean mo25161b() {
        return this.f78839d;
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: d */
    public final InterfaceC23572d0 mo8487d(AbstractC23607z abstractC23607z) {
        InterfaceC1144h interfaceC1144hMo1235d = abstractC23607z.mo25157n0().mo1235d();
        InterfaceC1143g0 interfaceC1143g0 = interfaceC1144hMo1235d instanceof InterfaceC1143g0 ? (InterfaceC1143g0) interfaceC1144hMo1235d : null;
        if (interfaceC1143g0 != null) {
            int index = interfaceC1143g0.getIndex();
            InterfaceC1143g0[] interfaceC1143g0Arr = this.f78837b;
            if (index < interfaceC1143g0Arr.length && C19981l.m26521c(interfaceC1143g0Arr[index].mo1227i(), interfaceC1143g0.mo1227i())) {
                return this.f78838c[index];
            }
        }
        return null;
    }

    @Override // p903uj.AbstractC23578g0
    /* JADX INFO: renamed from: e */
    public final boolean mo25163e() {
        return this.f78838c.length == 0;
    }
}
