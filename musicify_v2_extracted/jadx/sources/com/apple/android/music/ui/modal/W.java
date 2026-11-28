package com.apple.android.music.ui.modal;

import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class W implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50806b;

    public /* synthetic */ W(InterfaceC7000t0 interfaceC7000t0, int i10) {
        this.f50805a = i10;
        this.f50806b = interfaceC7000t0;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f50805a) {
            case 0:
                String[] strArr = (String[]) obj;
                String str = strArr != null ? (String) p042bi.n.S(strArr) : null;
                if (str != null && str.length() > 0) {
                    this.f50806b.setValue(str);
                }
                break;
            default:
                this.f50806b.setValue((U0.d) obj);
                break;
        }
        return Unit.f62964a;
    }
}
