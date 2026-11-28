package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class n implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f525a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f526b = new a("must be a member function");

        @Override // Aj.f
        public final boolean b(Pi.e eVar) {
            return eVar.f6357k != null;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends n {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f527b = new b("must be a member or an extension function");

        @Override // Aj.f
        public final boolean b(Pi.e eVar) {
            return (eVar.f6357k == null && eVar.f6356j == null) ? false : true;
        }
    }

    public n(String str) {
        this.f525a = str;
    }

    @Override // Aj.f
    public final String a(Pi.e eVar) {
        return f.a.a(this, eVar);
    }

    @Override // Aj.f
    public final String getDescription() {
        return this.f525a;
    }
}
