package p329Pe;

import android.location.Location;
import com.google.android.gms.location.LocationResult;
import java.util.List;
import p452Ve.C7202l;

/* JADX INFO: renamed from: Pe.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4623g extends AbstractC4618b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7202l f15609a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4617a f15610b;

    public C4623g(C4617a c4617a, C7202l c7202l) {
        this.f15610b = c4617a;
        this.f15609a = c7202l;
    }

    @Override // p329Pe.AbstractC4618b
    /* JADX INFO: renamed from: a */
    public final void mo6911a(LocationResult locationResult) {
        List<Location> list = locationResult.f55648a;
        int size = list.size();
        this.f15609a.m9688d(size == 0 ? null : list.get(size - 1));
        this.f15610b.m6910f(this);
    }
}
