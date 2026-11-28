package p024b0;

import D1.f;
import O1.c;
import O1.n;
import com.google.android.exoplayer2.util.Log;
import java.util.List;
import p042bi.x;
import p507z1.A;
import p507z1.C7015c;
import p507z1.C7031t;
import p507z1.X;
import p507z1.Y;

/* JADX INFO: renamed from: b0.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3018k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C7015c f34566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final X f34567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f34571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f34572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f.a f34573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<C7015c.d<A>> f34574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C7031t f34575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public n f34576k;

    public C3018k1(C7015c c7015c, X x10, boolean z10, c cVar, f.a aVar, int i10) {
        x xVar = x.f36258a;
        this.f34566a = c7015c;
        this.f34567b = x10;
        this.f34568c = Log.LOG_LEVEL_OFF;
        this.f34569d = 1;
        this.f34570e = z10;
        this.f34571f = 1;
        this.f34572g = cVar;
        this.f34573h = aVar;
        this.f34574i = xVar;
    }

    public final void a(n nVar) {
        C7031t c7031t = this.f34575j;
        if (c7031t == null || nVar != this.f34576k || c7031t.a()) {
            this.f34576k = nVar;
            c7031t = new C7031t(this.f34566a, Y.a(this.f34567b, nVar), this.f34574i, this.f34572g, this.f34573h);
        }
        this.f34575j = c7031t;
    }
}
