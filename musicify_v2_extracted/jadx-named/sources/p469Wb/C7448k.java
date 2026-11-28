package p469Wb;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import la.C20227d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Wb.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7448k implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f25247a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f25248b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f25249c;

    public /* synthetic */ C7448k(Object obj, int i10, Object obj2) {
        this.f25247a = i10;
        this.f25248b = obj;
        this.f25249c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() throws Exception {
        switch (this.f25247a) {
            case 0:
                ((InterfaceC21233l) this.f25248b).invoke((C7438a) this.f25249c);
                break;
            default:
                ((C20227d) this.f25248b).f65529d.invoke((MediaEntity) this.f25249c);
                break;
        }
        return Unit.f64582a;
    }
}
