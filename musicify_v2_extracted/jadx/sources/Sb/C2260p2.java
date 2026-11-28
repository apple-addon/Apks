package Sb;

import Nj.C1699g;
import kotlin.Unit;

/* JADX INFO: renamed from: Sb.p2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2260p2 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f20375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f20376d;

    public /* synthetic */ C2260p2(Object obj, Object obj2, Object obj3, int i10) {
        this.f20373a = i10;
        this.f20374b = obj;
        this.f20375c = obj2;
        this.f20376d = obj3;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f20373a) {
            case 0:
                C1699g.c((Nj.G) this.f20374b, null, null, new C2273r2.a((p202ja.E0) this.f20375c, (com.apple.android.music.settings2.model.b.AbstractC0601b) this.f20376d, ((Boolean) obj).booleanValue(), null), 3);
                break;
            default:
                kotlin.jvm.internal.B b10 = (kotlin.jvm.internal.B) this.f20374b;
                if (!b10.f62965a) {
                    b10.f62965a = true;
                    if (obj == this.f20375c) {
                    }
                }
                ((Ba.X) this.f20376d).invoke(obj);
                break;
        }
        return Unit.f62964a;
    }
}
