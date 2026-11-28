package p489Xc;

import android.content.Context;
import android.net.ConnectivityManager;
import com.bumptech.glide.ComponentCallbacks2C16278l;

/* JADX INFO: renamed from: Xc.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7795b implements InterfaceC7794a {

    /* JADX INFO: renamed from: a */
    public final Context f26642a;

    /* JADX INFO: renamed from: b */
    public final ComponentCallbacks2C16278l.c f26643b;

    public C7795b(Context context, ComponentCallbacks2C16278l.c cVar) {
        this.f26642a = context.getApplicationContext();
        this.f26643b = cVar;
    }

    @Override // p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: a */
    public final void mo10253a() {
        C7805l c7805lM10262a = C7805l.m10262a(this.f26642a);
        ComponentCallbacks2C16278l.c cVar = this.f26643b;
        synchronized (c7805lM10262a) {
            c7805lM10262a.f26661b.remove(cVar);
            if (c7805lM10262a.f26662c && c7805lM10262a.f26661b.isEmpty()) {
                C7805l.c cVar2 = c7805lM10262a.f26660a;
                ((ConnectivityManager) cVar2.f26667c.get()).unregisterNetworkCallback(cVar2.f26668d);
                c7805lM10262a.f26662c = false;
            }
        }
    }

    @Override // p489Xc.InterfaceC7799f
    /* JADX INFO: renamed from: k */
    public final void mo10254k() {
        C7805l c7805lM10262a = C7805l.m10262a(this.f26642a);
        ComponentCallbacks2C16278l.c cVar = this.f26643b;
        synchronized (c7805lM10262a) {
            c7805lM10262a.f26661b.add(cVar);
            c7805lM10262a.m10263b();
        }
    }

    @Override // p489Xc.InterfaceC7799f
    public final void onDestroy() {
    }
}
