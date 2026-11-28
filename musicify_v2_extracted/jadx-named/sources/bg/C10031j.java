package bg;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;
import p000A.C0001b;

/* JADX INFO: renamed from: bg.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10031j {

    /* JADX INFO: renamed from: a */
    public static final CopyOnWriteArrayList<InterfaceC10030i> f36695a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: a */
    public static InterfaceC10030i m14285a(String str) throws GeneralSecurityException {
        for (InterfaceC10030i interfaceC10030i : f36695a) {
            if (interfaceC10030i.mo14283a(str)) {
                return interfaceC10030i;
            }
        }
        throw new GeneralSecurityException(C0001b.m5e("No KMS client does support: ", str));
    }
}
