package androidx.navigation.fragment;

import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11937d;
import com.apple.android.music.concerts.InterfaceC12265l;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.player2.C13995v;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Objects;
import kotlin.Unit;
import p282N8.InterfaceC3945q;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p298O4.C4386s;
import p298O4.C4390w;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21240s;
import p920w0.C24154n4;

/* JADX INFO: renamed from: androidx.navigation.fragment.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9274f implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f32925a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f32926b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f32927c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f32928d;

    public /* synthetic */ C9274f(C4386s c4386s, C4390w.a aVar, FragmentNavigator fragmentNavigator, ComponentCallbacksC9028o componentCallbacksC9028o) {
        this.f32925a = 0;
        this.f32926b = aVar;
        this.f32927c = fragmentNavigator;
        this.f32928d = componentCallbacksC9028o;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f32925a) {
            case 0:
                C4390w.a aVar = (C4390w.a) this.f32926b;
                for (C4386s c4386s : (Iterable) aVar.f14891f.f16334a.getValue()) {
                    ((FragmentNavigator) this.f32927c).getClass();
                    if (FragmentNavigator.m13108n()) {
                        Objects.toString(c4386s);
                        Objects.toString((ComponentCallbacksC9028o) this.f32928d);
                    }
                    aVar.mo6700b(c4386s);
                }
                return Unit.f64582a;
            case 1:
                C24154n4 c24154n4 = (C24154n4) this.f32927c;
                return C4101g.m6221c((InterfaceC4052G) this.f32926b, null, null, new C13995v.c(c24154n4, null), 3).mo6129G(new C11937d(c24154n4, 2, (FullScreenVideoViewModel) this.f32928d));
            default:
                InterfaceC12265l.c cVar = (InterfaceC12265l.c) ((InterfaceC12265l) this.f32927c);
                String title = cVar.f44087a;
                if (title == null) {
                    title = cVar.f44091e.getTitle();
                }
                String title2 = cVar.f44092f.getTitle();
                LocalDateTime localDateTime = cVar.f44089c;
                ZoneId zoneId = cVar.f44090d;
                ((InterfaceC21240s) this.f32926b).mo3070k(title, cVar.f44088b, localDateTime, zoneId, title2);
                C13332c.m16937h((InterfaceC3945q) this.f32928d, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "ConcertDate", null, null, null, null, null, null, 1008);
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C9274f(Object obj, Object obj2, Object obj3, int i10) {
        this.f32925a = i10;
        this.f32926b = obj;
        this.f32927c = obj2;
        this.f32928d = obj3;
    }
}
