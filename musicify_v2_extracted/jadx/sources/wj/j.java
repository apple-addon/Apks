package wj;

import Ei.InterfaceC1075h;
import Ei.g0;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p042bi.x;
import p426uj.AbstractC6333z;
import p426uj.Y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f82358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f82359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82360c;

    public j(k kind, String... formatParams) {
        kotlin.jvm.internal.l.g(kind, "kind");
        kotlin.jvm.internal.l.g(formatParams, "formatParams");
        this.f82358a = kind;
        this.f82359b = formatParams;
        String strA = b.ERROR_TYPE.a();
        String strA2 = kind.a();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        this.f82360c = String.format(strA, Arrays.copyOf(new Object[]{String.format(strA2, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length))}, 1));
    }

    @Override // p426uj.Y
    public final Collection<AbstractC6333z> b() {
        return x.f36258a;
    }

    @Override // p426uj.Y
    public final InterfaceC1075h d() {
        l.f82361a.getClass();
        return l.f82363c;
    }

    @Override // p426uj.Y
    public final boolean e() {
        return false;
    }

    @Override // p426uj.Y
    public final List<g0> getParameters() {
        return x.f36258a;
    }

    @Override // p426uj.Y
    public final Bi.m j() {
        return (Bi.g) Bi.g.f1454f.getValue();
    }

    public final String toString() {
        return this.f82360c;
    }
}
