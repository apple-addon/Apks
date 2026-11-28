package tk;

import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1709B;

/* JADX INFO: renamed from: tk.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23373d extends Handler {

    /* JADX INFO: renamed from: a */
    public static final C23373d f78066a = new C23373d();

    @Override // java.util.logging.Handler
    public final void publish(LogRecord record) {
        int i10;
        int iMin;
        C19981l.m26525g(record, "record");
        CopyOnWriteArraySet<Logger> copyOnWriteArraySet = C23372c.f78064a;
        String loggerName = record.getLoggerName();
        C19981l.m26524f(loggerName, "record.loggerName");
        int iIntValue = record.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i10 = 5;
        } else {
            i10 = record.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = record.getMessage();
        C19981l.m26524f(message, "record.message");
        Throwable thrown = record.getThrown();
        String strM2886q0 = C23372c.f78065b.get(loggerName);
        if (strM2886q0 == null) {
            strM2886q0 = C1709B.m2886q0(23, loggerName);
        }
        if (Log.isLoggable(strM2886q0, i10)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i11 = 0;
            while (i11 < length) {
                int iM2857N = C1708A.m2857N(message, '\n', i11, 4);
                if (iM2857N == -1) {
                    iM2857N = length;
                }
                while (true) {
                    iMin = Math.min(iM2857N, i11 + 4000);
                    String strSubstring = message.substring(i11, iMin);
                    C19981l.m26524f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i10, strM2886q0, strSubstring);
                    if (iMin >= iM2857N) {
                        break;
                    } else {
                        i11 = iMin;
                    }
                }
                i11 = iMin + 1;
            }
        }
    }

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }
}
