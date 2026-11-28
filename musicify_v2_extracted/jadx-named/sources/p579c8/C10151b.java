package p579c8;

import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.epoxy.C10395M;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: c8.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10151b extends C10395M {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C10152c f37188l;

    public C10151b(C10152c c10152c) {
        this.f37188l = c10152c;
    }

    @Override // com.airbnb.epoxy.C10395M
    /* JADX INFO: renamed from: a */
    public final void mo14696a(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        super.mo14696a(recyclerView);
        C10152c c10152c = this.f37188l;
        c10152c.getClass();
        c10152c.f37189a.add(this);
    }

    @Override // com.airbnb.epoxy.C10395M
    /* JADX INFO: renamed from: c */
    public final void mo14697c(RecyclerView recyclerView) {
        C19981l.m26525g(recyclerView, "recyclerView");
        super.mo14697c(recyclerView);
        C10152c c10152c = this.f37188l;
        c10152c.getClass();
        c10152c.f37189a.remove(this);
    }
}
