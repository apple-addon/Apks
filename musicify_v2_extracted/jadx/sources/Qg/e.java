package Qg;

import android.text.TextUtils;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.D;
import androidx.lifecycle.N;
import com.apple.android.music.commerce.activities.StoreBaseActivity;
import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15834b;

    public /* synthetic */ e(Object obj, int i10) {
        this.f15833a = i10;
        this.f15834b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Sg.a aVarC;
        Sg.a aVarE;
        boolean z10 = true;
        switch (this.f15833a) {
            case 0:
                f fVar = (f) this.f15834b;
                fVar.getClass();
                Object obj = f.f15835m;
                synchronized (obj) {
                    try {
                        p229kg.f fVar2 = fVar.f15836a;
                        fVar2.a();
                        b bVarC = b.c(fVar2.f62893a);
                        try {
                            aVarC = fVar.f15838c.c();
                            if (bVarC != null) {
                                bVarC.d();
                            }
                        } catch (Throwable th2) {
                            if (bVarC != null) {
                                bVarC.d();
                            }
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                try {
                    if (aVarC.f() == Sg.c.a.REGISTER_ERROR) {
                        aVarE = fVar.e(aVarC);
                    } else {
                        if (aVarC.f() != Sg.c.a.UNREGISTERED) {
                            z10 = false;
                        }
                        if (z10) {
                            aVarE = fVar.e(aVarC);
                        } else if (!fVar.f15839d.a(aVarC)) {
                            return;
                        } else {
                            aVarE = fVar.b(aVarC);
                        }
                    }
                    synchronized (obj) {
                        try {
                            p229kg.f fVar3 = fVar.f15836a;
                            fVar3.a();
                            b bVarC2 = b.c(fVar3.f62893a);
                            try {
                                fVar.f15838c.b(aVarE);
                                if (bVarC2 != null) {
                                    bVarC2.d();
                                }
                            } catch (Throwable th4) {
                                if (bVarC2 != null) {
                                    bVarC2.d();
                                }
                                throw th4;
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    synchronized (fVar) {
                        if (fVar.f15846k.size() != 0 && !TextUtils.equals(aVarC.f20626b, aVarE.f20626b)) {
                            Iterator it = fVar.f15846k.iterator();
                            while (it.hasNext()) {
                                ((Rg.a) it.next()).a();
                            }
                        }
                    }
                    if (aVarE.f() == Sg.c.a.REGISTERED) {
                        String str = aVarE.f20626b;
                        synchronized (fVar) {
                            fVar.f15845j = str;
                        }
                    }
                    if (aVarE.f() == Sg.c.a.REGISTER_ERROR) {
                        fVar.f(new h());
                        return;
                    }
                    Sg.c.a aVar = Sg.c.a.NOT_GENERATED;
                    Sg.c.a aVar2 = aVarE.f20627c;
                    if (aVar2 == aVar || aVar2 == Sg.c.a.ATTEMPT_MIGRATION) {
                        fVar.f(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
                        return;
                    } else {
                        fVar.g(aVarE);
                        return;
                    }
                } catch (h e10) {
                    fVar.f(e10);
                    return;
                }
            case 1:
                N n10 = (N) this.f15834b;
                int i10 = n10.f31457b;
                D d10 = n10.f31461f;
                if (i10 == 0) {
                    n10.f31458c = true;
                    d10.g(AbstractC2922u.a.ON_PAUSE);
                }
                if (n10.f31456a == 0 && n10.f31458c) {
                    d10.g(AbstractC2922u.a.ON_STOP);
                    n10.f31459d = true;
                    return;
                }
                return;
            default:
                int i11 = StoreBaseActivity.f39972n0;
                ((p308oi.l) this.f15834b).invoke(Boolean.FALSE);
                return;
        }
    }
}
