package com.apple.android.music.player2;

import bi.C10086y;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p420U1.C6552F;
import p420U1.C6579x;
import p757m1.AbstractC20556y0;
import p757m1.InterfaceC20506Z;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20510b0;
import p757m1.InterfaceC20514d0;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.player2.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13946T implements InterfaceC20508a0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0 f48574a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6552F f48575b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C6579x f48576c;

    /* JADX INFO: renamed from: com.apple.android.music.player2.T$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC20556y0.a, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C6552F f48577a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f48578b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ LinkedHashMap f48579c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6552F c6552f, List list, LinkedHashMap linkedHashMap) {
            super(1);
            this.f48577a = c6552f;
            this.f48578b = list;
            this.f48579c = linkedHashMap;
        }

        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC20556y0.a aVar) {
            LinkedHashMap linkedHashMap = this.f48579c;
            this.f48577a.m8845e(aVar, this.f48578b, linkedHashMap);
            return Unit.f64582a;
        }
    }

    public C13946T(InterfaceC25623t0 interfaceC25623t0, C6552F c6552f, C6579x c6579x) {
        this.f48574a = interfaceC25623t0;
        this.f48575b = c6552f;
        this.f48576c = c6579x;
    }

    @Override // p757m1.InterfaceC20508a0
    /* JADX INFO: renamed from: h */
    public final InterfaceC20510b0 mo2983h(InterfaceC20514d0 interfaceC20514d0, List<? extends InterfaceC20506Z> list, long j10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f48574a.getValue();
        long jM8846f = this.f48575b.m8846f(j10, interfaceC20514d0.getLayoutDirection(), this.f48576c, list, linkedHashMap);
        return interfaceC20514d0.mo9770G0((int) (jM8846f >> 32), (int) (jM8846f & 4294967295L), C10086y.f36820a, new a(this.f48575b, list, linkedHashMap));
    }
}
