package p935wg;

import android.os.Looper;
import kotlin.jvm.internal.C19980k;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: wg.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C24703g extends C19980k implements InterfaceC21222a<Boolean> {
    @Override // p803oi.InterfaceC21222a
    public final Boolean invoke() {
        ((C24705i.a) this.receiver).getClass();
        return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
    }
}
