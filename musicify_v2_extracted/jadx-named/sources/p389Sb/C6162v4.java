package p389Sb;

import bi.C10085x;
import com.apple.android.music.p586ui.modal.C15390O0;
import com.apple.android.music.p586ui.modal.C15417b1;
import com.apple.android.music.p586ui.modal.C15477y0;
import java.util.ArrayList;
import kotlin.Unit;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p293O.C4239p;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sb.v4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6162v4 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20775a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20776b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20777c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f20778d;

    public /* synthetic */ C6162v4(Object obj, Object obj2, Object obj3, int i10) {
        this.f20775a = i10;
        this.f20776b = obj;
        this.f20777c = obj2;
        this.f20778d = obj3;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f20775a) {
            case 0:
                C4101g.m6221c((InterfaceC4052G) this.f20776b, null, null, new C6169w4((C4239p) this.f20778d, null), 3);
                InterfaceC21222a<Unit> interfaceC21222a = ((C6099m4) this.f20777c).f20578b;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                break;
            default:
                ((InterfaceC21233l) this.f20778d).invoke(new C15390O0(C10085x.f36819a, new C15477y0((ArrayList) this.f20776b), (InterfaceC4280i) null, (C15417b1) this.f20777c, 20));
                break;
        }
        return Unit.f64582a;
    }
}
