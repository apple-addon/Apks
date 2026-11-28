package com.apple.android.music.library3;

import Ei.InterfaceC1068a;
import Ei.InterfaceC1078k;
import V.C2512c;
import V.InterfaceC2532x;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S0 implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f44517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f44518c;

    public /* synthetic */ S0(Object obj, int i10, Object obj2) {
        this.f44516a = i10;
        this.f44517b = obj;
        this.f44518c = obj2;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44516a) {
            case 0:
                int iIntValue = ((Number) obj2).intValue();
                return new C2512c(((C2512c) ((V) this.f44517b).invoke((InterfaceC2532x) obj, Integer.valueOf(iIntValue), ((List) this.f44518c).get(iIntValue))).f23115a);
            default:
                return Boolean.valueOf(kotlin.jvm.internal.l.c((InterfaceC1078k) obj, (InterfaceC1068a) this.f44517b) && kotlin.jvm.internal.l.c((InterfaceC1078k) obj2, (InterfaceC1068a) this.f44518c));
        }
    }
}
