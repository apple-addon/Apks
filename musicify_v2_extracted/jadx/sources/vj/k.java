package vj;

import java.util.ArrayList;
import p503yi.E;
import p503yi.i0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f77915b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f77914a = i10;
        this.f77915b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f77914a) {
            case 0:
                return (ArrayList) this.f77915b;
            default:
                return i0.a(((E) this.f77915b).g());
        }
    }
}
