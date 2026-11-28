package Pb;

import D1.v;
import Gj.p;
import I.T;
import Nj.C1699g;
import Nj.H;
import Nj.O;
import Nj.Y;
import com.apple.android.music.storeapi.model.Bag;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public lb.b.a f15359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p448w2.a<Bag> f15360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p448w2.a<Throwable> f15361c;

    public final void a(Throwable throwable) {
        p448w2.a<Throwable> aVar = this.f15361c;
        if (aVar != null) {
            aVar.accept(throwable);
            return;
        }
        Oc.c.h().a();
        l.g(throwable, "throwable");
        try {
            FirebaseCrashlytics.getInstance().recordException(throwable);
        } catch (Exception unused) {
        }
    }

    public final void b() {
        try {
            p243lb.b bVarE = v.e();
            lb.b.a cacheOptions = this.f15359a;
            l.g(cacheOptions, "cacheOptions");
            Xj.c cVar = Y.f13596a;
            O oA = C1699g.a(H.a(Xj.b.f26480b), p.c(), null, new p243lb.c(bVarE, cacheOptions, null), 2);
            oA.z();
            oA.isActive();
            oA.e0();
            oA.G(new T(this, 1, oA));
        } catch (Exception e10) {
            a(e10);
        }
    }
}
