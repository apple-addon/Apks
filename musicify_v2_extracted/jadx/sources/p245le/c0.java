package p245le;

import Ge.f;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;
import p206je.C5155b;
import p206je.C5158e;
import p206je.C5159f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c0 extends C5401f implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile boolean f64395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f64396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f64397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C5158e f64398e;

    public c0(InterfaceC5402g interfaceC5402g, C5158e c5158e) {
        super(interfaceC5402g);
        this.f64396c = new AtomicReference(null);
        this.f64397d = new f(Looper.getMainLooper());
        this.f64398e = c5158e;
    }

    @Override // p245le.C5401f
    public final void b(int i10, int i11, Intent intent) {
        AtomicReference atomicReference = this.f64396c;
        a0 a0Var = (a0) atomicReference.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int iB = this.f64398e.b(a(), C5159f.f61154a);
                if (iB == 0) {
                    atomicReference.set(null);
                    f fVar = ((C5413s) this).f64454g.f64403H;
                    fVar.sendMessage(fVar.obtainMessage(3));
                    return;
                } else {
                    if (a0Var == null) {
                        return;
                    }
                    if (a0Var.f64387b.f61141b == 18 && iB == 18) {
                        return;
                    }
                }
            }
        } else if (i11 == -1) {
            atomicReference.set(null);
            f fVar2 = ((C5413s) this).f64454g.f64403H;
            fVar2.sendMessage(fVar2.obtainMessage(3));
            return;
        } else if (i11 == 0) {
            if (a0Var != null) {
                h(new C5155b(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, a0Var.f64387b.toString()), a0Var.f64386a);
                return;
            }
            return;
        }
        if (a0Var != null) {
            h(a0Var.f64387b, a0Var.f64386a);
        }
    }

    @Override // p245le.C5401f
    public final void c(Bundle bundle) {
        if (bundle != null) {
            this.f64396c.set(bundle.getBoolean("resolving_error", false) ? new a0(new C5155b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"), null), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // p245le.C5401f
    public final void e(Bundle bundle) {
        a0 a0Var = (a0) this.f64396c.get();
        if (a0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", a0Var.f64386a);
        C5155b c5155b = a0Var.f64387b;
        bundle.putInt("failed_status", c5155b.f61141b);
        bundle.putParcelable("failed_resolution", c5155b.f61142c);
    }

    public final void h(C5155b c5155b, int i10) {
        this.f64396c.set(null);
        ((C5413s) this).f64454g.h(c5155b, i10);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        C5155b c5155b = new C5155b(13, null, null);
        a0 a0Var = (a0) this.f64396c.get();
        h(c5155b, a0Var == null ? -1 : a0Var.f64386a);
    }
}
