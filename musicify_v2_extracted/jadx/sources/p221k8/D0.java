package p221k8;

import N8.q;
import O0.i;
import Rb.n;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.c;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Set;
import kotlin.Unit;
import p200j8.A;
import p308oi.l;
import p308oi.p;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class D0 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity[] f61937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Set<A> f61938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ l<A, Unit> f61939c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ q f61940d;

        public a(q qVar, Set set, l lVar, MediaEntity[] mediaEntityArr) {
            this.f61937a = mediaEntityArr;
            this.f61938b = set;
            this.f61939c = lVar;
            this.f61940d = qVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                MediaEntity[] mediaEntityArr = this.f61937a;
                if (mediaEntityArr != null) {
                    for (MediaEntity mediaEntity : mediaEntityArr) {
                        String title = mediaEntity.getTitle();
                        interfaceC6988n2.P(1842896250);
                        if (title != null) {
                            final String id2 = mediaEntity.getId();
                            interfaceC6988n2.P(-537572669);
                            if (id2 != null) {
                                final A a10 = new A(id2, title);
                                boolean zContains = this.f61938b.contains(a10);
                                interfaceC6988n2.P(1355919344);
                                final l<A, Unit> lVar = this.f61939c;
                                boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.O(a10);
                                final q qVar = this.f61940d;
                                boolean zC = zO | interfaceC6988n2.C(qVar) | interfaceC6988n2.O(id2);
                                Object objA = interfaceC6988n2.A();
                                if (zC || objA == InterfaceC6988n.a.f86081a) {
                                    objA = new p308oi.a() { // from class: k8.C0
                                        @Override // p308oi.a
                                        public final Object invoke() {
                                            lVar.invoke(a10);
                                            c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.TOGGLE, "GenrePicker_".concat(id2), null, null, null, null, null, null, 1008);
                                            return Unit.f62964a;
                                        }
                                    };
                                    interfaceC6988n2.t(objA);
                                }
                                interfaceC6988n2.J();
                                C5230u0.a(title, zContains, (p308oi.a) objA, null, interfaceC6988n2, 0, 8);
                            }
                            interfaceC6988n2.J();
                        }
                        interfaceC6988n2.J();
                    }
                }
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final Set<A> selectedOptions, final l<? super A, Unit> onSelect, final MediaEntity[] mediaEntityArr, InterfaceC6988n interfaceC6988n, final int i10) {
        kotlin.jvm.internal.l.g(selectedOptions, "selectedOptions");
        kotlin.jvm.internal.l.g(onSelect, "onSelect");
        C6994q c6994qI = interfaceC6988n.i(1775963102);
        if ((((c6994qI.C(selectedOptions) ? 4 : 2) | i10 | (c6994qI.C(mediaEntityArr) ? 256 : 128)) & BR.forceLyricsButtonEnabled) == 146 && c6994qI.j()) {
            c6994qI.I();
        } else {
            C5239x0.a(ExtensionsKt.b(i.a.f14365a, "concert_hub_genre_bottom_sheet_body", c6994qI), H0.i.c(-2102931080, true, new a((q) c6994qI.y(n.f17014i), selectedOptions, onSelect, mediaEntityArr), c6994qI), c6994qI, 48);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(selectedOptions, onSelect, mediaEntityArr, i10) { // from class: k8.B0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ Set f61904a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ l f61905b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ MediaEntity[] f61906c;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(49);
                    l lVar = this.f61905b;
                    MediaEntity[] mediaEntityArr2 = this.f61906c;
                    D0.a(this.f61904a, lVar, mediaEntityArr2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
