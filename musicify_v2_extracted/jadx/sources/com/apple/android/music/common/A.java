package com.apple.android.music.common;

import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class A<T> implements Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B f40324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<p452w6.c, Unit> f40325b;

    /* JADX WARN: Multi-variable type inference failed */
    public A(B b10, p308oi.l<? super p452w6.c, Unit> lVar) {
        this.f40324a = b10;
        this.f40325b = lVar;
    }

    @Override // Dh.e
    public final void accept(Object obj) {
        p452w6.c cVar = (p452w6.c) obj;
        String str = this.f40324a.f40332d;
        Objects.toString(cVar != null ? cVar.f80338a : null);
        this.f40325b.invoke(cVar);
    }
}
