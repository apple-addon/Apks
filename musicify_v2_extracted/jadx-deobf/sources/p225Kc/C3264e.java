package p225Kc;

import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.File;
import java.util.List;
import p183Ic.EnumC2356a;
import p183Ic.InterfaceC2361f;
import p306Oc.InterfaceC4461r;

/* JADX INFO: renamed from: Kc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3264e implements InterfaceC3267h, InterfaceC16285d.a<Object> {

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC2361f> f10891a;

    /* JADX INFO: renamed from: b */
    public final C3268i<?> f10892b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC3267h.a f10893c;

    /* JADX INFO: renamed from: d */
    public int f10894d = -1;

    /* JADX INFO: renamed from: e */
    public InterfaceC2361f f10895e;

    /* JADX INFO: renamed from: f */
    public List<InterfaceC4461r<File, ?>> f10896f;

    /* JADX INFO: renamed from: g */
    public int f10897g;

    /* JADX INFO: renamed from: h */
    public volatile InterfaceC4461r.a<?> f10898h;

    /* JADX INFO: renamed from: j */
    public File f10899j;

    public C3264e(List<InterfaceC2361f> list, C3268i<?> c3268i, InterfaceC3267h.a aVar) {
        this.f10891a = list;
        this.f10892b = c3268i;
        this.f10893c = aVar;
    }

    @Override // p225Kc.InterfaceC3267h
    /* JADX INFO: renamed from: b */
    public final boolean mo5115b() {
        while (true) {
            List<InterfaceC4461r<File, ?>> list = this.f10896f;
            boolean z10 = false;
            if (list != null && this.f10897g < list.size()) {
                this.f10898h = null;
                while (!z10 && this.f10897g < this.f10896f.size()) {
                    List<InterfaceC4461r<File, ?>> list2 = this.f10896f;
                    int i10 = this.f10897g;
                    this.f10897g = i10 + 1;
                    InterfaceC4461r<File, ?> interfaceC4461r = list2.get(i10);
                    File file = this.f10899j;
                    C3268i<?> c3268i = this.f10892b;
                    this.f10898h = interfaceC4461r.mo6760b(file, c3268i.f10909e, c3268i.f10910f, c3268i.f10913i);
                    if (this.f10898h != null && this.f10892b.m5124c(this.f10898h.f15164c.mo3227a()) != null) {
                        this.f10898h.f15164c.mo3230e(this.f10892b.f10919o, this);
                        z10 = true;
                    }
                }
                return z10;
            }
            int i11 = this.f10894d + 1;
            this.f10894d = i11;
            if (i11 >= this.f10891a.size()) {
                return false;
            }
            InterfaceC2361f interfaceC2361f = this.f10891a.get(this.f10894d);
            C3268i<?> c3268i2 = this.f10892b;
            File fileMo5717b = c3268i2.f10912h.m5153a().mo5717b(new C3265f(interfaceC2361f, c3268i2.f10918n));
            this.f10899j = fileMo5717b;
            if (fileMo5717b != null) {
                this.f10895e = interfaceC2361f;
                this.f10896f = this.f10892b.f10907c.m20096a().m20102f(fileMo5717b);
                this.f10897g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d.a
    /* JADX INFO: renamed from: c */
    public final void mo5120c(Exception exc) {
        this.f10893c.mo5117g(this.f10895e, exc, this.f10898h.f15164c, EnumC2356a.DATA_DISK_CACHE);
    }

    @Override // p225Kc.InterfaceC3267h
    public final void cancel() {
        InterfaceC4461r.a<?> aVar = this.f10898h;
        if (aVar != null) {
            aVar.f15164c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d.a
    /* JADX INFO: renamed from: f */
    public final void mo5121f(Object obj) {
        this.f10893c.mo5114a(this.f10895e, obj, this.f10898h.f15164c, EnumC2356a.DATA_DISK_CACHE, this.f10895e);
    }
}
