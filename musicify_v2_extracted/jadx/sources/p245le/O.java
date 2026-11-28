package p245le;

import Ge.f;
import Se.b;
import Se.e;
import Te.d;
import android.content.Context;
import java.util.Set;
import p206je.C5155b;
import p227ke.g;
import p283ne.C5529d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class O extends d implements g.a, g.b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final b f64366m = e.f20624a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f64367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f64368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f64369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Set f64370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C5529d f64371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Se.f f64372k;
    public B l;

    public O(Context context, f fVar, C5529d c5529d) {
        attachInterface(this, "com.google.android.gms.signin.internal.ISignInCallbacks");
        this.f64367f = context;
        this.f64368g = fVar;
        this.f64371j = c5529d;
        this.f64370i = c5529d.f65968b;
        this.f64369h = f64366m;
    }

    @Override // p245le.InterfaceC5399d
    public final void A(int i10) {
        B b10 = this.l;
        C5419y c5419y = (C5419y) b10.f64342f.f64414k.get(b10.f64338b);
        if (c5419y != null) {
            if (c5419y.f64466n) {
                c5419y.l(new C5155b(17, null, null));
            } else {
                c5419y.A(i10);
            }
        }
    }

    @Override // p245le.InterfaceC5399d
    public final void j1() {
        this.f64372k.p(this);
    }

    @Override // p245le.InterfaceC5406k
    public final void s(C5155b c5155b) {
        this.l.b(c5155b);
    }
}
