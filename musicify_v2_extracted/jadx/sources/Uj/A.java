package Uj;

import Nj.M0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p057cb.C3153b0;
import p446w0.C6472p1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class A implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22903a;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22903a) {
            case 0:
                ei.e.a aVar = (ei.e.a) obj2;
                if (!(aVar instanceof M0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int iIntValue = num != null ? num.intValue() : 1;
                return iIntValue == 0 ? aVar : Integer.valueOf(iIntValue + 1);
            case 1:
                ((Integer) obj2).getClass();
                C3153b0.e((InterfaceC6988n) obj, com.apple.android.music.library3.librarypin.o.m(1));
                return Unit.f62964a;
            case 2:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayListO0 = p042bi.v.O0(list);
                arrayListO0.addAll(list2);
                return arrayListO0;
            default:
                C6472p1 c6472p1 = (C6472p1) obj2;
                Long lD = c6472p1.d();
                Long lC = c6472p1.c();
                Long lValueOf = Long.valueOf(c6472p1.b());
                p425ui.f fVar = c6472p1.f79581a;
                return p042bi.o.t(lD, lC, lValueOf, Integer.valueOf(fVar.f76976a), Integer.valueOf(fVar.f76977b), Integer.valueOf(c6472p1.a()));
        }
    }

    public /* synthetic */ A(int i10, byte b10) {
        this.f22903a = i10;
    }
}
