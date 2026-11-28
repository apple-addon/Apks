package p135G5;

import android.content.Context;
import android.os.Build;
import bi.C10076o;
import p218K5.C3235b;
import p218K5.C3236c;
import p218K5.C3238e;
import p218K5.C3239f;
import p218K5.InterfaceC3234a;

/* JADX INFO: renamed from: G5.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1561q implements InterfaceC1560p {

    /* JADX INFO: renamed from: b */
    public final InterfaceC3234a f5096b;

    public C1561q() {
        this.f5096b = Build.VERSION.SDK_INT >= 34 ? C3235b.f10810a : C3236c.f10811a;
        C10076o.m14386p(1, 2, 4, 8, 16, 32, 64, 128);
    }

    @Override // p135G5.InterfaceC1560p
    /* JADX INFO: renamed from: a */
    public final C1559o mo2667a(Context context) {
        return (Build.VERSION.SDK_INT >= 34 ? C3239f.f10813a : C3238e.f10812a).mo5099a(context, this.f5096b);
    }
}
