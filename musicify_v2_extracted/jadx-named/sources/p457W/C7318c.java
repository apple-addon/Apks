package p457W;

import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.Metadata;
import kotlin.Unit;
import p108F.C1175B;
import p212K.C2957I;
import p292Nj.C4125s;
import p294O0.InterfaceC4280i;
import p786o1.AbstractC20986Y;
import p786o1.C20956E;
import p786o1.C20964I;
import p786o1.C21008k;
import p942x1.C24854d;
import p942x1.C24856f;
import p942x1.C24856f.a;

/* JADX INFO: renamed from: W.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m26487d2 = {"LW/c;", "Lo1/Y;", "LW/c$a;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "foundation"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class C7318c extends AbstractC20986Y<a> {

    /* JADX INFO: renamed from: a */
    public a f24795a;

    /* JADX INFO: renamed from: b */
    public C4125s f24796b;

    /* JADX INFO: renamed from: W.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends InterfaceC4280i.c {

        /* JADX INFO: renamed from: L */
        public C24856f.a f24797L;

        public a() {
        }

        @Override // p294O0.InterfaceC4280i.c
        /* JADX INFO: renamed from: j2 */
        public final void mo2987j2() {
            C7318c c7318c = C7318c.this;
            c7318c.f24795a = this;
            if (c7318c.f24796b != null) {
                m9780r2();
            }
        }

        @Override // p294O0.InterfaceC4280i.c
        /* JADX INFO: renamed from: k2 */
        public final void mo4791k2() {
            C7318c c7318c = C7318c.this;
            if (c7318c.f24795a == this) {
                c7318c.f24795a = null;
            }
            C24856f.a aVar = this.f24797L;
            if (aVar != null) {
                aVar.m30912b();
            }
            this.f24797L = null;
        }

        /* JADX INFO: renamed from: r2 */
        public final void m9780r2() {
            C2957I c2957i = new C2957I(this, 1, C7318c.this);
            C20956E c20956eM27770g = C21008k.m27770g(this);
            int i10 = c20956eM27770g.f68149b;
            C24854d rectManager = C20964I.m27619a(c20956eM27770g).getRectManager();
            C24856f c24856f = rectManager.f84599b;
            c24856f.getClass();
            C24856f.a aVar = c24856f.new a(i10, this, c2957i);
            C1175B<C24856f.a> c1175b = c24856f.f84615a;
            C24856f.a aVarM2118b = c1175b.m2118b(i10);
            if (aVarM2118b == null) {
                c1175b.m2002i(i10, aVar);
                aVarM2118b = aVar;
            }
            C24856f.a aVar2 = aVarM2118b;
            if (aVar2 != aVar) {
                while (true) {
                    C24856f.a aVar3 = aVar2.f84625d;
                    if (aVar3 == null) {
                        break;
                    } else {
                        aVar2 = aVar3;
                    }
                }
                aVar2.f84625d = aVar;
            }
            if (C21008k.m27770g(this.f14549a).f68161h) {
                rectManager.f84598a.m30898c(i10, true);
            }
            rectManager.f84601d = true;
            rectManager.m30909i();
            this.f24797L = aVar;
        }
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: a */
    public final InterfaceC4280i.c mo3013a() {
        return new a();
    }

    @Override // p786o1.AbstractC20986Y
    /* JADX INFO: renamed from: c */
    public final /* bridge */ /* synthetic */ void mo3014c(InterfaceC4280i.c cVar) {
    }

    /* JADX INFO: renamed from: e */
    public final Object m9779e(AbstractC18775c abstractC18775c) {
        C4125s c4125s = this.f24796b;
        if (c4125s == null) {
            c4125s = new C4125s();
            this.f24796b = c4125s;
            a aVar = this.f24795a;
            if (aVar != null && aVar.f14548H) {
                aVar.m9780r2();
            }
        }
        Object objM6278O = c4125s.m6278O(abstractC18775c);
        return objM6278O == EnumC18475a.COROUTINE_SUSPENDED ? objM6278O : Unit.f64582a;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return C13449BR.isLast;
    }
}
