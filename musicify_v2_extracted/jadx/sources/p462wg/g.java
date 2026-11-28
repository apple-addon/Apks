package p462wg;

import android.os.Looper;
import kotlin.jvm.internal.C5267k;
import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g extends C5267k implements a<Boolean> {
    @Override // p308oi.a
    public final Boolean invoke() {
        ((i.a) this.receiver).getClass();
        return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
    }
}
