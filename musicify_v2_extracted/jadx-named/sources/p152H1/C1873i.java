package p152H1;

import androidx.emoji2.text.C8975c;
import p048C4.C0558f;
import p984z0.C25512C0;
import p984z0.InterfaceC25516D1;

/* JADX INFO: renamed from: H1.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1873i {

    /* JADX INFO: renamed from: a */
    public InterfaceC25516D1<Boolean> f6045a;

    /* JADX INFO: renamed from: H1.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C8975c.e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C25512C0 f6046a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C1873i f6047b;

        public a(C25512C0 c25512c0, C1873i c1873i) {
            this.f6046a = c25512c0;
            this.f6047b = c1873i;
        }

        @Override // androidx.emoji2.text.C8975c.e
        /* JADX INFO: renamed from: a */
        public final void mo3118a() {
            this.f6047b.f6045a = C1876l.f6050a;
        }

        @Override // androidx.emoji2.text.C8975c.e
        /* JADX INFO: renamed from: b */
        public final void mo3119b() {
            this.f6046a.setValue(Boolean.TRUE);
            this.f6047b.f6045a = new C1877m(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC25516D1<Boolean> m3117a() {
        C8975c c8975cM12121a = C8975c.m12121a();
        if (c8975cM12121a.m12124c() == 1) {
            return new C1877m(true);
        }
        C25512C0 c25512c0M1093h = C0558f.m1093h(Boolean.FALSE);
        c8975cM12121a.m12128h(new a(c25512c0M1093h, this));
        return c25512c0M1093h;
    }
}
