package vg;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import p000A.C0001b;
import p003A3.C0051f;
import p082Dg.C0864h;
import p104Eg.C1096a;
import p104Eg.C1099d;
import p978yg.AbstractC25403F;
import p978yg.C25419o;
import p978yg.C25420p;
import p978yg.C25421q;
import p978yg.C25423s;
import p978yg.C25425u;

/* JADX INFO: renamed from: vg.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23764B {

    /* JADX INFO: renamed from: f */
    public static final HashMap f79507f;

    /* JADX INFO: renamed from: g */
    public static final String f79508g;

    /* JADX INFO: renamed from: a */
    public final Context f79509a;

    /* JADX INFO: renamed from: b */
    public final C23773K f79510b;

    /* JADX INFO: renamed from: c */
    public final C23782a f79511c;

    /* JADX INFO: renamed from: d */
    public final C1096a f79512d;

    /* JADX INFO: renamed from: e */
    public final C0864h f79513e;

    static {
        HashMap map = new HashMap();
        f79507f = map;
        C0001b.m6f(5, map, "armeabi", 6, "armeabi-v7a");
        C0001b.m6f(9, map, "arm64-v8a", 0, "x86");
        map.put("x86_64", 1);
        Locale locale = Locale.US;
        f79508g = "Crashlytics Android SDK/19.4.1";
    }

    public C23764B(Context context, C23773K c23773k, C23782a c23782a, C1096a c1096a, C0864h c0864h) {
        this.f79509a = context;
        this.f79510b = c23773k;
        this.f79511c = c23782a;
        this.f79512d = c1096a;
        this.f79513e = c0864h;
    }

    /* JADX INFO: renamed from: c */
    public static C25420p m30118c(C1099d c1099d, int i10) {
        String str = c1099d.f3400b;
        int i11 = 0;
        StackTraceElement[] stackTraceElementArr = c1099d.f3401c;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        C1099d c1099d2 = c1099d.f3402d;
        if (i10 >= 8) {
            for (C1099d c1099d3 = c1099d2; c1099d3 != null; c1099d3 = c1099d3.f3402d) {
                i11++;
            }
        }
        int i12 = i11;
        List listM30119d = m30119d(stackTraceElementArr, 4);
        if (listM30119d == null) {
            throw new NullPointerException("Null frames");
        }
        byte b10 = (byte) (0 | 1);
        C25420p c25420pM30118c = null;
        if (c1099d2 != null && i12 == 0) {
            c25420pM30118c = m30118c(c1099d2, i10 + 1);
        }
        C25420p c25420p = c25420pM30118c;
        if (b10 == 1) {
            return new C25420p(str, c1099d.f3399a, listM30119d, c25420p, i12);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b10 & 1) == 0) {
            sb2.append(" overflowCount");
        }
        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
    }

    /* JADX INFO: renamed from: d */
    public static List m30119d(StackTraceElement[] stackTraceElementArr, int i10) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            C25423s.a aVar = new C25423s.a();
            aVar.f87490e = i10;
            aVar.f87491f = (byte) (aVar.f87491f | 4);
            long lineNumber = 0;
            long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                lineNumber = stackTraceElement.getLineNumber();
            }
            aVar.f87486a = jMax;
            byte b10 = (byte) (aVar.f87491f | 1);
            aVar.f87491f = b10;
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            aVar.f87487b = str;
            aVar.f87488c = fileName;
            aVar.f87489d = lineNumber;
            aVar.f87491f = (byte) (b10 | 2);
            arrayList.add(aVar.m31565a());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public static C25421q m30120e() {
        byte b10 = (byte) 1;
        if (b10 == 1) {
            return new C25421q("0", "0", 0L);
        }
        StringBuilder sb2 = new StringBuilder();
        if (b10 == 0) {
            sb2.append(" address");
        }
        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
    }

    /* JADX INFO: renamed from: a */
    public final List<AbstractC25403F.e.d.a.b.AbstractC26295a> m30121a() {
        byte b10 = (byte) (((byte) (0 | 1)) | 2);
        C23782a c23782a = this.f79511c;
        String str = c23782a.f79560e;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        if (b10 == 3) {
            return Collections.singletonList(new C25419o(str, 0L, 0L, c23782a.f79557b));
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b10 & 1) == 0) {
            sb2.append(" baseAddress");
        }
        if ((b10 & 2) == 0) {
            sb2.append(" size");
        }
        throw new IllegalStateException(C0051f.m133d("Missing required properties:", sb2));
    }

    /* JADX INFO: renamed from: b */
    public final C25425u m30122b(int i10) {
        boolean z10;
        Float fValueOf;
        int i11;
        Context context = this.f79509a;
        boolean z11 = false;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra(EmojiClass.COLUMN_EMOJI_STATUS, -1);
                z10 = intExtra != -1 && (intExtra == 2 || intExtra == 5);
                try {
                    int intExtra2 = intentRegisterReceiver.getIntExtra("level", -1);
                    int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
                    fValueOf = (intExtra2 == -1 || intExtra3 == -1) ? null : Float.valueOf(intExtra2 / intExtra3);
                } catch (IllegalStateException unused) {
                }
            } else {
                fValueOf = null;
                z10 = false;
            }
        } catch (IllegalStateException unused2) {
            z10 = false;
        }
        Double dValueOf = fValueOf != null ? Double.valueOf(fValueOf.doubleValue()) : null;
        if (!z10 || fValueOf == null) {
            i11 = 1;
        } else {
            i11 = ((double) fValueOf.floatValue()) < 0.99d ? 2 : 3;
        }
        if (!C23789h.m30153g() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
            z11 = true;
        }
        long jM30147a = C23789h.m30147a(context);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j10 = jM30147a - memoryInfo.availMem;
        if (j10 <= 0) {
            j10 = 0;
        }
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = statFs.getBlockSize();
        long blockCount = (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
        C25425u.a aVar = new C25425u.a();
        aVar.f87507a = dValueOf;
        aVar.f87508b = i11;
        byte b10 = (byte) (1 | aVar.f87513g);
        aVar.f87509c = z11;
        aVar.f87510d = i10;
        aVar.f87511e = j10;
        aVar.f87512f = blockCount;
        aVar.f87513g = (byte) (((byte) (((byte) (((byte) (b10 | 2)) | 4)) | 8)) | 16);
        return aVar.m31567a();
    }
}
