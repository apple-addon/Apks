package p493y7;

import D7.h;
import D7.n;
import D7.t;
import D7.u;
import Sb.C2332z5;
import kotlin.Unit;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: y7.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6908e implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EnumC6904a f84964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f84965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n f84966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f84967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C2332z5 f84968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f84969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f84970g;

    /* JADX INFO: renamed from: y7.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f84971a;

        static {
            int[] iArr = new int[EnumC6904a.values().length];
            try {
                iArr[EnumC6904a.Playlist.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f84971a = iArr;
        }
    }

    public C6908e(EnumC6904a enumC6904a, h hVar, n nVar, u uVar, C2332z5 c2332z5, boolean z10, boolean z11) {
        this.f84964a = enumC6904a;
        this.f84965b = hVar;
        this.f84966c = nVar;
        this.f84967d = uVar;
        this.f84968e = c2332z5;
        this.f84969f = z10;
        this.f84970g = z11;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int i10 = a.f84971a[this.f84964a.ordinal()];
            n nVar = this.f84966c;
            if (i10 == 1) {
                interfaceC6988n2.P(-1535979106);
                boolean z10 = this.f84965b.f2694d instanceof t.a;
                E.a(nVar.f2715e, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1535724937);
                C6911h.a(null, nVar, this.f84967d, this.f84968e, this.f84969f, this.f84970g, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
