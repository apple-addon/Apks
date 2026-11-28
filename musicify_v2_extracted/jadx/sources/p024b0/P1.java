package p024b0;

import android.content.Context;
import com.apple.android.music.collection2.fragment.AlbumPageFragment;
import java.util.List;
import kotlin.Unit;
import p220k7.c;
import p242la.M1;
import p308oi.a;
import p308oi.p;
import p312p1.g1;
import p507z1.AbstractC7027o;
import p507z1.C7015c;
import p507z1.InterfaceC7028p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P1 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34342d;

    public /* synthetic */ P1(Object obj, Object obj2, Object obj3, int i10) {
        this.f34339a = i10;
        this.f34340b = obj;
        this.f34341c = obj2;
        this.f34342d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        InterfaceC7028p interfaceC7028p;
        Object obj = this.f34342d;
        Object obj2 = this.f34341c;
        Object obj3 = this.f34340b;
        switch (this.f34339a) {
            case 0:
                g1 g1Var = (g1) obj;
                AbstractC7027o abstractC7027o = (AbstractC7027o) ((C7015c.d) obj2).f86357a;
                ((T1) obj3).getClass();
                if (abstractC7027o instanceof AbstractC7027o.b) {
                    InterfaceC7028p interfaceC7028p2 = ((AbstractC7027o.b) abstractC7027o).f86389c;
                    if (interfaceC7028p2 != null) {
                        interfaceC7028p2.a(abstractC7027o);
                    } else {
                        try {
                            g1Var.a(((AbstractC7027o.b) abstractC7027o).f86387a);
                            break;
                        } catch (IllegalArgumentException unused) {
                        }
                    }
                } else if ((abstractC7027o instanceof AbstractC7027o.a) && (interfaceC7028p = ((AbstractC7027o.a) abstractC7027o).f86386c) != null) {
                    interfaceC7028p.a(abstractC7027o);
                }
                break;
            case 1:
                int i10 = AlbumPageFragment.f39671k;
                ((AlbumPageFragment) obj3).y1().getClassicalHelper().e((Context) obj2, (String) obj, c.BUTTON);
                break;
            case 2:
                ((p) obj3).invoke((String) obj2, (String) obj);
                break;
            default:
                ((p069d1.a) obj3).a(0);
                ((M1) obj2).f63648e.invoke(0, (List) obj);
                break;
        }
        return Unit.f62964a;
    }
}
