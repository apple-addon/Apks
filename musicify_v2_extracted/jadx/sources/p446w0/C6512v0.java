package p446w0;

import H0.h;
import V0.C2558y;
import V0.i0;
import com.apple.android.music.R;
import kotlin.Unit;
import p025b1.d;
import p025b1.e;
import p025b1.l;
import p308oi.p;
import p466x0.C6725b0;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6512v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f79863a = new h(984817901, a.f79864a, false);

    /* JADX INFO: renamed from: w0.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f79864a = new a();

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
                d dVarB = C6725b0.f82586a;
                if (dVarB == null) {
                    d.a aVar = new d.a("Filled.Close", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                    int i10 = l.f34960a;
                    i0 i0Var = new i0(C2558y.f23304b);
                    e eVar = new e();
                    eVar.f(19.0f, 6.41f);
                    eVar.d(17.59f, 5.0f);
                    eVar.d(12.0f, 10.59f);
                    eVar.d(6.41f, 5.0f);
                    eVar.d(5.0f, 6.41f);
                    eVar.d(10.59f, 12.0f);
                    eVar.d(5.0f, 17.59f);
                    eVar.d(6.41f, 19.0f);
                    eVar.d(12.0f, 13.41f);
                    eVar.d(17.59f, 19.0f);
                    eVar.d(19.0f, 17.59f);
                    eVar.d(13.41f, 12.0f);
                    eVar.a();
                    d.a.a(aVar, eVar.f34852a, i0Var);
                    dVarB = aVar.b();
                    C6725b0.f82586a = dVarB;
                }
                R1.c(dVarB, B3.h.l(interfaceC6988n2, R.string.m3c_snackbar_dismiss), null, 0L, interfaceC6988n2, 0, 12);
            } else {
                interfaceC6988n2.I();
            }
            return Unit.f62964a;
        }
    }
}
