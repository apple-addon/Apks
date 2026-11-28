package Qi;

import Ei.InterfaceC1079l;
import Ei.g0;
import Hi.C1202a;
import Ri.V;
import Ui.x;
import Ui.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f15911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1079l f15912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f15914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p408tj.h<x, V> f15915e;

    public j(i c10, InterfaceC1079l interfaceC1079l, y typeParameterOwner, int i10) {
        l.g(c10, "c");
        l.g(typeParameterOwner, "typeParameterOwner");
        this.f15911a = c10;
        this.f15912b = interfaceC1079l;
        this.f15913c = i10;
        ArrayList typeParameters = typeParameterOwner.getTypeParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i11));
            i11++;
        }
        this.f15914d = linkedHashMap;
        this.f15915e = this.f15911a.f15907a.f15874a.f(new C1202a(this, 1));
    }

    @Override // Qi.k
    public final g0 a(x javaTypeParameter) {
        l.g(javaTypeParameter, "javaTypeParameter");
        V vInvoke = this.f15915e.invoke(javaTypeParameter);
        return vInvoke != null ? vInvoke : this.f15911a.f15908b.a(javaTypeParameter);
    }
}
