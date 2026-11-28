package ie;

import android.content.Intent;
import android.os.Bundle;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7192b;

/* JADX INFO: renamed from: ie.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C19151f implements InterfaceC7192b {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C19151f f61369a = new C19151f();

    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public final Object mo45c(AbstractC7201k abstractC7201k) {
        Intent intent = (Intent) ((Bundle) abstractC7201k.mo9671k()).getParcelable("notification_data");
        if (intent != null) {
            return new C19146a(intent);
        }
        return null;
    }
}
