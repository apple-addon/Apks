package p482xh;

import I.InterfaceC1249l;
import kotlin.jvm.internal.n;
import p308oi.a;
import p308oi.l;

/* JADX INFO: renamed from: xh.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6865j extends n implements l<Object, C6870o<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<Float, Float> f84037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a<Float> f84038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1249l<Float> f84039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l<Object, Boolean> f84040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C6865j(l<? super Float, Float> lVar, a<Float> aVar, InterfaceC1249l<Float> interfaceC1249l, l<Object, Boolean> lVar2) {
        super(1);
        this.f84037a = lVar;
        this.f84038b = aVar;
        this.f84039c = interfaceC1249l;
        this.f84040d = lVar2;
    }

    @Override // p308oi.l
    public final C6870o<Object> invoke(Object it) {
        kotlin.jvm.internal.l.g(it, "it");
        return new C6870o<>(it, this.f84037a, this.f84038b, this.f84039c, this.f84040d);
    }
}
