package kotlin.jvm.internal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class x extends w {
    public x(p445vi.f fVar, String str, String str2) {
        super(AbstractC5259c.NO_RECEIVER, ((InterfaceC5260d) fVar).g(), str, str2, !(fVar instanceof p445vi.d) ? 1 : 0);
    }

    public Object get(Object obj) {
        return getGetter().call(obj);
    }

    public x(Class cls, String str, String str2, int i10) {
        super(AbstractC5259c.NO_RECEIVER, cls, str, str2, i10);
    }

    public x(Object obj, Class cls, String str, String str2, int i10) {
        super(obj, cls, str, str2, i10);
    }
}
