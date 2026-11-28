package p938wj;

import bi.C10085x;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p040Bi.C0416g;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p903uj.AbstractC23607z;
import p903uj.InterfaceC23563Y;

/* JADX INFO: renamed from: wj.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24722j implements InterfaceC23563Y {

    /* JADX INFO: renamed from: a */
    public final EnumC24723k f84202a;

    /* JADX INFO: renamed from: b */
    public final String[] f84203b;

    /* JADX INFO: renamed from: c */
    public final String f84204c;

    public C24722j(EnumC24723k kind, String... formatParams) {
        C19981l.m26525g(kind, "kind");
        C19981l.m26525g(formatParams, "formatParams");
        this.f84202a = kind;
        this.f84203b = formatParams;
        String strM30708a = EnumC24714b.ERROR_TYPE.m30708a();
        String strM30712a = kind.m30712a();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f84204c = String.format(strM30708a, Arrays.copyOf(new Object[]{String.format(strM30712a, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length))}, 1));
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: b */
    public final Collection<AbstractC23607z> mo3337b() {
        return C10085x.f36819a;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: d */
    public final InterfaceC1144h mo1235d() {
        C24724l.f84205a.getClass();
        return C24724l.f84207c;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: e */
    public final boolean mo1236e() {
        return false;
    }

    @Override // p903uj.InterfaceC23563Y
    public final List<InterfaceC1143g0> getParameters() {
        return C10085x.f36819a;
    }

    @Override // p903uj.InterfaceC23563Y
    /* JADX INFO: renamed from: j */
    public final AbstractC0422m mo3338j() {
        return (C0416g) C0416g.f1442f.getValue();
    }

    public final String toString() {
        return this.f84204c;
    }
}
