package ke;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.Set;
import je.C19514d;
import ke.C19920a.d;
import ne.AbstractC20834b;
import ne.C20838d;
import ne.InterfaceC20848i;
import p135G5.C1557m;

/* JADX INFO: renamed from: ke.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C19920a<O extends d> {

    /* JADX INFO: renamed from: a */
    public final a f64471a;

    /* JADX INFO: renamed from: b */
    public final String f64472b;

    /* JADX INFO: renamed from: ke.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<T extends f, O> extends e<T, O> {
        /* JADX INFO: renamed from: a */
        public f mo1791a(Context context, Looper looper, C20838d c20838d, Object obj, AbstractC19926g.a aVar, AbstractC19926g.b bVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }

        @Deprecated
        /* JADX INFO: renamed from: b */
        public T mo4729b(Context context, Looper looper, C20838d c20838d, O o10, AbstractC19926g.a aVar, AbstractC19926g.b bVar) {
            return (T) mo1791a(context, looper, c20838d, o10, aVar, bVar);
        }
    }

    /* JADX INFO: renamed from: ke.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: renamed from: ke.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c<C extends b> {
    }

    /* JADX INFO: renamed from: ke.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {

        /* JADX INFO: renamed from: G */
        public static final c f64473G = new c();

        /* JADX INFO: renamed from: ke.a$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public interface a extends d {
            /* JADX INFO: renamed from: S */
            Account m26387S();
        }

        /* JADX INFO: renamed from: ke.a$d$b */
        /* JADX INFO: compiled from: MusicApp */
        public interface b extends d {
            /* JADX INFO: renamed from: u */
            GoogleSignInAccount m26388u();
        }

        /* JADX INFO: renamed from: ke.a$d$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c implements d {
            public c() {
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: ke.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<T extends b, O> {
    }

    /* JADX INFO: renamed from: ke.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public interface f extends b {
        /* JADX INFO: renamed from: a */
        void mo26389a(String str);

        /* JADX INFO: renamed from: b */
        boolean mo26390b();

        /* JADX INFO: renamed from: c */
        String mo26391c();

        /* JADX INFO: renamed from: d */
        void mo26392d(C1557m c1557m);

        /* JADX INFO: renamed from: e */
        boolean mo26393e();

        /* JADX INFO: renamed from: g */
        boolean mo1503g();

        /* JADX INFO: renamed from: h */
        void mo26394h(InterfaceC20848i interfaceC20848i, Set<Scope> set);

        /* JADX INFO: renamed from: i */
        Set<Scope> mo26395i();

        /* JADX INFO: renamed from: j */
        void mo5455j();

        /* JADX INFO: renamed from: k */
        boolean mo26396k();

        /* JADX INFO: renamed from: l */
        void mo26397l(AbstractC20834b.c cVar);

        /* JADX INFO: renamed from: m */
        int mo1504m();

        /* JADX INFO: renamed from: n */
        C19514d[] mo26398n();

        /* JADX INFO: renamed from: o */
        String mo26399o();
    }

    /* JADX INFO: renamed from: ke.a$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g<C extends f> extends c<C> {
    }

    public <C extends f> C19920a(String str, a<C, O> aVar, g<C> gVar) {
        this.f64472b = str;
        this.f64471a = aVar;
    }
}
