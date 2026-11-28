package Xb;

import kotlin.Unit;
import p024b0.R0;
import p242la.C5360n1;
import p506z0.S;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f26249b;

    public /* synthetic */ i(int i10, p308oi.a aVar) {
        this.f26248a = i10;
        this.f26249b = aVar;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f26248a) {
            case 0:
                R0 KeyboardActions = (R0) obj;
                kotlin.jvm.internal.l.g(KeyboardActions, "$this$KeyboardActions");
                this.f26249b.invoke();
                return Unit.f62964a;
            default:
                S DisposableEffect = (S) obj;
                kotlin.jvm.internal.l.g(DisposableEffect, "$this$DisposableEffect");
                this.f26249b.invoke();
                return new C5360n1.b();
        }
    }
}
