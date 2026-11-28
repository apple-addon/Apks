package p452Ve;

import com.google.android.gms.internal.cast.BinderC16690Z;
import java.util.Objects;
import p278N4.C3831l;

/* JADX INFO: renamed from: Ve.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC7215y implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24540a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f24541b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f24542c;

    public /* synthetic */ RunnableC7215y(BinderC16690Z binderC16690Z, C3831l c3831l) {
        this.f24541b = binderC16690Z;
        this.f24542c = c3831l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24540a) {
            case 0:
                C7216z c7216z = (C7216z) this.f24542c;
                synchronized (c7216z.f24544b) {
                    try {
                        InterfaceC7197g interfaceC7197g = c7216z.f24545c;
                        if (interfaceC7197g != null) {
                            interfaceC7197g.onSuccess(((AbstractC7201k) this.f24541b).mo9671k());
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            default:
                ((BinderC16690Z) this.f24541b).m20476N3((C3831l) this.f24542c);
                return;
        }
    }

    public RunnableC7215y(C7216z c7216z, AbstractC7201k abstractC7201k) {
        this.f24541b = abstractC7201k;
        Objects.requireNonNull(c7216z);
        this.f24542c = c7216z;
    }
}
