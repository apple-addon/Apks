package androidx.paging;

import Nj.C1699g;
import Nj.J0;
import Qj.D0;
import Qj.InterfaceC1832g;
import Qj.q0;
import T4.C2353c;
import T4.C2354d;
import T4.C2355e;
import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: androidx.paging.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2932e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2938k<T> f32710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qj.o0 f32711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D0 f32712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J0 f32713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Qj.m0 f32714e;

    public C2932e(InterfaceC1832g src, p413u3.a aVar) {
        kotlin.jvm.internal.l.g(src, "src");
        this.f32710a = new C2938k<>();
        Qj.o0 o0VarA = q0.a(1, Log.LOG_LEVEL_OFF, Pj.a.SUSPEND);
        this.f32711b = o0VarA;
        this.f32712c = new D0(o0VarA, new C2355e(this, null));
        J0 j0C = C1699g.c(aVar, null, Nj.I.LAZY, new C2354d(src, this, null), 1);
        j0C.G(new Ak.r(this, 1));
        this.f32713d = j0C;
        this.f32714e = new Qj.m0(new C2353c(this, null));
    }
}
