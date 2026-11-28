package p206je;

import Ge.f;
import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"HandlerLeak"})
public final class l extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f61167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C5158e f61168b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(C5158e c5158e, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        Objects.requireNonNull(c5158e);
        this.f61168b = c5158e;
        this.f61167a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            new StringBuilder(String.valueOf(i10).length() + 39);
            return;
        }
        int i11 = C5159f.f61154a;
        C5158e c5158e = this.f61168b;
        Context context = this.f61167a;
        int iB = c5158e.b(context, i11);
        AtomicBoolean atomicBoolean = i.f61157a;
        if (iB == 1 || iB == 2 || iB == 3 || iB == 9) {
            Intent intentA = c5158e.a(iB, context, "n");
            c5158e.f(context, iB, intentA == null ? null : PendingIntent.getActivity(context, 0, intentA, 201326592));
        }
    }
}
