package Zb;

import java.util.List;
import kotlin.Unit;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f28271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f28272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f28273d;

    public /* synthetic */ e(p pVar, int i10, List list, int i11) {
        this.f28270a = i11;
        this.f28271b = pVar;
        this.f28272c = i10;
        this.f28273d = list;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f28270a) {
            case 0:
                this.f28271b.invoke(Integer.valueOf(this.f28272c), this.f28273d);
                break;
            default:
                this.f28271b.invoke(Integer.valueOf(this.f28272c), this.f28273d);
                break;
        }
        return Unit.f62964a;
    }
}
