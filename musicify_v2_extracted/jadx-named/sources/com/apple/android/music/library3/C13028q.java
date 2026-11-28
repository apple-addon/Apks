package com.apple.android.music.library3;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p903uj.AbstractC23607z;

/* JADX INFO: renamed from: com.apple.android.music.library3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13028q implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45984a;

    /* JADX INFO: renamed from: b */
    public final Object f45985b;

    public /* synthetic */ C13028q(Object obj, int i10) {
        this.f45984a = i10;
        this.f45985b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f45984a) {
            case 0:
                ((List) this.f45985b).get(((Number) obj).intValue());
                return null;
            default:
                AbstractC23607z abstractC23607z = (AbstractC23607z) obj;
                C19981l.m26522d(abstractC23607z);
                return ((InterfaceC21233l) this.f45985b).invoke(abstractC23607z).toString();
        }
    }
}
