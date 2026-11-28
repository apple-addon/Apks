package p032Ba;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p212K.C3039p1;
import p478X0.InterfaceC7566c;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ba.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0332r implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1163a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f1164b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1165c;

    public /* synthetic */ C0332r(int i10, int i11, Object obj) {
        this.f1163a = i11;
        this.f1165c = obj;
        this.f1164b = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f1163a) {
            case 0:
                InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                drawWithContent.mo10035Z1();
                float fMo6312A1 = drawWithContent.mo6312A1(C0280C.f971b);
                float fMo31950p = ((C3039p1) this.f1165c).f9871a.mo31950p();
                float fMin = Math.min(fMo31950p, (this.f1164b - fMo31950p) - fMo6312A1) / fMo6312A1;
                C0280C.f970a.getClass();
                C0280C.m526q(drawWithContent, true, fMin);
                C0280C.m526q(drawWithContent, false, 1.0f);
                return Unit.f64582a;
            default:
                String str = (String) this.f1165c;
                int i10 = this.f1164b;
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)");
                try {
                    interfaceC21052cMo24558J0.mo13840J(1, str);
                    interfaceC21052cMo24558J0.mo13848y(2, i10);
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
        }
    }
}
