package Cd;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.n;
import p020ai.l;
import p020ai.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f2129a = l.a(m.NONE, a.f2130a);

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements p308oi.a<Handler> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f2130a = new a(0);

        @Override // p308oi.a
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }
}
