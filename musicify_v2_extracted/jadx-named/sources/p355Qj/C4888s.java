package p355Qj;

import com.apple.mediaservices.amsuikit.modalbottomsheet.AnimationSpec;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3077i;
import p295O1.C4298l;
import p743l3.C20120a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Qj.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4888s implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16408a;

    public /* synthetic */ C4888s(int i10) {
        this.f16408a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f16408a) {
            case 0:
                return Boolean.valueOf(C19981l.m26521c(obj, obj2));
            case 1:
                return AnimationSpec.Companion.createSlide_1v_sKlw$lambda$0((C4298l) obj, (C4298l) obj2);
            case 2:
                ((C20120a) obj).f25877a = (String) obj2;
                return Unit.f64582a;
            default:
                return Integer.valueOf(((C3077i) obj2).f9990a);
        }
    }
}
