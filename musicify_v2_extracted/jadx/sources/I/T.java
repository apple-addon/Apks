package I;

import com.apple.android.music.profiles.CuratorLabelFragment;
import com.apple.android.music.storeapi.model.Bag;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class T implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6678c;

    public /* synthetic */ T(Object obj, int i10, Object obj2) {
        this.f6676a = i10;
        this.f6677b = obj;
        this.f6678c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f6678c;
        Object obj3 = this.f6677b;
        switch (this.f6676a) {
            case 0:
                O o10 = (O) obj3;
                O.a aVar = (O.a) obj2;
                o10.f6638a.e(aVar);
                o10.f6639b.setValue(Boolean.TRUE);
                return new U(o10, aVar);
            case 1:
                Nj.O o11 = (Nj.O) obj2;
                Throwable th2 = (Throwable) obj;
                Pb.a aVar2 = (Pb.a) obj3;
                aVar2.getClass();
                (th2 == null ? "null" : th2).toString();
                if (th2 == null) {
                    try {
                        Bag bag = (Bag) o11.Y();
                        p448w2.a<Bag> aVar3 = aVar2.f15360b;
                        if (aVar3 != null) {
                            aVar3.accept(bag);
                        }
                    } catch (Exception e10) {
                        aVar2.a(e10);
                    }
                    break;
                } else {
                    aVar2.a(th2);
                }
                return Unit.f62964a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = CuratorLabelFragment.f47557c;
                ((CuratorLabelFragment) obj3).getFloatingElementsViewModel().setSystemBarAppearance(zBooleanValue ? ((com.apple.android.music.profiles.W.d) obj2).f47682c.f47719h ? com.apple.android.music.viewmodel.h.DARK : com.apple.android.music.viewmodel.h.LIGHT : com.apple.android.music.viewmodel.h.AUTO);
                return Unit.f62964a;
        }
    }
}
