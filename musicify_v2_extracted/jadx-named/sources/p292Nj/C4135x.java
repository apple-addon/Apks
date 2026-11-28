package p292Nj;

import android.widget.RemoteViews;
import bi.C10076o;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0761p;
import p131G1.C1483c;
import p234L0.InterfaceC3430w;
import p295O1.C4302p;
import p438V0.C6989e0;
import p438V0.C7017y;
import p520Z2.C8071L;
import p625ei.InterfaceC18310e;
import p803oi.InterfaceC21237p;
import p985z1.C25650H;
import p985z1.C25651I;
import p985z1.C25654L;

/* JADX INFO: renamed from: Nj.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C4135x implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f13839a;

    public /* synthetic */ C4135x(int i10) {
        this.f13839a = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f13839a) {
            case 0:
                return Boolean.valueOf(((Boolean) obj).booleanValue() || (((InterfaceC18310e.a) obj2) instanceof InterfaceC4133w));
            case 1:
                ((C8071L) obj).f28052f = (RemoteViews) obj2;
                return Unit.f64582a;
            case 2:
                ((Integer) obj).intValue();
                MediaEntity mediaEntity = (MediaEntity) obj2;
                int i10 = LibraryComposeContentFragment.f45610U;
                C19981l.m26525g(mediaEntity, "mediaEntity");
                return "library-pin_item-key-type:" + mediaEntity.getContentType() + "-pid:" + mediaEntity.getPersistentId();
            default:
                InterfaceC3430w interfaceC3430w = (InterfaceC3430w) obj;
                C25654L c25654l = (C25654L) obj2;
                C7017y c7017y = new C7017y(c25654l.f88198a.mo4889a());
                C25651I c25651i = C25650H.f88179r;
                Object objM31963a = C25650H.m31963a(c7017y, c25651i, interfaceC3430w);
                C4302p c4302p = new C4302p(c25654l.f88199b);
                C25651I c25651i2 = C25650H.f88185x;
                Object objM31963a2 = C25650H.m31963a(c4302p, c25651i2, interfaceC3430w);
                C0761p c0761p = C0761p.f2514b;
                Object objM31963a3 = C25650H.m31963a(c25654l.f88200c, C25650H.f88175n, interfaceC3430w);
                Object objM31963a4 = C25650H.m31963a(c25654l.f88201d, C25650H.f88183v, interfaceC3430w);
                Object objM31963a5 = C25650H.m31963a(c25654l.f88202e, C25650H.f88184w, interfaceC3430w);
                Object objM31963a6 = C25650H.m31963a(new C4302p(c25654l.f88205h), c25651i2, interfaceC3430w);
                Object objM31963a7 = C25650H.m31963a(c25654l.f88206i, C25650H.f88176o, interfaceC3430w);
                Object objM31963a8 = C25650H.m31963a(c25654l.f88207j, C25650H.f88173l, interfaceC3430w);
                C1483c c1483c = C1483c.f4557c;
                Object objM31963a9 = C25650H.m31963a(c25654l.f88208k, C25650H.f88156A, interfaceC3430w);
                Object objM31963a10 = C25650H.m31963a(new C7017y(c25654l.f88209l), c25651i, interfaceC3430w);
                Object objM31963a11 = C25650H.m31963a(c25654l.f88210m, C25650H.f88172k, interfaceC3430w);
                C6989e0 c6989e0 = C6989e0.f23546d;
                return C10076o.m14386p(objM31963a, objM31963a2, objM31963a3, objM31963a4, objM31963a5, -1, c25654l.f88204g, objM31963a6, objM31963a7, objM31963a8, objM31963a9, objM31963a10, objM31963a11, C25650H.m31963a(c25654l.f88211n, C25650H.f88178q, interfaceC3430w));
        }
    }
}
