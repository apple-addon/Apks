package p291Ni;

import bi.C10056H;
import kotlin.jvm.internal.C19981l;
import p040Bi.AbstractC0422m;
import p106Ei.InterfaceC1132b;
import p476Wi.C7511y;
import p738kj.C19955d;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Ni.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4010I implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public static final C4010I f13664a = new C4010I();

    /* JADX WARN: Code duplicated, block: B:21:0x004c  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        boolean z10;
        InterfaceC1132b interfaceC1132bM26448b;
        String strM9962b;
        InterfaceC1132b it = (InterfaceC1132b) obj;
        C19981l.m26525g(it, "it");
        if (AbstractC0422m.m754A(it)) {
            int i10 = C4020g.f13687l;
            C4012K.b bVar = null;
            if (C4012K.f13669e.contains(it.getName()) && (interfaceC1132bM26448b = C19955d.m26448b(it, C4019f.f13686a)) != null && (strM9962b = C7511y.m9962b(interfaceC1132bM26448b)) != null) {
                if (C4012K.f13666b.contains(strM9962b)) {
                    bVar = C4012K.b.ONE_COLLECTION_PARAMETER;
                } else {
                    bVar = ((C4012K.c) C10056H.m14322q(strM9962b, C4012K.f13668d)) == C4012K.c.NULL ? C4012K.b.OBJECT_PARAMETER_GENERIC : C4012K.b.OBJECT_PARAMETER_NON_GENERIC;
                }
            }
            if (bVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }
}
