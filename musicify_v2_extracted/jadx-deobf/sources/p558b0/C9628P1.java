package p558b0;

import android.content.Context;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import java.util.List;
import kotlin.Unit;
import la.C20176M1;
import p592d1.InterfaceC18030a;
import p730k7.EnumC19685c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p808p1.InterfaceC21448g1;
import p985z1.AbstractC25684o;
import p985z1.C25672c;
import p985z1.InterfaceC25685p;

/* JADX INFO: renamed from: b0.P1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9628P1 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34866a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f34867b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f34868c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f34869d;

    public /* synthetic */ C9628P1(Object obj, Object obj2, Object obj3, int i10) {
        this.f34866a = i10;
        this.f34867b = obj;
        this.f34868c = obj2;
        this.f34869d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        InterfaceC25685p interfaceC25685p;
        Object obj = this.f34869d;
        Object obj2 = this.f34868c;
        Object obj3 = this.f34867b;
        switch (this.f34866a) {
            case 0:
                InterfaceC21448g1 interfaceC21448g1 = (InterfaceC21448g1) obj;
                AbstractC25684o abstractC25684o = (AbstractC25684o) ((C25672c.d) obj2).f88275a;
                ((C9639T1) obj3).getClass();
                if (abstractC25684o instanceof AbstractC25684o.b) {
                    InterfaceC25685p interfaceC25685p2 = ((AbstractC25684o.b) abstractC25684o).f88307c;
                    if (interfaceC25685p2 != null) {
                        interfaceC25685p2.mo14716a(abstractC25684o);
                    } else {
                        try {
                            interfaceC21448g1.mo28158a(((AbstractC25684o.b) abstractC25684o).f88305a);
                            break;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                } else if ((abstractC25684o instanceof AbstractC25684o.a) && (interfaceC25685p = ((AbstractC25684o.a) abstractC25684o).f88304c) != null) {
                    interfaceC25685p.mo14716a(abstractC25684o);
                }
                break;
            case 1:
                int i10 = AlbumPageFragment.f40849k;
                ((AlbumPageFragment) obj3).m15607y1().getClassicalHelper().mo26272e((Context) obj2, (String) obj, EnumC19685c.BUTTON);
                break;
            case 2:
                ((InterfaceC21237p) obj3).invoke((String) obj2, (String) obj);
                break;
            default:
                ((InterfaceC18030a) obj3).mo24018a(0);
                ((C20176M1) obj2).f65277e.invoke(0, (List) obj);
                break;
        }
        return Unit.f64582a;
    }
}
