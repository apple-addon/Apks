package p410u0;

import Nj.C1699g;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5257a;
import p308oi.a;
import p308oi.p;
import p506z0.C7012z0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j extends C5257a implements p<Float, Continuation<? super Float>, Object> {
    @Override // p308oi.p
    public final Object invoke(Float f10, Continuation<? super Float> continuation) {
        float fFloatValue = f10.floatValue();
        m mVar = (m) this.f62973a;
        float f11 = 0.0f;
        if (!mVar.b()) {
            if (mVar.a() > mVar.f76384g.a()) {
                ((a) mVar.f76379b.getValue()).invoke();
            }
            C1699g.c(mVar.f76378a, null, null, new l(mVar, 0.0f, null), 3);
            C7012z0 c7012z0 = mVar.f76383f;
            if (c7012z0.a() == 0.0f || fFloatValue < 0.0f) {
                fFloatValue = 0.0f;
            }
            c7012z0.o(0.0f);
            f11 = fFloatValue;
        }
        return new Float(f11);
    }
}
