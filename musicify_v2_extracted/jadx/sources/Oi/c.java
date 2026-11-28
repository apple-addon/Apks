package Oi;

import Ei.b0;
import Ui.InterfaceC2500a;
import Ui.InterfaceC2501b;
import java.util.Map;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.x;
import p042bi.v;
import p042bi.y;
import p426uj.AbstractC6333z;
import p426uj.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class c implements Pi.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p445vi.l<Object>[] f15164f = {G.f62970a.g(new x(c.class, "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p087dj.c f15165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b0 f15166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p408tj.i f15167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC2501b f15168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f15169e;

    public c(Qi.i c10, InterfaceC2500a interfaceC2500a, p087dj.c fqName) {
        kotlin.jvm.internal.l.g(c10, "c");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        this.f15165a = fqName;
        Qi.c cVar = c10.f15907a;
        this.f15166b = interfaceC2500a != null ? cVar.f15883j.a(interfaceC2500a) : b0.f3431a;
        p408tj.c cVar2 = cVar.f15874a;
        b bVar = new b(c10, this);
        cVar2.getClass();
        this.f15167c = new tj.c.h(cVar2, bVar);
        this.f15168d = interfaceC2500a != null ? (InterfaceC2501b) v.c0(interfaceC2500a.getArguments()) : null;
        this.f15169e = false;
    }

    @Override // Fi.b
    public Map<p087dj.f, p190ij.g<?>> a() {
        return y.f36259a;
    }

    @Override // Pi.g
    public final boolean b() {
        return this.f15169e;
    }

    @Override // Fi.b
    public final p087dj.c c() {
        return this.f15165a;
    }

    @Override // Fi.b
    public final AbstractC6333z getType() {
        return (H) D1.v.f(this.f15167c, f15164f[0]);
    }

    @Override // Fi.b
    public final b0 h() {
        return this.f15166b;
    }
}
