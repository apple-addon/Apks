package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p258M5.AbstractC3639r;
import p258M5.C3642u;
import p258M5.EnumC3631j;
import p279N5.C3848C;
import p279N5.C3870Z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    static {
        AbstractC3639r.m5644b("DiagnosticsRcvr");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        AbstractC3639r.m5643a().getClass();
        try {
            C19981l.m26525g(context, "context");
            C3870Z c3870zM5949f = C3870Z.m5949f(context);
            C19981l.m26524f(c3870zM5949f, "getInstance(...)");
            List listM568l = C0354c.m568l(new C3642u.a(DiagnosticsWorker.class).m5630a());
            if (listM568l.isEmpty()) {
                throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
            }
            new C3848C(c3870zM5949f, null, EnumC3631j.KEEP, listM568l).m5943h1();
        } catch (IllegalStateException unused) {
            AbstractC3639r.m5643a().getClass();
        }
    }
}
