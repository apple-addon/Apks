package p322pc;

import H0.h;
import H0.i;
import O1.f;
import X2.j;
import X2.s;
import Z2.C2756h;
import android.content.Context;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p135g3.B;
import p302oc.b;
import p308oi.p;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: pc.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5706j implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f68502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f68503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f68504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f68505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f68506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f68507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f68508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h f68509h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f68510j;

    public C5706j(s sVar, boolean z10, Context context, String str, float f10, boolean z11, String str2, h hVar, InterfaceC7000t0 interfaceC7000t0) {
        this.f68502a = sVar;
        this.f68503b = z10;
        this.f68504c = context;
        this.f68505d = str;
        this.f68506e = f10;
        this.f68507f = z11;
        this.f68508g = str2;
        this.f68509h = hVar;
        this.f68510j = interfaceC7000t0;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            float fC = O1.h.c(((O1.h) interfaceC6988n2.y(j.f25516a)).f14399a);
            float f10 = b.f67338g;
            int iA = f.a(fC, f10);
            s.a aVar = s.a.f25535a;
            p135g3.f.a(this.f68502a.d(iA >= 0 ? B.g(B.f(aVar, f10)) : B.g(B.c(aVar))).d(C2756h.f27761a), null, i.c(-261539911, true, new C5705i(this.f68503b, this.f68504c, this.f68505d, this.f68506e, this.f68507f, this.f68508g, this.f68509h, this.f68510j), interfaceC6988n2), interfaceC6988n2, BR.showDescription, 2);
        }
        return Unit.f62964a;
    }
}
