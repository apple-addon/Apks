package p717jg;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Logger;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import p118F9.C1364j;
import p649g1.C18623c;
import p717jg.InterfaceC19554m;

/* JADX INFO: renamed from: jg.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19553l<T_WRAPPER extends InterfaceC19554m<T_ENGINE>, T_ENGINE> {

    /* JADX INFO: renamed from: c */
    public static final Logger f62816c = Logger.getLogger(C19553l.class.getName());

    /* JADX INFO: renamed from: d */
    public static final ArrayList f62817d;

    /* JADX INFO: renamed from: e */
    public static final C19553l<InterfaceC19554m.a, Cipher> f62818e;

    /* JADX INFO: renamed from: f */
    public static final C19553l<InterfaceC19554m.b, Mac> f62819f;

    /* JADX INFO: renamed from: a */
    public final T_WRAPPER f62820a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f62821b = f62817d;

    static {
        if (C18623c.m24756k()) {
            String[] strArr = {"GmsCore_OpenSSL", "AndroidOpenSSL"};
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < 2; i10++) {
                String str = strArr[i10];
                Provider provider = Security.getProvider(str);
                if (provider != null) {
                    arrayList.add(provider);
                } else {
                    f62816c.info(C1364j.m2297c("Provider ", str, " not available"));
                }
            }
            f62817d = arrayList;
        } else {
            f62817d = new ArrayList();
        }
        f62818e = new C19553l<>(new InterfaceC19554m.a());
        f62819f = new C19553l<>(new InterfaceC19554m.b());
    }

    public C19553l(T_WRAPPER t_wrapper) {
        this.f62820a = t_wrapper;
    }

    /* JADX INFO: renamed from: a */
    public final T_ENGINE m25937a(String str) throws GeneralSecurityException {
        Iterator it = this.f62821b.iterator();
        Exception exc = null;
        while (true) {
            boolean zHasNext = it.hasNext();
            T_WRAPPER t_wrapper = this.f62820a;
            if (!zHasNext) {
                return (T_ENGINE) t_wrapper.mo25938a(str, null);
            }
            try {
                return (T_ENGINE) t_wrapper.mo25938a(str, (Provider) it.next());
            } catch (Exception e10) {
                if (exc == null) {
                    exc = e10;
                }
            }
        }
    }
}
