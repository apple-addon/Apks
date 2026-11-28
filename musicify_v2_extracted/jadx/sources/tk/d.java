package tk;

import Gj.A;
import Gj.B;
import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f76320a = new d();

    @Override // java.util.logging.Handler
    public final void publish(LogRecord record) {
        int i10;
        int iMin;
        l.g(record, "record");
        CopyOnWriteArraySet<Logger> copyOnWriteArraySet = c.f76318a;
        String loggerName = record.getLoggerName();
        l.f(loggerName, "record.loggerName");
        int iIntValue = record.getLevel().intValue();
        Level level = Level.INFO;
        if (iIntValue > level.intValue()) {
            i10 = 5;
        } else {
            i10 = record.getLevel().intValue() == level.intValue() ? 4 : 3;
        }
        String message = record.getMessage();
        l.f(message, "record.message");
        Throwable thrown = record.getThrown();
        String strQ0 = c.f76319b.get(loggerName);
        if (strQ0 == null) {
            strQ0 = B.q0(23, loggerName);
        }
        if (Log.isLoggable(strQ0, i10)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i11 = 0;
            while (i11 < length) {
                int iN = A.N(message, '\n', i11, 4);
                if (iN == -1) {
                    iN = length;
                }
                while (true) {
                    iMin = Math.min(iN, i11 + 4000);
                    String strSubstring = message.substring(i11, iMin);
                    l.f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i10, strQ0, strSubstring);
                    if (iMin >= iN) {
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
