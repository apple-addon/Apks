package L0;

import I.C1273x0;
import android.os.Bundle;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.D;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements n, p218k5.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f11352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D f11353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p218k5.d f11354c;

    public r(o oVar) {
        this.f11352a = oVar;
        Object objD = oVar.d("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objD instanceof Bundle ? (Bundle) objD : null;
        if (bundle != null && this.f11354c == null) {
            p218k5.d dVar = new p218k5.d(new p256m5.b(this, new C1273x0(this, 9)));
            this.f11354c = dVar;
            dVar.a(bundle);
        }
        oVar.b("androidx.savedstate.SavedStateRegistry", new Ck.D(this, 1));
    }

    @Override // L0.n
    public final boolean a(Object obj) {
        return this.f11352a.a(obj);
    }

    @Override // L0.n
    public final n.a b(String str, p308oi.a<? extends Object> aVar) {
        return this.f11352a.b(str, aVar);
    }

    @Override // L0.n
    public final Map<String, List<Object>> c() {
        return this.f11352a.c();
    }

    @Override // L0.n
    public final Object d(String str) {
        return this.f11352a.d(str);
    }

    @Override // androidx.lifecycle.C
    public final AbstractC2922u getLifecycle() {
        D d10 = this.f11353b;
        if (d10 != null) {
            return d10;
        }
        D d11 = new D(this, false);
        this.f11353b = d11;
        return d11;
    }

    @Override // p218k5.e
    public final p218k5.c getSavedStateRegistry() {
        p218k5.d dVar = this.f11354c;
        if (dVar == null) {
            p218k5.d dVar2 = new p218k5.d(new p256m5.b(this, new C1273x0(this, 9)));
            this.f11354c = dVar2;
            dVar2.a(null);
            dVar = dVar2;
        }
        return dVar.f61877b;
    }
}
