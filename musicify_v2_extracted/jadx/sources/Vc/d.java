package Vc;

import android.graphics.Bitmap;
import com.bumptech.glide.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d extends Tc.c<c> {
    @Override // Tc.c, Kc.r
    public final void a() {
        ((c) this.f21451a).f24119a.f24129a.l.prepareToDraw();
    }

    @Override // Kc.v
    public final void b() {
        Lc.g gVar;
        Lc.g gVar2;
        Lc.g gVar3;
        c cVar = (c) this.f21451a;
        cVar.stop();
        cVar.f24122d = true;
        f fVar = cVar.f24119a.f24129a;
        fVar.f24133c.clear();
        Bitmap bitmap = fVar.l;
        if (bitmap != null) {
            fVar.f24135e.c(bitmap);
            fVar.l = null;
        }
        fVar.f24136f = false;
        f.a aVar = fVar.f24139i;
        l lVar = fVar.f24134d;
        if (aVar != null) {
            lVar.n(aVar);
            fVar.f24139i = null;
        }
        f.a aVar2 = fVar.f24141k;
        if (aVar2 != null) {
            lVar.n(aVar2);
            fVar.f24141k = null;
        }
        f.a aVar3 = fVar.f24143n;
        if (aVar3 != null) {
            lVar.n(aVar3);
            fVar.f24143n = null;
        }
        Gc.e eVar = fVar.f24131a;
        eVar.l = null;
        byte[] bArr = eVar.f5288i;
        Gc.a.InterfaceC0057a interfaceC0057a = eVar.f5282c;
        if (bArr != null && (gVar3 = ((b) interfaceC0057a).f24118b) != null) {
            gVar3.h(bArr);
        }
        int[] iArr = eVar.f5289j;
        if (iArr != null && (gVar2 = ((b) interfaceC0057a).f24118b) != null) {
            gVar2.h(iArr);
        }
        Bitmap bitmap2 = eVar.f5291m;
        if (bitmap2 != null) {
            ((b) interfaceC0057a).f24117a.c(bitmap2);
        }
        eVar.f5291m = null;
        eVar.f5283d = null;
        eVar.f5297s = null;
        byte[] bArr2 = eVar.f5284e;
        if (bArr2 != null && (gVar = ((b) interfaceC0057a).f24118b) != null) {
            gVar.h(bArr2);
        }
        fVar.f24140j = true;
    }

    @Override // Kc.v
    public final Class<c> c() {
        return c.class;
    }

    @Override // Kc.v
    public final int getSize() {
        f fVar = ((c) this.f21451a).f24119a.f24129a;
        Gc.e eVar = fVar.f24131a;
        return (eVar.f5289j.length * 4) + eVar.f5283d.limit() + eVar.f5288i.length + fVar.f24144o;
    }
}
