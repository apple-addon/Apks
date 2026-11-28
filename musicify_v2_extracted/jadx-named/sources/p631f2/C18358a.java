package p631f2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import p118F9.C1357c;

/* JADX INFO: renamed from: f2.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"LogConditional"})
public final class C18358a {
    /* JADX INFO: renamed from: a */
    public static void m24460a() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        stackTraceElement.getFileName();
        stackTraceElement.getLineNumber();
    }

    /* JADX INFO: renamed from: b */
    public static String m24461b(Context context, int i10) {
        if (i10 == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i10);
        } catch (Exception unused) {
            return C1357c.m2282a(i10, "?");
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m24462c(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }
}
