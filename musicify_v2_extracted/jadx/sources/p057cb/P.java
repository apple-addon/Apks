package p057cb;

import H4.b;
import K.U;
import O0.i;
import Q.k;
import Vb.u0;
import W8.d;
import Zb.f;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.v;
import p308oi.a;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class P extends f {
    @Override // Zb.f, Zb.g
    public final void a(i modifier, final int i10, final List<? extends MediaEntity> entities, d gridType, boolean z10, String str, final q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
        l.g(modifier, "modifier");
        l.g(entities, "entities");
        l.g(gridType, "gridType");
        l.g(onClicked, "onClicked");
        l.g(onLongClicked, "onLongClicked");
        interfaceC6988n.P(190187465);
        MediaEntity mediaEntity = (MediaEntity) v.e0(i10, entities);
        if (mediaEntity == null) {
            interfaceC6988n.J();
            return;
        }
        if (l.c(mediaEntity.getType(), Type.SOCIAL_PROFILES.getType())) {
            interfaceC6988n.P(497076861);
            interfaceC6988n.P(-399598894);
            Object objA = interfaceC6988n.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = b.b(interfaceC6988n);
            }
            k kVar = (k) objA;
            interfaceC6988n.J();
            interfaceC6988n.P(-399601420);
            int i12 = (i11 & 112) ^ 48;
            boolean zC = ((((i11 & 29360128) ^ 12582912) > 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i12 > 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
            Object objA2 = interfaceC6988n.A();
            if (zC || objA2 == c0912a) {
                objA2 = new a() { // from class: cb.N
                    @Override // p308oi.a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(objA2);
            }
            a aVar = (a) objA2;
            interfaceC6988n.J();
            interfaceC6988n.P(-399604810);
            boolean zC2 = ((((i11 & 3670016) ^ 1572864) > 1048576 && interfaceC6988n.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i12 > 32 && interfaceC6988n.e(i10)) || (i11 & 48) == 32) | interfaceC6988n.C(entities);
            Object objA3 = interfaceC6988n.A();
            if (zC2 || objA3 == c0912a) {
                objA3 = new a() { // from class: cb.O
                    @Override // p308oi.a
                    public final Object invoke() {
                        onClicked.invoke(Integer.valueOf(i10), entities, ClickEvent.ClickTargetType.shelfItem);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(objA3);
            }
            interfaceC6988n.J();
            i iVarD = U.d(modifier, kVar, null, false, aVar, (a) objA3, BR.topBody);
            String title = mediaEntity.getTitle();
            if (title == null) {
                title = "";
            }
            u0.a(iVarD, title, mediaEntity.getImageUrl(), null, interfaceC6988n, 0);
            interfaceC6988n.J();
        } else {
            interfaceC6988n.P(497636752);
            super.a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC6988n, i11 & 2147483646);
            interfaceC6988n.J();
        }
        interfaceC6988n.J();
    }
}
