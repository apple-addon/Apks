package p450Vc;

import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C16278l;
import p142Gc.C1641e;
import p142Gc.InterfaceC1637a;
import p245Lc.C3498g;
import p410Tc.AbstractC6442c;

/* JADX INFO: renamed from: Vc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7176d extends AbstractC6442c<C7175c> {
    @Override // p410Tc.AbstractC6442c, p225Kc.InterfaceC3277r
    /* JADX INFO: renamed from: a */
    public final void mo5169a() {
        ((C7175c) this.f21717a).f24437a.f24447a.f24460l.prepareToDraw();
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: b */
    public final void mo5162b() {
        C3498g c3498g;
        C3498g c3498g2;
        C3498g c3498g3;
        C7175c c7175c = (C7175c) this.f21717a;
        c7175c.stop();
        c7175c.f24440d = true;
        C7178f c7178f = c7175c.f24437a.f24447a;
        c7178f.f24451c.clear();
        Bitmap bitmap = c7178f.f24460l;
        if (bitmap != null) {
            c7178f.f24453e.mo5416c(bitmap);
            c7178f.f24460l = null;
        }
        c7178f.f24454f = false;
        C7178f.a aVar = c7178f.f24457i;
        ComponentCallbacks2C16278l componentCallbacks2C16278l = c7178f.f24452d;
        if (aVar != null) {
            componentCallbacks2C16278l.m20112n(aVar);
            c7178f.f24457i = null;
        }
        C7178f.a aVar2 = c7178f.f24459k;
        if (aVar2 != null) {
            componentCallbacks2C16278l.m20112n(aVar2);
            c7178f.f24459k = null;
        }
        C7178f.a aVar3 = c7178f.f24462n;
        if (aVar3 != null) {
            componentCallbacks2C16278l.m20112n(aVar3);
            c7178f.f24462n = null;
        }
        C1641e c1641e = c7178f.f24449a;
        c1641e.f5329l = null;
        byte[] bArr = c1641e.f5326i;
        InterfaceC1637a.a aVar4 = c1641e.f5320c;
        if (bArr != null && (c3498g3 = ((C7174b) aVar4).f24436b) != null) {
            c3498g3.m5429h(bArr);
        }
        int[] iArr = c1641e.f5327j;
        if (iArr != null && (c3498g2 = ((C7174b) aVar4).f24436b) != null) {
            c3498g2.m5429h(iArr);
        }
        Bitmap bitmap2 = c1641e.f5330m;
        if (bitmap2 != null) {
            ((C7174b) aVar4).f24435a.mo5416c(bitmap2);
        }
        c1641e.f5330m = null;
        c1641e.f5321d = null;
        c1641e.f5336s = null;
        byte[] bArr2 = c1641e.f5322e;
        if (bArr2 != null && (c3498g = ((C7174b) aVar4).f24436b) != null) {
            c3498g.m5429h(bArr2);
        }
        c7178f.f24458j = true;
    }

    @Override // p225Kc.InterfaceC3281v
    /* JADX INFO: renamed from: c */
    public final Class<C7175c> mo5163c() {
        return C7175c.class;
    }

    @Override // p225Kc.InterfaceC3281v
    public final int getSize() {
        C7178f c7178f = ((C7175c) this.f21717a).f24437a.f24447a;
        C1641e c1641e = c7178f.f24449a;
        return (c1641e.f5327j.length * 4) + c1641e.f5321d.limit() + c1641e.f5326i.length + c7178f.f24463o;
    }
}
