package W4;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.D;
import androidx.recyclerview.widget.RecyclerView;
import p468x2.C6757a;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class g extends D {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RecyclerView f24770f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D.a f24771g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f24772h;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends C6757a {
        public a() {
        }

        @Override // p468x2.C6757a
        public final void d(View view, j jVar) {
            g gVar = g.this;
            gVar.f24771g.d(view, jVar);
            RecyclerView recyclerView = gVar.f24770f;
            recyclerView.getClass();
            int iM = RecyclerView.M(view);
            RecyclerView.f adapter = recyclerView.getAdapter();
            if (adapter instanceof androidx.preference.c) {
                ((androidx.preference.c) adapter).y(iM);
            }
        }

        @Override // p468x2.C6757a
        public final boolean g(View view, int i10, Bundle bundle) {
            return g.this.f24771g.g(view, i10, bundle);
        }
    }

    public g(RecyclerView recyclerView) {
        super(recyclerView);
        this.f24771g = this.f33048e;
        this.f24772h = new a();
        this.f24770f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.D
    public final C6757a j() {
        return this.f24772h;
    }
}
