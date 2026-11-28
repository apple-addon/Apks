package ec;

import android.os.Handler;
import android.os.HandlerThread;
import android.telephony.CellInfo;
import android.telephony.PhoneStateListener;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.activity.RunnableC11802j;
import com.apple.android.music.metrics.C13335f;
import java.util.ArrayList;
import java.util.List;
import p1000zh.AbstractC25923i;
import p230Kh.C3328i;
import p363R6.C5033b;
import p494Xh.AbstractC7848d;
import p494Xh.C7847c;
import p742l2.C20117a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ec.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class EnumC18267b {
    private static final /* synthetic */ EnumC18267b[] $VALUES;
    public static final EnumC18267b INSTANCE;
    private static final String TAG;
    private AbstractC7848d<List<CellInfo>> cellInfoSubject;
    private Handler handler;
    private PhoneStateListener phoneStateListener;
    private AbstractC7848d<C13335f.d> radioAccessTechSubject;
    private AbstractC7848d<SignalStrength> signalStrengthSubject;
    private HandlerThread thread;

    static {
        EnumC18267b enumC18267b = new EnumC18267b("INSTANCE", 0);
        INSTANCE = enumC18267b;
        $VALUES = new EnumC18267b[]{enumC18267b};
        TAG = EnumC18267b.class.getSimpleName();
    }

    public EnumC18267b() {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static void m24268a(EnumC18267b enumC18267b) {
        synchronized (enumC18267b) {
            try {
                C5033b.m7337m(TAG, "Start Listening Internal");
                enumC18267b.radioAccessTechSubject = C7847c.m10290p();
                enumC18267b.signalStrengthSubject = C7847c.m10290p();
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                if (C20117a.m26661a(AppleMusicApplication.C10541a.m15193a(), "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    enumC18267b.cellInfoSubject = C7847c.m10290p();
                }
                enumC18267b.phoneStateListener = new C18266a(enumC18267b);
                TelephonyManager telephonyManager = (TelephonyManager) AppleMusicApplication.C10541a.m15193a().getSystemService("phone");
                if (telephonyManager != null) {
                    telephonyManager.listen(enumC18267b.phoneStateListener, C20117a.m26661a(AppleMusicApplication.C10541a.m15193a(), "android.permission.ACCESS_FINE_LOCATION") == 0 ? 1344 : 320);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static EnumC18267b valueOf(String str) {
        return (EnumC18267b) Enum.valueOf(EnumC18267b.class, str);
    }

    public static EnumC18267b[] values() {
        return (EnumC18267b[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: o */
    public final synchronized AbstractC25923i<List<CellInfo>> m24272o() {
        AbstractC7848d<List<CellInfo>> abstractC7848d;
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return (!(C20117a.m26661a(AppleMusicApplication.C10541a.m15193a(), "android.permission.ACCESS_FINE_LOCATION") == 0) || (abstractC7848d = this.cellInfoSubject) == null) ? AbstractC25923i.m32273h(new ArrayList()) : abstractC7848d;
    }

    /* JADX INFO: renamed from: p */
    public final synchronized boolean m24273p() {
        return this.phoneStateListener != null;
    }

    /* JADX INFO: renamed from: q */
    public final synchronized AbstractC25923i<C13335f.d> m24274q() {
        AbstractC7848d<C13335f.d> abstractC7848d = this.radioAccessTechSubject;
        if (abstractC7848d != null) {
            return abstractC7848d;
        }
        C5033b.m7337m(TAG, "Tried to access RadioAccessTechObservable but it was null");
        return AbstractC25923i.m32273h(C13335f.d.UNKNOWN);
    }

    /* JADX INFO: renamed from: r */
    public final synchronized AbstractC25923i<SignalStrength> m24275r() {
        AbstractC7848d<SignalStrength> abstractC7848d = this.signalStrengthSubject;
        if (abstractC7848d != null) {
            return abstractC7848d;
        }
        C5033b.m7337m(TAG, "Tried to access SignalStrengthSubject but it was null");
        return C3328i.f11205a;
    }

    /* JADX INFO: renamed from: s */
    public final synchronized void m24276s() {
        C5033b.m7337m(TAG, "Start Listening");
        if (this.phoneStateListener == null && this.handler == null) {
            HandlerThread handlerThread = new HandlerThread("CellularInfoListener");
            this.thread = handlerThread;
            handlerThread.start();
            Handler handler = new Handler(this.thread.getLooper());
            this.handler = handler;
            handler.post(new RunnableC11802j(this, 1));
        }
    }

    /* JADX INFO: renamed from: t */
    public final synchronized void m24277t() {
        try {
            C5033b.m7337m(TAG, "Stop Listening");
            if (this.handler != null) {
                this.thread.quit();
                this.handler = null;
            }
            if (this.phoneStateListener != null) {
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                TelephonyManager telephonyManager = (TelephonyManager) AppleMusicApplication.C10541a.m15193a().getSystemService("phone");
                if (telephonyManager != null) {
                    telephonyManager.listen(this.phoneStateListener, 0);
                    this.phoneStateListener = null;
                }
            }
            AbstractC7848d<C13335f.d> abstractC7848d = this.radioAccessTechSubject;
            if (abstractC7848d != null) {
                abstractC7848d.mo1743b();
            }
            AbstractC7848d<SignalStrength> abstractC7848d2 = this.signalStrengthSubject;
            if (abstractC7848d2 != null) {
                abstractC7848d2.mo1743b();
            }
            AbstractC7848d<List<CellInfo>> abstractC7848d3 = this.cellInfoSubject;
            if (abstractC7848d3 != null) {
                abstractC7848d3.mo1743b();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
