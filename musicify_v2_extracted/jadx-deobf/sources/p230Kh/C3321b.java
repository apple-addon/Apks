package p230Kh;

import com.apple.android.music.common.activity.PlayerActivity;
import java.util.concurrent.atomic.AtomicReference;
import p017Ah.InterfaceC0136b;
import p039Bh.C0404b;
import p1000zh.AbstractC25923i;
import p1000zh.InterfaceC25916b;
import p1000zh.InterfaceC25925k;
import p105Eh.EnumC1101b;
import p174I3.C2212d;
import p374Rh.C5434f;
import p455Vh.C7220a;

/* JADX INFO: renamed from: Kh.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C3321b<T> extends AbstractC25923i<T> {

    /* JADX INFO: renamed from: a */
    public final PlayerActivity.C11776e f11151a;

    /* JADX INFO: renamed from: Kh.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AtomicReference<InterfaceC0136b> implements InterfaceC25916b, InterfaceC0136b {
        private static final long serialVersionUID = -3434801548987643227L;

        /* JADX INFO: renamed from: a */
        public final InterfaceC25925k<? super T> f11152a;

        public a(InterfaceC25925k<? super T> interfaceC25925k) {
            this.f11152a = interfaceC25925k;
        }

        /* JADX INFO: renamed from: a */
        public final void m5205a(Throwable th2) {
            if (mo318e()) {
                C7220a.m9702a(th2);
                return;
            }
            try {
                this.f11152a.onError(th2);
            } finally {
                EnumC1101b.m1809a(this);
            }
        }

        @Override // p1000zh.InterfaceC25916b
        /* JADX INFO: renamed from: b */
        public final void mo3790b() {
            if (mo318e()) {
                return;
            }
            try {
                this.f11152a.mo1743b();
            } finally {
                EnumC1101b.m1809a(this);
            }
        }

        @Override // p1000zh.InterfaceC25916b
        /* JADX INFO: renamed from: c */
        public final void mo3796c(T t9) {
            if (t9 == null) {
                m5205a(C5434f.m8060a("onNext called with a null value."));
            } else {
                if (mo318e()) {
                    return;
                }
                this.f11152a.mo1744c(t9);
            }
        }

        @Override // p017Ah.InterfaceC0136b
        public final void dispose() {
            EnumC1101b.m1809a(this);
        }

        @Override // p017Ah.InterfaceC0136b
        /* JADX INFO: renamed from: e */
        public final boolean mo318e() {
            return EnumC1101b.m1810g(get());
        }

        @Override // java.util.concurrent.atomic.AtomicReference
        public final String toString() {
            return C2212d.m3577d(a.class.getSimpleName(), "{", super.toString(), "}");
        }
    }

    public C3321b(PlayerActivity.C11776e c11776e) {
        this.f11151a = c11776e;
    }

    @Override // p1000zh.AbstractC25923i
    /* JADX INFO: renamed from: k */
    public final void mo5204k(InterfaceC25925k<? super T> interfaceC25925k) {
        a aVar = new a(interfaceC25925k);
        interfaceC25925k.mo1742a(aVar);
        try {
            PlayerActivity.this.f42436a1 = aVar;
        } catch (Throwable th2) {
            C0404b.m729j(th2);
            aVar.m5205a(th2);
        }
    }
}
