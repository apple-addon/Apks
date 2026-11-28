package p020Ak;

import ai.C8541r;
import android.os.Bundle;
import com.google.android.gms.internal.cast.BinderC16690Z;
import com.google.android.gms.internal.cast.C16726d0;
import com.google.android.gms.internal.cast.C16873t3;
import com.google.android.gms.internal.cast.EnumC16598N2;
import ge.C18732b;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p083Dh.InterfaceC0873e;
import p096E8.C1034e;
import p096E8.C1038i;
import p237L3.C3446e;
import p278N4.C3832m;
import p278N4.C3836q;
import p292Nj.C4111l;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7195e;
import p582ce.C10310c;
import p603dc.C18088c;
import p870s8.C23119a;

/* JADX INFO: renamed from: Ak.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0201s implements InterfaceC0188f, InterfaceC0873e, InterfaceC7195e {

    /* JADX INFO: renamed from: a */
    public final Object f662a;

    public /* synthetic */ C0201s(Object obj) {
        this.f662a = obj;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Throwable throwable = (Throwable) obj;
        C19981l.m26525g(throwable, "throwable");
        C23119a c23119a = ((C1034e) this.f662a).f3276d;
        C1038i c1038i = new C1038i(C0001b.m5e("DownloadManagerV3 ", throwable.getMessage()));
        c23119a.getClass();
        c1038i.getMessage();
        C18088c.m24076c(c1038i);
    }

    @Override // p452Ve.InterfaceC7195e
    /* JADX INFO: renamed from: b */
    public void mo388b(AbstractC7201k abstractC7201k) {
        C10310c c10310c;
        BinderC16690Z binderC16690Z = (BinderC16690Z) this.f662a;
        binderC16690Z.getClass();
        boolean zMo9675o = abstractC7201k.mo9675o();
        C18732b c18732b = BinderC16690Z.f54473m;
        if (zMo9675o) {
            Bundle bundle = (Bundle) abstractC7201k.mo9671k();
            boolean z10 = bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            c18732b.m24856a("The module-to-client output switcher flag %s", true != z10 ? "not existed" : "existed");
            if (z10) {
                binderC16690Z.f54479k = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
            }
        }
        boolean z11 = binderC16690Z.f54479k;
        if (binderC16690Z.f54474f == null || (c10310c = binderC16690Z.f54475g) == null) {
            return;
        }
        boolean z12 = z11 && c10310c.f37836y;
        C3836q.a aVar = new C3836q.a();
        aVar.f13045b = z12;
        boolean z13 = c10310c.f37834l;
        aVar.f13047d = z13;
        boolean z14 = c10310c.f37833k;
        aVar.f13046c = z14;
        aVar.f13048e = c10310c.f37823T;
        C3832m.m5887l(new C3836q(aVar));
        boolean z15 = binderC16690Z.f54478j;
        c18732b.m24858c("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(z15), Boolean.valueOf(z12), Boolean.valueOf(z13), Boolean.valueOf(z14));
        C16726d0 c16726d0 = binderC16690Z.f54477i;
        if (c16726d0 != null) {
            c16726d0.f54545f = z15 && z12;
        }
        if (z15 && z12) {
            C16873t3.m20686a(EnumC16598N2.CAST_OUTPUT_SWITCHER_ENABLED);
        }
        if (z13) {
            C16873t3.m20686a(EnumC16598N2.CAST_TRANSFER_TO_LOCAL_ENABLED);
        }
    }

    @Override // p020Ak.InterfaceC0188f
    /* JADX INFO: renamed from: c */
    public void mo231c(InterfaceC0186d call, Throwable th2) {
        C19981l.m26525g(call, "call");
        ((C4111l) this.f662a).resumeWith(C8541r.m11033a(th2));
    }

    @Override // p020Ak.InterfaceC0188f
    /* JADX INFO: renamed from: g */
    public void mo234g(InterfaceC0186d call, C0176E c0176e) {
        C19981l.m26525g(call, "call");
        ((C4111l) this.f662a).resumeWith(c0176e);
    }

    public C0201s() {
        this.f662a = new C3446e(5, 1.0f, false);
    }
}
