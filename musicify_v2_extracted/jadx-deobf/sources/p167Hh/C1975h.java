package p167Hh;

import com.apple.android.music.common.views.C12148n0;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p105Eh.EnumC1102c;
import p126Fh.C1434a;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Hh.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1975h<T> implements InterfaceC25925k<T>, InterfaceC0136b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC25925k<? super T> f6377a;

    /* JADX INFO: renamed from: b */
    public final C1434a.e f6378b;

    /* JADX INFO: renamed from: c */
    public final C12148n0 f6379c;

    /* JADX INFO: renamed from: d */
    public InterfaceC0136b f6380d;

    public C1975h(InterfaceC25925k interfaceC25925k, C1434a.e eVar, C12148n0 c12148n0) {
        this.f6377a = interfaceC25925k;
        this.f6378b = eVar;
        this.f6379c = c12148n0;
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b interfaceC0136b) {
        InterfaceC25925k<? super T> interfaceC25925k = this.f6377a;
        try {
            this.f6378b.getClass();
            if (EnumC1101b.m1813p(this.f6380d, interfaceC0136b)) {
                this.f6380d = interfaceC0136b;
                interfaceC25925k.mo1742a(this);
            }
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            interfaceC0136b.dispose();
            this.f6380d = EnumC1101b.DISPOSED;
            interfaceC25925k.mo1742a(EnumC1102c.INSTANCE);
            interfaceC25925k.onError(th2);
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
        InterfaceC0136b interfaceC0136b = this.f6380d;
        EnumC1101b enumC1101b = EnumC1101b.DISPOSED;
        if (interfaceC0136b != enumC1101b) {
            this.f6380d = enumC1101b;
            this.f6377a.mo1743b();
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(T t9) {
        this.f6377a.mo1744c(t9);
    }

    @Override // p017Ah.InterfaceC0136b
    public final void dispose() {
        InterfaceC0136b interfaceC0136b = this.f6380d;
        EnumC1101b enumC1101b = EnumC1101b.DISPOSED;
        if (interfaceC0136b != enumC1101b) {
            this.f6380d = enumC1101b;
            try {
                this.f6379c.run();
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                C7220a.m9702a(th2);
            }
            interfaceC0136b.dispose();
        }
    }

    @Override // p017Ah.InterfaceC0136b
    /* JADX INFO: renamed from: e */
    public final boolean mo318e() {
        return this.f6380d.mo318e();
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable th2) {
        InterfaceC0136b interfaceC0136b = this.f6380d;
        EnumC1101b enumC1101b = EnumC1101b.DISPOSED;
        if (interfaceC0136b == enumC1101b) {
            C7220a.m9702a(th2);
        } else {
            this.f6380d = enumC1101b;
            this.f6377a.onError(th2);
        }
    }
}
