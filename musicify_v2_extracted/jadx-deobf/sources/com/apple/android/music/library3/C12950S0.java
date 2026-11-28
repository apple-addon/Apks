package com.apple.android.music.library3;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1130a;
import p106Ei.InterfaceC1150k;
import p437V.C6929c;
import p437V.InterfaceC6952x;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library3.S0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C12950S0 implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45746a;

    /* JADX INFO: renamed from: b */
    public final Object f45747b;

    /* JADX INFO: renamed from: c */
    public final Object f45748c;

    public /* synthetic */ C12950S0(Object obj, int i10, Object obj2) {
        this.f45746a = i10;
        this.f45747b = obj;
        this.f45748c = obj2;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f45746a) {
            case 0:
                int iIntValue = ((Number) obj2).intValue();
                return new C6929c(((C6929c) ((C12955V) this.f45747b).invoke((InterfaceC6952x) obj, Integer.valueOf(iIntValue), ((List) this.f45748c).get(iIntValue))).f23412a);
            default:
                return Boolean.valueOf(C19981l.m26521c((InterfaceC1150k) obj, (InterfaceC1130a) this.f45747b) && C19981l.m26521c((InterfaceC1150k) obj2, (InterfaceC1130a) this.f45748c));
        }
    }
}
