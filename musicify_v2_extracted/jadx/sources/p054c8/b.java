package p054c8;

import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.M;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends M {
    public final /* synthetic */ c l;

    public b(c cVar) {
        this.l = cVar;
    }

    @Override // com.airbnb.epoxy.M
    public final void a(RecyclerView recyclerView) {
        l.g(recyclerView, "recyclerView");
        super.a(recyclerView);
        c cVar = this.l;
        cVar.getClass();
        cVar.f36619a.add(this);
    }

    @Override // com.airbnb.epoxy.M
    public final void c(RecyclerView recyclerView) {
        l.g(recyclerView, "recyclerView");
        super.c(recyclerView);
        c cVar = this.l;
        cVar.getClass();
        cVar.f36619a.remove(this);
    }
}
