package Wb;

import kotlin.Unit;
import p446w0.C6384c4;
import p446w0.C6464o0;
import p446w0.Z1;
import p446w0.n6;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class v implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24954a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f24955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f24958e;

    public /* synthetic */ v(A a10, C2668b c2668b, kotlin.jvm.internal.B b10, kotlin.jvm.internal.C c10) {
        this.f24955b = a10;
        this.f24956c = c2668b;
        this.f24957d = b10;
        this.f24958e = c10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24954a) {
            case 0:
                p173i1.x xVar = (p173i1.x) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                long jM = Oc.c.m(xVar, true);
                C.Companion.getClass();
                C cA = C.a.a(fFloatValue);
                if (cA != null && ((A) this.f24955b).a(cA) > 0) {
                    if (((float) Math.atan2(Math.abs(Float.intBitsToFloat((int) (jM & 4294967295L))), Math.abs(Float.intBitsToFloat((int) (jM >> 32))))) < ((float) Math.toRadians(((C2668b) this.f24956c).f24868g))) {
                        ((kotlin.jvm.internal.B) this.f24957d).f62965a = true;
                        ((kotlin.jvm.internal.C) this.f24958e).f62966a = fFloatValue;
                        xVar.a();
                    }
                }
                break;
            default:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(3073);
                Z1.b((C6464o0) this.f24955b, (C6384c4) this.f24956c, (n6) this.f24957d, (H0.h) this.f24958e, (InterfaceC6988n) obj, iM);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ v(C6464o0 c6464o0, C6384c4 c6384c4, n6 n6Var, H0.h hVar, int i10) {
        this.f24955b = c6464o0;
        this.f24956c = c6384c4;
        this.f24957d = n6Var;
        this.f24958e = hVar;
    }
}
