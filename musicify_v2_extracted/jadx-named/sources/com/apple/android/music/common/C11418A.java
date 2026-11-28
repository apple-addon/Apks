package com.apple.android.music.common;

import java.util.Objects;
import kotlin.Unit;
import p083Dh.InterfaceC0873e;
import p803oi.InterfaceC21233l;
import p926w6.C24320c;

/* JADX INFO: renamed from: com.apple.android.music.common.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11418A<T> implements InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C11422B f41507a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<C24320c, Unit> f41508b;

    /* JADX WARN: Multi-variable type inference failed */
    public C11418A(C11422B c11422b, InterfaceC21233l<? super C24320c, Unit> interfaceC21233l) {
        this.f41507a = c11422b;
        this.f41508b = interfaceC21233l;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(Object obj) {
        C24320c c24320c = (C24320c) obj;
        String str = this.f41507a.f41515d;
        Objects.toString(c24320c != null ? c24320c.f82168a : null);
        this.f41508b.invoke(c24320c);
    }
}
