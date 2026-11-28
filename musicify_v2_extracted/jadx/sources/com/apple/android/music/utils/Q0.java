package com.apple.android.music.utils;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Q0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f51166b;

    public /* synthetic */ Q0(Object obj, int i10) {
        this.f51165a = i10;
        this.f51166b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f51165a) {
            case 0:
                ((R0) this.f51166b).dispose();
                return Unit.f62964a;
            default:
                ((List) this.f51166b).get(((Number) obj).intValue());
                return Long.MIN_VALUE;
        }
    }
}
