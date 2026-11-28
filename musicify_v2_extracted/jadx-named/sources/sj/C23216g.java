package sj;

import java.util.ArrayList;
import p803oi.InterfaceC21222a;
import p980yi.C25467e0;

/* JADX INFO: renamed from: sj.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23216g implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f77452a;

    /* JADX INFO: renamed from: b */
    public final Object f77453b;

    public /* synthetic */ C23216g(Object obj, int i10) {
        this.f77452a = i10;
        this.f77453b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f77452a) {
            case 0:
                return (ArrayList) this.f77453b;
            default:
                C25467e0 c25467e0 = (C25467e0) this.f77453b;
                return c25467e0.m31604g(c25467e0.f87629a);
        }
    }
}
