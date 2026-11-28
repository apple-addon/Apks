package p221k8;

import U.InterfaceC2404d;
import U0.d;
import Vb.C2565b0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Set;
import kotlin.Unit;
import p200j8.A;
import p200j8.C;
import p200j8.x;
import p308oi.a;
import p308oi.l;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N1 implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<x, Unit> f62104a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<Set<A>, Unit> f62105b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C f62106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f62107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Set<A> f62108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MediaEntity[] f62109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<Boolean> f62110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f62111h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f62112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f62113k;
    public final /* synthetic */ InterfaceC7000t0<d> l;

    /* JADX WARN: Multi-variable type inference failed */
    public N1(l<? super x, Unit> lVar, l<? super Set<A>, Unit> lVar2, C c10, x xVar, Set<A> set, MediaEntity[] mediaEntityArr, InterfaceC7000t0<Boolean> interfaceC7000t0, a<Unit> aVar, a<Unit> aVar2, a<Unit> aVar3, InterfaceC7000t0<d> interfaceC7000t1) {
        this.f62104a = lVar;
        this.f62105b = lVar2;
        this.f62106c = c10;
        this.f62107d = xVar;
        this.f62108e = set;
        this.f62109f = mediaEntityArr;
        this.f62110g = interfaceC7000t0;
        this.f62111h = aVar;
        this.f62112j = aVar2;
        this.f62113k = aVar3;
        this.l = interfaceC7000t1;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(1540386893);
            Object objA = interfaceC6988n2.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new C2565b0(this.l, 2);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            a<Unit> aVar = this.f62111h;
            C5245z0.a(this.f62104a, this.f62105b, this.f62106c, this.f62107d, this.f62108e, this.f62109f, this.f62110g, aVar, this.f62112j, this.f62113k, (l) objA, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
