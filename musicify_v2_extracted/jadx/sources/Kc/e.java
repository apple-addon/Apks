package Kc;

import java.io.File;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements h, com.bumptech.glide.load.data.d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<Ic.f> f10769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i<?> f10770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h.a f10771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10772d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ic.f f10773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<Oc.r<File, ?>> f10774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Oc.r.a<?> f10776h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public File f10777j;

    public e(List<Ic.f> list, i<?> iVar, h.a aVar) {
        this.f10769a = list;
        this.f10770b = iVar;
        this.f10771c = aVar;
    }

    @Override // Kc.h
    public final boolean b() {
        while (true) {
            List<Oc.r<File, ?>> list = this.f10774f;
            boolean z10 = false;
            if (list != null && this.f10775g < list.size()) {
                this.f10776h = null;
                while (!z10 && this.f10775g < this.f10774f.size()) {
                    List<Oc.r<File, ?>> list2 = this.f10774f;
                    int i10 = this.f10775g;
                    this.f10775g = i10 + 1;
                    Oc.r<File, ?> rVar = list2.get(i10);
                    File file = this.f10777j;
                    i<?> iVar = this.f10770b;
                    this.f10776h = rVar.b(file, iVar.f10787e, iVar.f10788f, iVar.f10791i);
                    if (this.f10776h != null && this.f10770b.c(this.f10776h.f14975c.a()) != null) {
                        this.f10776h.f14975c.e(this.f10770b.f10796o, this);
                        z10 = true;
                    }
                }
                return z10;
            }
            int i11 = this.f10772d + 1;
            this.f10772d = i11;
            if (i11 >= this.f10769a.size()) {
                return false;
            }
            Ic.f fVar = this.f10769a.get(this.f10772d);
            i<?> iVar2 = this.f10770b;
            File fileB = iVar2.f10790h.a().b(new f(fVar, iVar2.f10795n));
            this.f10777j = fileB;
            if (fileB != null) {
                this.f10773e = fVar;
                this.f10774f = this.f10770b.f10785c.a().f(fileB);
                this.f10775g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void c(Exception exc) {
        this.f10771c.g(this.f10773e, exc, this.f10776h.f14975c, Ic.a.DATA_DISK_CACHE);
    }

    @Override // Kc.h
    public final void cancel() {
        Oc.r.a<?> aVar = this.f10776h;
        if (aVar != null) {
            aVar.f14975c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void f(Object obj) {
        this.f10771c.a(this.f10773e, obj, this.f10776h.f14975c, Ic.a.DATA_DISK_CACHE, this.f10773e);
    }
}
