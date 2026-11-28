package W;

import Nj.C1722s;
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import kotlin.Unit;
import p291o1.C5571k;
import x1.f.a;

/* JADX INFO: renamed from: W.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"LW/c;", "Lo1/Y;", "LW/c$a;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "foundation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class C2633c extends p291o1.Y<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f24475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C1722s f24476b;

    /* JADX INFO: renamed from: W.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends O0.i.c {

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public x1.f.a f24477L;

        public a() {
        }

        @Override // O0.i.c
        public final void j2() {
            C2633c c2633c = C2633c.this;
            c2633c.f24475a = this;
            if (c2633c.f24476b != null) {
                r2();
            }
        }

        @Override // O0.i.c
        public final void k2() {
            C2633c c2633c = C2633c.this;
            if (c2633c.f24475a == this) {
                c2633c.f24475a = null;
            }
            x1.f.a aVar = this.f24477L;
            if (aVar != null) {
                aVar.b();
            }
            this.f24477L = null;
        }

        public final void r2() {
            K.I i10 = new K.I(this, 1, C2633c.this);
            p291o1.E eG = C5571k.g(this);
            int i11 = eG.f66480b;
            p467x1.d rectManager = p291o1.I.a(eG).getRectManager();
            p467x1.f fVar = rectManager.f82751b;
            fVar.getClass();
            x1.f.a aVar = fVar.new a(i11, this, i10);
            F.B<x1.f.a> b10 = fVar.f82767a;
            x1.f.a aVarB = b10.b(i11);
            if (aVarB == null) {
                b10.i(i11, aVar);
                aVarB = aVar;
            }
            x1.f.a aVar2 = aVarB;
            if (aVar2 != aVar) {
                while (true) {
                    x1.f.a aVar3 = aVar2.f82777d;
                    if (aVar3 == null) {
                        break;
                    } else {
                        aVar2 = aVar3;
                    }
                }
                aVar2.f82777d = aVar;
            }
            if (C5571k.g(this.f14367a).f66492h) {
                rectManager.f82750a.c(i11, true);
            }
            rectManager.f82753d = true;
            rectManager.i();
            this.f24477L = aVar;
        }
    }

    @Override // p291o1.Y
    public final O0.i.c a() {
        return new a();
    }

    @Override // p291o1.Y
    public final /* bridge */ /* synthetic */ void c(O0.i.c cVar) {
    }

    public final Object e(p150gi.c cVar) {
        C1722s c1722s = this.f24476b;
        if (c1722s == null) {
            c1722s = new C1722s();
            this.f24476b = c1722s;
            a aVar = this.f24475a;
            if (aVar != null && aVar.f14366H) {
                aVar.r2();
            }
        }
        Object objO = c1722s.O(cVar);
        return objO == p129fi.a.COROUTINE_SUSPENDED ? objO : Unit.f62964a;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return BR.isLast;
    }
}
