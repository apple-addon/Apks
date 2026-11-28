package p186ie;

import Ve.InterfaceC2599b;
import Ve.k;
import android.content.Intent;
import android.os.Bundle;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements InterfaceC2599b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ f f59801a = new f();

    @Override // Ve.InterfaceC2599b
    public final Object c(k kVar) {
        Intent intent = (Intent) ((Bundle) kVar.k()).getParcelable("notification_data");
        if (intent != null) {
            return new C5063a(intent);
        }
        return null;
    }
}
