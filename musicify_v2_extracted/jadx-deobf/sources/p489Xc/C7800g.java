package p489Xc;

import android.content.Context;
import androidx.fragment.app.AbstractC8989G;
import androidx.lifecycle.AbstractC9187u;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import com.bumptech.glide.ComponentCallbacks2C16278l;
import java.util.HashMap;
import p622ed.C18279l;

/* JADX INFO: renamed from: Xc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7800g {

    /* JADX INFO: renamed from: a */
    public final HashMap f26646a = new HashMap();

    /* JADX INFO: renamed from: b */
    public final C7802i.b f26647b;

    /* JADX INFO: renamed from: Xc.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public final class b implements InterfaceC7803j {
    }

    public C7800g(C7802i.b bVar) {
        this.f26647b = bVar;
    }

    /* JADX INFO: renamed from: a */
    public final ComponentCallbacks2C16278l m10255a(Context context, ComponentCallbacks2C16267c componentCallbacks2C16267c, AbstractC9187u abstractC9187u, AbstractC8989G abstractC8989G, boolean z10) {
        C18279l.m24288a();
        C18279l.m24288a();
        HashMap map = this.f26646a;
        ComponentCallbacks2C16278l componentCallbacks2C16278l = (ComponentCallbacks2C16278l) map.get(abstractC9187u);
        if (componentCallbacks2C16278l != null) {
            return componentCallbacks2C16278l;
        }
        C7798e c7798e = new C7798e(abstractC9187u);
        ComponentCallbacks2C16278l componentCallbacks2C16278lMo10260a = this.f26647b.mo10260a(componentCallbacks2C16267c, c7798e, new b(), context);
        map.put(abstractC9187u, componentCallbacks2C16278lMo10260a);
        c7798e.mo5636c(new a(abstractC9187u));
        if (z10) {
            componentCallbacks2C16278lMo10260a.mo10254k();
        }
        return componentCallbacks2C16278lMo10260a;
    }

    /* JADX INFO: renamed from: Xc.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC7799f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9187u f26648a;

        public a(AbstractC9187u abstractC9187u) {
            this.f26648a = abstractC9187u;
        }

        @Override // p489Xc.InterfaceC7799f
        public final void onDestroy() {
            C7800g.this.f26646a.remove(this.f26648a);
        }

        @Override // p489Xc.InterfaceC7799f
        /* JADX INFO: renamed from: a */
        public final void mo10253a() {
        }

        @Override // p489Xc.InterfaceC7799f
        /* JADX INFO: renamed from: k */
        public final void mo10254k() {
        }
    }
}
