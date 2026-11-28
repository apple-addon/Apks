package p920w0;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p335Q.C4702d;
import p335Q.C4703e;
import p335Q.InterfaceC4708j;
import p355Qj.InterfaceC4866h;

/* JADX INFO: renamed from: w0.U1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24005U1<T> implements InterfaceC4866h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ArrayList f80420a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23998T1 f80421b;

    public C24005U1(ArrayList arrayList, C23998T1 c23998t1) {
        this.f80420a = arrayList;
        this.f80421b = c23998t1;
    }

    @Override // p355Qj.InterfaceC4866h
    public final Object emit(Object obj, Continuation continuation) {
        InterfaceC4708j interfaceC4708j = (InterfaceC4708j) obj;
        boolean z10 = interfaceC4708j instanceof C4702d;
        ArrayList arrayList = this.f80420a;
        if (z10) {
            arrayList.add(interfaceC4708j);
        } else if (interfaceC4708j instanceof C4703e) {
            arrayList.remove(((C4703e) interfaceC4708j).f15757a);
        }
        boolean z11 = !arrayList.isEmpty();
        C23998T1 c23998t1 = this.f80421b;
        if (z11 != c23998t1.f80374X) {
            c23998t1.f80374X = z11;
            c23998t1.m30329v2();
        }
        return Unit.f64582a;
    }
}
