package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18535a;

    public /* synthetic */ v(int i10) {
        this.f18535a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f18535a) {
            case 0:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            default:
                String str = (String) obj;
                X2.s.b bVar = (X2.s.b) obj2;
                if (str.length() == 0) {
                    return bVar.toString();
                }
                return str + ", " + bVar;
        }
    }
}
