package p104ee;

import android.graphics.Bitmap;
import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f57256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f57257b;

    public h(k kVar, j jVar) {
        this.f57256a = jVar;
        Objects.requireNonNull(kVar);
        this.f57257b = kVar;
    }

    @Override // p104ee.a
    public void b(Bitmap bitmap) {
        j jVar = (j) this.f57256a;
        jVar.f57266b = bitmap;
        k kVar = (k) this.f57257b;
        kVar.f57279n = jVar;
        kVar.a();
    }

    public h() {
        this.f57256a = new LinkedHashMap();
        this.f57257b = new LinkedHashMap();
    }
}
