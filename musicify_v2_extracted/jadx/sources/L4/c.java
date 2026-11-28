package L4;

import java.util.function.Function;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        B3.a aVar = (B3.a) obj;
        int i10 = aVar.f839f;
        if (i10 == 0 && aVar.f838e >= 0.8f && aVar.f840g == 0) {
            B3.a.C0012a c0012aA = aVar.a();
            c0012aA.f855e = 1.0f;
            c0012aA.f856f = aVar.f839f;
            c0012aA.f857g = 2;
            return c0012aA.a();
        }
        if (i10 == 1) {
            float f10 = aVar.f841h;
            if (f10 <= 0.2f && aVar.f843j == -3.4028235E38f) {
                B3.a.C0012a c0012aA2 = aVar.a();
                c0012aA2.l = (1.0f - f10) - 0.1f;
                return c0012aA2.a();
            }
        }
        return aVar;
    }
}
