package p102ec;

import Xh.c;
import Xh.d;
import android.os.Handler;
import android.os.HandlerThread;
import android.telephony.CellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.activity.RunnableC3444j;
import com.apple.android.music.metrics.f;
import java.util.ArrayList;
import java.util.List;
import p235l2.a;
import p522zh.i;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    private static final /* synthetic */ b[] $VALUES;
    public static final b INSTANCE;
    private static final String TAG;
    private d<List<CellInfo>> cellInfoSubject;
    private Handler handler;
    private PhoneStateListener phoneStateListener;
    private d<f.d> radioAccessTechSubject;
    private d<SignalStrength> signalStrengthSubject;
    private HandlerThread thread;

    static {
        b bVar = new b("INSTANCE", 0);
        INSTANCE = bVar;
        $VALUES = new b[]{bVar};
        TAG = b.class.getSimpleName();
    }

    public b() {
        throw null;
    }

    public static void a(b bVar) {
        synchronized (bVar) {
            try {
                R6.b.m(TAG, "Start Listening Internal");
                bVar.radioAccessTechSubject = c.p();
                bVar.signalStrengthSubject = c.p();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                if (a.a(AppleMusicApplication.a.a(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    bVar.cellInfoSubject = c.p();
                }
                bVar.phoneStateListener = new a(bVar);
                TelephonyManager telephonyManager = (TelephonyManager) AppleMusicApplication.a.a().getSystemService("phone");
                if (telephonyManager != null) {
                    telephonyManager.listen(bVar.phoneStateListener, a.a(AppleMusicApplication.a.a(), "android.permission.ACCESS_FINE_LOCATION") == 0 ? 1344 : 320);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final synchronized i<List<CellInfo>> o() {
        d<List<CellInfo>> dVar;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return (!(a.a(AppleMusicApplication.a.a(), "android.permission.ACCESS_FINE_LOCATION") == 0) || (dVar = this.cellInfoSubject) == null) ? i.h(new ArrayList()) : dVar;
    }

    public final synchronized boolean p() {
        return this.phoneStateListener != null;
    }

    public final synchronized i<f.d> q() {
        d<f.d> dVar = this.radioAccessTechSubject;
        if (dVar != null) {
            return dVar;
        }
        R6.b.m(TAG, "Tried to access RadioAccessTechObservable but it was null");
        return i.h(f.d.UNKNOWN);
    }

    public final synchronized i<SignalStrength> r() {
        d<SignalStrength> dVar = this.signalStrengthSubject;
        if (dVar != null) {
            return dVar;
        }
        R6.b.m(TAG, "Tried to access SignalStrengthSubject but it was null");
        return Kh.i.f11080a;
    }

    public final synchronized void s() {
        R6.b.m(TAG, "Start Listening");
        if (this.phoneStateListener == null && this.handler == null) {
            HandlerThread handlerThread = new HandlerThread("CellularInfoListener");
            this.thread = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(this.thread.getLooper());
            this.handler = handler;
            handler.post(new RunnableC3444j(this, 1));
        }
    }

    public final synchronized void t() {
        try {
            R6.b.m(TAG, "Stop Listening");
            if (this.handler != null) {
                this.thread.quit();
                this.handler = null;
            }
            if (this.phoneStateListener != null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                TelephonyManager telephonyManager = (TelephonyManager) AppleMusicApplication.a.a().getSystemService("phone");
                if (telephonyManager != null) {
                    telephonyManager.listen(this.phoneStateListener, 0);
                    this.phoneStateListener = null;
                }
            }
            d<f.d> dVar = this.radioAccessTechSubject;
            if (dVar != null) {
                dVar.b();
            }
            d<SignalStrength> dVar2 = this.signalStrengthSubject;
            if (dVar2 != null) {
                dVar2.b();
            }
            d<List<CellInfo>> dVar3 = this.cellInfoSubject;
            if (dVar3 != null) {
                dVar3.b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
