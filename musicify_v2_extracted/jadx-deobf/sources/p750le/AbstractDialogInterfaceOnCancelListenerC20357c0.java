package p750le;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicReference;
import je.C19512b;
import je.C19515e;
import je.C19516f;
import p144Ge.HandlerC1671f;

/* JADX INFO: renamed from: le.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractDialogInterfaceOnCancelListenerC20357c0 extends C20362f implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b */
    public volatile boolean f66038b;

    /* JADX INFO: renamed from: c */
    public final AtomicReference f66039c;

    /* JADX INFO: renamed from: d */
    public final HandlerC1671f f66040d;

    /* JADX INFO: renamed from: e */
    public final C19515e f66041e;

    public AbstractDialogInterfaceOnCancelListenerC20357c0(InterfaceC20364g interfaceC20364g, C19515e c19515e) {
        super(interfaceC20364g);
        this.f66039c = new AtomicReference(null);
        this.f66040d = new HandlerC1671f(Looper.getMainLooper());
        this.f66041e = c19515e;
    }

    @Override // p750le.C20362f
    /* JADX INFO: renamed from: b */
    public final void mo26818b(int i10, int i11, Intent intent) {
        AtomicReference atomicReference = this.f66039c;
        C20353a0 c20353a0 = (C20353a0) atomicReference.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int iM25890b = this.f66041e.m25890b(m26830a(), C19516f.f62743a);
                if (iM25890b == 0) {
                    atomicReference.set(null);
                    HandlerC1671f handlerC1671f = ((C20379s) this).f66098g.f66046H;
                    handlerC1671f.sendMessage(handlerC1671f.obtainMessage(3));
                    return;
                } else {
                    if (c20353a0 == null) {
                        return;
                    }
                    if (c20353a0.f66030b.f62730b == 18 && iM25890b == 18) {
                        return;
                    }
                }
            }
        } else if (i11 == -1) {
            atomicReference.set(null);
            HandlerC1671f handlerC1671f2 = ((C20379s) this).f66098g.f66046H;
            handlerC1671f2.sendMessage(handlerC1671f2.obtainMessage(3));
            return;
        } else if (i11 == 0) {
            if (c20353a0 != null) {
                m26821h(new C19512b(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, c20353a0.f66030b.toString()), c20353a0.f66029a);
                return;
            }
            return;
        }
        if (c20353a0 != null) {
            m26821h(c20353a0.f66030b, c20353a0.f66029a);
        }
    }

    @Override // p750le.C20362f
    /* JADX INFO: renamed from: c */
    public final void mo26819c(Bundle bundle) {
        if (bundle != null) {
            this.f66039c.set(bundle.getBoolean("resolving_error", false) ? new C20353a0(new C19512b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution"), null), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // p750le.C20362f
    /* JADX INFO: renamed from: e */
    public final void mo26820e(Bundle bundle) {
        C20353a0 c20353a0 = (C20353a0) this.f66039c.get();
        if (c20353a0 == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", c20353a0.f66029a);
        C19512b c19512b = c20353a0.f66030b;
        bundle.putInt("failed_status", c19512b.f62730b);
        bundle.putParcelable("failed_resolution", c19512b.f62731c);
    }

    /* JADX INFO: renamed from: h */
    public final void m26821h(C19512b c19512b, int i10) {
        this.f66039c.set(null);
        ((C20379s) this).f66098g.m26829h(c19512b, i10);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        C19512b c19512b = new C19512b(13, null, null);
        C20353a0 c20353a0 = (C20353a0) this.f66039c.get();
        m26821h(c19512b, c20353a0 == null ? -1 : c20353a0.f66029a);
    }
}
