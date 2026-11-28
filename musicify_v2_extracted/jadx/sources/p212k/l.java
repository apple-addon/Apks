package p212k;

import P0.o;
import android.view.View;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f61658b;

    public l(h hVar) {
        super(11);
        this.f61658b = hVar;
    }

    @Override // p468x2.S
    public final void b() {
        h hVar = this.f61658b;
        hVar.f61587X.setAlpha(1.0f);
        hVar.f61590a0.d(null);
        hVar.f61590a0 = null;
    }

    @Override // P0.o, p468x2.S
    public final void d() {
        h hVar = this.f61658b;
        hVar.f61587X.setVisibility(0);
        if (hVar.f61587X.getParent() instanceof View) {
            View view = (View) hVar.f61587X.getParent();
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            E.c.b(view);
        }
    }
}
