package p558b0;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19964F;
import p089E1.C0952L;
import p089E1.C0963X;
import p089E1.C0977l;
import p424U5.C6637V;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: b0.r1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9715r1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0977l f35190a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6637V f35191b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19964F f35192c;

    public /* synthetic */ C9715r1(C0977l c0977l, C6637V c6637v, C19964F c19964f) {
        this.f35190a = c0977l;
        this.f35191b = c6637v;
        this.f35192c = c19964f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C0963X c0963x = (C0963X) this.f35192c.f64587a;
        C0952L c0952lM1686a = this.f35190a.m1686a((List) obj);
        if (c0963x != null) {
            c0963x.m1683a(null, c0952lM1686a);
        }
        this.f35191b.invoke(c0952lM1686a);
        return Unit.f64582a;
    }
}
