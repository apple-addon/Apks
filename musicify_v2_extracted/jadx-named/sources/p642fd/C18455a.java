package p642fd;

import android.util.Log;
import p922w2.C24289d;

/* JADX INFO: renamed from: fd.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18455a {

    /* JADX INFO: renamed from: a */
    public static final a f59658a = new a();

    /* JADX INFO: renamed from: fd.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b<T> {
        /* JADX INFO: renamed from: a */
        T mo5152a();
    }

    /* JADX INFO: renamed from: fd.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c<T> {

        /* JADX INFO: renamed from: a */
        public final b<T> f59659a;

        /* JADX INFO: renamed from: b */
        public final e<T> f59660b;

        /* JADX INFO: renamed from: c */
        public final C24289d f59661c;

        public c(C24289d c24289d, b bVar, e eVar) {
            this.f59661c = c24289d;
            this.f59659a = bVar;
            this.f59660b = eVar;
        }

        /* JADX INFO: renamed from: a */
        public final T m24594a() {
            T tMo5152a = (T) this.f59661c.mo30512a();
            if (tMo5152a == null) {
                tMo5152a = this.f59659a.mo5152a();
                if (Log.isLoggable("FactoryPools", 2)) {
                    tMo5152a.getClass().toString();
                }
            }
            if (tMo5152a instanceof d) {
                tMo5152a.mo5127e().f59662a = false;
            }
            return (T) tMo5152a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m24595b(T t9) {
            if (t9 instanceof d) {
                ((d) t9).mo5127e().f59662a = true;
            }
            this.f59660b.mo24593a(t9);
            return this.f59661c.mo30513b(t9);
        }
    }

    /* JADX INFO: renamed from: fd.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: e */
        AbstractC18458d.a mo5127e();
    }

    /* JADX INFO: renamed from: fd.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public interface e<T> {
        /* JADX INFO: renamed from: a */
        void mo24593a(T t9);
    }

    /* JADX INFO: renamed from: a */
    public static c m24592a(int i10, b bVar) {
        return new c(new C24289d(i10), bVar, f59658a);
    }

    /* JADX INFO: renamed from: fd.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements e<Object> {
        @Override // p642fd.C18455a.e
        /* JADX INFO: renamed from: a */
        public final void mo24593a(Object obj) {
        }
    }
}
