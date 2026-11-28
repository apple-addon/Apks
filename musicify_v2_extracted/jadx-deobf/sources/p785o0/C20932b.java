package p785o0;

import com.google.android.exoplayer2.util.Log;
import p295O1.C4287a;
import p558b0.C9697l1;
import p902ui.C23539j;

/* JADX INFO: renamed from: o0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20932b {
    /* JADX INFO: renamed from: a */
    public static final long m27519a(float f10, int i10, long j10, boolean z10) {
        int iM6453h = ((z10 || i10 == 2 || i10 == 4 || i10 == 5) && C4287a.m6449d(j10)) ? C4287a.m6453h(j10) : Log.LOG_LEVEL_OFF;
        if (C4287a.m6455j(j10) != iM6453h) {
            iM6453h = C23539j.m29860h(C9697l1.m14029a(f10), C4287a.m6455j(j10), iM6453h);
        }
        return C4287a.a.m6458b(0, iM6453h, 0, C4287a.m6452g(j10));
    }
}
