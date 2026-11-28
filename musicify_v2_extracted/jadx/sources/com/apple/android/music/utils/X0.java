package com.apple.android.music.utils;

import Nj.C1699g;
import Nj.InterfaceC1721r0;
import androidx.lifecycle.C2925x;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class X0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51203a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f51204b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f51205c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f51206d;

    public /* synthetic */ X0(com.apple.android.music.replayinapp.r.c cVar, p456wa.B0 b10, p308oi.l lVar, int i10) {
        this.f51204b = cVar;
        this.f51205c = b10;
        this.f51206d = lVar;
    }

    /* JADX WARN: Type inference failed for: r7v3, types: [Nj.J0, T] */
    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f51203a) {
            case 0:
                long jLongValue = ((Long) obj).longValue();
                kotlin.jvm.internal.F f10 = (kotlin.jvm.internal.F) this.f51204b;
                InterfaceC1721r0 interfaceC1721r0 = (InterfaceC1721r0) f10.f62969a;
                if (interfaceC1721r0 != null) {
                    interfaceC1721r0.a(null);
                }
                f10.f62969a = C1699g.c((C2925x) this.f51205c, null, null, new Z0(jLongValue, (F7.r) this.f51206d, obj2, null), 3);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                p456wa.B0 b10 = (p456wa.B0) this.f51205c;
                p308oi.l lVar = this.f51206d;
                com.apple.android.music.replayinapp.p.a((com.apple.android.music.replayinapp.r.c) this.f51204b, b10, lVar, (InterfaceC6988n) obj, iM);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ X0(kotlin.jvm.internal.F f10, C2925x c2925x, F7.r rVar) {
        this.f51204b = f10;
        this.f51205c = c2925x;
        this.f51206d = rVar;
    }
}
