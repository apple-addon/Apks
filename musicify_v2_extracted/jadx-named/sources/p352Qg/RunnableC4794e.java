package p352Qg;

import android.text.TextUtils;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.C9134D;
import androidx.lifecycle.C9144N;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import java.io.IOException;
import java.util.Iterator;
import kg.C19945f;
import p373Rg.InterfaceC5428a;
import p393Sg.C6201a;
import p393Sg.C6203c;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Qg.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC4794e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f16029a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f16030b;

    public /* synthetic */ RunnableC4794e(Object obj, int i10) {
        this.f16029a = i10;
        this.f16030b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C6201a c6201aM8479c;
        C6201a c6201aM7077e;
        boolean z10 = true;
        switch (this.f16029a) {
            case 0:
                C4795f c4795f = (C4795f) this.f16030b;
                c4795f.getClass();
                Object obj = C4795f.f16031m;
                synchronized (obj) {
                    try {
                        C19945f c19945f = c4795f.f16032a;
                        c19945f.m26416a();
                        C4791b c4791bM7069c = C4791b.m7069c(c19945f.f64510a);
                        try {
                            c6201aM8479c = c4795f.f16034c.m8479c();
                            if (c4791bM7069c != null) {
                                c4791bM7069c.m7072d();
                            }
                        } catch (Throwable th2) {
                            if (c4791bM7069c != null) {
                                c4791bM7069c.m7072d();
                            }
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                try {
                    if (c6201aM8479c.mo8471f() == C6203c.a.REGISTER_ERROR) {
                        c6201aM7077e = c4795f.m7077e(c6201aM8479c);
                    } else {
                        if (c6201aM8479c.mo8471f() != C6203c.a.UNREGISTERED) {
                            z10 = false;
                        }
                        if (z10) {
                            c6201aM7077e = c4795f.m7077e(c6201aM8479c);
                        } else if (!c4795f.f16035d.m7083a(c6201aM8479c)) {
                            return;
                        } else {
                            c6201aM7077e = c4795f.m7074b(c6201aM8479c);
                        }
                    }
                    synchronized (obj) {
                        try {
                            C19945f c19945f2 = c4795f.f16032a;
                            c19945f2.m26416a();
                            C4791b c4791bM7069c2 = C4791b.m7069c(c19945f2.f64510a);
                            try {
                                c4795f.f16034c.m8478b(c6201aM7077e);
                                if (c4791bM7069c2 != null) {
                                    c4791bM7069c2.m7072d();
                                }
                            } catch (Throwable th4) {
                                if (c4791bM7069c2 != null) {
                                    c4791bM7069c2.m7072d();
                                }
                                throw th4;
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    synchronized (c4795f) {
                        if (c4795f.f16042k.size() != 0 && !TextUtils.equals(c6201aM8479c.f20888b, c6201aM7077e.f20888b)) {
                            Iterator it = c4795f.f16042k.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC5428a) it.next()).m8052a();
                            }
                        }
                    }
                    if (c6201aM7077e.mo8471f() == C6203c.a.REGISTERED) {
                        String str = c6201aM7077e.f20888b;
                        synchronized (c4795f) {
                            c4795f.f16041j = str;
                        }
                    }
                    if (c6201aM7077e.mo8471f() == C6203c.a.REGISTER_ERROR) {
                        c4795f.m7078f(new C4797h());
                        return;
                    }
                    C6203c.a aVar = C6203c.a.NOT_GENERATED;
                    C6203c.a aVar2 = c6201aM7077e.f20889c;
                    if (aVar2 == aVar || aVar2 == C6203c.a.ATTEMPT_MIGRATION) {
                        c4795f.m7078f(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        c4795f.m7079g(c6201aM7077e);
                        return;
                    }
                } catch (C4797h e10) {
                    c4795f.m7078f(e10);
                    return;
                }
            case 1:
                C9144N c9144n = (C9144N) this.f16030b;
                int i10 = c9144n.f31922b;
                C9134D c9134d = c9144n.f31926f;
                if (i10 == 0) {
                    c9144n.f31923c = true;
                    c9134d.m12775g(AbstractC9187u.a.ON_PAUSE);
                }
                if (c9144n.f31921a == 0 && c9144n.f31923c) {
                    c9134d.m12775g(AbstractC9187u.a.ON_STOP);
                    c9144n.f31924d = true;
                    return;
                }
                return;
            default:
                int i11 = StoreBaseActivity.f41152n0;
                ((InterfaceC21233l) this.f16030b).invoke(Boolean.FALSE);
                return;
        }
    }
}
