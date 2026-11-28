package p457W;

import p457W.AbstractC7348r.a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: W.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7348r<Interval extends a> {

    /* JADX INFO: renamed from: W.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {

        /* JADX INFO: renamed from: W.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26054a implements InterfaceC21233l {

            /* JADX INFO: renamed from: a */
            public static final C26054a f24888a = new C26054a();

            @Override // p803oi.InterfaceC21233l
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                ((Number) obj).intValue();
                return null;
            }
        }

        default InterfaceC21233l<Integer, Object> getKey() {
            return null;
        }

        default InterfaceC21233l<Integer, Object> getType() {
            return C26054a.f24888a;
        }
    }

    /* JADX INFO: renamed from: i */
    public abstract C7363y0 mo8784i();

    /* JADX INFO: renamed from: j */
    public final Object m9796j(int i10) {
        Object objInvoke;
        C7326g c7326gM9806b = mo8784i().m9806b(i10);
        int i11 = i10 - c7326gM9806b.f24823a;
        InterfaceC21233l<Integer, Object> key = c7326gM9806b.f24825c.getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(i11))) == null) ? new C7322e(i10) : objInvoke;
    }
}
