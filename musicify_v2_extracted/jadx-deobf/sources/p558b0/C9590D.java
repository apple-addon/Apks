package p558b0;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0952L;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25623t0;
import p985z1.C25664W;

/* JADX INFO: renamed from: b0.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9590D implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34708a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f34709b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f34710c;

    public /* synthetic */ C9590D(Object obj, int i10, Object obj2) {
        this.f34708a = i10;
        this.f34709b = obj;
        this.f34710c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f34708a) {
            case 0:
                C0952L c0952l = (C0952L) this.f34709b;
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) this.f34710c;
                if (C25664W.m31987c(c0952l.f3075b, ((C0952L) interfaceC25623t0.getValue()).f3075b)) {
                    if (!C19981l.m26521c(c0952l.f3076c, ((C0952L) interfaceC25623t0.getValue()).f3076c)) {
                        interfaceC25623t0.setValue(c0952l);
                    }
                } else {
                    interfaceC25623t0.setValue(c0952l);
                }
                return Unit.f64582a;
            case 1:
                ((InterfaceC21233l) this.f34709b).invoke((MediaEntity) this.f34710c);
                return Unit.f64582a;
            default:
                return Float.valueOf(((Number) ((InterfaceC25516D1) this.f34710c).getValue()).floatValue() * ((Number) ((InterfaceC25516D1) this.f34709b).getValue()).floatValue());
        }
    }
}
