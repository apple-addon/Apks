package p212K;

import android.content.Context;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p295O1.InterfaceC4289c;
import p377S.C5559T0;
import p438V0.C7017y;

/* JADX INFO: renamed from: K.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3025l implements InterfaceC2989Y0 {

    /* JADX INFO: renamed from: a */
    public final Context f9837a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4289c f9838b;

    /* JADX INFO: renamed from: c */
    public final long f9839c;

    /* JADX INFO: renamed from: d */
    public final C5559T0 f9840d;

    public C3025l(Context context, InterfaceC4289c interfaceC4289c, long j10, C5559T0 c5559t0) {
        this.f9837a = context;
        this.f9838b = interfaceC4289c;
        this.f9839c = j10;
        this.f9840d = c5559t0;
    }

    @Override // p212K.InterfaceC2989Y0
    /* JADX INFO: renamed from: a */
    public final C3022k mo4814a() {
        return new C3022k(this.f9837a, this.f9838b, this.f9839c, this.f9840d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C3025l.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        C19981l.m26523e(obj, "null cannot be cast to non-null type androidx.compose.foundation.AndroidEdgeEffectOverscrollFactory");
        C3025l c3025l = (C3025l) obj;
        return C19981l.m26521c(this.f9837a, c3025l.f9837a) && C19981l.m26521c(this.f9838b, c3025l.f9838b) && C7017y.m9470c(this.f9839c, c3025l.f9839c) && C19981l.m26521c(this.f9840d, c3025l.f9840d);
    }

    public final int hashCode() {
        int iHashCode = (this.f9838b.hashCode() + (this.f9837a.hashCode() * 31)) * 31;
        int i10 = C7017y.f23613j;
        return this.f9840d.hashCode() + C1362h.m2292b(iHashCode, 31, this.f9839c);
    }
}
