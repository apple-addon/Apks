package p731k8;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p295O1.C4296j;
import p295O1.InterfaceC4289c;
import p419U0.C6544d;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21233l;
import p837qi.C22829a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.K1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C19724K1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f63650a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f63651b;

    public /* synthetic */ C19724K1(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f63650a = i10;
        this.f63651b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f63650a) {
            case 0:
                InterfaceC4289c offset = (InterfaceC4289c) obj;
                C19981l.m26525g(offset, "$this$offset");
                return new C4296j((((long) C22829a.m29134b(((C6544d) this.f63651b.getValue()).f22024d)) & 4294967295L) | (((long) 0) << 32));
            default:
                this.f63651b.setValue((InterfaceC20458A) obj);
                return Unit.f64582a;
        }
    }
}
