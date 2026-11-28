package S6;

import Ah.b;
import android.content.Context;
import android.os.HandlerThread;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements k<V6.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T6.a f19146a;

    public a(Context context) {
        int i10 = T6.a.f21149e;
        T6.a.C0219a c0219a = new T6.a.C0219a();
        c0219a.f21157d = context;
        if (c0219a.f21154a == null) {
            c0219a.f21154a = new Date();
        }
        if (c0219a.f21155b == null) {
            c0219a.f21155b = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS", Locale.US);
        }
        if (c0219a.f21156c == null) {
            HandlerThread handlerThread = new HandlerThread("FileLogger", 0);
            handlerThread.start();
            c0219a.f21156c = new U6.a(new U6.a.HandlerC0231a(c0219a.f21157d, handlerThread.getLooper()));
        }
        this.f19146a = new T6.a(c0219a);
    }

    @Override // p522zh.k
    public final void c(V6.a aVar) {
        String str;
        V6.a aVar2 = aVar;
        int i10 = aVar2.f23504a;
        T6.a aVar3 = this.f19146a;
        if (i10 == -1) {
            U6.a.HandlerC0231a handlerC0231a = aVar3.f21150a.f22211a;
            R6.a aVar4 = U6.a.HandlerC0231a.f22213e;
            if (aVar4 != null) {
                try {
                    aVar4.flush();
                    return;
                } catch (IOException unused) {
                    return;
                }
            }
            return;
        }
        if (i10 == -2) {
            aVar3.f21150a.f22211a.b();
            return;
        }
        aVar3.getClass();
        StringBuilder sb2 = new StringBuilder();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Date date = aVar3.f21152c;
        date.setTime(jCurrentTimeMillis);
        sb2.append(aVar3.f21151b.format(date));
        sb2.append(" ");
        sb2.append(aVar2.f23509f);
        sb2.append("-");
        sb2.append(aVar2.f23508e);
        sb2.append("/");
        Context context = aVar3.f21153d;
        if (context != null) {
            sb2.append(context.getPackageName());
        } else {
            sb2.append("NO CONTEXT");
        }
        switch (aVar2.f23504a) {
            case 2:
                str = " V/";
                break;
            case 3:
                str = " D/";
                break;
            case 4:
                str = " I/";
                break;
            case 5:
                str = " W/";
                break;
            case 6:
                str = " E/";
                break;
            case 7:
                str = " A/";
                break;
            default:
                str = " Unknown";
                break;
        }
        sb2.append(str);
        sb2.append(aVar2.f23505b);
        sb2.append(": ");
        sb2.append(aVar2.f23506c);
        String string = sb2.toString();
        U6.a aVar5 = aVar3.f21150a;
        aVar5.getClass();
        boolean z10 = U6.a.HandlerC0231a.f22212d;
        aVar5.f22211a.a(string, aVar2.f23507d);
    }

    @Override // p522zh.k
    public final void b() {
    }

    @Override // p522zh.k
    public final void a(b bVar) {
    }

    @Override // p522zh.k
    public final void onError(Throwable th2) {
    }
}
