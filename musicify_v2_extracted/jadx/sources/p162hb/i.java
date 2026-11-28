package p162hb;

import java.util.ArrayList;
import kotlin.Unit;
import p183ib.b;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f59152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p<b.c, Integer, Unit> f59153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p<b.c, Integer, Unit> f59154c;

    public i(ArrayList arrayList, p pVar, p pVar2) {
        this.f59152a = arrayList;
        this.f59153b = pVar;
        this.f59154c = pVar2;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            j.c(this.f59152a, this.f59153b, this.f59154c, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
