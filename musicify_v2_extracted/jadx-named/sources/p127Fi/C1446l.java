package p127Fi;

import dj.C18164c;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1108D;
import p106Ei.InterfaceC1131a0;
import p106Ei.InterfaceC1132b;
import p291Ni.C4012K;
import p476Wi.C7511y;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: Fi.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1446l implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4477a;

    /* JADX INFO: renamed from: b */
    public final Object f4478b;

    public /* synthetic */ C1446l(Object obj, int i10) {
        this.f4477a = i10;
        this.f4478b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f4477a) {
            case 0:
                InterfaceC1441g it = (InterfaceC1441g) obj;
                C19981l.m26525g(it, "it");
                return it.mo2479x((C18164c) this.f4478b);
            case 1:
                C19981l.m26525g((InterfaceC1132b) obj, "it");
                return Boolean.valueOf(C4012K.f13673i.containsKey(C7511y.m9962b((InterfaceC1131a0) this.f4478b)));
            case 2:
                ((ArrayList) this.f4478b).get(((Number) obj).intValue());
                return null;
            default:
                C19981l.m26525g((InterfaceC1108D) obj, "it");
                return (AbstractC23607z) this.f4478b;
        }
    }
}
