package p376Rj;

import com.google.android.exoplayer2.util.Log;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p334Pj.EnumC4675a;
import p376Rj.AbstractC5489d;

/* JADX INFO: renamed from: Rj.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5487b<S extends AbstractC5489d<?>> {

    /* JADX INFO: renamed from: a */
    public S[] f18703a;

    /* JADX INFO: renamed from: b */
    public int f18704b;

    /* JADX INFO: renamed from: c */
    public int f18705c;

    /* JADX INFO: renamed from: d */
    public C5484A f18706d;

    /* JADX INFO: renamed from: b */
    public final C5484A m8114b() {
        C5484A c5484a;
        synchronized (this) {
            c5484a = this.f18706d;
            if (c5484a == null) {
                int i10 = this.f18704b;
                c5484a = new C5484A(1, Log.LOG_LEVEL_OFF, EnumC4675a.DROP_OLDEST);
                c5484a.mo7104a(Integer.valueOf(i10));
                this.f18706d = c5484a;
            }
        }
        return c5484a;
    }

    /* JADX INFO: renamed from: e */
    public final S m8115e() {
        S s10;
        C5484A c5484a;
        synchronized (this) {
            try {
                S[] sArr = this.f18703a;
                if (sArr == null) {
                    sArr = (S[]) mo7111g();
                    this.f18703a = sArr;
                } else if (this.f18704b >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    C19981l.m26524f(objArrCopyOf, "copyOf(...)");
                    this.f18703a = (S[]) ((AbstractC5489d[]) objArrCopyOf);
                    sArr = (S[]) ((AbstractC5489d[]) objArrCopyOf);
                }
                int i10 = this.f18705c;
                do {
                    s10 = sArr[i10];
                    if (s10 == null) {
                        s10 = (S) mo7110f();
                        sArr[i10] = s10;
                    }
                    i10++;
                    if (i10 >= sArr.length) {
                        i10 = 0;
                    }
                } while (!s10.mo7094a(this));
                this.f18705c = i10;
                this.f18704b++;
                c5484a = this.f18706d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c5484a != null) {
            c5484a.m8113w(1);
        }
        return s10;
    }

    /* JADX INFO: renamed from: f */
    public abstract S mo7110f();

    /* JADX INFO: renamed from: g */
    public abstract AbstractC5489d[] mo7111g();

    /* JADX INFO: renamed from: i */
    public final void m8116i(S s10) {
        C5484A c5484a;
        int i10;
        Continuation[] continuationArrMo7095b;
        synchronized (this) {
            try {
                int i11 = this.f18704b - 1;
                this.f18704b = i11;
                c5484a = this.f18706d;
                if (i11 == 0) {
                    this.f18705c = 0;
                }
                C19981l.m26523e(s10, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrMo7095b = s10.mo7095b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation continuation : continuationArrMo7095b) {
            if (continuation != null) {
                continuation.resumeWith(Unit.f64582a);
            }
        }
        if (c5484a != null) {
            c5484a.m8113w(-1);
        }
    }
}
