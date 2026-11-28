package p581cb;

import bi.C10083v;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.playback.C13449BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p155H4.C1894b;
import p212K.C2980U;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p449Vb.C7162u0;
import p466W8.EnumC7427d;
import p529Zb.C8259f;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: cb.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10197P extends C8259f {
    @Override // p529Zb.C8259f, p529Zb.InterfaceC8260g
    /* JADX INFO: renamed from: a */
    public final void mo6746a(InterfaceC4280i modifier, final int i10, final List<? extends MediaEntity> entities, EnumC7427d gridType, boolean z10, String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridType, "gridType");
        C19981l.m26525g(onClicked, "onClicked");
        C19981l.m26525g(onLongClicked, "onLongClicked");
        interfaceC25604n.mo31810P(190187465);
        MediaEntity mediaEntity = (MediaEntity) C10083v.m14449e0(i10, entities);
        if (mediaEntity == null) {
            interfaceC25604n.mo31804J();
            return;
        }
        if (C19981l.m26521c(mediaEntity.getType(), Type.SOCIAL_PROFILES.getType())) {
            interfaceC25604n.mo31810P(497076861);
            interfaceC25604n.mo31810P(-399598894);
            Object objMo31795A = interfaceC25604n.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C1894b.m3197b(interfaceC25604n);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(-399601420);
            int i12 = (i11 & 112) ^ 48;
            boolean zMo31797C = ((((i11 & 29360128) ^ 12582912) > 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i12 > 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
            Object objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21222a() { // from class: cb.N
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(-399604810);
            boolean zMo31797C2 = ((((i11 & 3670016) ^ 1572864) > 1048576 && interfaceC25604n.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 > 32 && interfaceC25604n.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities);
            Object objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31797C2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21222a() { // from class: cb.O
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        onClicked.invoke(Integer.valueOf(i10), entities, ClickEvent.ClickTargetType.shelfItem);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A3);
            }
            interfaceC25604n.mo31804J();
            InterfaceC4280i interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) objMo31795A3, C13449BR.topBody);
            String title = mediaEntity.getTitle();
            if (title == null) {
                title = "";
            }
            C7162u0.m9641a(interfaceC4280iM4802d, title, mediaEntity.getImageUrl(), null, interfaceC25604n, 0);
            interfaceC25604n.mo31804J();
        } else {
            interfaceC25604n.mo31810P(497636752);
            super.mo6746a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC25604n, i11 & 2147483646);
            interfaceC25604n.mo31804J();
        }
        interfaceC25604n.mo31804J();
    }
}
