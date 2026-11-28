package p443vg;

import A.b;
import A3.f;
import Dg.h;
import Eg.a;
import Eg.d;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import p501yg.F;
import p501yg.o;
import p501yg.p;
import p501yg.q;
import p501yg.s;
import p501yg.u;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class B {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashMap f77745f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f77746g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f77747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f77748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C6346a f77749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f77750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f77751e;

    static {
        HashMap map = new HashMap();
        f77745f = map;
        b.f(5, map, "armeabi", 6, "armeabi-v7a");
        b.f(9, map, "arm64-v8a", 0, "x86");
        map.put("x86_64", 1);
        Locale locale = Locale.US;
        f77746g = "Crashlytics Android SDK/19.4.1";
    }

    public B(Context context, K k10, C6346a c6346a, a aVar, h hVar) {
        this.f77747a = context;
        this.f77748b = k10;
        this.f77749c = c6346a;
        this.f77750d = aVar;
        this.f77751e = hVar;
    }

    public static p c(d dVar, int i10) {
        String str = dVar.f3392b;
        int i11 = 0;
        StackTraceElement[] stackTraceElementArr = dVar.f3393c;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        d dVar2 = dVar.f3394d;
        if (i10 >= 8) {
            for (d dVar3 = dVar2; dVar3 != null; dVar3 = dVar3.f3394d) {
                i11++;
            }
        }
        int i12 = i11;
        List listD = d(stackTraceElementArr, 4);
        if (listD == null) {
            throw new NullPointerException("Null frames");
        }
        byte b10 = (byte) (0 | 1);
        p pVarC = null;
        if (dVar2 != null && i12 == 0) {
            pVarC = c(dVar2, i10 + 1);
        }
        p pVar = pVarC;
        if (b10 == 1) {
            return new p(str, dVar.f3391a, listD, pVar, i12);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b10 & 1) == 0) {
            sb2.append(" overflowCount");
        }
        throw new IllegalStateException(f.d("Missing required properties:", sb2));
    }

    public static List d(StackTraceElement[] stackTraceElementArr, int i10) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            s.a aVar = new s.a();
            aVar.f85589e = i10;
            aVar.f85590f = (byte) (aVar.f85590f | 4);
            long lineNumber = 0;
            long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                lineNumber = stackTraceElement.getLineNumber();
            }
            aVar.f85585a = jMax;
            byte b10 = (byte) (aVar.f85590f | 1);
            aVar.f85590f = b10;
            if (str == null) {
                throw new NullPointerException("Null symbol");
            }
            aVar.f85586b = str;
            aVar.f85587c = fileName;
            aVar.f85588d = lineNumber;
            aVar.f85590f = (byte) (b10 | 2);
            arrayList.add(aVar.a());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static q e() {
        byte b10 = (byte) 1;
        if (b10 == 1) {
            return new q("0", "0", 0L);
        }
        StringBuilder sb2 = new StringBuilder();
        if (b10 == 0) {
            sb2.append(" address");
        }
        throw new IllegalStateException(f.d("Missing required properties:", sb2));
    }

    public final List<F.e.d.a.b.AbstractC0899a> a() {
        byte b10 = (byte) (((byte) (0 | 1)) | 2);
        C6346a c6346a = this.f77749c;
        String str = c6346a.f77798e;
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        if (b10 == 3) {
            return Collections.singletonList(new o(str, 0L, 0L, c6346a.f77795b));
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b10 & 1) == 0) {
            sb2.append(" baseAddress");
        }
        if ((b10 & 2) == 0) {
            sb2.append(" size");
        }
        throw new IllegalStateException(f.d("Missing required properties:", sb2));
    }

    public final u b(int i10) {
        boolean z10;
        Float fValueOf;
        int i11;
        Context context = this.f77747a;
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
        if (!C6353h.g() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
            z11 = true;
        }
        long jA = C6353h.a(context);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j10 = jA - memoryInfo.availMem;
        if (j10 <= 0) {
            j10 = 0;
        }
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = statFs.getBlockSize();
        long blockCount = (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
        u.a aVar = new u.a();
        aVar.f85606a = dValueOf;
        aVar.f85607b = i11;
        byte b10 = (byte) (1 | aVar.f85612g);
        aVar.f85608c = z11;
        aVar.f85609d = i10;
        aVar.f85610e = j10;
        aVar.f85611f = blockCount;
        aVar.f85612g = (byte) (((byte) (((byte) (((byte) (b10 | 2)) | 4)) | 8)) | 16);
        return aVar.a();
    }
}
