package p138G8;

import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p083Dh.InterfaceC0873e;
import p195J3.InterfaceC2489b;
import p196J4.C2572G2;
import p196J4.C2767q2;

/* JADX INFO: renamed from: G8.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1592m implements InterfaceC0873e, C0549w.a, C2572G2.e {
    /* JADX INFO: renamed from: a */
    public static Intent m2676a(Context context, Class cls, String str, int i10) {
        Intent intent = new Intent(context, (Class<?>) cls);
        intent.putExtra(str, i10);
        return intent;
    }

    /* JADX INFO: renamed from: b */
    public static String m2677b(int i10, String str, StringBuilder sb2) {
        sb2.append(i10);
        sb2.append(str);
        return sb2.toString();
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        Throwable it = (Throwable) obj;
        C19981l.m26525g(it, "it");
    }

    @Override // p196J4.C2572G2.e
    /* JADX INFO: renamed from: c */
    public void mo2433c(C2767q2.d dVar, int i10) throws RemoteException {
        dVar.mo4456w(i10);
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        ((InterfaceC2489b) obj).getClass();
    }
}
