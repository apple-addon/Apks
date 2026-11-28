package U1;

/* JADX INFO: renamed from: U1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2418a implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y1.f f21773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f21774b;

    public AbstractC2418a(Y1.f fVar, int i10) {
        this.f21773a = fVar;
        String str = "top";
        if (i10 != 0 && i10 == 1) {
            str = "bottom";
        }
        this.f21774b = str;
    }

    @Override // U1.z
    public final void a(j.a aVar, float f10, float f11) {
        int i10 = aVar.f21802b;
        String str = "top";
        if (i10 != 0 && i10 == 1) {
            str = "bottom";
        }
        Y1.a aVar2 = new Y1.a(new char[0]);
        aVar2.s(Y1.h.s(aVar.f21801a.toString()));
        aVar2.s(Y1.h.s(str));
        aVar2.s(new Y1.e(f10));
        aVar2.s(new Y1.e(f11));
        this.f21773a.P(this.f21774b, aVar2);
    }
}
