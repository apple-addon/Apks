package p558b0;

import kotlin.jvm.internal.C19981l;
import p089E1.C0952L;

/* JADX INFO: renamed from: b0.Z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9657Z1 {

    /* JADX INFO: renamed from: a */
    public final int f34980a;

    /* JADX INFO: renamed from: b */
    public a f34981b;

    /* JADX INFO: renamed from: c */
    public a f34982c;

    /* JADX INFO: renamed from: d */
    public int f34983d;

    /* JADX INFO: renamed from: e */
    public Long f34984e;

    /* JADX INFO: renamed from: f */
    public boolean f34985f;

    /* JADX INFO: renamed from: b0.Z1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public a f34986a;

        /* JADX INFO: renamed from: b */
        public C0952L f34987b;

        public a(a aVar, C0952L c0952l) {
            this.f34986a = aVar;
            this.f34987b = c0952l;
        }
    }

    public C9657Z1() {
        this(0);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX INFO: renamed from: a */
    public final void m14011a(C0952L c0952l) {
        a aVar;
        C0952L c0952l2;
        this.f34985f = false;
        a aVar2 = this.f34981b;
        if (C19981l.m26521c(c0952l, aVar2 != null ? aVar2.f34987b : null)) {
            return;
        }
        String str = c0952l.f3074a.f88265b;
        a aVar3 = this.f34981b;
        if (C19981l.m26521c(str, (aVar3 == null || (c0952l2 = aVar3.f34987b) == null) ? null : c0952l2.f3074a.f88265b)) {
            a aVar4 = this.f34981b;
            if (aVar4 != null) {
                aVar4.f34987b = c0952l;
                return;
            }
            return;
        }
        this.f34981b = new a(this.f34981b, c0952l);
        this.f34982c = null;
        int length = c0952l.f3074a.f88265b.length() + this.f34983d;
        this.f34983d = length;
        if (length > this.f34980a) {
            a aVar5 = this.f34981b;
            if ((aVar5 != null ? aVar5.f34986a : null) == null) {
                return;
            }
            while (true) {
                if (aVar5 == null) {
                    aVar = null;
                } else {
                    a aVar6 = aVar5.f34986a;
                    if (aVar6 != null) {
                        aVar = aVar6.f34986a;
                    } else {
                        aVar = null;
                    }
                }
                if (aVar == null) {
                    break;
                } else {
                    aVar5 = aVar5.f34986a;
                }
            }
            if (aVar5 != null) {
                aVar5.f34986a = null;
            }
        }
    }

    public C9657Z1(int i10) {
        this.f34980a = 100000;
    }
}
