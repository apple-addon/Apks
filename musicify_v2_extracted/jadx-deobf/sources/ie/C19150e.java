package ie;

import android.os.Bundle;
import android.util.Log;
import java.io.IOException;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7192b;

/* JADX INFO: renamed from: ie.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C19150e implements InterfaceC7192b {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C19150e f61368a = new C19150e();

    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public final Object mo45c(AbstractC7201k abstractC7201k) throws IOException {
        if (abstractC7201k.mo9675o()) {
            return (Bundle) abstractC7201k.mo9671k();
        }
        if (Log.isLoggable("Rpc", 3)) {
            "Error making request: ".concat(String.valueOf(abstractC7201k.mo9670j()));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", abstractC7201k.mo9670j());
    }
}
