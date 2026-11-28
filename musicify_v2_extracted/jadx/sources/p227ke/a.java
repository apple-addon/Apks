package p227ke;

import G5.m;
import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.Set;
import ke.a.d;
import p206je.C5157d;
import p283ne.AbstractC5527b;
import p283ne.C5529d;
import p283ne.InterfaceC5534i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a<O extends d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC0741a f62855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f62856b;

    /* JADX INFO: renamed from: ke.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0741a<T extends f, O> extends e<T, O> {
        public f a(Context context, Looper looper, C5529d c5529d, Object obj, ke.g.a aVar, ke.g.b bVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }

        @Deprecated
        public T b(Context context, Looper looper, C5529d c5529d, O o10, ke.g.a aVar, ke.g.b bVar) {
            return (T) a(context, looper, c5529d, o10, aVar, bVar);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c<C extends b> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d {

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public static final c f62857G = new c();

        /* JADX INFO: renamed from: ke.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public interface InterfaceC0742a extends d {
            Account S();
        }

        /* JADX INFO: compiled from: MusicApp */
        public interface b extends d {
            GoogleSignInAccount u();
        }

        /* JADX INFO: compiled from: MusicApp */
        public static final class c implements d {
            public c() {
                throw null;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class e<T extends b, O> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface f extends b {
        void a(String str);

        boolean b();

        String c();

        void d(m mVar);

        boolean e();

        boolean g();

        void h(InterfaceC5534i interfaceC5534i, Set<Scope> set);

        Set<Scope> i();

        void j();

        boolean k();

        void l(AbstractC5527b.c cVar);

        int m();

        C5157d[] n();

        String o();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g<C extends f> extends c<C> {
    }

    public <C extends f> a(String str, AbstractC0741a<C, O> abstractC0741a, g<C> gVar) {
        this.f62856b = str;
        this.f62855a = abstractC0741a;
    }
}
