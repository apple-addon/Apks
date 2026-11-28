package Kc;

import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements h, h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i<?> f10752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f10753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f10754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile e f10755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f10756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Oc.r.a<?> f10757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile f f10758g;

    public A(i iVar, j jVar) {
        this.f10752a = iVar;
        this.f10753b = jVar;
    }

    @Override // Kc.h.a
    public final void a(Ic.f fVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, Ic.a aVar, Ic.f fVar2) {
        this.f10753b.a(fVar, obj, dVar, this.f10757f.f14975c.d(), fVar);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    @Override // Kc.h
    public final boolean b() {
        boolean z10;
        if (this.f10756e == null) {
            if (this.f10755d != null) {
            }
            this.f10755d = null;
            this.f10757f = null;
            z10 = false;
            while (!z10) {
                ArrayList arrayListB = this.f10752a.b();
                int i10 = this.f10754c;
                this.f10754c = i10 + 1;
                this.f10757f = (Oc.r.a) arrayListB.get(i10);
                if (this.f10757f == null) {
                }
            }
            return z10;
        }
        Object obj = this.f10756e;
        this.f10756e = null;
        try {
            if (c(obj)) {
                if (this.f10755d != null || !this.f10755d.b()) {
                    this.f10755d = null;
                    this.f10757f = null;
                    z10 = false;
                    while (!z10 && this.f10754c < this.f10752a.b().size()) {
                        ArrayList arrayListB2 = this.f10752a.b();
                        int i11 = this.f10754c;
                        this.f10754c = i11 + 1;
                        this.f10757f = (Oc.r.a) arrayListB2.get(i11);
                        if (this.f10757f == null && (this.f10752a.f10797p.c(this.f10757f.f14975c.d()) || this.f10752a.c(this.f10757f.f14975c.a()) != null)) {
                            this.f10757f.f14975c.e(this.f10752a.f10796o, new z(this, this.f10757f));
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

    public final boolean c(Object obj) throws Throwable {
        Throwable th2;
        int i10 = p103ed.h.f57232a;
        SystemClock.elapsedRealtimeNanos();
        boolean z10 = false;
        try {
            com.bumptech.glide.load.data.e eVarG = this.f10752a.f10785c.a().g(obj);
            Object objA = eVarG.a();
            Ic.d<X> dVarD = this.f10752a.d(objA);
            g gVar = new g(dVarD, objA, this.f10752a.f10791i);
            Ic.f fVar = this.f10757f.f14973a;
            i<?> iVar = this.f10752a;
            f fVar2 = new f(fVar, iVar.f10795n);
            Mc.a aVarA = iVar.f10790h.a();
            aVarA.c(fVar2, gVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                fVar2.toString();
                obj.toString();
                dVarD.toString();
                SystemClock.elapsedRealtimeNanos();
            }
            if (aVarA.b(fVar2) != null) {
                this.f10758g = fVar2;
                this.f10755d = new e(Collections.singletonList(this.f10757f.f14973a), this.f10752a, this);
                this.f10757f.f14975c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.f10758g);
                obj.toString();
            }
            try {
                this.f10753b.a(this.f10757f.f14973a, eVarG.a(), this.f10757f.f14975c, this.f10757f.f14975c.d(), this.f10757f.f14973a);
                return false;
            } catch (Throwable th3) {
                th2 = th3;
                z10 = true;
                if (z10) {
                    throw th2;
                }
                this.f10757f.f14975c.b();
                throw th2;
            }
        } catch (Throwable th4) {
            th2 = th4;
        }
    }

    @Override // Kc.h
    public final void cancel() {
        Oc.r.a<?> aVar = this.f10757f;
        if (aVar != null) {
            aVar.f14975c.cancel();
        }
    }

    @Override // Kc.h.a
    public final void g(Ic.f fVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, Ic.a aVar) {
        this.f10753b.g(fVar, exc, dVar, this.f10757f.f14975c.d());
    }
}
