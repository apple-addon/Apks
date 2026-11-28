package com.apple.android.music.library3;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.library3.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3683e0 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f44590a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.F f44591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U1.q f44592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f44593d;

    /* JADX INFO: renamed from: com.apple.android.music.library3.e0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U1.F f44594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f44595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LinkedHashMap f44596c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(U1.F f10, List list, LinkedHashMap linkedHashMap) {
            super(1);
            this.f44594a = f10;
            this.f44595b = list;
            this.f44596c = linkedHashMap;
        }

        @Override // p308oi.l
        public final Unit invoke(m1.y0.a aVar) {
            LinkedHashMap linkedHashMap = this.f44596c;
            this.f44594a.e(aVar, this.f44595b, linkedHashMap);
            return Unit.f62964a;
        }
    }

    public C3683e0(InterfaceC7000t0 interfaceC7000t0, U1.F f10, U1.q qVar, InterfaceC7000t0 interfaceC7000t1) {
        this.f44590a = interfaceC7000t0;
        this.f44591b = f10;
        this.f44592c = qVar;
        this.f44593d = interfaceC7000t1;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends p252m1.Z> list, long j10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f44590a.getValue();
        long jF = this.f44591b.f(j10, interfaceC5440d0.getLayoutDirection(), this.f44592c, list, linkedHashMap);
        this.f44593d.getValue();
        return interfaceC5440d0.G0((int) (jF >> 32), (int) (jF & 4294967295L), p042bi.y.f36259a, new a(this.f44591b, list, linkedHashMap));
    }
}
