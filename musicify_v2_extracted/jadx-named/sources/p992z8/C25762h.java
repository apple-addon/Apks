package p992z8;

import ai.C8537n;
import com.apple.android.music.playback.player.mediasource.PurchaseResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p017Ah.C0135a;
import p017Ah.InterfaceC0136b;
import p052C8.C0566a;
import p052C8.C0567b;
import p052C8.C0568c;
import p052C8.C0572g;
import p052C8.C0574i;
import p1000zh.InterfaceC25925k;
import p117F8.EnumC1351h;
import p159H8.C1909b;
import p389Sb.C5916N2;
import p507Y9.C7958i;
import p603dc.C18088c;
import p870s8.C23119a;
import p913v8.C23713b;

/* JADX INFO: renamed from: z8.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25762h implements InterfaceC25925k<InterfaceC25760f.a> {

    /* JADX INFO: renamed from: a */
    public final C1909b f89224a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f89225b;

    /* JADX INFO: renamed from: c */
    public final C23119a f89226c;

    /* JADX INFO: renamed from: d */
    public final EnumC1351h f89227d;

    /* JADX INFO: renamed from: e */
    public final PurchaseResponse.ErrorCode f89228e;

    /* JADX INFO: renamed from: f */
    public final ListIterator f89229f;

    /* JADX INFO: renamed from: g */
    public final C0135a f89230g;

    /* JADX INFO: renamed from: h */
    public C23713b f89231h;

    /* JADX INFO: renamed from: j */
    public boolean f89232j;

    /* JADX INFO: renamed from: z8.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f89233a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f89234b;

        static {
            int[] iArr = new int[InterfaceC25760f.a.EnumC26309a.values().length];
            try {
                iArr[InterfaceC25760f.a.EnumC26309a.PROGRESS_EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InterfaceC25760f.a.EnumC26309a.STATE_CHANGE_EVENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f89233a = iArr;
            int[] iArr2 = new int[InterfaceC25760f.c.values().length];
            try {
                iArr2[InterfaceC25760f.c.DOWNLOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[InterfaceC25760f.c.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[InterfaceC25760f.c.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[InterfaceC25760f.c.IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[InterfaceC25760f.c.CANCELLED.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            f89234b = iArr2;
        }
    }

    public C25762h(C1909b queueItem, ArrayList arrayList, C23119a c23119a, EnumC1351h errorRetryPolicy, PurchaseResponse.ErrorCode errorCode) {
        C19981l.m26525g(queueItem, "queueItem");
        C19981l.m26525g(errorRetryPolicy, "errorRetryPolicy");
        this.f89224a = queueItem;
        this.f89225b = arrayList;
        this.f89226c = c23119a;
        this.f89227d = errorRetryPolicy;
        this.f89228e = errorCode;
        this.f89229f = arrayList.listIterator();
        this.f89230g = new C0135a();
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: a */
    public final void mo1742a(InterfaceC0136b disposable) {
        C19981l.m26525g(disposable, "disposable");
        this.f89230g.mo316c(disposable);
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: c */
    public final void mo1744c(InterfaceC25760f.a aVar) {
        Object next;
        Object next2;
        InterfaceC25760f.a event = aVar;
        C19981l.m26525g(event, "event");
        int i10 = a.f89233a[event.f89217a.ordinal()];
        if (i10 == 1) {
            InterfaceC25760f.b bVar = (InterfaceC25760f.b) event;
            C23713b c23713b = this.f89231h;
            if (c23713b != null) {
                c23713b.m30069g(new C0572g(bVar.f89218b, bVar.f89220d, bVar.f89221e, bVar.f89222f));
                return;
            }
            return;
        }
        if (i10 != 2) {
            throw new C8537n();
        }
        InterfaceC25760f.d dVar = (InterfaceC25760f.d) event;
        C7958i c7958i = new C7958i(this, 13);
        C5916N2 c5916n2 = new C5916N2(this, 8);
        int i11 = a.f89234b[dVar.f89223d.ordinal()];
        C1909b c1909b = this.f89224a;
        if (i11 == 1) {
            long j10 = c1909b.f6232a;
            c5916n2.invoke(dVar);
            if (this.f89232j) {
                return;
            }
            c7958i.invoke(new C0574i(C0568c.a.DOWNLOADING_STARTED, c1909b));
            this.f89232j = true;
            return;
        }
        ArrayList arrayList = this.f89225b;
        String str = dVar.f89219c;
        Object obj = null;
        C0135a c0135a = this.f89230g;
        if (i11 == 2) {
            long j11 = c1909b.f6232a;
            c5916n2.invoke(dVar);
            C23713b c23713b2 = this.f89231h;
            if (c23713b2 != null) {
                c23713b2.f79332c.remove(str);
                c23713b2.m30067e();
            }
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((InterfaceC25760f) next).state() == InterfaceC25760f.c.COMPLETED);
            if (next == null) {
                C0566a c0566a = new C0566a(c1909b, arrayList);
                c0135a.dispose();
                c7958i.invoke(c0566a);
                this.f89231h = null;
                Unit unit = Unit.f64582a;
                return;
            }
            if (m32184d()) {
                C0566a c0566a2 = new C0566a(c1909b, arrayList);
                c0135a.dispose();
                c7958i.invoke(c0566a2);
                this.f89231h = null;
                Unit unit2 = Unit.f64582a;
                return;
            }
            return;
        }
        if (i11 == 3) {
            long j12 = c1909b.f6232a;
            c5916n2.invoke(dVar);
            C23713b c23713b3 = this.f89231h;
            if (c23713b3 != null) {
                c23713b3.f79332c.remove(str);
                c23713b3.m30067e();
            }
            if (!m32184d()) {
                c7958i.invoke(new C0567b(c1909b));
                return;
            }
            C0567b c0567b = new C0567b(c1909b);
            c0135a.dispose();
            c7958i.invoke(c0567b);
            this.f89231h = null;
            Unit unit3 = Unit.f64582a;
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
        } while (((InterfaceC25760f) next2).state() == InterfaceC25760f.c.CANCELLED);
        if (next2 == null) {
            long j13 = c1909b.f6232a;
            return;
        }
        for (Object obj2 : arrayList) {
            InterfaceC25760f interfaceC25760f = (InterfaceC25760f) obj2;
            if (interfaceC25760f.state() != InterfaceC25760f.c.CANCELLED && interfaceC25760f.state() != InterfaceC25760f.c.ERROR) {
                obj = obj2;
                break;
            }
        }
        if (obj == null) {
            long j14 = c1909b.f6232a;
        } else {
            long j15 = c1909b.f6232a;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m32184d() {
        Object obj;
        Object next;
        ArrayList arrayList = this.f89225b;
        Iterator it = arrayList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            InterfaceC25760f interfaceC25760f = (InterfaceC25760f) next;
            if (interfaceC25760f.type() == InterfaceC25760f.e.ASSET && interfaceC25760f.state() == InterfaceC25760f.c.COMPLETED) {
                break;
            }
        }
        boolean z10 = next != null;
        for (Object obj2 : arrayList) {
            InterfaceC25760f interfaceC25760f2 = (InterfaceC25760f) obj2;
            if (interfaceC25760f2.state() == InterfaceC25760f.c.IDLE || interfaceC25760f2.state() == InterfaceC25760f.c.DOWNLOADING) {
                obj = obj2;
                break;
            }
        }
        return z10 && !(obj != null);
    }

    /* JADX INFO: renamed from: e */
    public final void m32185e() {
        Iterator it = this.f89225b.iterator();
        while (it.hasNext()) {
            ((InterfaceC25760f) it.next()).cancel();
        }
    }

    @Override // p1000zh.InterfaceC25925k
    public final void onError(Throwable e10) {
        C19981l.m26525g(e10, "e");
        if (this.f89226c != null) {
            String errorMessage = "QueueItemDownloadables  " + e10.getMessage();
            C19981l.m26525g(errorMessage, "errorMessage");
            C25761g c25761g = new C25761g(errorMessage);
            c25761g.getMessage();
            C18088c.m24076c(c25761g);
        }
    }

    @Override // p1000zh.InterfaceC25925k
    /* JADX INFO: renamed from: b */
    public final void mo1743b() {
    }
}
