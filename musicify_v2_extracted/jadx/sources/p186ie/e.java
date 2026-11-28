package p186ie;

import Ve.InterfaceC2599b;
import Ve.k;
import android.os.Bundle;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ e f59800a = new e();

    @Override // Ve.InterfaceC2599b
    public final Object c(k kVar) throws IOException {
        if (kVar.o()) {
            return (Bundle) kVar.k();
        }
        if (Log.isLoggable("Rpc", 3)) {
            "Error making request: ".concat(String.valueOf(kVar.j()));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", kVar.j());
    }
}
