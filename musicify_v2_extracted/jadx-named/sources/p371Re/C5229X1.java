package p371Re;

import android.os.Bundle;
import android.util.SparseArray;
import p533Zf.InterfaceC8292l;

/* JADX INFO: renamed from: Re.X1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5229X1 implements InterfaceC8292l<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5187O3 f17901a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C5155I1 f17902b;

    public C5229X1(C5155I1 c5155i1, C5187O3 c5187o3) {
        this.f17901a = c5187o3;
        this.f17902b = c5155i1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    @Override // p533Zf.InterfaceC8292l
    /* JADX INFO: renamed from: a */
    public final void mo4236a(Throwable th2) {
        int i10;
        C5155I1 c5155i1 = this.f17902b;
        c5155i1.mo7517g();
        c5155i1.f17654j = false;
        C5198R0 c5198r0 = c5155i1.f18376a;
        if (c5198r0.f17823g.m7745r(null, C5153I.f17566Y0)) {
            String message = th2.getMessage();
            c5155i1.f17638H = false;
            if (message == null) {
                i10 = 2;
            } else if ((th2 instanceof IllegalStateException) || message.contains("garbage collected") || th2.getClass().getSimpleName().equals("ServiceUnavailableException")) {
                if (message.contains("Background")) {
                    c5155i1.f17638H = true;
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
        int i11 = i10 - 1;
        C5187O3 c5187o3 = this.f17901a;
        if (i11 == 0) {
            c5155i1.mo7589j().f18227j.m7869c("registerTriggerAsync failed with retriable error. Will try later. App ID, throwable", C5315m0.m7789m(c5198r0.m7594o().m7642p()), C5315m0.m7789m(th2.toString()));
            c5155i1.f17655k = 1;
            c5155i1.m7461C().add(c5187o3);
            return;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                return;
            }
            c5155i1.mo7589j().f18224f.m7869c("registerTriggerAsync failed. Dropping URI. App ID, Throwable", C5315m0.m7789m(c5198r0.m7594o().m7642p()), th2);
            m7637b();
            c5155i1.f17655k = 1;
            c5155i1.m7466H();
            return;
        }
        c5155i1.m7461C().add(c5187o3);
        if (c5155i1.f17655k > C5153I.f17625u0.m7600a(null).intValue()) {
            c5155i1.f17655k = 1;
            c5155i1.mo7589j().f18227j.m7869c("registerTriggerAsync failed. May try later. App ID, throwable", C5315m0.m7789m(c5198r0.m7594o().m7642p()), C5315m0.m7789m(th2.toString()));
            return;
        }
        c5155i1.mo7589j().f18227j.m7870d("registerTriggerAsync failed. App ID, delay in seconds, throwable", C5315m0.m7789m(c5198r0.m7594o().m7642p()), C5315m0.m7789m(String.valueOf(c5155i1.f17655k)), C5315m0.m7789m(th2.toString()));
        int i12 = c5155i1.f17655k;
        if (c5155i1.f17656l == null) {
            c5155i1.f17656l = new C5245a2(c5155i1, c5198r0);
        }
        c5155i1.f17656l.m7968b(((long) i12) * 1000);
        c5155i1.f17655k <<= 1;
    }

    /* JADX INFO: renamed from: b */
    public final void m7637b() {
        C5155I1 c5155i1 = this.f17902b;
        SparseArray<Long> sparseArrayM7990r = c5155i1.m7964d().m7990r();
        C5187O3 c5187o3 = this.f17901a;
        sparseArrayM7990r.put(c5187o3.f17732c, Long.valueOf(c5187o3.f17731b));
        C5381x0 c5381x0M7964d = c5155i1.m7964d();
        int[] iArr = new int[sparseArrayM7990r.size()];
        long[] jArr = new long[sparseArrayM7990r.size()];
        for (int i10 = 0; i10 < sparseArrayM7990r.size(); i10++) {
            iArr[i10] = sparseArrayM7990r.keyAt(i10);
            jArr[i10] = sparseArrayM7990r.valueAt(i10).longValue();
        }
        Bundle bundle = new Bundle();
        bundle.putIntArray("uriSources", iArr);
        bundle.putLongArray("uriTimestamps", jArr);
        c5381x0M7964d.f18420L.m8019b(bundle);
    }

    @Override // p533Zf.InterfaceC8292l
    public final void onSuccess(Object obj) {
        C5155I1 c5155i1 = this.f17902b;
        c5155i1.mo7517g();
        m7637b();
        c5155i1.f17654j = false;
        c5155i1.f17655k = 1;
        C5315m0 c5315m0Mo7589j = c5155i1.mo7589j();
        c5315m0Mo7589j.f18231y.m7867a(this.f17901a.f17730a, "Successfully registered trigger URI");
        c5155i1.m7466H();
    }
}
