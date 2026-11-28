package p418U;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p088E0.C0938x;
import p108F.C1174A;
import p108F.C1215j;
import p151H0.C1853i;
import p457W.C7326g;
import p457W.C7365z0;
import p457W.InterfaceC7302N;
import p803oi.InterfaceC21237p;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: U.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6530p implements InterfaceC6527m {

    /* JADX INFO: renamed from: a */
    public final C6509L f21950a;

    /* JADX INFO: renamed from: b */
    public final C6525k f21951b;

    /* JADX INFO: renamed from: c */
    public final C6519e f21952c;

    /* JADX INFO: renamed from: d */
    public final C7365z0 f21953d;

    public C6530p(C6509L c6509l, C6525k c6525k, C6519e c6519e, C7365z0 c7365z0) {
        this.f21950a = c6509l;
        this.f21951b = c6525k;
        this.f21952c = c6519e;
        this.f21953d = c7365z0;
    }

    @Override // p418U.InterfaceC6527m
    /* JADX INFO: renamed from: a */
    public final InterfaceC7302N mo8785a() {
        return this.f21953d;
    }

    @Override // p457W.InterfaceC7298L
    /* JADX INFO: renamed from: b */
    public final int mo8788b(Object obj) {
        return this.f21953d.mo9768b(obj);
    }

    @Override // p418U.InterfaceC6527m
    /* JADX INFO: renamed from: c */
    public final C1174A mo8786c() {
        C1174A c1174a = this.f21951b.f21943b;
        return c1174a != null ? c1174a : C1215j.f3648a;
    }

    @Override // p457W.InterfaceC7298L
    /* JADX INFO: renamed from: d */
    public final Object mo8789d(int i10) {
        C7326g c7326gM9806b = this.f21951b.mo8784i().m9806b(i10);
        return c7326gM9806b.f24825c.getType().invoke(Integer.valueOf(i10 - c7326gM9806b.f24823a));
    }

    @Override // p418U.InterfaceC6527m
    /* JADX INFO: renamed from: e */
    public final C6519e mo8787e() {
        return this.f21952c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6530p)) {
            return false;
        }
        return C19981l.m26521c(this.f21951b, ((C6530p) obj).f21951b);
    }

    @Override // p457W.InterfaceC7298L
    /* JADX INFO: renamed from: f */
    public final Object mo8790f(int i10) {
        Object objM9807a = this.f21953d.m9807a(i10);
        return objM9807a == null ? this.f21951b.m9796j(i10) : objM9807a;
    }

    @Override // p457W.InterfaceC7298L
    public final int getItemCount() {
        return this.f21951b.mo8784i().f24968b;
    }

    @Override // p457W.InterfaceC7298L
    /* JADX INFO: renamed from: h */
    public final void mo8791h(int i10, Object obj, InterfaceC25604n interfaceC25604n, final int i11) {
        final int i12;
        final Object obj2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-462424778);
        int i13 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11 | (c25613qMo31819i.mo31797C(obj) ? 32 : 16) | (c25613qMo31819i.mo31809O(this) ? 256 : 128);
        if (c25613qMo31819i.mo31829s(i13 & 1, (i13 & C13449BR.forceLyricsButtonEnabled) != 146)) {
            i12 = i10;
            obj2 = obj;
            C0938x.m1633g(obj2, i12, this.f21950a.f21890r, C1853i.m3073c(-824725566, true, new C6528n(i10, 0, this), c25613qMo31819i), c25613qMo31819i, ((i13 >> 3) & 14) | 3072 | ((i13 << 3) & 112));
        } else {
            i12 = i10;
            obj2 = obj;
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i12, obj2, i11) { // from class: U.o

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f21948b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ Object f21949c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    int i14 = this.f21948b;
                    Object obj5 = this.f21949c;
                    this.f21947a.mo8791h(i14, obj5, (InterfaceC25604n) obj3, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    public final int hashCode() {
        return this.f21951b.hashCode();
    }
}
