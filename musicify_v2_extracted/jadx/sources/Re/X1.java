package Re;

import android.os.Bundle;
import android.util.SparseArray;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class X1 implements Zf.l<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O3 f17672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I1 f17673b;

    public X1(I1 i10, O3 o10) {
        this.f17672a = o10;
        this.f17673b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    @Override // Zf.l
    public final void a(Throwable th2) {
        int i10;
        I1 i11 = this.f17673b;
        i11.g();
        i11.f17431j = false;
        R0 r10 = i11.f18141a;
        if (r10.f17595g.r(null, I.f17345Y0)) {
            String message = th2.getMessage();
            i11.f17415H = false;
            if (message == null) {
                i10 = 2;
            } else if ((th2 instanceof IllegalStateException) || message.contains("garbage collected") || th2.getClass().getSimpleName().equals("ServiceUnavailableException")) {
                if (message.contains("Background")) {
                    i11.f17415H = true;
                }
                i10 = 1;
            } else if (!(th2 instanceof SecurityException) || message.endsWith("READ_DEVICE_CONFIG")) {
                i10 = 2;
            } else {
                i10 = 3;
            }
        } else {
            i10 = 2;
        }
        int i12 = i10 - 1;
        O3 o10 = this.f17672a;
        if (i12 == 0) {
            i11.j().f17994j.c("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", C1947m0.m(r10.o().p()), C1947m0.m(th2.toString()));
            i11.f17432k = 1;
            i11.C().add(o10);
            return;
        }
        if (i12 != 1) {
            if (i12 != 2) {
                return;
            }
            i11.j().f17991f.c("registerTriggerAsync failed. Dropping URI. App ID, Throwable", C1947m0.m(r10.o().p()), th2);
            b();
            i11.f17432k = 1;
            i11.H();
            return;
        }
        i11.C().add(o10);
        if (i11.f17432k > I.f17403u0.a(null).intValue()) {
            i11.f17432k = 1;
            i11.j().f17994j.c("registerTriggerAsync failed. May try later. App ID, throwable", C1947m0.m(r10.o().p()), C1947m0.m(th2.toString()));
            return;
        }
        i11.j().f17994j.d("registerTriggerAsync failed. App ID, delay in seconds, throwable", C1947m0.m(r10.o().p()), C1947m0.m(String.valueOf(i11.f17432k)), C1947m0.m(th2.toString()));
        int i13 = i11.f17432k;
        if (i11.l == null) {
            i11.l = new C1889a2(i11, r10);
        }
        i11.l.b(((long) i13) * 1000);
        i11.f17432k <<= 1;
    }

    public final void b() {
        I1 i10 = this.f17673b;
        SparseArray<Long> sparseArrayR = i10.d().r();
        O3 o10 = this.f17672a;
        sparseArrayR.put(o10.f17506c, Long.valueOf(o10.f17505b));
        C2001x0 c2001x0D = i10.d();
        int[] iArr = new int[sparseArrayR.size()];
        long[] jArr = new long[sparseArrayR.size()];
        for (int i11 = 0; i11 < sparseArrayR.size(); i11++) {
            iArr[i11] = sparseArrayR.keyAt(i11);
            jArr[i11] = sparseArrayR.valueAt(i11).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        c2001x0D.f18185L.b(bundle);
    }

    @Override // Zf.l
    public final void onSuccess(Object obj) {
        I1 i10 = this.f17673b;
        i10.g();
        b();
        i10.f17431j = false;
        i10.f17432k = 1;
        C1947m0 c1947m0J = i10.j();
        c1947m0J.f17997y.a(this.f17672a.f17504a, "Successfully registered trigger URI");
        i10.H();
    }
}
