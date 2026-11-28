package je;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.Message;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import p144Ge.HandlerC1671f;

/* JADX INFO: renamed from: je.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"HandlerLeak"})
public final class HandlerC19522l extends HandlerC1671f {

    /* JADX INFO: renamed from: a */
    public final Context f62756a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19515e f62757b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC19522l(C19515e c19515e, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        Objects.requireNonNull(c19515e);
        this.f62757b = c19515e;
        this.f62756a = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i10 = message.what;
        if (i10 != 1) {
            new StringBuilder(String.valueOf(i10).length() + 39);
            return;
        }
        int i11 = C19516f.f62743a;
        C19515e c19515e = this.f62757b;
        Context context = this.f62756a;
        int iM25890b = c19515e.m25890b(context, i11);
        AtomicBoolean atomicBoolean = C19519i.f62746a;
        if (iM25890b == 1 || iM25890b == 2 || iM25890b == 3 || iM25890b == 9) {
            Intent intentM25889a = c19515e.m25889a(iM25890b, context, "n");
            c19515e.m25888f(context, iM25890b, intentM25889a == null ? null : PendingIntent.getActivity(context, 0, intentM25889a, 201326592));
        }
    }
}
