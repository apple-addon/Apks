package com.apple.android.music.p586ui.modal;

import bi.C10075n;
import kotlin.Unit;
import p419U0.C6544d;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.W */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C15404W implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f52180a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f52181b;

    public /* synthetic */ C15404W(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f52180a = i10;
        this.f52181b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f52180a) {
            case 0:
                String[] strArr = (String[]) obj;
                String str = strArr != null ? (String) C10075n.m14359S(strArr) : null;
                if (str != null && str.length() > 0) {
                    this.f52181b.setValue(str);
                }
                break;
            default:
                this.f52181b.setValue((C6544d) obj);
                break;
        }
        return Unit.f64582a;
    }
}
