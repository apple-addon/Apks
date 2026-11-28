package p750le;

import android.os.Looper;
import ne.C20856m;

/* JADX INFO: renamed from: le.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20368i {
    /* JADX INFO: renamed from: a */
    public static C20366h m26840a(Looper looper, Object obj, String str) {
        C20856m.m27428i(obj, "Listener must not be null");
        C20856m.m27428i(looper, "Looper must not be null");
        return new C20366h(looper, obj, str);
    }
}
