package com.apple.android.music.ui.modal;

import p312p1.C5680r0;
import p312p1.InterfaceC5645a1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class U0 implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f50796b;

    public /* synthetic */ U0(Object obj, int i10) {
        this.f50795a = i10;
        this.f50796b = obj;
    }

    @Override // p506z0.Q
    public final void dispose() {
        switch (this.f50795a) {
            case 0:
                InterfaceC5645a1 interfaceC5645a1 = (InterfaceC5645a1) this.f50796b;
                if (interfaceC5645a1 != null) {
                    interfaceC5645a1.b();
                }
                break;
            default:
                ((C5680r0) this.f50796b).f68027b.invoke();
                break;
        }
    }
}
