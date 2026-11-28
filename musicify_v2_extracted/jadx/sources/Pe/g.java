package Pe;

import android.location.Location;
import com.google.android.gms.location.LocationResult;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends AbstractC1818b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ve.l f15418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1817a f15419b;

    public g(C1817a c1817a, Ve.l lVar) {
        this.f15419b = c1817a;
        this.f15418a = lVar;
    }

    @Override // Pe.AbstractC1818b
    public final void a(LocationResult locationResult) {
        List<Location> list = locationResult.f54203a;
        int size = list.size();
        this.f15418a.d(size == 0 ? null : list.get(size - 1));
        this.f15419b.f(this);
    }
}
