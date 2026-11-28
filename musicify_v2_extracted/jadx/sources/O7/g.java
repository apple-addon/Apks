package O7;

import Hh.i;
import Ih.j;
import J4.I0;
import J4.X3;
import Oh.m;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import java.io.File;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;
import p522zh.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements Dh.e<MediaLibrary.MediaLibraryState> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile g f14790f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f14791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ah.b f14792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e[] f14793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14794d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Xh.b f14795e = new Xh.b();

    /* JADX INFO: compiled from: MusicApp */
    public class a implements o<List<p434v6.a.C0853a>> {
        public a() {
        }

        @Override // p522zh.o
        public final void a(Ah.b bVar) {
            g.this.f14792b = bVar;
        }

        @Override // p522zh.o
        public final void onError(Throwable th2) {
            th2.printStackTrace();
            g.this.g();
        }

        @Override // p522zh.o, Ve.g
        public final void onSuccess(Object obj) {
            List list = (List) obj;
            list.size();
            g gVar = g.this;
            gVar.f14794d = 2;
            if (!list.isEmpty()) {
                p080dc.c.c(new b("FOUND " + list.size() + " corrupted artwork instances"));
            }
            Xh.b bVar = gVar.f14795e;
            int i10 = gVar.f14794d;
            int size = list.size();
            list.size();
            bVar.c(new d(i10, size, list));
        }
    }

    public static LinkedList a(p434v6.a aVar) {
        LinkedList linkedList = new LinkedList();
        for (M6.d dVar : aVar.f77394a.keySet()) {
            Vector<p434v6.a.C0853a> vectorA = aVar.a(dVar);
            for (int i10 = 0; i10 < vectorA.size(); i10++) {
                p434v6.a.C0853a c0853a = vectorA.get(i10);
                c0853a.f77398d = dVar.f12307a.get().itemID();
                dVar.toString();
                ArtworkVariantType artworkVariantType = c0853a.f77397c;
                Objects.toString(artworkVariantType);
                if (artworkVariantType == ArtworkVariantType.DEFAULT) {
                    linkedList.add(c0853a);
                }
            }
        }
        return linkedList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002d  */
    public static LinkedList b(l lVar) {
        File[] fileArrListFiles;
        boolean zJ;
        boolean z10;
        LinkedList linkedList = new LinkedList();
        if (lVar != null) {
            int itemCount = lVar.getItemCount();
            Objects.toString(lVar.f37825a);
            for (int i10 = 0; i10 < itemCount; i10++) {
                CollectionItemView itemAtIndex = lVar.getItemAtIndex(i10);
                boolean z11 = true;
                if (p179i7.a.i(itemAtIndex.getPersistentId())) {
                    long persistentId = itemAtIndex.getPersistentId();
                    if (persistentId == 0) {
                        z10 = false;
                        break;
                    }
                    File fileC = p179i7.a.c(persistentId);
                    if (!fileC.exists() || (fileArrListFiles = fileC.listFiles()) == null || fileArrListFiles.length <= 0) {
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
                            zJ = true;
                        } else {
                            try {
                                String name = file.getName();
                                zJ = (name.endsWith(".jpg") || name.endsWith(".jpeg")) ? p179i7.a.j(file) : false;
                            } catch (IOException e10) {
                                e10.printStackTrace();
                                zJ = true;
                            }
                        }
                        if (zJ) {
                            z10 = true;
                            break;
                        }
                        i11++;
                    }
                    boolean zH = p179i7.a.h(itemAtIndex.getPersistentId());
                    if (z10 || !zH) {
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
                    linkedList.add(M6.d.a(itemAtIndex));
                }
            }
        }
        return linkedList;
    }

    public static g c() {
        if (f14790f == null) {
            synchronized (g.class) {
                f14790f = new g();
            }
        }
        return f14790f;
    }

    @Override // Dh.e
    public final void accept(MediaLibrary.MediaLibraryState mediaLibraryState) throws Throwable {
        MediaLibrary.MediaLibraryState mediaLibraryState2 = mediaLibraryState;
        Objects.toString(mediaLibraryState2);
        if (mediaLibraryState2 == MediaLibrary.MediaLibraryState.INITIALIZED) {
            f();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(List<p434v6.a.C0853a> list) {
        Xh.b bVar = this.f14795e;
        if (list == null || list.isEmpty()) {
            this.f14794d = 4;
            bVar.c(new d(4));
            return;
        }
        if (this.f14794d != 2) {
            return;
        }
        AtomicInteger atomicInteger = new AtomicInteger();
        this.f14794d = 3;
        bVar.c(new d(3));
        int i10 = p522zh.c.f87519a;
        j jVar = new j(list);
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        com.apple.android.music.library3.librarypin.j.i(iAvailableProcessors, "parallelism");
        int i11 = p522zh.c.f87519a;
        com.apple.android.music.library3.librarypin.j.i(i11, "prefetch");
        Lh.a aVar = new Lh.a(jVar, iAvailableProcessors, i11);
        Oh.f fVar = Wh.a.f25062c;
        Objects.requireNonNull(fVar, "scheduler is null");
        com.apple.android.music.library3.librarypin.j.i(i11, "prefetch");
        Lh.b bVar2 = new Lh.b(new Lh.c(aVar, fVar, i11), new f(this, atomicInteger, list));
        Lh.c cVar = bVar2.f11779b;
        int i12 = cVar.f11792b.f11761c;
        atomicInteger.set(i12);
        this.f14793c = new e[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            this.f14793c[i13] = new e();
        }
        e[] eVarArr = this.f14793c;
        if (bVar2.g1(eVarArr)) {
            int length = eVarArr.length;
            zk.b[] bVarArr = new zk.b[length];
            for (int i14 = 0; i14 < length; i14++) {
                bVarArr[i14] = new Lh.b.a(eVarArr[i14], bVar2);
            }
            if (cVar.g1(bVarArr)) {
                int length2 = bVarArr.length;
                zk.b[] bVarArr2 = new zk.b[length2];
                Oh.f fVar2 = cVar.f11793c;
                if (fVar2 instanceof m) {
                    ((m) fVar2).a(length2, new Lh.c.b(bVarArr, bVarArr2));
                } else {
                    for (int i15 = 0; i15 < length2; i15++) {
                        cVar.h1(i15, bVarArr, bVarArr2, fVar2.b());
                    }
                }
                Lh.a aVar2 = cVar.f11792b;
                if (aVar2.g1(bVarArr2)) {
                    aVar2.f11760b.g(new Lh.a.C0104a(bVarArr2, aVar2.f11762d));
                }
            }
        }
        list.size();
    }

    public final void e() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        if (mediaLibraryD0 == null) {
            return;
        }
        com.apple.android.medialibrary.library.a aVar = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        MediaLibrary.MediaLibraryState mediaLibraryState = aVar.f37779h;
        Objects.toString(mediaLibraryState);
        if (mediaLibraryState == MediaLibrary.MediaLibraryState.INITIALIZED) {
            f();
        } else {
            this.f14791a = aVar.f37786p.i(p502yh.a.a()).j(this, Fh.a.f4432e);
        }
    }

    public final void f() {
        MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
        Xh.b bVar = this.f14795e;
        if (mediaLibraryD0 == null) {
            this.f14794d = 0;
            bVar.c(new d(0));
            return;
        }
        this.f14794d = 1;
        bVar.c(new d(1));
        N6.f.a aVar = new N6.f.a();
        N6.g.c cVar = N6.g.c.MediaTypeMusicVideo;
        aVar.c(cVar);
        N6.g.c cVar2 = N6.g.c.MediaTypeMovie;
        aVar.b(cVar2);
        N6.g.c cVar3 = N6.g.c.MediaTypeTVShow;
        aVar.b(cVar3);
        aVar.f13181f = false;
        N6.g.a aVar2 = N6.g.a.Downloaded;
        aVar.f13178c = aVar2;
        N6.f fVar = new N6.f(aVar);
        com.apple.android.medialibrary.library.a aVar3 = (com.apple.android.medialibrary.library.a) mediaLibraryD0;
        p522zh.m<l> mVarG = aVar3.g(fVar);
        N6.a.b bVar2 = new N6.a.b();
        bVar2.b(N6.a.EnumC0127a.COMPILATION);
        bVar2.f13138o = aVar2;
        bVar2.f13181f = false;
        bVar2.c(cVar2);
        bVar2.c(cVar);
        bVar2.c(cVar3);
        p522zh.m<l> mVarV = aVar3.v(bVar2.a());
        N6.b.a aVar4 = new N6.b.a();
        aVar4.f13145n = false;
        aVar4.f13181f = false;
        aVar4.f13178c = aVar2;
        p522zh.m<l> mVarH = aVar3.h(new N6.b(aVar4));
        N6.i.a aVar5 = new N6.i.a();
        aVar5.f13178c = aVar2;
        p522zh.m.n(mVarV, mVarH, aVar3.R(aVar5.a()), mVarG, new I0(this)).f(new X3(this, mediaLibraryD0)).l(Wh.a.f25062c).i(p502yh.a.a()).b(new a());
    }

    public final void g() {
        zk.c cVar;
        i iVar = this.f14791a;
        if (iVar != null && !iVar.e()) {
            i iVar2 = this.f14791a;
            iVar2.getClass();
            Eh.b.a(iVar2);
        }
        Ah.b bVar = this.f14792b;
        if (bVar != null && !bVar.e()) {
            this.f14792b.dispose();
        }
        if (this.f14793c != null) {
            int i10 = 0;
            while (true) {
                e[] eVarArr = this.f14793c;
                if (i10 >= eVarArr.length) {
                    break;
                }
                e eVar = eVarArr[i10];
                if (eVar != null && (cVar = eVar.f14786a) != null) {
                    cVar.cancel();
                }
                i10++;
            }
        }
        this.f14794d = 0;
        this.f14795e.c(new d(0));
    }
}
