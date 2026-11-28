package p221k8;

import kotlin.Unit;
import p200j8.C;
import p308oi.a;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: k8.j0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5198j0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f62390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f62391c;

    public /* synthetic */ C5198j0(Object obj, int i10, Object obj2) {
        this.f62389a = i10;
        this.f62390b = obj;
        this.f62391c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f62389a) {
            case 0:
                ((InterfaceC7000t0) this.f62390b).setValue(Boolean.FALSE);
                ((a) this.f62391c).invoke();
                break;
            default:
                ((l) this.f62390b).invoke((C) this.f62391c);
                break;
        }
        return Unit.f62964a;
    }
}
