package com.apple.android.music.p586ui.modal;

import p808p1.C21480r0;
import p808p1.InterfaceC21430a1;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15401U0 implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52170a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f52171b;

    public /* synthetic */ C15401U0(Object obj, int i10) {
        this.f52170a = i10;
        this.f52171b = obj;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        switch (this.f52170a) {
            case 0:
                InterfaceC21430a1 interfaceC21430a1 = (InterfaceC21430a1) this.f52171b;
                if (interfaceC21430a1 != null) {
                    interfaceC21430a1.mo28178b();
                }
                break;
            default:
                ((C21480r0) this.f52171b).f69714b.invoke();
                break;
        }
    }
}
