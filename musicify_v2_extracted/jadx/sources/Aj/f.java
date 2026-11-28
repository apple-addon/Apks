package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static String a(f fVar, Pi.e eVar) {
            if (fVar.b(eVar)) {
                return null;
            }
            return fVar.getDescription();
        }
    }

    String a(Pi.e eVar);

    boolean b(Pi.e eVar);

    String getDescription();
}
