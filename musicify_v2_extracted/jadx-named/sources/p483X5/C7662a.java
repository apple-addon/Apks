package p483X5;

import android.content.Context;

/* JADX INFO: renamed from: X5.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7662a {

    /* JADX INFO: renamed from: a */
    public static final C7662a f26136a = new C7662a();

    /* JADX INFO: renamed from: b */
    public static InterfaceC7668g f26137b;

    /* JADX INFO: renamed from: a */
    public static final InterfaceC7668g m10200a(Context context) {
        InterfaceC7668g interfaceC7668g = f26137b;
        if (interfaceC7668g != null) {
            return interfaceC7668g;
        }
        synchronized (f26136a) {
            try {
                InterfaceC7668g interfaceC7668g2 = f26137b;
                if (interfaceC7668g2 != null) {
                    return interfaceC7668g2;
                }
                Object applicationContext = context.getApplicationContext();
                InterfaceC7669h interfaceC7669h = applicationContext instanceof InterfaceC7669h ? (InterfaceC7669h) applicationContext : null;
                C7675n c7675nMo10207a = interfaceC7669h != null ? interfaceC7669h.mo10207a() : new InterfaceC7668g.a(context).m10206a();
                f26137b = c7675nMo10207a;
                return c7675nMo10207a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
