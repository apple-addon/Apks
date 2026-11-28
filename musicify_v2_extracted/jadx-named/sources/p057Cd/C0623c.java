package p057Cd;

import ai.C8535l;
import ai.EnumC8536m;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.AbstractC19983n;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Cd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0623c {

    /* JADX INFO: renamed from: a */
    public static final Object f2126a = C8535l.m11030a(EnumC8536m.NONE, a.f2127a);

    /* JADX INFO: renamed from: Cd.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<Handler> {

        /* JADX INFO: renamed from: a */
        public static final a f2127a = new a(0);

        @Override // p803oi.InterfaceC21222a
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }
}
