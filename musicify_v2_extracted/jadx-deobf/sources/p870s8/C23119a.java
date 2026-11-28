package p870s8;

import android.util.ArrayMap;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p017Ah.InterfaceC0136b;
import p030B8.C0265a;
import p030B8.InterfaceC0266b;
import p030B8.InterfaceC0269e;
import p1000zh.AbstractC25917c;
import p1000zh.EnumC25915a;
import p138G8.C1601v;
import p188Ih.C2407e;
import p188Ih.C2422t;
import p394Sh.AbstractC6206b;
import p603dc.C18088c;
import p979yh.C25431a;

/* JADX INFO: renamed from: s8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23119a implements InterfaceC0269e {

    /* JADX INFO: renamed from: c */
    public C2407e.b f77188c;

    /* JADX INFO: renamed from: a */
    public final ArrayMap<InterfaceC0266b, InterfaceC0136b> f77186a = new ArrayMap<>();

    /* JADX INFO: renamed from: b */
    public final C2422t f77187b = new C2422t(AbstractC25917c.m32264c(new C1601v(this), EnumC25915a.BUFFER).m32268e(C25431a.m31570a()).m32269f());

    /* JADX INFO: renamed from: d */
    public final String f77189d = "DownloadErrorHandler";

    @Override // p030B8.InterfaceC0269e
    /* JADX INFO: renamed from: a */
    public final void mo522a(Exception exc) {
        exc.getMessage();
        C18088c.m24076c(exc);
    }

    /* JADX INFO: renamed from: b */
    public final void m29411b(C0265a c0265a) {
        C2407e.b bVar = this.f77188c;
        if (bVar == null || bVar.f7774b.mo318e()) {
            return;
        }
        bVar.mo3796c(c0265a);
    }

    /* JADX INFO: renamed from: s8.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC6206b {

        /* JADX INFO: renamed from: c */
        public final InterfaceC0266b f77190c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC0266b listener) {
            super(1);
            C19981l.m26525g(listener, "listener");
            this.f77190c = listener;
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: c */
        public final void mo3785c(Object obj) {
            C0265a c0265a = (C0265a) obj;
            Objects.toString(c0265a != null ? c0265a.f947a : null);
            if (c0265a != null) {
                this.f77190c.mo521E(c0265a);
            }
        }

        @Override // p1000zh.InterfaceC25929o
        public final void onError(Throwable e10) {
            C19981l.m26525g(e10, "e");
            e10.getStackTrace();
        }

        @Override // p1003zk.InterfaceC25950b
        /* JADX INFO: renamed from: b */
        public final void mo3780b() {
        }
    }
}
