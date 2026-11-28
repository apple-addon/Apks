package ne;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import java.util.Objects;
import je.C19512b;
import p185Ie.HandlerC2392k;

/* JADX INFO: renamed from: ne.Q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class HandlerC20823Q extends HandlerC2392k {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC20834b f67576a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC20823Q(AbstractC20834b abstractC20834b, Looper looper) {
        super(looper);
        Objects.requireNonNull(abstractC20834b);
        this.f67576a = abstractC20834b;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        AbstractC20824S abstractC20824S;
        AbstractC20834b abstractC20834b = this.f67576a;
        if (abstractC20834b.f67605a0.get() != message.arg1) {
            int i10 = message.what;
            if ((i10 == 2 || i10 == 1 || i10 == 7) && (abstractC20824S = (AbstractC20824S) message.obj) != null) {
                synchronized (abstractC20824S) {
                    abstractC20824S.f67577a = null;
                }
                AbstractC20834b abstractC20834b2 = abstractC20824S.f67579c;
                synchronized (abstractC20834b2.f67617y) {
                    abstractC20834b2.f67617y.remove(abstractC20824S);
                }
                return;
            }
            return;
        }
        int i11 = message.what;
        if ((i11 == 1 || i11 == 7 || i11 == 4 || i11 == 5) && !abstractC20834b.m27397b()) {
            AbstractC20824S abstractC20824S2 = (AbstractC20824S) message.obj;
            if (abstractC20824S2 != null) {
                synchronized (abstractC20824S2) {
                    abstractC20824S2.f67577a = null;
                }
                AbstractC20834b abstractC20834b3 = abstractC20824S2.f67579c;
                synchronized (abstractC20834b3.f67617y) {
                    abstractC20834b3.f67617y.remove(abstractC20824S2);
                }
                return;
            }
            return;
        }
        int i12 = message.what;
        if (i12 == 4) {
            abstractC20834b.f67601X = new C19512b(message.arg2, null, null);
            if (!abstractC20834b.f67602Y && !TextUtils.isEmpty(abstractC20834b.mo1500A()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(abstractC20834b.mo1500A());
                    if (!abstractC20834b.f67602Y) {
                        abstractC20834b.m27395H(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            C19512b c19512b = abstractC20834b.f67601X;
            if (c19512b == null) {
                c19512b = new C19512b(8, null, null);
            }
            abstractC20834b.f67615l.mo26800a(c19512b);
            abstractC20834b.mo24844D(c19512b);
            return;
        }
        if (i12 == 5) {
            C19512b c19512b2 = abstractC20834b.f67601X;
            if (c19512b2 == null) {
                c19512b2 = new C19512b(8, null, null);
            }
            abstractC20834b.f67615l.mo26800a(c19512b2);
            abstractC20834b.mo24844D(c19512b2);
            return;
        }
        if (i12 == 3) {
            Object obj = message.obj;
            C19512b c19512b3 = new C19512b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            abstractC20834b.f67615l.mo26800a(c19512b3);
            abstractC20834b.mo24844D(c19512b3);
            return;
        }
        if (i12 == 6) {
            abstractC20834b.m27395H(5, null);
            AbstractC20834b.a aVar = abstractC20834b.f67595M;
            if (aVar != null) {
                aVar.mo7801A(message.arg2);
            }
            System.currentTimeMillis();
            abstractC20834b.m27394G(5, 1, null);
            return;
        }
        if (i12 == 2 && !abstractC20834b.m27402k()) {
            AbstractC20824S abstractC20824S3 = (AbstractC20824S) message.obj;
            if (abstractC20824S3 != null) {
                synchronized (abstractC20824S3) {
                    abstractC20824S3.f67577a = null;
                }
                AbstractC20834b abstractC20834b4 = abstractC20824S3.f67579c;
                synchronized (abstractC20834b4.f67617y) {
                    abstractC20834b4.f67617y.remove(abstractC20824S3);
                }
                return;
            }
            return;
        }
        int i13 = message.what;
        if (i13 != 2 && i13 != 1 && i13 != 7) {
            new StringBuilder(String.valueOf(i13).length() + 34);
            new Exception();
            return;
        }
        AbstractC20824S abstractC20824S4 = (AbstractC20824S) message.obj;
        synchronized (abstractC20824S4) {
            try {
                bool = abstractC20824S4.f67577a;
                if (abstractC20824S4.f67578b) {
                    new StringBuilder(abstractC20824S4.toString().length() + 47);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bool != null) {
            abstractC20824S4.mo27386a(bool);
        }
        synchronized (abstractC20824S4) {
            abstractC20824S4.f67578b = true;
        }
        synchronized (abstractC20824S4) {
            abstractC20824S4.f67577a = null;
        }
        AbstractC20834b abstractC20834b5 = abstractC20824S4.f67579c;
        synchronized (abstractC20834b5.f67617y) {
            abstractC20834b5.f67617y.remove(abstractC20824S4);
        }
    }
}
