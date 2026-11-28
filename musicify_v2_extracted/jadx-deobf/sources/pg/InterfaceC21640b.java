package pg;

import java.util.Set;
import p331Pg.InterfaceC4661a;
import p331Pg.InterfaceC4662b;

/* JADX INFO: renamed from: pg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC21640b {
    /* JADX INFO: renamed from: a */
    default <T> T mo28302a(Class<T> cls) {
        return (T) mo28306e(C21659u.m28317a(cls));
    }

    /* JADX INFO: renamed from: b */
    <T> InterfaceC4662b<Set<T>> mo28303b(C21659u<T> c21659u);

    /* JADX INFO: renamed from: c */
    default <T> Set<T> mo28304c(C21659u<T> c21659u) {
        return mo28303b(c21659u).get();
    }

    /* JADX INFO: renamed from: d */
    <T> InterfaceC4662b<T> mo28305d(C21659u<T> c21659u);

    /* JADX INFO: renamed from: e */
    default <T> T mo28306e(C21659u<T> c21659u) {
        InterfaceC4662b<T> interfaceC4662bMo28305d = mo28305d(c21659u);
        if (interfaceC4662bMo28305d == null) {
            return null;
        }
        return interfaceC4662bMo28305d.get();
    }

    /* JADX INFO: renamed from: f */
    default <T> InterfaceC4662b<T> mo28307f(Class<T> cls) {
        return mo28305d(C21659u.m28317a(cls));
    }

    /* JADX INFO: renamed from: g */
    <T> InterfaceC4661a<T> mo28308g(C21659u<T> c21659u);
}
