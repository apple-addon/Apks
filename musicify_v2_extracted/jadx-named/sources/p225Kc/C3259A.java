package p225Kc;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.data.InterfaceC16285d;
import com.bumptech.glide.load.data.InterfaceC16286e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import p183Ic.EnumC2356a;
import p183Ic.InterfaceC2359d;
import p183Ic.InterfaceC2361f;
import p265Mc.InterfaceC3694a;
import p306Oc.InterfaceC4461r;
import p622ed.C18275h;

/* JADX INFO: renamed from: Kc.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3259A implements InterfaceC3267h, InterfaceC3267h.a {

    /* JADX INFO: renamed from: a */
    public final C3268i<?> f10874a;

    /* JADX INFO: renamed from: b */
    public final RunnableC3269j f10875b;

    /* JADX INFO: renamed from: c */
    public volatile int f10876c;

    /* JADX INFO: renamed from: d */
    public volatile C3264e f10877d;

    /* JADX INFO: renamed from: e */
    public volatile Object f10878e;

    /* JADX INFO: renamed from: f */
    public volatile InterfaceC4461r.a<?> f10879f;

    /* JADX INFO: renamed from: g */
    public volatile C3265f f10880g;

    public C3259A(C3268i c3268i, RunnableC3269j runnableC3269j) {
        this.f10874a = c3268i;
        this.f10875b = runnableC3269j;
    }

    @Override // p225Kc.InterfaceC3267h.a
    /* JADX INFO: renamed from: a */
    public final void mo5114a(InterfaceC2361f interfaceC2361f, Object obj, InterfaceC16285d<?> interfaceC16285d, EnumC2356a enumC2356a, InterfaceC2361f interfaceC2361f2) {
        this.f10875b.mo5114a(interfaceC2361f, obj, interfaceC16285d, this.f10879f.f15164c.mo3229d(), interfaceC2361f);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    @Override // p225Kc.InterfaceC3267h
    /* JADX INFO: renamed from: b */
    public final boolean mo5115b() {
        boolean z10;
        if (this.f10878e == null) {
            if (this.f10877d != null) {
            }
            this.f10877d = null;
            this.f10879f = null;
            z10 = false;
            while (!z10) {
                ArrayList arrayListM5123b = this.f10874a.m5123b();
                int i10 = this.f10876c;
                this.f10876c = i10 + 1;
                this.f10879f = (InterfaceC4461r.a) arrayListM5123b.get(i10);
                if (this.f10879f == null) {
                }
            }
            return z10;
        }
        Object obj = this.f10878e;
        this.f10878e = null;
        try {
            if (m5116c(obj)) {
                if (this.f10877d != null || !this.f10877d.mo5115b()) {
                    this.f10877d = null;
                    this.f10879f = null;
                    z10 = false;
                    while (!z10 && this.f10876c < this.f10874a.m5123b().size()) {
                        ArrayList arrayListM5123b2 = this.f10874a.m5123b();
                        int i11 = this.f10876c;
                        this.f10876c = i11 + 1;
                        this.f10879f = (InterfaceC4461r.a) arrayListM5123b2.get(i11);
                        if (this.f10879f == null && (this.f10874a.f10920p.mo5144c(this.f10879f.f15164c.mo3229d()) || this.f10874a.m5124c(this.f10879f.f15164c.mo3227a()) != null)) {
                            this.f10879f.f15164c.mo3230e(this.f10874a.f10919o, new C3285z(this, this.f10879f));
                            z10 = true;
                        }
                    }
                    return z10;
                }
            }
        } catch (IOException unused) {
            Log.isLoggable("SourceGenerator", 3);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5116c(Object obj) throws Throwable {
        Throwable th2;
        int i10 = C18275h.f58749a;
        SystemClock.elapsedRealtimeNanos();
        boolean z10 = false;
        try {
            InterfaceC16286e interfaceC16286eM20103g = this.f10874a.f10907c.m20096a().m20103g(obj);
            Object objMo8458a = interfaceC16286eM20103g.mo8458a();
            InterfaceC2359d<X> interfaceC2359dM5125d = this.f10874a.m5125d(objMo8458a);
            C3266g c3266g = new C3266g(interfaceC2359dM5125d, objMo8458a, this.f10874a.f10913i);
            InterfaceC2361f interfaceC2361f = this.f10879f.f15162a;
            C3268i<?> c3268i = this.f10874a;
            C3265f c3265f = new C3265f(interfaceC2361f, c3268i.f10918n);
            InterfaceC3694a interfaceC3694aM5153a = c3268i.f10912h.m5153a();
            interfaceC3694aM5153a.mo5718c(c3265f, c3266g);
            if (Log.isLoggable("SourceGenerator", 2)) {
                c3265f.toString();
                obj.toString();
                interfaceC2359dM5125d.toString();
                SystemClock.elapsedRealtimeNanos();
            }
            if (interfaceC3694aM5153a.mo5717b(c3265f) != null) {
                this.f10880g = c3265f;
                this.f10877d = new C3264e(Collections.singletonList(this.f10879f.f15162a), this.f10874a, this);
                this.f10879f.f15164c.mo3228b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.f10880g);
                obj.toString();
            }
            try {
                this.f10875b.mo5114a(this.f10879f.f15162a, interfaceC16286eM20103g.mo8458a(), this.f10879f.f15164c, this.f10879f.f15164c.mo3229d(), this.f10879f.f15162a);
                return false;
            } catch (Throwable th3) {
                th2 = th3;
                z10 = true;
                if (z10) {
                    throw th2;
                }
                this.f10879f.f15164c.mo3228b();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    @Override // p225Kc.InterfaceC3267h
    public final void cancel() {
        InterfaceC4461r.a<?> aVar = this.f10879f;
        if (aVar != null) {
            aVar.f15164c.cancel();
        }
    }

    @Override // p225Kc.InterfaceC3267h.a
    /* JADX INFO: renamed from: g */
    public final void mo5117g(InterfaceC2361f interfaceC2361f, Exception exc, InterfaceC16285d<?> interfaceC16285d, EnumC2356a enumC2356a) {
        this.f10875b.mo5117g(interfaceC2361f, exc, interfaceC16285d, this.f10879f.f15164c.mo3229d());
    }
}
