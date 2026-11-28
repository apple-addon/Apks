package com.apple.android.music.player2;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.player2.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3987d0 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f47386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.F f47387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U1.x f47388c;

    /* JADX INFO: renamed from: com.apple.android.music.player2.d0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U1.F f47389a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f47390b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LinkedHashMap f47391c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(U1.F f10, List list, LinkedHashMap linkedHashMap) {
            super(1);
            this.f47389a = f10;
            this.f47390b = list;
            this.f47391c = linkedHashMap;
        }

        @Override // p308oi.l
        public final Unit invoke(m1.y0.a aVar) {
            LinkedHashMap linkedHashMap = this.f47391c;
            this.f47389a.e(aVar, this.f47390b, linkedHashMap);
            return Unit.f62964a;
        }
    }

    public C3987d0(InterfaceC7000t0 interfaceC7000t0, U1.F f10, U1.x xVar) {
        this.f47386a = interfaceC7000t0;
        this.f47387b = f10;
        this.f47388c = xVar;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends p252m1.Z> list, long j10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f47386a.getValue();
        long jF = this.f47387b.f(j10, interfaceC5440d0.getLayoutDirection(), this.f47388c, list, linkedHashMap);
        return interfaceC5440d0.G0((int) (jF >> 32), (int) (jF & 4294967295L), p042bi.y.f36259a, new a(this.f47387b, list, linkedHashMap));
    }
}
