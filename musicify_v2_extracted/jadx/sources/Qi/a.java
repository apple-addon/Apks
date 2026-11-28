package Qi;

import Ei.InterfaceC1074g;
import Ni.x;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f15869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1074g f15870b;

    public a(i iVar, InterfaceC1074g interfaceC1074g) {
        this.f15869a = iVar;
        this.f15870b = interfaceC1074g;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ai.k, java.lang.Object] */
    @Override // p308oi.a
    public final Object invoke() {
        Fi.g additionalAnnotations = this.f15870b.getAnnotations();
        i iVar = this.f15869a;
        l.g(iVar, "<this>");
        l.g(additionalAnnotations, "additionalAnnotations");
        c cVar = iVar.f15907a;
        return cVar.f15889q.b((x) iVar.f15909c.getValue(), additionalAnnotations);
    }
}
