package Xc;

import android.content.Context;
import androidx.fragment.app.G;
import androidx.lifecycle.AbstractC2922u;
import java.util.HashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f26293a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i.b f26294b;

    /* JADX INFO: compiled from: MusicApp */
    public final class b implements j {
    }

    public g(i.b bVar) {
        this.f26294b = bVar;
    }

    public final com.bumptech.glide.l a(Context context, com.bumptech.glide.c cVar, AbstractC2922u abstractC2922u, G g10, boolean z10) {
        p103ed.l.a();
        p103ed.l.a();
        HashMap map = this.f26293a;
        com.bumptech.glide.l lVar = (com.bumptech.glide.l) map.get(abstractC2922u);
        if (lVar != null) {
            return lVar;
        }
        e eVar = new e(abstractC2922u);
        com.bumptech.glide.l lVarA = this.f26294b.a(cVar, eVar, new b(), context);
        map.put(abstractC2922u, lVarA);
        eVar.c(new a(abstractC2922u));
        if (z10) {
            lVarA.k();
        }
        return lVarA;
    }

    /* JADX INFO: compiled from: MusicApp */
    public class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AbstractC2922u f26295a;

        public a(AbstractC2922u abstractC2922u) {
            this.f26295a = abstractC2922u;
        }

        @Override // Xc.f
        public final void onDestroy() {
            g.this.f26293a.remove(this.f26295a);
        }

        @Override // Xc.f
        public final void a() {
        }

        @Override // Xc.f
        public final void k() {
        }
    }
}
