package p514z8;

import C8.c;
import C8.g;
import H8.b;
import Sb.N2;
import Y9.i;
import com.apple.android.music.playback.player.mediasource.PurchaseResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.n;
import p522zh.k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements k<f.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f87278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f87279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p379s8.a f87280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F8.h f87281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PurchaseResponse.ErrorCode f87282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ListIterator f87283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Ah.a f87284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p436v8.b f87285h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f87286j;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f87288b;

        static {
            int[] iArr = new int[f.a.EnumC0920a.values().length];
            try {
                iArr[f.a.EnumC0920a.PROGRESS_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.a.EnumC0920a.STATE_CHANGE_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f87287a = iArr;
            int[] iArr2 = new int[f.c.values().length];
            try {
                iArr2[f.c.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[f.c.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[f.c.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[f.c.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[f.c.CANCELLED.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f87288b = iArr2;
        }
    }

    public h(b queueItem, ArrayList arrayList, p379s8.a aVar, F8.h errorRetryPolicy, PurchaseResponse.ErrorCode errorCode) {
        l.g(queueItem, "queueItem");
        l.g(errorRetryPolicy, "errorRetryPolicy");
        this.f87278a = queueItem;
        this.f87279b = arrayList;
        this.f87280c = aVar;
        this.f87281d = errorRetryPolicy;
        this.f87282e = errorCode;
        this.f87283f = arrayList.listIterator();
        this.f87284g = new Ah.a();
    }

    @Override // p522zh.k
    public final void a(Ah.b disposable) {
        l.g(disposable, "disposable");
        this.f87284g.c(disposable);
    }

    @Override // p522zh.k
    public final void c(f.a aVar) {
        Object next;
        Object next2;
        f.a event = aVar;
        l.g(event, "event");
        int i10 = a.f87287a[event.f87271a.ordinal()];
        if (i10 == 1) {
            f.b bVar = (f.b) event;
            p436v8.b bVar2 = this.f87285h;
            if (bVar2 != null) {
                bVar2.g(new g(bVar.f87272b, bVar.f87274d, bVar.f87275e, bVar.f87276f));
                return;
            }
            return;
        }
        if (i10 != 2) {
            throw new n();
        }
        f.d dVar = (f.d) event;
        i iVar = new i(this, 13);
        N2 n10 = new N2(this, 8);
        int i11 = a.f87288b[dVar.f87277d.ordinal()];
        b bVar3 = this.f87278a;
        if (i11 == 1) {
            long j10 = bVar3.f6179a;
            n10.invoke(dVar);
            if (this.f87286j) {
                return;
            }
            iVar.invoke(new C8.i(c.a.DOWNLOADING_STARTED, bVar3));
            this.f87286j = true;
            return;
        }
        ArrayList arrayList = this.f87279b;
        String str = dVar.f87273c;
        Object obj = null;
        Ah.a aVar2 = this.f87284g;
        if (i11 == 2) {
            long j11 = bVar3.f6179a;
            n10.invoke(dVar);
            p436v8.b bVar4 = this.f87285h;
            if (bVar4 != null) {
                bVar4.f77573c.remove(str);
                bVar4.e();
            }
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((f) next).state() == f.c.COMPLETED);
            if (next == null) {
                C8.a aVar3 = new C8.a(bVar3, arrayList);
                aVar2.dispose();
                iVar.invoke(aVar3);
                this.f87285h = null;
                Unit unit = Unit.f62964a;
                return;
            }
            if (d()) {
                C8.a aVar4 = new C8.a(bVar3, arrayList);
                aVar2.dispose();
                iVar.invoke(aVar4);
                this.f87285h = null;
                Unit unit2 = Unit.f62964a;
                return;
            }
            return;
        }
        if (i11 == 3) {
            long j12 = bVar3.f6179a;
            n10.invoke(dVar);
            p436v8.b bVar5 = this.f87285h;
            if (bVar5 != null) {
                bVar5.f77573c.remove(str);
                bVar5.e();
            }
            if (!d()) {
                iVar.invoke(new C8.b(bVar3));
                return;
            }
            C8.b bVar6 = new C8.b(bVar3);
            aVar2.dispose();
            iVar.invoke(bVar6);
            this.f87285h = null;
            Unit unit3 = Unit.f62964a;
            return;
        }
        if (i11 != 5) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (((f) next2).state() == f.c.CANCELLED);
        if (next2 == null) {
            long j13 = bVar3.f6179a;
            return;
        }
        for (Object obj2 : arrayList) {
            f fVar = (f) obj2;
            if (fVar.state() != f.c.CANCELLED && fVar.state() != f.c.ERROR) {
                obj = obj2;
                break;
            }
        }
        if (obj == null) {
            long j14 = bVar3.f6179a;
        } else {
            long j15 = bVar3.f6179a;
        }
    }

    public final boolean d() {
        Object obj;
        Object next;
        ArrayList arrayList = this.f87279b;
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            f fVar = (f) next;
            if (fVar.type() == f.e.ASSET && fVar.state() == f.c.COMPLETED) {
                break;
            }
        }
        boolean z10 = next != null;
        for (Object obj2 : arrayList) {
            f fVar2 = (f) obj2;
            if (fVar2.state() == f.c.IDLE || fVar2.state() == f.c.DOWNLOADING) {
                obj = obj2;
                break;
            }
        }
        return z10 && !(obj != null);
    }

    public final void e() {
        Iterator it = this.f87279b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).cancel();
        }
    }

    @Override // p522zh.k
    public final void onError(Throwable e10) {
        l.g(e10, "e");
        if (this.f87280c != null) {
            String errorMessage = "QueueItemDownloadables  " + e10.getMessage();
            l.g(errorMessage, "errorMessage");
            g gVar = new g(errorMessage);
            gVar.getMessage();
            p080dc.c.c(gVar);
        }
    }

    @Override // p522zh.k
    public final void b() {
    }
}
