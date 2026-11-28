package Ck;

import Sb.T4;
import Ta.C2376a;
import Ta.EnumC2380e;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: Ck.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1037w implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f2430b;

    public /* synthetic */ C1037w(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f2429a = i10;
        this.f2430b = interfaceC7000t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f2429a) {
            case 0:
                return new U0.c(((U0.c) this.f2430b.getValue()).f21743a);
            case 1:
                this.f2430b.setValue(T4.NONE);
                return Unit.f62964a;
            default:
                return (EnumC2380e) ((C2376a) this.f2430b.getValue()).f21256a;
        }
    }
}
