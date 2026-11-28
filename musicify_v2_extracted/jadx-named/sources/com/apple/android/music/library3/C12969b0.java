package com.apple.android.music.library3;

import java.lang.reflect.Type;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p231Ki.C3361f;
import p477X.C7544g;
import p803oi.InterfaceC21222a;
import p980yi.C25467e0;
import sj.C23219j;

/* JADX INFO: renamed from: com.apple.android.music.library3.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12969b0 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45797a;

    /* JADX INFO: renamed from: b */
    public final Object f45798b;

    public /* synthetic */ C12969b0(Object obj, int i10) {
        this.f45797a = i10;
        this.f45798b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f45797a) {
            case 0:
                ((C7544g) this.f45798b).invoke();
                return Unit.f64582a;
            case 1:
                C23219j.a aVar = (C23219j.a) this.f45798b;
                return aVar.f77476g.mo30241g(aVar.f77479j);
            default:
                Type typeMo26532b = ((C25467e0) this.f45798b).mo26532b();
                C19981l.m26522d(typeMo26532b);
                return C3361f.m5237c(typeMo26532b);
        }
    }
}
