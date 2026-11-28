package p457W;

import ai.InterfaceC8527d;
import android.os.Trace;
import java.util.ArrayList;
import kotlin.Unit;
import p013Ad.C0117c;
import p295O1.C4287a;
import p457W.C7283D0.a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: W.f0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7325f0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7289G0 f24813a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<? super InterfaceC7277A0, Unit> f24814b;

    /* JADX INFO: renamed from: c */
    public final C0117c f24815c;

    /* JADX INFO: renamed from: d */
    public C7283D0 f24816d;

    /* JADX INFO: renamed from: e */
    public int f24817e;

    /* JADX INFO: renamed from: f */
    public int f24818f;

    /* JADX INFO: renamed from: g */
    public int f24819g;

    /* JADX INFO: renamed from: W.f0$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a implements InterfaceC7277A0 {

        /* JADX INFO: renamed from: a */
        public final int f24820a;

        /* JADX INFO: renamed from: b */
        public final ArrayList f24821b = new ArrayList();

        public a(int i10) {
            this.f24820a = i10;
        }

        @Override // p457W.InterfaceC7277A0
        /* JADX INFO: renamed from: a */
        public final void mo9737a(int i10) {
            C7325f0 c7325f0 = C7325f0.this;
            C7283D0 c7283d0 = c7325f0.f24816d;
            if (c7283d0 == null) {
                return;
            }
            ArrayList arrayList = this.f24821b;
            InterfaceC7289G0 interfaceC7289G0 = c7283d0.f24690c;
            arrayList.add(c7283d0.new a(i10, c7325f0.f24815c, interfaceC7289G0 instanceof InterfaceC7293I0 ? (InterfaceC7293I0) interfaceC7289G0 : null, null));
        }

        @Override // p457W.InterfaceC7277A0
        /* JADX INFO: renamed from: b */
        public final int mo9738b() {
            return this.f24820a;
        }
    }

    /* JADX INFO: renamed from: W.f0$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: c */
        void mo9743c();

        void cancel();
    }

    /* JADX INFO: renamed from: W.f0$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: a */
        long mo9741a(int i10);

        /* JADX INFO: renamed from: b */
        int mo9742b();
    }

    public C7325f0() {
        this.f24815c = new C0117c(1);
        this.f24817e = -1;
        this.f24818f = -1;
    }

    /* JADX INFO: renamed from: a */
    public final b m9783a(int i10, long j10, boolean z10, InterfaceC21233l<? super c, Unit> interfaceC21233l) {
        C7283D0 c7283d0 = this.f24816d;
        if (c7283d0 == null) {
            return C7324f.f24812a;
        }
        InterfaceC7289G0 interfaceC7289G0 = c7283d0.f24690c;
        boolean z11 = interfaceC7289G0 instanceof InterfaceC7293I0;
        C7283D0.a aVar = c7283d0.new a(i10, this.f24815c, z11 ? (InterfaceC7293I0) interfaceC7289G0 : null, interfaceC21233l);
        aVar.f24696e = new C4287a(j10);
        if (!z11) {
            interfaceC7289G0.mo9754a(aVar);
        } else if (z10) {
            ((InterfaceC7293I0) interfaceC7289G0).mo9758c(aVar);
        } else {
            ((InterfaceC7293I0) interfaceC7289G0).mo9757b(aVar);
        }
        Trace.setCounter("compose:lazy:schedule_prefetch:index", i10);
        return aVar;
    }

    @InterfaceC8527d
    public C7325f0(InterfaceC7289G0 interfaceC7289G0, InterfaceC21233l<? super InterfaceC7277A0, Unit> interfaceC21233l) {
        this();
        this.f24813a = interfaceC7289G0;
        this.f24814b = interfaceC21233l;
    }
}
