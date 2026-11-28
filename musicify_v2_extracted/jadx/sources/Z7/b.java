package Z7;

import androidx.paging.e0;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f28229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0.a f28230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f28231e;

    public b(d dVar, int i10, int i11, a aVar, e0.a aVar2) {
        this.f28231e = dVar;
        this.f28227a = i10;
        this.f28228b = i11;
        this.f28229c = aVar;
        this.f28230d = aVar2;
    }

    @Override // Z7.d.a
    public final void b(List<Object> list) {
        int i10 = this.f28227a;
        if (i10 == 0) {
            this.f28230d.b(i10, list);
            return;
        }
        this.f28231e.p(0, this.f28228b - i10, this.f28229c, null);
    }
}
