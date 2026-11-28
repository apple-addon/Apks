package Rj;

import Rj.d;
import com.google.android.exoplayer2.util.Log;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: Rj.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC2044b<S extends d<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public S[] f18462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18463b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18464c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public A f18465d;

    public final A b() {
        A a10;
        synchronized (this) {
            a10 = this.f18465d;
            if (a10 == null) {
                int i10 = this.f18463b;
                a10 = new A(1, Log.LOG_LEVEL_OFF, Pj.a.DROP_OLDEST);
                a10.a(Integer.valueOf(i10));
                this.f18465d = a10;
            }
        }
        return a10;
    }

    public final S e() {
        S s10;
        A a10;
        synchronized (this) {
            try {
                S[] sArr = this.f18462a;
                if (sArr == null) {
                    sArr = (S[]) g();
                    this.f18462a = sArr;
                } else if (this.f18463b >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    kotlin.jvm.internal.l.f(objArrCopyOf, "copyOf(...)");
                    this.f18462a = (S[]) ((d[]) objArrCopyOf);
                    sArr = (S[]) ((d[]) objArrCopyOf);
                }
                int i10 = this.f18464c;
                do {
                    s10 = sArr[i10];
                    if (s10 == null) {
                        s10 = (S) f();
                        sArr[i10] = s10;
                    }
                    i10++;
                    if (i10 >= sArr.length) {
                        i10 = 0;
                    }
                } while (!s10.a(this));
                this.f18464c = i10;
                this.f18463b++;
                a10 = this.f18465d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (a10 != null) {
            a10.w(1);
        }
        return s10;
    }

    public abstract S f();

    public abstract d[] g();

    public final void i(S s10) {
        A a10;
        int i10;
        Continuation[] continuationArrB;
        synchronized (this) {
            try {
                int i11 = this.f18463b - 1;
                this.f18463b = i11;
                a10 = this.f18465d;
                if (i11 == 0) {
                    this.f18464c = 0;
                }
                kotlin.jvm.internal.l.e(s10, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrB = s10.b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation continuation : continuationArrB) {
            if (continuation != null) {
                continuation.resumeWith(Unit.f62964a);
            }
        }
        if (a10 != null) {
            a10.w(-1);
        }
    }
}
