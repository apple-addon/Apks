package p283ne;

import Ie.k;
import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import java.util.Objects;
import p206je.C5155b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class Q extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC5527b f65920a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(AbstractC5527b abstractC5527b, Looper looper) {
        super(looper);
        Objects.requireNonNull(abstractC5527b);
        this.f65920a = abstractC5527b;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        S s10;
        AbstractC5527b abstractC5527b = this.f65920a;
        if (abstractC5527b.f65949a0.get() != message.arg1) {
            int i10 = message.what;
            if ((i10 == 2 || i10 == 1 || i10 == 7) && (s10 = (S) message.obj) != null) {
                synchronized (s10) {
                    s10.f65921a = null;
                }
                AbstractC5527b abstractC5527b2 = s10.f65923c;
                synchronized (abstractC5527b2.f65960y) {
                    abstractC5527b2.f65960y.remove(s10);
                }
                return;
            }
            return;
        }
        int i11 = message.what;
        if ((i11 == 1 || i11 == 7 || i11 == 4 || i11 == 5) && !abstractC5527b.b()) {
            S s11 = (S) message.obj;
            if (s11 != null) {
                synchronized (s11) {
                    s11.f65921a = null;
                }
                AbstractC5527b abstractC5527b3 = s11.f65923c;
                synchronized (abstractC5527b3.f65960y) {
                    abstractC5527b3.f65960y.remove(s11);
                }
                return;
            }
            return;
        }
        int i12 = message.what;
        if (i12 == 4) {
            abstractC5527b.f65945X = new C5155b(message.arg2, null, null);
            if (!abstractC5527b.f65946Y && !TextUtils.isEmpty(abstractC5527b.A()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(abstractC5527b.A());
                    if (!abstractC5527b.f65946Y) {
                        abstractC5527b.H(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            C5155b c5155b = abstractC5527b.f65945X;
            if (c5155b == null) {
                c5155b = new C5155b(8, null, null);
            }
            abstractC5527b.l.a(c5155b);
            abstractC5527b.D(c5155b);
            return;
        }
        if (i12 == 5) {
            C5155b c5155b2 = abstractC5527b.f65945X;
            if (c5155b2 == null) {
                c5155b2 = new C5155b(8, null, null);
            }
            abstractC5527b.l.a(c5155b2);
            abstractC5527b.D(c5155b2);
            return;
        }
        if (i12 == 3) {
            Object obj = message.obj;
            C5155b c5155b3 = new C5155b(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            abstractC5527b.l.a(c5155b3);
            abstractC5527b.D(c5155b3);
            return;
        }
        if (i12 == 6) {
            abstractC5527b.H(5, null);
            AbstractC5527b.a aVar = abstractC5527b.f65939M;
            if (aVar != null) {
                aVar.A(message.arg2);
            }
            System.currentTimeMillis();
            abstractC5527b.G(5, 1, null);
            return;
        }
        if (i12 == 2 && !abstractC5527b.k()) {
            S s12 = (S) message.obj;
            if (s12 != null) {
                synchronized (s12) {
                    s12.f65921a = null;
                }
                AbstractC5527b abstractC5527b4 = s12.f65923c;
                synchronized (abstractC5527b4.f65960y) {
                    abstractC5527b4.f65960y.remove(s12);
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
        S s13 = (S) message.obj;
        synchronized (s13) {
            try {
                bool = s13.f65921a;
                if (s13.f65922b) {
                    new StringBuilder(s13.toString().length() + 47);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bool != null) {
            s13.a(bool);
        }
        synchronized (s13) {
            s13.f65922b = true;
        }
        synchronized (s13) {
            s13.f65921a = null;
        }
        AbstractC5527b abstractC5527b5 = s13.f65923c;
        synchronized (abstractC5527b5.f65960y) {
            abstractC5527b5.f65960y.remove(s13);
        }
    }
}
