package p446w0;

import H0.h;
import O0.i;
import Q.k;
import S.C2062f1;
import S.T0;
import V0.f0;
import V0.i0;
import com.apple.android.music.R;
import kotlin.Unit;
import p024b0.r;
import p213k0.d;
import p213k0.e;
import p308oi.p;
import p466x0.G0;
import p506z0.InterfaceC6988n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T3 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i.a f78612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6510u5 f78613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f78614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f78615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f78616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ J5.b f78617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f78618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ T0 f78619h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X f78620j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p024b0.T0 f78621k;
    public final /* synthetic */ int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ char f78622x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ f0 f78623y;

    public T3(i.a aVar, C6510u5 c6510u5, e eVar, boolean z10, k kVar, J5.b bVar, h hVar, T0 t9, X x10, p024b0.T0 t10, int i10, char c10, f0 f0Var) {
        this.f78612a = aVar;
        this.f78613b = c6510u5;
        this.f78614c = eVar;
        this.f78615d = z10;
        this.f78616e = kVar;
        this.f78617f = bVar;
        this.f78618g = hVar;
        this.f78619h = t9;
        this.f78620j = x10;
        this.f78621k = t10;
        this.l = i10;
        this.f78622x = c10;
        this.f78623y = f0Var;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            B3.h.l(interfaceC6988n2, R.string.default_error_message);
            float f10 = G0.f82511a;
            B5 b10 = B5.f78004a;
            i iVarA = C2062f1.a(this.f78612a, B5.f78006c, B5.f78005b);
            C6510u5 c6510u5 = this.f78613b;
            i0 i0Var = new i0(c6510u5.f79844i);
            d.c cVar = d.c.f61747b;
            f0 f0Var = this.f78623y;
            boolean z10 = this.f78615d;
            k kVar = this.f78616e;
            h hVarC = H0.i.c(-43781811, true, new S3(z10, kVar, c6510u5, f0Var, 0), interfaceC6988n2);
            e eVar = this.f78614c;
            r.a(eVar, iVarA, this.f78615d, this.f78620j, this.f78621k, this.f78616e, i0Var, new A5(eVar, cVar, this.f78617f, this.f78618g, z10, kVar, this.f78619h, c6510u5, hVarC), this.l, this.f78622x, interfaceC6988n2, 0);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
