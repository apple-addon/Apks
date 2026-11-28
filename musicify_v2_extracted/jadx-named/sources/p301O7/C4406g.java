package p301O7;

import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;
import p017Ah.InterfaceC0136b;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25917c;
import p1000zh.AbstractC25927m;
import p1000zh.InterfaceC25929o;
import p1003zk.InterfaceC25950b;
import p1003zk.InterfaceC25951c;
import p105Eh.EnumC1101b;
import p126Fh.C1434a;
import p167Hh.C1976i;
import p188Ih.C2412j;
import p196J4.C2580I0;
import p196J4.C2657X3;
import p250Lh.C3542a;
import p250Lh.C3543b;
import p250Lh.C3544c;
import p259M6.C3651d;
import p280N6.C3913a;
import p280N6.C3914b;
import p280N6.C3918f;
import p280N6.C3921i;
import p280N6.InterfaceC3919g;
import p311Oh.C4509f;
import p311Oh.InterfaceC4516m;
import p475Wh.C7482a;
import p494Xh.C7846b;
import p603dc.C18088c;
import p689i7.C19116a;
import p911v6.C23670a;
import p979yh.C25431a;

/* JADX INFO: renamed from: O7.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4406g implements InterfaceC0873e<MediaLibrary.MediaLibraryState> {

    /* JADX INFO: renamed from: f */
    public static volatile C4406g f14979f;

    /* JADX INFO: renamed from: a */
    public C1976i f14980a;

    /* JADX INFO: renamed from: b */
    public InterfaceC0136b f14981b;

    /* JADX INFO: renamed from: c */
    public C4404e[] f14982c;

    /* JADX INFO: renamed from: d */
    public int f14983d = 0;

    /* JADX INFO: renamed from: e */
    public final C7846b f14984e = new C7846b();

    /* JADX INFO: renamed from: O7.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements InterfaceC25929o<List<C23670a.a>> {
        public a() {
        }

        @Override // p1000zh.InterfaceC25929o
        /* JADX INFO: renamed from: a */
        public final void mo1545a(InterfaceC0136b interfaceC0136b) {
            C4406g.this.f14981b = interfaceC0136b;
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable th2) {
            th2.printStackTrace();
            C4406g.this.m6737g();
        }

        @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
        public final void onSuccess(Object obj) {
            List list = (List) obj;
            list.size();
            C4406g c4406g = C4406g.this;
            c4406g.f14983d = 2;
            if (!list.isEmpty()) {
                C18088c.m24076c(new C4401b("FOUND " + list.size() + " corrupted artwork instances"));
            }
            C7846b c7846b = c4406g.f14984e;
            int i10 = c4406g.f14983d;
            int size = list.size();
            list.size();
            c7846b.mo1744c(new C4403d(i10, size, list));
        }
    }

    /* JADX INFO: renamed from: a */
    public static LinkedList m6731a(C23670a c23670a) {
        LinkedList linkedList = new LinkedList();
        for (C3651d c3651d : c23670a.f79151a.keySet()) {
            Vector<C23670a.a> vectorM30043a = c23670a.m30043a(c3651d);
            for (int i10 = 0; i10 < vectorM30043a.size(); i10++) {
                C23670a.a aVar = vectorM30043a.get(i10);
                aVar.f79155d = c3651d.f12459a.get().itemID();
                c3651d.toString();
                ArtworkVariantType artworkVariantType = aVar.f79154c;
                Objects.toString(artworkVariantType);
                if (artworkVariantType == ArtworkVariantType.DEFAULT) {
                    linkedList.add(aVar);
                }
            }
        }
        return linkedList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    /* JADX INFO: renamed from: b */
    public static LinkedList m6732b(AbstractC10525l abstractC10525l) {
        File[] fileArrListFiles;
        boolean zM25332j;
        boolean z10;
        LinkedList linkedList = new LinkedList();
        if (abstractC10525l != null) {
            int itemCount = abstractC10525l.getItemCount();
            Objects.toString(abstractC10525l.f38420a);
            for (int i10 = 0; i10 < itemCount; i10++) {
                CollectionItemView itemAtIndex = abstractC10525l.getItemAtIndex(i10);
                boolean z11 = true;
                if (C19116a.m25331i(itemAtIndex.getPersistentId())) {
                    long persistentId = itemAtIndex.getPersistentId();
                    if (persistentId == 0) {
                        z10 = false;
                        break;
                    }
                    File fileM25325c = C19116a.m25325c(persistentId);
                    if (!fileM25325c.exists() || (fileArrListFiles = fileM25325c.listFiles()) == null || fileArrListFiles.length <= 0) {
                        z10 = false;
                        break;
                    }
                    int i11 = 0;
                    while (true) {
                        if (i11 >= fileArrListFiles.length) {
                            z10 = false;
                            break;
                        }
                        File file = fileArrListFiles[i11];
                        if (file == null || !file.canRead()) {
                            zM25332j = true;
                        } else {
                            try {
                                String name = file.getName();
                                zM25332j = (name.endsWith(".jpg") || name.endsWith(".jpeg")) ? C19116a.m25332j(file) : false;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                                zM25332j = true;
                            }
                        }
                        if (zM25332j) {
                            z10 = true;
                            break;
                        }
                        i11++;
                    }
                    boolean zM25330h = C19116a.m25330h(itemAtIndex.getPersistentId());
                    if (z10 || !zM25330h) {
                        itemAtIndex.getContentType();
                        itemAtIndex.getPersistentId();
                    } else {
                        itemAtIndex.getContentType();
                        itemAtIndex.getPersistentId();
                        z11 = false;
                    }
                } else {
                    itemAtIndex.getContentType();
                    itemAtIndex.getPersistentId();
                }
                if (z11) {
                    linkedList.add(C3651d.m5646a(itemAtIndex));
                }
            }
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: c */
    public static C4406g m6733c() {
        if (f14979f == null) {
            synchronized (C4406g.class) {
                f14979f = new C4406g();
            }
        }
        return f14979f;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(MediaLibrary.MediaLibraryState mediaLibraryState) throws Throwable {
        MediaLibrary.MediaLibraryState mediaLibraryState2 = mediaLibraryState;
        Objects.toString(mediaLibraryState2);
        if (mediaLibraryState2 == MediaLibrary.MediaLibraryState.INITIALIZED) {
            m6736f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final void m6734d(List<C23670a.a> list) {
        C7846b c7846b = this.f14984e;
        if (list == null || list.isEmpty()) {
            this.f14983d = 4;
            c7846b.mo1744c(new C4403d(4));
            return;
        }
        if (this.f14983d != 2) {
            return;
        }
        AtomicInteger atomicInteger = new AtomicInteger();
        this.f14983d = 3;
        c7846b.mo1744c(new C4403d(3));
        int i10 = AbstractC25917c.f89470a;
        C2412j c2412j = new C2412j(list);
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        C13012j.m16724i(iAvailableProcessors, "parallelism");
        int i11 = AbstractC25917c.f89470a;
        C13012j.m16724i(i11, "prefetch");
        C3542a c3542a = new C3542a(c2412j, iAvailableProcessors, i11);
        C4509f c4509f = C7482a.f25399c;
        Objects.requireNonNull(c4509f, "scheduler is null");
        C13012j.m16724i(i11, "prefetch");
        C3543b c3543b = new C3543b(new C3544c(c3542a, c4509f, i11), new C4405f(this, atomicInteger, list));
        C3544c c3544c = c3543b.f11916b;
        int i12 = c3544c.f11929b.f11897c;
        atomicInteger.set(i12);
        this.f14982c = new C4404e[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            this.f14982c[i13] = new C4404e();
        }
        C4404e[] c4404eArr = this.f14982c;
        if (c3543b.m24119g1(c4404eArr)) {
            int length = c4404eArr.length;
            InterfaceC25950b[] interfaceC25950bArr = new InterfaceC25950b[length];
            for (int i14 = 0; i14 < length; i14++) {
                interfaceC25950bArr[i14] = new C3543b.a(c4404eArr[i14], c3543b);
            }
            if (c3544c.m24119g1(interfaceC25950bArr)) {
                int length2 = interfaceC25950bArr.length;
                InterfaceC25950b[] interfaceC25950bArr2 = new InterfaceC25950b[length2];
                C4509f c4509f2 = c3544c.f11930c;
                if (c4509f2 instanceof InterfaceC4516m) {
                    ((InterfaceC4516m) c4509f2).mo6833a(length2, new C3544c.b(interfaceC25950bArr, interfaceC25950bArr2));
                } else {
                    for (int i15 = 0; i15 < length2; i15++) {
                        c3544c.m5475h1(i15, interfaceC25950bArr, interfaceC25950bArr2, c4509f2.mo6834b());
                    }
                }
                C3542a c3542a2 = c3544c.f11929b;
                if (c3542a2.m24119g1(interfaceC25950bArr2)) {
                    c3542a2.f11896b.m32270g(new C3542a.a(interfaceC25950bArr2, c3542a2.f11898d));
                }
            }
        }
        list.size();
    }

    /* JADX INFO: renamed from: e */
    public final void m6735e() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        if (mediaLibraryM15114d0 == null) {
            return;
        }
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        MediaLibrary.MediaLibraryState mediaLibraryState = c10503a.f38372h;
        Objects.toString(mediaLibraryState);
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED) {
            m6736f();
        } else {
            this.f14980a = c10503a.f38380p.m32278i(C25431a.m31570a()).m32279j(this, C1434a.f4452e);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m6736f() {
        MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
        C7846b c7846b = this.f14984e;
        if (mediaLibraryM15114d0 == null) {
            this.f14983d = 0;
            c7846b.mo1744c(new C4403d(0));
            return;
        }
        this.f14983d = 1;
        c7846b.mo1744c(new C4403d(1));
        C3918f.a aVar = new C3918f.a();
        InterfaceC3919g.c cVar = InterfaceC3919g.c.MediaTypeMusicVideo;
        aVar.m5996c(cVar);
        InterfaceC3919g.c cVar2 = InterfaceC3919g.c.MediaTypeMovie;
        aVar.m5995b(cVar2);
        InterfaceC3919g.c cVar3 = InterfaceC3919g.c.MediaTypeTVShow;
        aVar.m5995b(cVar3);
        aVar.f13347f = false;
        InterfaceC3919g.a aVar2 = InterfaceC3919g.a.Downloaded;
        aVar.f13344c = aVar2;
        C3918f c3918f = new C3918f(aVar);
        C10503a c10503a = (C10503a) mediaLibraryM15114d0;
        AbstractC25927m<AbstractC10525l> abstractC25927mMo15084g = c10503a.mo15084g(c3918f);
        C3913a.b bVar = new C3913a.b();
        bVar.m5991b(C3913a.a.COMPILATION);
        bVar.f13303o = aVar2;
        bVar.f13347f = false;
        bVar.m5992c(cVar2);
        bVar.m5992c(cVar);
        bVar.m5992c(cVar3);
        AbstractC25927m<AbstractC10525l> abstractC25927mMo15098v = c10503a.mo15098v(bVar.mo5990a());
        C3914b.a aVar3 = new C3914b.a();
        aVar3.f13310n = false;
        aVar3.f13347f = false;
        aVar3.f13344c = aVar2;
        AbstractC25927m<AbstractC10525l> abstractC25927mMo15085h = c10503a.mo15085h(new C3914b(aVar3));
        C3921i.a aVar4 = new C3921i.a();
        aVar4.f13344c = aVar2;
        AbstractC25927m.m32289n(abstractC25927mMo15098v, abstractC25927mMo15085h, c10503a.mo15076R(aVar4.mo5990a()), abstractC25927mMo15084g, new C2580I0(this)).m32292f(new C2657X3(this, mediaLibraryM15114d0)).m32296l(C7482a.f25399c).m32294i(C25431a.m31570a()).mo32290b(new a());
    }

    /* JADX INFO: renamed from: g */
    public final void m6737g() {
        InterfaceC25951c interfaceC25951c;
        C1976i c1976i = this.f14980a;
        if (c1976i != null && !c1976i.mo318e()) {
            C1976i c1976i2 = this.f14980a;
            c1976i2.getClass();
            EnumC1101b.m1809a(c1976i2);
        }
        InterfaceC0136b interfaceC0136b = this.f14981b;
        if (interfaceC0136b != null && !interfaceC0136b.mo318e()) {
            this.f14981b.dispose();
        }
        if (this.f14982c != null) {
            int i10 = 0;
            while (true) {
                C4404e[] c4404eArr = this.f14982c;
                if (i10 >= c4404eArr.length) {
                    break;
                }
                C4404e c4404e = c4404eArr[i10];
                if (c4404e != null && (interfaceC25951c = c4404e.f14975a) != null) {
                    interfaceC25951c.cancel();
                }
                i10++;
            }
        }
        this.f14983d = 0;
        this.f14984e.mo1744c(new C4403d(0));
    }
}
