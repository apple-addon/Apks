package p446w0;

import Q.d;
import Q.e;
import Q.j;
import Qj.InterfaceC1833h;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U1<T> implements InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f78637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T1 f78638b;

    public U1(ArrayList arrayList, T1 t9) {
        this.f78637a = arrayList;
        this.f78638b = t9;
    }

    @Override // Qj.InterfaceC1833h
    public final Object emit(Object obj, Continuation continuation) {
        j jVar = (j) obj;
        boolean z10 = jVar instanceof d;
        ArrayList arrayList = this.f78637a;
        if (z10) {
            arrayList.add(jVar);
        } else if (jVar instanceof e) {
            arrayList.remove(((e) jVar).f15563a);
        }
        boolean z11 = !arrayList.isEmpty();
        T1 t9 = this.f78638b;
        if (z11 != t9.f78592X) {
            t9.f78592X = z11;
            t9.v2();
        }
        return Unit.f62964a;
    }
}
