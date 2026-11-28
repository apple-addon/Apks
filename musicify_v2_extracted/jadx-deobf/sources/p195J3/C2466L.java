package p195J3;

import android.util.Base64;
import p413Tf.InterfaceC6476r;

/* JADX INFO: renamed from: J3.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2466L implements InterfaceC6476r {
    @Override // p413Tf.InterfaceC6476r
    public final Object get() {
        byte[] bArr = new byte[12];
        C2468M.f7982i.nextBytes(bArr);
        return Base64.encodeToString(bArr, 10);
    }
}
