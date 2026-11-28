package Aj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface f {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static java.lang.String a(Aj.f r0, Pi.e r1) {
                boolean r1 = r0.b(r1)
                if (r1 != 0) goto Lb
                java.lang.String r0 = r0.getDescription()
                return r0
            Lb:
                r0 = 0
                return r0
        }
    }

    java.lang.String a(Pi.e r1);

    boolean b(Pi.e r1);

    java.lang.String getDescription();
}
