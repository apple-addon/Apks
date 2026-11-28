package p230Kh;

import p017Ah.InterfaceC0136b;
import p039Bh.C0403a;
import p039Bh.C0404b;
import p083Dh.InterfaceC0873e;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p126Fh.C1434a;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3324e<T> extends AbstractC3320a<T, T> {

    /* JADX INFO: renamed from: b */
    public final C1434a.e f11181b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC0873e<? super Throwable> f11182c;

    /* JADX INFO: renamed from: d */
    public final C1434a.d f11183d;

    /* JADX INFO: renamed from: e */
    public final C1434a.d f11184e;

    /* JADX INFO: renamed from: Kh.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> implements InterfaceC25925k<T>, InterfaceC0136b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f11185a;

        /* JADX INFO: renamed from: b */
        public final C1434a.e f11186b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC0873e<? super Throwable> f11187c;

        /* JADX INFO: renamed from: d */
        public final C1434a.d f11188d;

        /* JADX INFO: renamed from: e */
        public final C1434a.d f11189e;

        /* JADX INFO: renamed from: f */
        public InterfaceC0136b f11190f;

        /* JADX INFO: renamed from: g */
        public boolean f11191g;

        public a(InterfaceC25925k interfaceC25925k, C1434a.e eVar, InterfaceC0873e interfaceC0873e, C1434a.d dVar, C1434a.d dVar2) {
            this.f11185a = interfaceC25925k;
            this.f11186b = eVar;
            this.f11187c = interfaceC0873e;
            this.f11188d = dVar;
            this.f11189e = dVar2;
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: a */
        public final void mo1742a(InterfaceC0136b interfaceC0136b) {
            if (EnumC1101b.m1813p(this.f11190f, interfaceC0136b)) {
                this.f11190f = interfaceC0136b;
                this.f11185a.mo1742a(this);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: b */
        public final void mo1743b() {
            if (this.f11191g) {
                return;
            }
            try {
                this.f11188d.getClass();
                this.f11191g = true;
                this.f11185a.mo1743b();
                try {
                    this.f11189e.getClass();
                } catch (Throwable th2) {
                    C0404b.m729j(th2);
                    C7220a.m9702a(th2);
                }
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                onError(th3);
            }
        }

        @Override // p1000zh.InterfaceC25925k
        /* JADX INFO: renamed from: c */
        public final void mo1744c(T t9) {
            if (this.f11191g) {
                return;
            }
            try {
                this.f11186b.getClass();
                this.f11185a.mo1744c(t9);
            } catch (Throwable th2) {
                C0404b.m729j(th2);
                this.f11190f.dispose();
                onError(th2);
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            this.f11190f.dispose();
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return this.f11190f.mo318e();
        }

        @Override // p1000zh.InterfaceC25925k
        public final void onError(Throwable th2) {
            if (this.f11191g) {
                C7220a.m9702a(th2);
                return;
            }
            this.f11191g = true;
            try {
                this.f11187c.accept(th2);
            } catch (Throwable th3) {
                C0404b.m729j(th3);
                th2 = new C0403a(th2, th3);
            }
            this.f11185a.onError(th2);
            try {
                this.f11189e.getClass();
            } catch (Throwable th4) {
                C0404b.m729j(th4);
                C7220a.m9702a(th4);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3324e(AbstractC25923i abstractC25923i, InterfaceC0873e interfaceC0873e) {
        super(abstractC25923i);
        C1434a.e eVar = C1434a.f4451d;
        C1434a.d dVar = C1434a.f4450c;
        this.f11181b = eVar;
        this.f11182c = interfaceC0873e;
        this.f11183d = dVar;
        this.f11184e = dVar;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        this.f11150a.mo32274d(new a(interfaceC25925k, this.f11181b, this.f11182c, this.f11183d, this.f11184e));
    }
}
