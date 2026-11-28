package p731k8;

import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p418U.InterfaceC6518d;
import p419U0.C6544d;
import p449Vb.C7124b0;
import p710j8.C19327A;
import p710j8.C19329C;
import p710j8.C19361x;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.N1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19733N1 implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21233l<C19361x, Unit> f63713a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<Set<C19327A>, Unit> f63714b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19329C f63715c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C19361x f63716d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Set<C19327A> f63717e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ MediaEntity[] f63718f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC25623t0<Boolean> f63719g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21222a<Unit> f63720h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21222a<Unit> f63721j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC21222a<Unit> f63722k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC25623t0<C6544d> f63723l;

    /* JADX WARN: Multi-variable type inference failed */
    public C19733N1(InterfaceC21233l<? super C19361x, Unit> interfaceC21233l, InterfaceC21233l<? super Set<C19327A>, Unit> interfaceC21233l2, C19329C c19329c, C19361x c19361x, Set<C19327A> set, MediaEntity[] mediaEntityArr, InterfaceC25623t0<Boolean> interfaceC25623t0, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC21222a<Unit> interfaceC21222a3, InterfaceC25623t0<C6544d> interfaceC25623t1) {
        this.f63713a = interfaceC21233l;
        this.f63714b = interfaceC21233l2;
        this.f63715c = c19329c;
        this.f63716d = c19361x;
        this.f63717e = set;
        this.f63718f = mediaEntityArr;
        this.f63719g = interfaceC25623t0;
        this.f63720h = interfaceC21222a;
        this.f63721j = interfaceC21222a2;
        this.f63722k = interfaceC21222a3;
        this.f63723l = interfaceC25623t1;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(1540386893);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C7124b0(this.f63723l, 2);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC21222a<Unit> interfaceC21222a = this.f63720h;
            C19858z0.m26332a(this.f63713a, this.f63714b, this.f63715c, this.f63716d, this.f63717e, this.f63718f, this.f63719g, interfaceC21222a, this.f63721j, this.f63722k, (InterfaceC21233l) objMo31795A, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
