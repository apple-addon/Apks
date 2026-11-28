package p489Xc;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p622ed.C18273f;
import p622ed.C18279l;
import p622ed.InterfaceC18274g;

/* JADX INFO: renamed from: Xc.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7805l {

    /* JADX INFO: renamed from: d */
    public static volatile C7805l f26659d;

    /* JADX INFO: renamed from: a */
    public final c f26660a;

    /* JADX INFO: renamed from: b */
    public final HashSet f26661b = new HashSet();

    /* JADX INFO: renamed from: c */
    public boolean f26662c;

    /* JADX INFO: renamed from: Xc.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC18274g<ConnectivityManager> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Context f26663a;

        public a(Context context) {
            this.f26663a = context;
        }

        @Override // p622ed.InterfaceC18274g
        public final ConnectivityManager get() {
            return (ConnectivityManager) this.f26663a.getSystemService("connectivity");
        }
    }

    /* JADX INFO: renamed from: Xc.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b implements InterfaceC7794a.a {
        public b() {
        }

        @Override // p489Xc.InterfaceC7794a.a
        /* JADX INFO: renamed from: a */
        public final void mo10252a(boolean z10) {
            ArrayList arrayList;
            C18279l.m24288a();
            synchronized (C7805l.this) {
                arrayList = new ArrayList(C7805l.this.f26661b);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC7794a.a) it.next()).mo10252a(z10);
            }
        }
    }

    /* JADX INFO: renamed from: Xc.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public boolean f26665a;

        /* JADX INFO: renamed from: b */
        public final b f26666b;

        /* JADX INFO: renamed from: c */
        public final C18273f f26667c;

        /* JADX INFO: renamed from: d */
        public final a f26668d = new a();

        /* JADX INFO: renamed from: Xc.l$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a extends ConnectivityManager.NetworkCallback {
            public a() {
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(Network network) {
                C18279l.m24293f().post(new RunnableC7806m(this, true));
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                C18279l.m24293f().post(new RunnableC7806m(this, false));
            }
        }

        public c(C18273f c18273f, b bVar) {
            this.f26667c = c18273f;
            this.f26666b = bVar;
        }
    }

    public C7805l(Context context) {
        this.f26660a = new c(new C18273f(new a(context)), new b());
    }

    /* JADX INFO: renamed from: a */
    public static C7805l m10262a(Context context) {
        if (f26659d == null) {
            synchronized (C7805l.class) {
                try {
                    if (f26659d == null) {
                        f26659d = new C7805l(context.getApplicationContext());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f26659d;
    }

    /* JADX INFO: renamed from: b */
    public final void m10263b() {
        if (this.f26662c || this.f26661b.isEmpty()) {
            return;
        }
        c cVar = this.f26660a;
        C18273f c18273f = cVar.f26667c;
        boolean z10 = false;
        cVar.f26665a = ((ConnectivityManager) c18273f.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) c18273f.get()).registerDefaultNetworkCallback(cVar.f26668d);
            z10 = true;
        } catch (RuntimeException unused) {
            Log.isLoggable("ConnectivityMonitor", 5);
        }
        this.f26662c = z10;
    }
}
