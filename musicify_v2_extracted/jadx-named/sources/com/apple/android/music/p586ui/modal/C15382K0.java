package com.apple.android.music.p586ui.modal;

import android.view.Window;
import p984z0.InterfaceC25546Q;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C15382K0 implements InterfaceC25546Q {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Integer f52084a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Window f52085b;

    public C15382K0(Integer num, Window window) {
        this.f52084a = num;
        this.f52085b = window;
    }

    @Override // p984z0.InterfaceC25546Q
    public final void dispose() {
        Integer num = this.f52084a;
        if (num != null) {
            this.f52085b.setSoftInputMode(num.intValue());
        }
    }
}
