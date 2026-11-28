package p208jg;

import F9.j;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import p133g1.c;
import p208jg.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l<T_WRAPPER extends m<T_ENGINE>, T_ENGINE> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f61227c = Logger.getLogger(l.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ArrayList f61228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l<m.a, Cipher> f61229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l<m.b, Mac> f61230f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T_WRAPPER f61231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f61232b = f61228d;

    static {
        if (c.k()) {
            String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < 2; i10++) {
                String str = strArr[i10];
                Provider provider = Security.getProvider(str);
                if (provider != null) {
                    arrayList.add(provider);
                } else {
                    f61227c.info(j.c("Provider ", str, " not available"));
                }
            }
            f61228d = arrayList;
        } else {
            f61228d = new ArrayList();
        }
        f61229e = new l<>(new m.a());
        f61230f = new l<>(new m.b());
    }

    public l(T_WRAPPER t_wrapper) {
        this.f61231a = t_wrapper;
    }

    public final T_ENGINE a(String str) throws GeneralSecurityException {
        Iterator it = this.f61232b.iterator();
        Exception exc = null;
        while (true) {
            boolean zHasNext = it.hasNext();
            T_WRAPPER t_wrapper = this.f61231a;
            if (!zHasNext) {
                return (T_ENGINE) t_wrapper.a(str, null);
            }
            try {
                return (T_ENGINE) t_wrapper.a(str, (Provider) it.next());
            } catch (Exception e10) {
                if (exc == null) {
                    exc = e10;
                }
            }
        }
    }
}
