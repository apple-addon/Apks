package Sb;

import Z2.C2746c;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amsuikit.pageview.PageEventMetricsHandlerKt;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import java.util.List;
import kotlin.Unit;
import p020ai.InterfaceC2826f;
import p252m1.InterfaceC5453k;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class T2 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19820a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f19822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f19824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f19825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f19826g;

    public /* synthetic */ T2(R2 r10, int i10, InterfaceC5453k interfaceC5453k, O0.i iVar, p308oi.a aVar, int i11) {
        this.f19823d = r10;
        this.f19821b = i10;
        this.f19824e = interfaceC5453k;
        this.f19825f = iVar;
        this.f19826g = aVar;
        this.f19822c = i11;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19820a) {
            case 0:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(this.f19822c | 1);
                R2 r10 = (R2) this.f19823d;
                InterfaceC5453k interfaceC5453k = (InterfaceC5453k) this.f19824e;
                O0.i iVar = (O0.i) this.f19825f;
                p308oi.a aVar = (p308oi.a) this.f19826g;
                V2.a(r10, this.f19821b, interfaceC5453k, iVar, aVar, (InterfaceC6988n) obj, iM);
                return Unit.f62964a;
            case 1:
                InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj;
                int iIntValue = ((Integer) obj2).intValue();
                return PageEventMetricsHandlerKt.PageEventMetricsHandler$lambda$1((PageViewState) this.f19823d, (InterfaceC7000t0) this.f19824e, (AMSAnyMap) this.f19825f, (p308oi.l) this.f19826g, this.f19821b, this.f19822c, interfaceC6988n, iIntValue);
            default:
                ((Integer) obj2).getClass();
                int iM2 = com.apple.android.music.library3.librarypin.o.m(1);
                List list = (List) this.f19823d;
                C2746c c2746c = (C2746c) this.f19825f;
                p242la.K k10 = (p242la.K) this.f19826g;
                p242la.f2.f(list, this.f19821b, this.f19822c, (String) this.f19824e, c2746c, k10, (InterfaceC6988n) obj, iM2);
                return Unit.f62964a;
        }
    }

    public /* synthetic */ T2(PageViewState pageViewState, InterfaceC7000t0 interfaceC7000t0, AMSAnyMap aMSAnyMap, p308oi.l lVar, int i10, int i11) {
        this.f19823d = pageViewState;
        this.f19824e = interfaceC7000t0;
        this.f19825f = aMSAnyMap;
        this.f19826g = lVar;
        this.f19821b = i10;
        this.f19822c = i11;
    }

    public /* synthetic */ T2(List list, int i10, int i11, String str, C2746c c2746c, p242la.K k10, int i12) {
        this.f19823d = list;
        this.f19821b = i10;
        this.f19822c = i11;
        this.f19824e = str;
        this.f19825f = c2746c;
        this.f19826g = k10;
    }
}
