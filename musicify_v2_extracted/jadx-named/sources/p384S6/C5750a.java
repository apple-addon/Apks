package p384S6;

import android.content.Context;
import android.os.HandlerThread;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p017Ah.InterfaceC0136b;
import p1000zh.InterfaceC25925k;
import p363R6.C5032a;
import p404T6.C6361a;
import p425U6.C6666a;
import p444V6.C7047a;

/* JADX INFO: renamed from: S6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5750a implements InterfaceC25925k<C7047a> {

    /* JADX INFO: renamed from: a */
    public final C6361a f19391a;

    public C5750a(Context context) {
        int i10 = C6361a.f21414e;
        C6361a.a aVar = new C6361a.a();
        aVar.f21422d = context;
        if (aVar.f21419a == null) {
            aVar.f21419a = new Date();
        }
        if (aVar.f21420b == null) {
            aVar.f21420b = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS", Locale.US);
        }
        if (aVar.f21421c == null) {
            HandlerThread handlerThread = new HandlerThread("FileLogger", 0);
            handlerThread.start();
            aVar.f21421c = new C6666a(new C6666a.a(aVar.f21422d, handlerThread.getLooper()));
        }
        this.f19391a = new C6361a(aVar);
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(C7047a c7047a) {
        String str;
        C7047a c7047a2 = c7047a;
        int i10 = c7047a2.f23808a;
        C6361a c6361a = this.f19391a;
        if (i10 == -1) {
            C6666a.a aVar = c6361a.f21415a.f22497a;
            C5032a c5032a = C6666a.a.f22499e;
            if (c5032a != null) {
                try {
                    c5032a.flush();
                    return;
                } catch (IOException unused) {
                    return;
                }
            }
            return;
        }
        if (i10 == -2) {
            c6361a.f21415a.f22497a.m9027b();
            return;
        }
        c6361a.getClass();
        StringBuilder sb2 = new StringBuilder();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Date date = c6361a.f21417c;
        date.setTime(jCurrentTimeMillis);
        sb2.append(c6361a.f21416b.format(date));
        sb2.append(" ");
        sb2.append(c7047a2.f23813f);
        sb2.append("-");
        sb2.append(c7047a2.f23812e);
        sb2.append("/");
        Context context = c6361a.f21418d;
        if (context != null) {
            sb2.append(context.getPackageName());
        } else {
            sb2.append("NO CONTEXT");
        }
        switch (c7047a2.f23808a) {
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
        sb2.append(c7047a2.f23809b);
        sb2.append(": ");
        sb2.append(c7047a2.f23810c);
        String string = sb2.toString();
        C6666a c6666a = c6361a.f21415a;
        c6666a.getClass();
        boolean z10 = C6666a.a.f22498d;
        c6666a.f22497a.m9026a(string, c7047a2.f23811d);
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b interfaceC0136b) {
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable th2) {
    }
}
