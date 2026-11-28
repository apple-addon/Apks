package p717jg;

import java.security.GeneralSecurityException;
import java.security.Provider;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: renamed from: jg.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC19554m<T> {

    /* JADX INFO: renamed from: jg.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC19554m<Cipher> {
        @Override // p717jg.InterfaceC19554m
        /* JADX INFO: renamed from: a */
        public final Cipher mo25938a(String str, Provider provider) throws GeneralSecurityException {
            return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: jg.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements InterfaceC19554m<Mac> {
        @Override // p717jg.InterfaceC19554m
        /* JADX INFO: renamed from: a */
        public final Mac mo25938a(String str, Provider provider) throws GeneralSecurityException {
            return provider == null ? Mac.getInstance(str) : Mac.getInstance(str, provider);
        }
    }

    /* JADX INFO: renamed from: a */
    T mo25938a(String str, Provider provider) throws GeneralSecurityException;
}
