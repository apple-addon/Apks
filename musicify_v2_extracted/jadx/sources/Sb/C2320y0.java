package Sb;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5436b0;
import p252m1.InterfaceC5440d0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Sb.y0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2320y0 implements InterfaceC5434a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f20566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ U1.F f20567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ U1.q f20568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f20569d;

    /* JADX INFO: renamed from: Sb.y0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<m1.y0.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ U1.F f20570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f20571b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ LinkedHashMap f20572c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(U1.F f10, List list, LinkedHashMap linkedHashMap) {
            super(1);
            this.f20570a = f10;
            this.f20571b = list;
            this.f20572c = linkedHashMap;
        }

        @Override // p308oi.l
        public final Unit invoke(m1.y0.a aVar) {
            LinkedHashMap linkedHashMap = this.f20572c;
            this.f20570a.e(aVar, this.f20571b, linkedHashMap);
            return Unit.f62964a;
        }
    }

    public C2320y0(InterfaceC7000t0 interfaceC7000t0, U1.F f10, U1.q qVar, InterfaceC7000t0 interfaceC7000t1) {
        this.f20566a = interfaceC7000t0;
        this.f20567b = f10;
        this.f20568c = qVar;
        this.f20569d = interfaceC7000t1;
    }

    @Override // p252m1.InterfaceC5434a0
    public final InterfaceC5436b0 h(InterfaceC5440d0 interfaceC5440d0, List<? extends p252m1.Z> list, long j10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f20566a.getValue();
        long jF = this.f20567b.f(j10, interfaceC5440d0.getLayoutDirection(), this.f20568c, list, linkedHashMap);
        this.f20569d.getValue();
        return interfaceC5440d0.G0((int) (jF >> 32), (int) (jF & 4294967295L), p042bi.y.f36259a, new a(this.f20567b, list, linkedHashMap));
    }
}
