package p047C3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Pair;
import androidx.media3.exoplayer.C9231h;
import p195J3.InterfaceC2487a;
import p360R3.InterfaceC4999v;

/* JADX INFO: renamed from: C3.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0494H implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1620a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1621b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1622c;

    public /* synthetic */ RunnableC0494H(Object obj, int i10, Object obj2) {
        this.f1620a = i10;
        this.f1621b = obj;
        this.f1622c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x0074  */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1620a) {
            case 0:
                C0492F c0492f = C0492F.this;
                c0492f.getClass();
                Context context = (Context) this.f1622c;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                int i10 = 0;
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        i10 = 1;
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i10 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        i10 = 4;
                                        break;
                                    case 13:
                                        i10 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i10 = 6;
                                        break;
                                    case 18:
                                        i10 = 2;
                                        break;
                                    case 20:
                                        i10 = 9;
                                        break;
                                }
                            } else if (type == 1) {
                                i10 = 2;
                            } else if (type == 4 || type == 5) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i10 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        i10 = 4;
                                        break;
                                    case 13:
                                        i10 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i10 = 6;
                                        break;
                                    case 18:
                                        i10 = 2;
                                        break;
                                    case 20:
                                        i10 = 9;
                                        break;
                                }
                            } else if (type != 6) {
                                i10 = type != 9 ? 8 : 7;
                            } else {
                                i10 = 5;
                            }
                        }
                    } catch (SecurityException unused) {
                    }
                }
                if (Build.VERSION.SDK_INT < 31 || i10 != 5) {
                    c0492f.m847c(i10);
                } else {
                    try {
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                        telephonyManager.getClass();
                        C0491E c0491e = new C0491E(c0492f);
                        telephonyManager.registerTelephonyCallback(c0492f.f1610a, c0491e);
                        telephonyManager.unregisterTelephonyCallback(c0491e);
                    } catch (RuntimeException unused2) {
                        c0492f.m847c(5);
                        return;
                    }
                }
                break;
            default:
                InterfaceC2487a interfaceC2487a = C9231h.this.f32492h;
                Pair pair = (Pair) this.f1622c;
                interfaceC2487a.onDrmSessionReleased(((Integer) pair.first).intValue(), (InterfaceC4999v.b) pair.second);
                break;
        }
    }
}
