package p221k8;

import O1.c;
import O1.j;
import U0.d;
import kotlin.Unit;
import p252m1.A;
import p308oi.l;
import p347qi.a;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K1 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f62044b;

    public /* synthetic */ K1(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f62043a = i10;
        this.f62044b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f62043a) {
            case 0:
                c offset = (c) obj;
                kotlin.jvm.internal.l.g(offset, "$this$offset");
                return new j((((long) a.b(((d) this.f62044b.getValue()).f21748d)) & 4294967295L) | (((long) 0) << 32));
            default:
                this.f62044b.setValue((A) obj);
                return Unit.f62964a;
        }
    }
}
