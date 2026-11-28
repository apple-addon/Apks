package androidx.navigation.fragment;

import N8.q;
import Nj.C1699g;
import Nj.G;
import O4.C1808s;
import O4.C1812w;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.concerts.l;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.player2.C4004v;
import com.apple.android.music.player2.FullScreenVideoViewModel;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Objects;
import kotlin.Unit;
import p308oi.s;
import p446w0.C6461n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f32435d;

    public /* synthetic */ f(C1808s c1808s, C1812w.a aVar, FragmentNavigator fragmentNavigator, ComponentCallbacksC2867o componentCallbacksC2867o) {
        this.f32432a = 0;
        this.f32433b = aVar;
        this.f32434c = fragmentNavigator;
        this.f32435d = componentCallbacksC2867o;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f32432a) {
            case 0:
                C1812w.a aVar = (C1812w.a) this.f32433b;
                for (C1808s c1808s : (Iterable) aVar.f14703f.f16135a.getValue()) {
                    ((FragmentNavigator) this.f32434c).getClass();
                    if (FragmentNavigator.n()) {
                        Objects.toString(c1808s);
                        Objects.toString((ComponentCallbacksC2867o) this.f32435d);
                    }
                    aVar.b(c1808s);
                }
                return Unit.f62964a;
            case 1:
                C6461n4 c6461n4 = (C6461n4) this.f32434c;
                return C1699g.c((G) this.f32433b, null, null, new C4004v.c(c6461n4, null), 3).G(new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.d(c6461n4, 2, (FullScreenVideoViewModel) this.f32435d));
            default:
                l.c cVar = (l.c) ((l) this.f32434c);
                String title = cVar.f42880a;
                if (title == null) {
                    title = cVar.f42884e.getTitle();
                }
                String title2 = cVar.f42885f.getTitle();
                LocalDateTime localDateTime = cVar.f42882c;
                ZoneId zoneId = cVar.f42883d;
                ((s) this.f32433b).k(title, cVar.f42881b, localDateTime, zoneId, title2);
                com.apple.android.music.metrics.c.h((q) this.f32435d, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "ConcertDate", null, null, null, null, null, null, 1008);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ f(Object obj, Object obj2, Object obj3, int i10) {
        this.f32432a = i10;
        this.f32433b = obj;
        this.f32434c = obj2;
        this.f32435d = obj3;
    }
}
