package p238L4;

import java.util.function.Function;
import p025B3.C0229a;

/* JADX INFO: renamed from: L4.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3461c implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        C0229a c0229a = (C0229a) obj;
        int i10 = c0229a.f818f;
        if (i10 == 0 && c0229a.f817e >= 0.8f && c0229a.f819g == 0) {
            C0229a.a aVarM475a = c0229a.m475a();
            aVarM475a.f835e = 1.0f;
            aVarM475a.f836f = c0229a.f818f;
            aVarM475a.f837g = 2;
            return aVarM475a.m477a();
        }
        if (i10 == 1) {
            float f10 = c0229a.f820h;
            if (f10 <= 0.2f && c0229a.f822j == -3.4028235E38f) {
                C0229a.a aVarM475a2 = c0229a.m475a();
                aVarM475a2.f842l = (1.0f - f10) - 0.1f;
                return aVarM475a2.m477a();
            }
        }
        return c0229a;
    }
}
