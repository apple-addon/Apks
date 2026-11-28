package p493y7;

import D7.n;
import Sb.B5;
import Sb.C2332z5;
import Sb.W5;
import Sb.X5;
import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import p036bc.s;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: y7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6909f implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f84972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2332z5 f84973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f84974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B5.a f84975d;

    public C6909f(n nVar, C2332z5 c2332z5, boolean z10, B5.a aVar) {
        this.f84972a = nVar;
        this.f84973b = c2332z5;
        this.f84974c = z10;
        this.f84975d = aVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            n nVar = this.f84972a;
            String str = nVar.f2713c;
            C2332z5 c2332z5 = this.f84973b;
            s sVar = c2332z5.f20611a;
            boolean z10 = this.f84974c;
            long jA = sVar.a(z10);
            B5.a aVar = this.f84975d;
            X5 x10 = new X5(str, jA, aVar.f19362a, Log.LOG_LEVEL_OFF);
            String str2 = nVar.f2714d;
            W5.e(null, null, this.f84975d, x10, str2 != null ? new X5(str2, c2332z5.f20612b.a(z10), aVar.f19363b, Log.LOG_LEVEL_OFF) : null, null, c2332z5.f20614d.a(z10), nVar.f2718h, interfaceC6988n2, 0, 35);
        }
        return Unit.f62964a;
    }
}
