package p920w0;

import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p151H0.C1852h;
import p368Rb.C5068n;
import p568bc.C9916a;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.Y1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24033Y1 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f80579a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f80580b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f80581c;

    public /* synthetic */ C24033Y1(Object obj, int i10, Object obj2) {
        this.f80579a = i10;
        this.f80580b = obj;
        this.f80581c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f80579a) {
            case 0:
                InterfaceC25604n interfaceC25604n = (InterfaceC25604n) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (interfaceC25604n.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                    C23995S5.m30324a(((C24156n6) this.f80580b).f81262j, (C1852h) this.f80581c, interfaceC25604n, 0);
                } else {
                    interfaceC25604n.mo31803I();
                }
                break;
            default:
                InterfaceC25604n interfaceC25604n2 = (InterfaceC25604n) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                    interfaceC25604n2.mo31803I();
                } else {
                    C23984R1.m30321b(C23398c.m29691a(R.drawable.ic_nowplaying_drag_handle, interfaceC25604n2, 6), ((Context) this.f80580b).getString(R.string.ax_drag_instructions_with_title, ((MediaEntity) this.f80581c).getTitle()), null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36166F, interfaceC25604n2, 8, 4);
                }
                break;
        }
        return Unit.f64582a;
    }
}
