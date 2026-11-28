package Sb;

import U5.C2427a;
import U5.C2432f;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Y2 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19966a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19968c;

    public /* synthetic */ Y2(Object obj, int i10, Object obj2) {
        this.f19966a = i10;
        this.f19967b = obj;
        this.f19968c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        Object obj2 = this.f19967b;
        Object obj3 = this.f19968c;
        switch (this.f19966a) {
            case 0:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                String str = (String) obj2;
                if (str != null) {
                    p447w1.H.h(str, semantics);
                }
                String str2 = (String) obj3;
                if (str2 != null) {
                    p447w1.H.p(str2, semantics);
                }
                return Unit.f62964a;
            case 1:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                ((C2432f) obj2).f22137b.insert(_connection, (C2427a) obj3);
                return Unit.f62964a;
            default:
                p506z0.S DisposableEffect = (p506z0.S) obj;
                int i10 = ReplayInAppFragment.f48404e;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                if (((p456wa.B0) ((InterfaceC7000t0) obj3).getValue()) != null) {
                    com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
                    com.apple.android.music.metrics.c.i((ReplayInAppFragment) obj2, null);
                }
                return new ReplayInAppFragment.d();
        }
    }
}
