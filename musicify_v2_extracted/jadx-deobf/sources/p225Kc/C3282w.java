package p225Kc;

import com.bumptech.glide.C16272h;
import com.bumptech.glide.load.data.InterfaceC16285d;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import p108F.C1199a;
import p183Ic.EnumC2356a;
import p183Ic.InterfaceC2361f;
import p183Ic.InterfaceC2368m;
import p306Oc.C4463t;
import p306Oc.InterfaceC4461r;
import p530Zc.C8270c;
import p622ed.C18278k;

/* JADX INFO: renamed from: Kc.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3282w implements InterfaceC3267h, InterfaceC16285d.a<Object> {

    /* JADX INFO: renamed from: a */
    public final RunnableC3269j f11063a;

    /* JADX INFO: renamed from: b */
    public final C3268i<?> f11064b;

    /* JADX INFO: renamed from: c */
    public int f11065c;

    /* JADX INFO: renamed from: d */
    public int f11066d = -1;

    /* JADX INFO: renamed from: e */
    public InterfaceC2361f f11067e;

    /* JADX INFO: renamed from: f */
    public List<InterfaceC4461r<File, ?>> f11068f;

    /* JADX INFO: renamed from: g */
    public int f11069g;

    /* JADX INFO: renamed from: h */
    public volatile InterfaceC4461r.a<?> f11070h;

    /* JADX INFO: renamed from: j */
    public File f11071j;

    /* JADX INFO: renamed from: k */
    public C3283x f11072k;

    public C3282w(C3268i c3268i, RunnableC3269j runnableC3269j) {
        this.f11064b = c3268i;
        this.f11063a = runnableC3269j;
    }

    @Override // p225Kc.InterfaceC3267h
    /* JADX INFO: renamed from: b */
    public final boolean mo5115b() {
        List list;
        ArrayList arrayListM6794d;
        ArrayList arrayListM5122a = this.f11064b.m5122a();
        boolean z10 = false;
        if (!arrayListM5122a.isEmpty()) {
            C3268i<?> c3268i = this.f11064b;
            C16272h c16272hM20096a = c3268i.f10907c.m20096a();
            Class<?> cls = c3268i.f10908d.getClass();
            Class<?> cls2 = c3268i.f10911g;
            Class<?> cls3 = c3268i.f10915k;
            C8270c c8270c = c16272hM20096a.f53801h;
            C18278k c18278k = (C18278k) ((AtomicReference) c8270c.f28724a).getAndSet(null);
            if (c18278k == null) {
                c18278k = new C18278k(cls, cls2, cls3);
            } else {
                c18278k.f58756a = cls;
                c18278k.f58757b = cls2;
                c18278k.f58758c = cls3;
            }
            synchronized (((C1199a) c8270c.f28725b)) {
                list = (List) ((C1199a) c8270c.f28725b).get(c18278k);
            }
            ((AtomicReference) c8270c.f28724a).set(c18278k);
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                C4463t c4463t = c16272hM20096a.f53794a;
                synchronized (c4463t) {
                    arrayListM6794d = c4463t.f15165a.m6794d(cls);
                }
                Iterator it = arrayListM6794d.iterator();
                while (it.hasNext()) {
                    for (Class cls4 : c16272hM20096a.f53796c.m10809b((Class) it.next(), cls2)) {
                        if (!c16272hM20096a.f53799f.m9894a(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                            arrayList.add(cls4);
                        }
                    }
                }
                C8270c c8270c2 = c16272hM20096a.f53801h;
                List listUnmodifiableList = Collections.unmodifiableList(arrayList);
                synchronized (((C1199a) c8270c2.f28725b)) {
                    ((C1199a) c8270c2.f28725b).put(new C18278k(cls, cls2, cls3), listUnmodifiableList);
                }
                list2 = arrayList;
            }
            if (!list2.isEmpty()) {
                while (true) {
                    List<InterfaceC4461r<File, ?>> list3 = this.f11068f;
                    if (list3 != null && this.f11069g < list3.size()) {
                        this.f11070h = null;
                        while (!z10 && this.f11069g < this.f11068f.size()) {
                            List<InterfaceC4461r<File, ?>> list4 = this.f11068f;
                            int i10 = this.f11069g;
                            this.f11069g = i10 + 1;
                            InterfaceC4461r<File, ?> interfaceC4461r = list4.get(i10);
                            File file = this.f11071j;
                            C3268i<?> c3268i2 = this.f11064b;
                            this.f11070h = interfaceC4461r.mo6760b(file, c3268i2.f10909e, c3268i2.f10910f, c3268i2.f10913i);
                            if (this.f11070h != null && this.f11064b.m5124c(this.f11070h.f15164c.mo3227a()) != null) {
                                this.f11070h.f15164c.mo3230e(this.f11064b.f10919o, this);
                                z10 = true;
                            }
                        }
                        return z10;
                    }
                    int i11 = this.f11066d + 1;
                    this.f11066d = i11;
                    if (i11 >= list2.size()) {
                        int i12 = this.f11065c + 1;
                        this.f11065c = i12;
                        if (i12 >= arrayListM5122a.size()) {
                            break;
                        }
                        this.f11066d = 0;
                    }
                    InterfaceC2361f interfaceC2361f = (InterfaceC2361f) arrayListM5122a.get(this.f11065c);
                    Class cls5 = (Class) list2.get(this.f11066d);
                    InterfaceC2368m<Z> interfaceC2368mM5126e = this.f11064b.m5126e(cls5);
                    C3268i<?> c3268i3 = this.f11064b;
                    this.f11072k = new C3283x(c3268i3.f10907c.f53782a, interfaceC2361f, c3268i3.f10918n, c3268i3.f10909e, c3268i3.f10910f, interfaceC2368mM5126e, cls5, c3268i3.f10913i);
                    File fileMo5717b = c3268i3.f10912h.m5153a().mo5717b(this.f11072k);
                    this.f11071j = fileMo5717b;
                    if (fileMo5717b != null) {
                        this.f11067e = interfaceC2361f;
                        this.f11068f = this.f11064b.f10907c.m20096a().m20102f(fileMo5717b);
                        this.f11069g = 0;
                    }
                }
            } else if (!File.class.equals(this.f11064b.f10915k)) {
                throw new IllegalStateException("Failed to find any load path from " + this.f11064b.f10908d.getClass() + " to " + this.f11064b.f10915k);
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d.a
    /* JADX INFO: renamed from: c */
    public final void mo5120c(Exception exc) {
        this.f11063a.mo5117g(this.f11072k, exc, this.f11070h.f15164c, EnumC2356a.RESOURCE_DISK_CACHE);
    }

    @Override // p225Kc.InterfaceC3267h
    public final void cancel() {
        InterfaceC4461r.a<?> aVar = this.f11070h;
        if (aVar != null) {
            aVar.f15164c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16285d.a
    /* JADX INFO: renamed from: f */
    public final void mo5121f(Object obj) {
        this.f11063a.mo5114a(this.f11067e, obj, this.f11070h.f15164c, EnumC2356a.RESOURCE_DISK_CACHE, this.f11072k);
    }
}
