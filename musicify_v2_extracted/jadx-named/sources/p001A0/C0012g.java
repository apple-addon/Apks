package p001A0;

import android.app.AlertDialog;
import android.os.Bundle;
import bi.C10083v;
import ie.C19144B;
import ie.C19148c;
import ie.ExecutorC19145C;
import java.util.List;
import p274N0.C3787c;
import p274N0.C3788d;
import p452Ve.AbstractC7201k;
import p452Ve.InterfaceC7192b;
import p750le.RunnableC20355b0;
import p984z0.C25609o1;

/* JADX INFO: renamed from: A0.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0012g implements InterfaceC0010e, InterfaceC7192b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f64a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f65b;

    public /* synthetic */ C0012g(Object obj, Object obj2) {
        this.f64a = obj;
        this.f65b = obj2;
    }

    @Override // p452Ve.InterfaceC7192b
    /* JADX INFO: renamed from: c */
    public Object mo45c(AbstractC7201k abstractC7201k) {
        Bundle bundle;
        C19148c c19148c = (C19148c) this.f64a;
        c19148c.getClass();
        return (abstractC7201k.mo9675o() && (bundle = (Bundle) abstractC7201k.mo9671k()) != null && bundle.containsKey("google.messenger")) ? c19148c.m25383a((Bundle) this.f65b).mo9677q(ExecutorC19145C.f61354a, C19144B.f61353a) : abstractC7201k;
    }

    @Override // p001A0.InterfaceC0010e
    /* JADX INFO: renamed from: d */
    public List mo44d(Integer num) {
        List<C3788d> listMo44d = ((InterfaceC0010e) this.f64a).mo44d(null);
        C25609o1 c25609o1 = (C25609o1) this.f65b;
        int i10 = c25609o1.f88019v;
        if (i10 < 0) {
            return listMo44d;
        }
        return C10083v.m14465u0(listMo44d, C3787c.m5773a(c25609o1, num, i10, Integer.valueOf(c25609o1.m31853G(i10, c25609o1.f87999b))));
    }

    public C0012g(RunnableC20355b0 runnableC20355b0, AlertDialog alertDialog) {
        this.f64a = alertDialog;
        this.f65b = runnableC20355b0;
    }
}
