package p389Sb;

import com.apple.android.music.settings2.model.AbstractC15100b;
import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import p032Ba.C0300X;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p712ja.C19374E0;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Sb.p2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6118p2 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20634a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20635b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20636c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f20637d;

    public /* synthetic */ C6118p2(Object obj, Object obj2, Object obj3, int i10) {
        this.f20634a = i10;
        this.f20635b = obj;
        this.f20636c = obj2;
        this.f20637d = obj3;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f20634a) {
            case 0:
                C4101g.m6221c((InterfaceC4052G) this.f20635b, null, null, new C6132r2.a((C19374E0) this.f20636c, (AbstractC15100b.b) this.f20637d, ((Boolean) obj).booleanValue(), null), 3);
                break;
            default:
                C19960B c19960b = (C19960B) this.f20635b;
                if (!c19960b.f64583a) {
                    c19960b.f64583a = true;
                    if (obj == this.f20636c) {
                    }
                }
                ((C0300X) this.f20637d).invoke(obj);
                break;
        }
        return Unit.f64582a;
    }
}
