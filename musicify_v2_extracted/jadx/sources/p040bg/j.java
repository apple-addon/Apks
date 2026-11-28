package p040bg;

import A.b;
import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CopyOnWriteArrayList<i> f36134a = new CopyOnWriteArrayList<>();

    public static i a(String str) throws GeneralSecurityException {
        for (i iVar : f36134a) {
            if (iVar.a(str)) {
                return iVar;
            }
        }
        throw new GeneralSecurityException(b.e("No KMS client does support: ", str));
    }
}
