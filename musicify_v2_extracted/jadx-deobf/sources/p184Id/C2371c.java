package p184Id;

import android.content.Context;
import p195J3.C2446B;
import p349Qd.InterfaceC4786a;

/* JADX INFO: renamed from: Id.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2371c extends AbstractC2376h {

    /* JADX INFO: renamed from: a */
    public final Context f7679a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4786a f7680b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC4786a f7681c;

    /* JADX INFO: renamed from: d */
    public final String f7682d;

    public C2371c(Context context, InterfaceC4786a interfaceC4786a, InterfaceC4786a interfaceC4786a2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f7679a = context;
        if (interfaceC4786a == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f7680b = interfaceC4786a;
        if (interfaceC4786a2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f7681c = interfaceC4786a2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f7682d = str;
    }

    @Override // p184Id.AbstractC2376h
    /* JADX INFO: renamed from: a */
    public final Context mo3740a() {
        return this.f7679a;
    }

    @Override // p184Id.AbstractC2376h
    /* JADX INFO: renamed from: b */
    public final String mo3741b() {
        return this.f7682d;
    }

    @Override // p184Id.AbstractC2376h
    /* JADX INFO: renamed from: c */
    public final InterfaceC4786a mo3742c() {
        return this.f7681c;
    }

    @Override // p184Id.AbstractC2376h
    /* JADX INFO: renamed from: d */
    public final InterfaceC4786a mo3743d() {
        return this.f7680b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2376h)) {
            return false;
        }
        AbstractC2376h abstractC2376h = (AbstractC2376h) obj;
        return this.f7679a.equals(abstractC2376h.mo3740a()) && this.f7680b.equals(abstractC2376h.mo3743d()) && this.f7681c.equals(abstractC2376h.mo3742c()) && this.f7682d.equals(abstractC2376h.mo3741b());
    }

    public final int hashCode() {
        return this.f7682d.hashCode() ^ ((((((this.f7679a.hashCode() ^ 1000003) * 1000003) ^ this.f7680b.hashCode()) * 1000003) ^ this.f7681c.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f7679a);
        sb2.append(", wallClock=");
        sb2.append(this.f7680b);
        sb2.append(", monotonicClock=");
        sb2.append(this.f7681c);
        sb2.append(", backendName=");
        return C2446B.m3847a(sb2, this.f7682d, "}");
    }
}
