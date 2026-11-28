package p389Sb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Pair;
import kotlin.Unit;
import la.C20227d;
import p073D7.C0802h;
import p368Rb.C5071q;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p970y7.InterfaceC25297H;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.U1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5963U1 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20099a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20100b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20101c;

    public /* synthetic */ C5963U1(Object obj, int i10, Object obj2) {
        this.f20099a = i10;
        this.f20100b = obj;
        this.f20101c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws Exception {
        switch (this.f20099a) {
            case 0:
                C5071q c5071q = (C5071q) ((InterfaceC25623t0) this.f20100b).getValue();
                Boolean bool = (Boolean) ((InterfaceC25516D1) this.f20101c).getValue();
                bool.getClass();
                return new Pair(c5071q, bool);
            case 1:
                ((C20227d) this.f20100b).f65529d.invoke((MediaEntity) this.f20101c);
                return Unit.f64582a;
            default:
                ((InterfaceC21233l) this.f20100b).invoke(new InterfaceC25297H.d(((C0802h) this.f20101c).f2693a));
                return Unit.f64582a;
        }
    }
}
