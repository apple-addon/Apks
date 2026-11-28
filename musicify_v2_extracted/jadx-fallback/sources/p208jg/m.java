package p208jg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface m<T> {

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements p208jg.m<javax.crypto.Cipher> {
        @Override // p208jg.m
        public final javax.crypto.Cipher a(java.lang.String r1, java.security.Provider r2) throws java.security.GeneralSecurityException {
                r0 = this;
                if (r2 != 0) goto L7
                javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r1)
                return r0
            L7:
                javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements p208jg.m<javax.crypto.Mac> {
        @Override // p208jg.m
        public final javax.crypto.Mac a(java.lang.String r1, java.security.Provider r2) throws java.security.GeneralSecurityException {
                r0 = this;
                if (r2 != 0) goto L7
                javax.crypto.Mac r0 = javax.crypto.Mac.getInstance(r1)
                return r0
            L7:
                javax.crypto.Mac r0 = javax.crypto.Mac.getInstance(r1, r2)
                return r0
        }
    }

    T a(java.lang.String r1, java.security.Provider r2) throws java.security.GeneralSecurityException;
}
