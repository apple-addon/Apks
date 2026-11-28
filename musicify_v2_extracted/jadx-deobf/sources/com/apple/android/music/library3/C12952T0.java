package com.apple.android.music.library3;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4111l;
import p803oi.InterfaceC21233l;
import p974yb.C25372d;

/* JADX INFO: renamed from: com.apple.android.music.library3.T0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12952T0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45750a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f45751b;

    public /* synthetic */ C12952T0(Object obj, int i10) {
        this.f45750a = i10;
        this.f45751b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f45751b;
        switch (this.f45750a) {
            case 0:
                ((List) obj2).get(((Number) obj).intValue());
                return null;
            default:
                C25372d response = (C25372d) obj;
                C19981l.m26525g(response, "response");
                Thread.dumpStack();
                C4111l c4111l = (C4111l) obj2;
                if (!c4111l.m6249w()) {
                    c4111l.resumeWith(response);
                }
                return Unit.f64582a;
        }
    }
}
