package androidx.work.impl.diagnostics;

import Bd.c;
import M5.j;
import M5.r;
import M5.u;
import N5.C;
import N5.Z;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    static {
        r.b("DiagnosticsRcvr");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        r.a().getClass();
        try {
            l.g(context, "context");
            Z zF = Z.f(context);
            l.f(zF, "getInstance(...)");
            List listL = c.l(new u.a(DiagnosticsWorker.class).a());
            if (listL.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new C(zF, null, j.KEEP, listL).h1();
        } catch (IllegalStateException unused) {
            r.a().getClass();
        }
    }
}
