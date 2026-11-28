package p539a0;

import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p356R.C4907d;
import p419U0.C6546f;
import p438V0.AbstractC6974U;
import p438V0.InterfaceC6991f0;

/* JADX INFO: renamed from: a0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8358a implements InterfaceC6991f0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8359b f29036a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC8359b f29037b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC8359b f29038c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC8359b f29039d;

    public AbstractC8358a(InterfaceC8359b interfaceC8359b, InterfaceC8359b interfaceC8359b2, InterfaceC8359b interfaceC8359b3, InterfaceC8359b interfaceC8359b4) {
        this.f29036a = interfaceC8359b;
        this.f29037b = interfaceC8359b2;
        this.f29038c = interfaceC8359b3;
        this.f29039d = interfaceC8359b4;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ AbstractC8358a m10880c(AbstractC8358a abstractC8358a, InterfaceC8359b interfaceC8359b, InterfaceC8359b interfaceC8359b2, InterfaceC8359b interfaceC8359b3, InterfaceC8359b interfaceC8359b4, int i10) {
        if ((i10 & 1) != 0) {
            interfaceC8359b = abstractC8358a.f29036a;
        }
        if ((i10 & 2) != 0) {
            interfaceC8359b2 = abstractC8358a.f29037b;
        }
        if ((i10 & 4) != 0) {
            interfaceC8359b3 = abstractC8358a.f29038c;
        }
        if ((i10 & 8) != 0) {
            interfaceC8359b4 = abstractC8358a.f29039d;
        }
        return abstractC8358a.mo10881b(interfaceC8359b, interfaceC8359b2, interfaceC8359b3, interfaceC8359b4);
    }

    @Override // p438V0.InterfaceC6991f0
    /* JADX INFO: renamed from: a */
    public final AbstractC6974U mo4869a(long j10, EnumC4300n enumC4300n, InterfaceC4289c interfaceC4289c) {
        float fMo10883a = this.f29036a.mo10883a(j10, interfaceC4289c);
        float fMo10883a2 = this.f29037b.mo10883a(j10, interfaceC4289c);
        float fMo10883a3 = this.f29038c.mo10883a(j10, interfaceC4289c);
        float fMo10883a4 = this.f29039d.mo10883a(j10, interfaceC4289c);
        float fM8834c = C6546f.m8834c(j10);
        float f10 = fMo10883a + fMo10883a4;
        if (f10 > fM8834c) {
            float f11 = fM8834c / f10;
            fMo10883a *= f11;
            fMo10883a4 *= f11;
        }
        float f12 = fMo10883a2 + fMo10883a3;
        if (f12 > fM8834c) {
            float f13 = fM8834c / f12;
            fMo10883a2 *= f13;
            fMo10883a3 *= f13;
        }
        if (fMo10883a < 0.0f || fMo10883a2 < 0.0f || fMo10883a3 < 0.0f || fMo10883a4 < 0.0f) {
            C4907d.m7139a("Corner size in Px can't be negative(topStart = " + fMo10883a + ", topEnd = " + fMo10883a2 + ", bottomEnd = " + fMo10883a3 + ", bottomStart = " + fMo10883a4 + ")!");
        }
        return mo10882d(j10, fMo10883a, fMo10883a2, fMo10883a3, fMo10883a4, enumC4300n);
    }

    /* JADX INFO: renamed from: b */
    public abstract C8364g mo10881b(InterfaceC8359b interfaceC8359b, InterfaceC8359b interfaceC8359b2, InterfaceC8359b interfaceC8359b3, InterfaceC8359b interfaceC8359b4);

    /* JADX INFO: renamed from: d */
    public abstract AbstractC6974U mo10882d(long j10, float f10, float f11, float f12, float f13, EnumC4300n enumC4300n);
}
