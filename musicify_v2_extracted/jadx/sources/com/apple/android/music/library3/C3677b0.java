package com.apple.android.music.library3;

import Ki.C1633f;
import X.C2680g;
import java.lang.reflect.Type;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.library3.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3677b0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f44568b;

    public /* synthetic */ C3677b0(Object obj, int i10) {
        this.f44567a = i10;
        this.f44568b = obj;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f44567a) {
            case 0:
                ((C2680g) this.f44568b).invoke();
                return Unit.f62964a;
            case 1:
                sj.j.a aVar = (sj.j.a) this.f44568b;
                return aVar.f75741g.g(aVar.f75744j);
            default:
                Type typeB = ((p503yi.e0) this.f44568b).b();
                kotlin.jvm.internal.l.d(typeB);
                return C1633f.c(typeB);
        }
    }
}
