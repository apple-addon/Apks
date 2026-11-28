package com.apple.android.music.library3;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3707q0 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f44755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.F f44756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U1.q f44757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f44758d;

    /* JADX INFO: renamed from: com.apple.android.music.library3.q0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U1.F f44759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f44760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LinkedHashMap f44761c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(U1.F f10, List list, LinkedHashMap linkedHashMap) {
            super(1);
            this.f44759a = f10;
            this.f44760b = list;
            this.f44761c = linkedHashMap;
        }

        @Override // p308oi.l
        public final Unit invoke(m1.y0.a aVar) {
            LinkedHashMap linkedHashMap = this.f44761c;
            this.f44759a.e(aVar, this.f44760b, linkedHashMap);
            return Unit.f62964a;
        }
    }

    public C3707q0(InterfaceC7000t0 interfaceC7000t0, U1.F f10, U1.q qVar, InterfaceC7000t0 interfaceC7000t1) {
        this.f44755a = interfaceC7000t0;
        this.f44756b = f10;
        this.f44757c = qVar;
        this.f44758d = interfaceC7000t1;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends p252m1.Z> list, long j10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f44755a.getValue();
        long jF = this.f44756b.f(j10, interfaceC5440d0.getLayoutDirection(), this.f44757c, list, linkedHashMap);
        this.f44758d.getValue();
        return interfaceC5440d0.G0((int) (jF >> 32), (int) (jF & 4294967295L), p042bi.y.f36259a, new a(this.f44756b, list, linkedHashMap));
    }
}
