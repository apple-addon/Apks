package p312p1;

import O1.s;
import android.view.View;
import com.apple.android.music.library3.librarypin.q;
import java.util.WeakHashMap;
import kotlin.coroutines.Continuation;
import p154h1.a;
import p242la.C5335f0;
import p468x2.C6769m;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class M0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f67819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C6769m f67820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f67821c;

    public M0(View view) {
        this.f67819a = view;
        C6769m c6769m = new C6769m(view);
        c6769m.g(true);
        this.f67820b = c6769m;
        this.f67821c = new int[2];
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        E.d.l(view, true);
    }

    @Override // p154h1.a
    public final Object F1(long j10, Continuation<? super s> continuation) {
        float fB = s.b(j10) * (-1.0f);
        float fC = s.c(j10) * (-1.0f);
        C6769m c6769m = this.f67820b;
        if (!c6769m.b(fB, fC) && !c6769m.a(s.b(j10) * (-1.0f), s.c(j10) * (-1.0f), true)) {
            j10 = 0;
        }
        return new s(j10);
    }

    @Override // p154h1.a
    public final long V(int i10, long j10) {
        if (!this.f67820b.h(q.b(j10), (i10 == 1 ? 1 : 0) ^ 1)) {
            return 0L;
        }
        int[] iArr = this.f67821c;
        C5335f0.w(0, iArr);
        int iH = q.h(Float.intBitsToFloat((int) (j10 >> 32)));
        int iH2 = q.h(Float.intBitsToFloat((int) (4294967295L & j10)));
        this.f67820b.c(iH, iH2, (i10 == 1 ? 1 : 0) ^ 1, this.f67821c, null);
        return q.c(j10, iArr, iH, iH2);
    }

    @Override // p154h1.a
    public final long w0(int i10, long j10, long j11) {
        if (!this.f67820b.h(q.b(j11), (i10 == 1 ? 1 : 0) ^ 1)) {
            return 0L;
        }
        int[] iArr = this.f67821c;
        C5335f0.w(0, iArr);
        int iH = q.h(Float.intBitsToFloat((int) (j11 >> 32)));
        int iH2 = q.h(Float.intBitsToFloat((int) (j11 & 4294967295L)));
        this.f67820b.d(q.h(Float.intBitsToFloat((int) (j10 >> 32))), q.h(Float.intBitsToFloat((int) (j10 & 4294967295L))), iH, iH2, null, (i10 == 1 ? 1 : 0) ^ 1, this.f67821c);
        return q.c(j11, iArr, iH, iH2);
    }

    @Override // p154h1.a
    public final Object z(long j10, long j11, Continuation<? super s> continuation) {
        C6769m c6769m = this.f67820b;
        if (c6769m.f(0)) {
            c6769m.i(0);
        }
        if (c6769m.f(1)) {
            c6769m.i(1);
        }
        return new s(0L);
    }
}
