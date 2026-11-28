package p397t7;

import C4.f;
import Sa.C2141o;
import Sa.C2142p;
import Sa.r;
import Sb.K4;
import U.L;
import com.apple.android.music.collection.mediaapi.fragment.C3308o1;
import p506z0.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2141o f76116a = new C2141o(this, 11);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2142p f76117b = new C2142p(this, 10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final M f76118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final M f76119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final M f76120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f76121f;

    public e(L l, boolean z10) {
        this.f76118c = f.f(new K4(z10, this));
        this.f76119d = f.f(new r(l, 9));
        this.f76120e = f.f(new C3308o1(l, 1, this));
        this.f76121f = z10 ? a.Uber : a.Standard;
    }

    public final float a() {
        return ((Number) this.f76119d.getValue()).floatValue();
    }
}
