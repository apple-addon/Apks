package p024b0;

import E1.L;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f34452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f34453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f34455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34456f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f34457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public L f34458b;

        public a(a aVar, L l) {
            this.f34457a = aVar;
            this.f34458b = l;
        }
    }

    public Z1() {
        this(0);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    public final void a(L l) {
        a aVar;
        L l10;
        this.f34456f = false;
        a aVar2 = this.f34452b;
        if (l.c(l, aVar2 != null ? aVar2.f34458b : null)) {
            return;
        }
        String str = l.f3071a.f86347b;
        a aVar3 = this.f34452b;
        if (l.c(str, (aVar3 == null || (l10 = aVar3.f34458b) == null) ? null : l10.f3071a.f86347b)) {
            a aVar4 = this.f34452b;
            if (aVar4 != null) {
                aVar4.f34458b = l;
                return;
            }
            return;
        }
        this.f34452b = new a(this.f34452b, l);
        this.f34453c = null;
        int length = l.f3071a.f86347b.length() + this.f34454d;
        this.f34454d = length;
        if (length > this.f34451a) {
            a aVar5 = this.f34452b;
            if ((aVar5 != null ? aVar5.f34457a : null) == null) {
                return;
            }
            while (true) {
                if (aVar5 == null) {
                    aVar = null;
                } else {
                    a aVar6 = aVar5.f34457a;
                    if (aVar6 != null) {
                        aVar = aVar6.f34457a;
                    } else {
                        aVar = null;
                    }
                }
                if (aVar == null) {
                    break;
                } else {
                    aVar5 = aVar5.f34457a;
                }
            }
            if (aVar5 != null) {
                aVar5.f34457a = null;
            }
        }
    }

    public Z1(int i10) {
        this.f34451a = 100000;
    }
}
