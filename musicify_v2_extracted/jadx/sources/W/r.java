package W;

import W.r.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class r<Interval extends a> {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {

        /* JADX INFO: renamed from: W.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0256a implements p308oi.l {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0256a f24567a = new C0256a();

            @Override // p308oi.l
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                ((Number) obj).intValue();
                return null;
            }
        }

        default p308oi.l<Integer, Object> getKey() {
            return null;
        }

        default p308oi.l<Integer, Object> getType() {
            return C0256a.f24567a;
        }
    }

    public abstract y0 i();

    public final Object j(int i10) {
        Object objInvoke;
        C2641g c2641gB = i().b(i10);
        int i11 = i10 - c2641gB.f24503a;
        p308oi.l<Integer, Object> key = c2641gB.f24505c.getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(i11))) == null) ? new C2637e(i10) : objInvoke;
    }
}
