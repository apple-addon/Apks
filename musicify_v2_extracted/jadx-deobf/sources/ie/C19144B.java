package ie;

import android.os.Bundle;
import p452Ve.AbstractC7201k;
import p452Ve.C7204n;
import p452Ve.InterfaceC7200j;

/* JADX INFO: renamed from: ie.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C19144B implements InterfaceC7200j {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C19144B f61353a = new C19144B();

    @Override // p452Ve.InterfaceC7200j
    /* JADX INFO: renamed from: a */
    public final AbstractC7201k mo1523a(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i10 = C19148c.f61358h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? C7204n.m9693e(bundle) : C7204n.m9693e(null);
    }
}
